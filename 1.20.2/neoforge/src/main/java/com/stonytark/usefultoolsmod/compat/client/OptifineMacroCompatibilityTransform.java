package com.stonytark.usefultoolsmod.compat.client;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Keeps inactive OptiFine shader branches from defining or undefining macros. */
final class OptifineMacroCompatibilityTransform {
    private OptifineMacroCompatibilityTransform() { }

    static void apply(ClassNode type) {
        if (!type.name.equals("net/optifine/shaders/config/MacroState"))
            throw new IllegalArgumentException("Unexpected macro parser class");
        long activeFields = type.fields.stream().filter(field -> field.name.equals("active")
                && field.desc.equals("Z") && (field.access & Opcodes.ACC_STATIC) == 0).count();
        if (activeFields != 1) throw new IllegalStateException("Expected one OptiFine active macro field");
        int changed = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("processMacro")
                    || !method.desc.equals("(Ljava/lang/String;Ljava/lang/String;)V")) continue;
            if (alreadyGuarded(method, type.name)) return;
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof FieldInsnNode field && field.owner.equals(type.name)
                        && field.name.equals("active"))
                    throw new IllegalStateException("OptiFine macro guard already present or input changed");
            }
            // Conditional directives must still update the nesting stack.
            LabelNode original = new LabelNode();
            LabelNode ignore = new LabelNode();
            InsnList guard = new InsnList();
            guard.add(new VarInsnNode(Opcodes.ALOAD, 0));
            guard.add(new FieldInsnNode(Opcodes.GETFIELD, type.name, "active", "Z"));
            guard.add(new JumpInsnNode(Opcodes.IFNE, original));
            guard.add(new LdcInsnNode("define"));
            guard.add(new VarInsnNode(Opcodes.ALOAD, 1));
            guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/String", "equals",
                    "(Ljava/lang/Object;)Z", false));
            guard.add(new JumpInsnNode(Opcodes.IFNE, ignore));
            guard.add(new LdcInsnNode("undef"));
            guard.add(new VarInsnNode(Opcodes.ALOAD, 1));
            guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, "java/lang/String", "equals",
                    "(Ljava/lang/Object;)Z", false));
            guard.add(new JumpInsnNode(Opcodes.IFEQ, original));
            guard.add(ignore);
            guard.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
            guard.add(new InsnNode(Opcodes.RETURN));
            guard.add(original);
            guard.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
            method.instructions.insert(guard);
            method.maxStack = Math.max(method.maxStack, 2);
            changed++;
        }
        if (changed != 1) throw new IllegalStateException("Expected one OptiFine macro-processing method");
    }

    private static AbstractInsnNode nextCode(AbstractInsnNode node) {
        while (node != null && node.getOpcode() < 0) node = node.getNext();
        return node;
    }

    private static boolean alreadyGuarded(MethodNode method, String owner) {
        AbstractInsnNode[] prefix = new AbstractInsnNode[12];
        AbstractInsnNode next = method.instructions.getFirst();
        for (int index = 0; index < prefix.length; index++) {
            prefix[index] = nextCode(next);
            if (prefix[index] == null) return false;
            next = prefix[index].getNext();
        }
        return prefix[0] instanceof VarInsnNode self && self.getOpcode() == Opcodes.ALOAD
                && self.var == 0
                && prefix[1] instanceof FieldInsnNode active
                && active.getOpcode() == Opcodes.GETFIELD && active.owner.equals(owner)
                && active.name.equals("active") && active.desc.equals("Z")
                && prefix[2] instanceof JumpInsnNode whenActive
                && whenActive.getOpcode() == Opcodes.IFNE
                && prefix[3] instanceof LdcInsnNode define && "define".equals(define.cst)
                && prefix[4] instanceof VarInsnNode firstArg && firstArg.getOpcode() == Opcodes.ALOAD
                && firstArg.var == 1
                && isStringEquals(prefix[5])
                && prefix[6] instanceof JumpInsnNode ignoreDefine
                && ignoreDefine.getOpcode() == Opcodes.IFNE
                && prefix[7] instanceof LdcInsnNode undef && "undef".equals(undef.cst)
                && prefix[8] instanceof VarInsnNode secondArg && secondArg.getOpcode() == Opcodes.ALOAD
                && secondArg.var == 1
                && isStringEquals(prefix[9])
                && prefix[10] instanceof JumpInsnNode whenNotUndef
                && whenNotUndef.getOpcode() == Opcodes.IFEQ
                && whenActive.label == whenNotUndef.label
                && prefix[11].getOpcode() == Opcodes.RETURN;
    }

    private static boolean isStringEquals(AbstractInsnNode instruction) {
        return instruction instanceof MethodInsnNode call
                && call.getOpcode() == Opcodes.INVOKEVIRTUAL
                && call.owner.equals("java/lang/String") && call.name.equals("equals")
                && call.desc.equals("(Ljava/lang/Object;)Z");
    }
}
