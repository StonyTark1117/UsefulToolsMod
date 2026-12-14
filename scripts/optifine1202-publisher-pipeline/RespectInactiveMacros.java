import java.nio.file.Files;
import java.nio.file.Path;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

/** Keep inactive shader branches from changing the macro environment. */
public final class RespectInactiveMacros {
    private RespectInactiveMacros() { }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("input output");
        ClassNode type = new ClassNode();
        new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(type, 0);
        if (!type.name.equals("net/optifine/shaders/config/MacroState"))
            throw new IllegalStateException("Unexpected macro parser class");
        long activeFields = type.fields.stream().filter(f -> f.name.equals("active")
                && f.desc.equals("Z") && (f.access & Opcodes.ACC_STATIC) == 0).count();
        if (activeFields != 1) throw new IllegalStateException("Expected active macro state");
        int changed = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("processMacro")
                    || !method.desc.equals("(Ljava/lang/String;Ljava/lang/String;)V")) continue;
            for (AbstractInsnNode instruction : method.instructions)
                if (instruction instanceof FieldInsnNode field && field.owner.equals(type.name)
                        && field.name.equals("active"))
                    throw new IllegalStateException("Inactive macro guard already present or unsupported input");
            // Structural directives still maintain the conditional stack. Only
            // define/undef are ignored while the enclosing branch is inactive.
            LabelNode original = new LabelNode(), ignore = new LabelNode();
            InsnList guard = new InsnList();
            guard.add(new VarInsnNode(Opcodes.ALOAD, 0));
            guard.add(new FieldInsnNode(Opcodes.GETFIELD, type.name, "active", "Z"));
            guard.add(new JumpInsnNode(Opcodes.IFNE, original));
            guard.add(new LdcInsnNode("define"));
            guard.add(new VarInsnNode(Opcodes.ALOAD, 1));
            guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false));
            guard.add(new JumpInsnNode(Opcodes.IFNE, ignore));
            guard.add(new LdcInsnNode("undef"));
            guard.add(new VarInsnNode(Opcodes.ALOAD, 1));
            guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false));
            guard.add(new JumpInsnNode(Opcodes.IFEQ, original));
            guard.add(ignore);
            guard.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
            guard.add(new InsnNode(Opcodes.RETURN));
            guard.add(original);
            guard.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
            method.instructions.insert(guard);
            changed++;
        }
        if (changed != 1) throw new IllegalStateException("Expected one macro-processing method");
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        type.accept(writer);
        Files.write(Path.of(args[1]), writer.toByteArray());
    }
}
