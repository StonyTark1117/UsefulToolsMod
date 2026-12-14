package com.stonytark.usefultoolsmod.compat.optifine;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** Repairs the native outline path in the pinned OptiFine K1 renderer. */
public final class OptifineOutlinePipelinePlugin implements IMixinConfigPlugin {
    private static final String LEVEL = "net/minecraft/client/renderer/LevelRenderer";
    private static final String ENCODER = "com/mojang/blaze3d/opengl/GlCommandEncoder";
    private static final String UNIFORM = "net/optifine/shaders/uniform/ShaderUniformBase";

    @Override public void onLoad(String mixinPackage) { }
    @Override public String getRefMapperConfig() { return null; }
    @Override public boolean shouldApplyMixin(String target, String mixin) { return true; }
    @Override public void acceptTargets(Set<String> mine, Set<String> other) { }
    @Override public List<String> getMixins() { return List.of(); }
    @Override public void postApply(String target, ClassNode node, String mixin, IMixinInfo info) { }

    @Override
    public void preApply(String target, ClassNode node, String mixin, IMixinInfo info) {
        int changed = switch (node.name) {
            case LEVEL -> patchLevel(node);
            case ENCODER -> patchEncoder(node);
            case UNIFORM -> patchUniform(node);
            default -> 0;
        };
        if (changed != 0) System.getLogger(getClass().getName()).log(
                System.Logger.Level.INFO, "OptiFine native-outline repair applied to " + target);
    }

    private static int patchLevel(ClassNode type) {
        int methods = 0, calls = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("shouldShowEntityOutlines") || !method.desc.equals("()Z")) continue;
            methods++;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction instanceof MethodInsnNode call && isShaderCheck(call)) {
                    method.instructions.set(call, new InsnNode(Opcodes.ICONST_0));
                    calls++;
                }
            }
        }
        if (calls == 0) {
            if (hasOptifineCode(type)) throw new IllegalStateException(
                    "OptiFine LevelRenderer is missing the expected K1 outline gate");
            return 0; // Vanilla/another renderer has no OptiFine gate.
        }
        if (methods != 1 || calls != 1) throw new IllegalStateException(
                "Unexpected K1 LevelRenderer outline shape: " + methods + "/" + calls);
        return calls;
    }

    private static int patchEncoder(ClassNode type) {
        int methods = 0, calls = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("trySetup")
                    || !method.desc.equals("(Lcom/mojang/blaze3d/opengl/GlRenderPass;Ljava/util/Collection;)Z")) continue;
            methods++;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode call) || !isShaderCheck(call)) continue;
                AbstractInsnNode next = nextCode(instruction.getNext());
                AbstractInsnNode after = next == null ? null : nextCode(next.getNext());
                if (next == null || next.getOpcode() != Opcodes.IFEQ
                        || !(after instanceof FieldInsnNode field)
                        || !field.owner.equals("net/optifine/shaders/Shaders")
                        || !field.name.equals("activeProgramID")) continue;

                InsnList guard = new InsnList();
                guard.add(new VarInsnNode(Opcodes.ALOAD, 1));
                guard.add(new FieldInsnNode(Opcodes.GETFIELD,
                        "com/mojang/blaze3d/opengl/GlRenderPass", "pipeline",
                        "Lcom/mojang/blaze3d/opengl/GlRenderPipeline;"));
                guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                        "com/mojang/blaze3d/opengl/GlRenderPipeline", "info",
                        "()Lcom/mojang/blaze3d/pipeline/RenderPipeline;", false));
                guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                        "com/mojang/blaze3d/pipeline/RenderPipeline", "getLocation",
                        "()Lnet/minecraft/resources/Identifier;", false));
                guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                        "net/minecraft/resources/Identifier", "getPath", "()Ljava/lang/String;", false));
                guard.add(new LdcInsnNode("outline"));
                guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                        "java/lang/String", "contains", "(Ljava/lang/CharSequence;)Z", false));
                // Preserve a pending rebind across intervening ordinary draws.
                guard.add(new InsnNode(Opcodes.DUP2));
                guard.add(new InsnNode(Opcodes.IAND));
                guard.add(new FieldInsnNode(Opcodes.GETSTATIC, UNIFORM,
                        "usefulToolsOutlineProgramDirty", "Z"));
                guard.add(new InsnNode(Opcodes.IOR));
                guard.add(new FieldInsnNode(Opcodes.PUTSTATIC, UNIFORM,
                        "usefulToolsOutlineProgramDirty", "Z"));
                guard.add(new InsnNode(Opcodes.ICONST_1));
                guard.add(new InsnNode(Opcodes.IXOR));
                guard.add(new InsnNode(Opcodes.IAND));
                method.instructions.insert(call, guard);
                calls++;
            }
        }
        if (calls == 0) {
            if (hasOptifineCode(type)) throw new IllegalStateException(
                    "OptiFine GlCommandEncoder is missing the expected K1 program gate");
            return 0;
        }
        if (methods != 1 || calls != 1) throw new IllegalStateException(
                "Unexpected K1 GlCommandEncoder outline shape: " + methods + "/" + calls);
        return calls;
    }

    private static int patchUniform(ClassNode type) {
        for (FieldNode field : type.fields) {
            if (field.name.equals("usefulToolsOutlineProgramDirty"))
                throw new IllegalStateException("Outline dirty flag already present");
        }
        int methods = 0, calls = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("flushRenderBuffers") || !method.desc.equals("()V")) continue;
            methods++;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode call)
                        || call.getOpcode() != Opcodes.INVOKESTATIC
                        || !call.owner.equals("net/optifine/shaders/Shaders")
                        || !call.name.equals("flushRenderBuffers")
                        || !call.desc.equals("()V")) continue;
                InsnList restore = new InsnList();
                LabelNode done = new LabelNode();
                restore.add(new FieldInsnNode(Opcodes.GETSTATIC, UNIFORM,
                        "usefulToolsOutlineProgramDirty", "Z"));
                restore.add(new JumpInsnNode(Opcodes.IFEQ, done));
                restore.add(new InsnNode(Opcodes.ICONST_0));
                restore.add(new FieldInsnNode(Opcodes.PUTSTATIC, UNIFORM,
                        "usefulToolsOutlineProgramDirty", "Z"));
                restore.add(new FieldInsnNode(Opcodes.GETSTATIC,
                        "net/optifine/shaders/Shaders", "activeProgramID", "I"));
                restore.add(new MethodInsnNode(Opcodes.INVOKESTATIC,
                        "com/mojang/blaze3d/opengl/GlStateManager", "_glUseProgram", "(I)V", false));
                restore.add(done);
                restore.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
                method.instructions.insert(instruction, restore);
                calls++;
            }
        }
        if (methods != 1 || calls != 1) throw new IllegalStateException(
                "Unexpected K1 ShaderUniformBase flush shape: " + methods + "/" + calls);
        type.fields.add(new FieldNode(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "usefulToolsOutlineProgramDirty", "Z", null, null));
        return calls;
    }

    private static boolean isShaderCheck(MethodInsnNode call) {
        return call.getOpcode() == Opcodes.INVOKESTATIC
                && call.owner.equals("net/optifine/Config")
                && call.name.equals("isShaders") && call.desc.equals("()Z");
    }

    private static boolean hasOptifineCode(ClassNode type) {
        for (MethodNode method : type.methods) {
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof MethodInsnNode call
                        && call.owner.startsWith("net/optifine/")) return true;
                if (instruction instanceof FieldInsnNode field
                        && field.owner.startsWith("net/optifine/")) return true;
            }
        }
        return false;
    }

    private static AbstractInsnNode nextCode(AbstractInsnNode node) {
        while (node != null && node.getOpcode() < 0) node = node.getNext();
        return node;
    }
}
