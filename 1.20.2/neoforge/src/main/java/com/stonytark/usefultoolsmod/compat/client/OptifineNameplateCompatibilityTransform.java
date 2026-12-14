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
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Restores NeoForge name-tag callbacks to the pinned OptiFine I7 entity renderer. */
final class OptifineNameplateCompatibilityTransform {
    private static final String OWNER = "net/minecraft/client/renderer/entity/EntityRenderer";
    private static final String ENTITY = "net/minecraft/world/entity/Entity";
    private static final String EVENT = "net/neoforged/neoforge/client/event/RenderNameTagEvent";
    private static final String RESULT = "net/neoforged/bus/api/Event$Result";
    private static final String REFLECTOR = "net/optifine/reflect/Reflector";
    private static final String RENDER_DESC = "(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
    private static final String NAME_DESC = "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";

    private OptifineNameplateCompatibilityTransform() { }

    static boolean hasOptifineHooks(ClassNode type) {
        if (!OWNER.equals(type.name)) return false;
        for (MethodNode method : type.methods) {
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof FieldInsnNode field && REFLECTOR.equals(field.owner)
                        && ("RenderNameTagEvent_Constructor".equals(field.name)
                            || "ForgeHooksClient_isNameplateInRenderDistance".equals(field.name))) return true;
            }
        }
        return false;
    }

    static void apply(ClassNode type) {
        if (!OWNER.equals(type.name)) throw new IllegalArgumentException("Unexpected nameplate renderer");
        MethodNode render = unique(type, "render", RENDER_DESC);
        MethodNode name = unique(type, "renderNameTag", NAME_DESC);
        restoreEvent(render);
        restoreDistance(name);
    }

    private static MethodNode unique(ClassNode type, String name, String descriptor) {
        MethodNode result = null;
        for (MethodNode method : type.methods) {
            if (!name.equals(method.name) || !descriptor.equals(method.desc)) continue;
            if (result != null) throw new IllegalStateException("Duplicate OptiFine nameplate method " + name);
            result = method;
        }
        if (result == null) throw new IllegalStateException("Missing OptiFine nameplate method " + name);
        return result;
    }

    private static void restoreEvent(MethodNode method) {
        int old = 0;
        int restored = 0;
        for (AbstractInsnNode instruction : method.instructions) {
            if (instruction instanceof FieldInsnNode field && REFLECTOR.equals(field.owner)
                    && "RenderNameTagEvent_Constructor".equals(field.name)) old++;
            if (instruction instanceof TypeInsnNode type && type.getOpcode() == Opcodes.NEW
                    && EVENT.equals(type.desc)) restored++;
        }
        if (old == 0 && restored == 1) return;
        if (old != 2 || restored != 0) throw new IllegalStateException("Unexpected OptiFine name event anchors");
        method.instructions.clear();
        method.tryCatchBlocks.clear();
        if (method.localVariables != null) method.localVariables.clear();
        InsnList instructions = method.instructions;
        LabelNode draw = new LabelNode();
        LabelNode done = new LabelNode();
        instructions.add(new TypeInsnNode(Opcodes.NEW, EVENT));
        instructions.add(new InsnNode(Opcodes.DUP));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, ENTITY, "getDisplayName",
                "()Lnet/minecraft/network/chat/Component;", false));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 4));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 5));
        instructions.add(new VarInsnNode(Opcodes.ILOAD, 6));
        instructions.add(new VarInsnNode(Opcodes.FLOAD, 3));
        instructions.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, EVENT, "<init>",
                "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/renderer/entity/EntityRenderer;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V", false));
        instructions.add(new VarInsnNode(Opcodes.ASTORE, 7));
        instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, "net/neoforged/neoforge/common/NeoForge",
                "EVENT_BUS", "Lnet/neoforged/bus/api/IEventBus;"));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 7));
        instructions.add(new MethodInsnNode(Opcodes.INVOKEINTERFACE, "net/neoforged/bus/api/IEventBus", "post",
                "(Lnet/neoforged/bus/api/Event;)Lnet/neoforged/bus/api/Event;", true));
        instructions.add(new InsnNode(Opcodes.POP));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 7));
        instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, EVENT, "getResult",
                "()Lnet/neoforged/bus/api/Event$Result;", false));
        instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, RESULT, "DENY",
                "Lnet/neoforged/bus/api/Event$Result;"));
        instructions.add(new JumpInsnNode(Opcodes.IF_ACMPEQ, done));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 7));
        instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, EVENT, "getResult",
                "()Lnet/neoforged/bus/api/Event$Result;", false));
        instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, RESULT, "ALLOW",
                "Lnet/neoforged/bus/api/Event$Result;"));
        instructions.add(new JumpInsnNode(Opcodes.IF_ACMPEQ, draw));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, OWNER, "shouldShowName",
                "(Lnet/minecraft/world/entity/Entity;)Z", false));
        instructions.add(new JumpInsnNode(Opcodes.IFEQ, done));
        instructions.add(draw);
        instructions.add(new FrameNode(Opcodes.F_APPEND, 1, new Object[] {EVENT}, 0, null));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 1));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 7));
        instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, EVENT, "getContent",
                "()Lnet/minecraft/network/chat/Component;", false));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 4));
        instructions.add(new VarInsnNode(Opcodes.ALOAD, 5));
        instructions.add(new VarInsnNode(Opcodes.ILOAD, 6));
        instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, OWNER, "renderNameTag", NAME_DESC, false));
        instructions.add(done);
        instructions.add(new FrameNode(Opcodes.F_SAME, 0, null, 0, null));
        instructions.add(new InsnNode(Opcodes.RETURN));
    }

    private static void restoreDistance(MethodNode method) {
        int old = 0;
        int restored = 0;
        AbstractInsnNode start = null;
        AbstractInsnNode end = null;
        int stores = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction instanceof FieldInsnNode field && REFLECTOR.equals(field.owner)
                    && "ForgeHooksClient_isNameplateInRenderDistance".equals(field.name)) old++;
            if (instruction instanceof MethodInsnNode call && call.getOpcode() == Opcodes.INVOKESTATIC
                    && "net/neoforged/neoforge/client/ClientHooks".equals(call.owner)
                    && "isNameplateInRenderDistance".equals(call.name)) restored++;
            if (start == null && instruction instanceof VarInsnNode variable
                    && variable.getOpcode() == Opcodes.DLOAD && variable.var == 6) start = instruction;
            if (start != null && instruction instanceof VarInsnNode variable
                    && variable.getOpcode() == Opcodes.ISTORE && variable.var == 8 && ++stores == 2) {
                end = instruction;
                break;
            }
        }
        if (old == 0 && restored == 1) return;
        if (old != 2 || restored != 0 || stores != 2 || start == null || end == null)
            throw new IllegalStateException("Unexpected OptiFine name distance anchors");
        InsnList replacement = new InsnList();
        replacement.add(new VarInsnNode(Opcodes.ALOAD, 1));
        replacement.add(new VarInsnNode(Opcodes.DLOAD, 6));
        replacement.add(new MethodInsnNode(Opcodes.INVOKESTATIC,
                "net/neoforged/neoforge/client/ClientHooks", "isNameplateInRenderDistance",
                "(Lnet/minecraft/world/entity/Entity;D)Z", false));
        replacement.add(new VarInsnNode(Opcodes.ISTORE, 8));
        method.instructions.insertBefore(start, replacement);
        for (AbstractInsnNode instruction = start; ; ) {
            AbstractInsnNode next = instruction.getNext();
            method.instructions.remove(instruction);
            if (instruction == end) break;
            instruction = next;
        }
    }
}
