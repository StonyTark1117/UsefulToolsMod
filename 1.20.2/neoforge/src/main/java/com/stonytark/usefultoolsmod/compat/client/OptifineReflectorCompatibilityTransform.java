package com.stonytark.usefultoolsmod.compat.client;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/** Retargets the pinned OptiFine I7 pre1 Forge reflection hooks to NeoForge. */
final class OptifineReflectorCompatibilityTransform {
    private static final String OWNER = "net/optifine/reflect/Reflector";
    private static final String CLIENT_HOOKS = "net/neoforged/neoforge/client/ClientHooks";
    private static final String ENTITY_EXTENSION = "net.neoforged.neoforge.common.extensions.IEntityExtension";

    private OptifineReflectorCompatibilityTransform() { }

    static void apply(ClassNode type) {
        if (!OWNER.equals(type.name)) throw new IllegalArgumentException("Unexpected OptiFine reflector class");
        MethodNode initializer = null;
        for (MethodNode method : type.methods) {
            if (!"<clinit>".equals(method.name)) continue;
            if (initializer != null) throw new IllegalStateException("Duplicate OptiFine reflector initializer");
            initializer = method;
        }
        if (initializer == null) throw new IllegalStateException("Missing OptiFine reflector initializer");
        retargetEntity(initializer);
        retargetStage(initializer, "ForgeHooksClient_dispatchRenderStageS");
        retargetStage(initializer, "ForgeHooksClient_dispatchRenderStageRT");
        for (String field : new String[] {"ForgeHooksClient_gatherTooltipComponents6",
                "ForgeHooksClient_gatherTooltipComponents7", "ForgeHooksClient_onRenderTooltipPre",
                "ForgeHooksClient_onRenderTooltipColor"}) retargetTooltip(initializer, field);
        retargetTooltipEvent(initializer, "RenderTooltipEvent");
        retargetTooltipEvent(initializer, "RenderTooltipEvent$Color");
        selectTooltipBackground(initializer);
    }

    private static void retargetEntity(MethodNode initializer) {
        LdcInsnNode oldName = null;
        int nativeNames = 0;
        for (AbstractInsnNode instruction : initializer.instructions) {
            if (!(instruction instanceof LdcInsnNode literal)) continue;
            if ("net.minecraftforge.common.extensions.IForgeEntity".equals(literal.cst)) {
                if (oldName != null) throw new IllegalStateException("Duplicate Forge entity extension lookup");
                oldName = literal;
            } else if (ENTITY_EXTENSION.equals(literal.cst)) nativeNames++;
        }
        if (oldName != null && nativeNames == 0) oldName.cst = ENTITY_EXTENSION;
        else if (oldName != null || nativeNames != 1)
            throw new IllegalStateException("Unexpected OptiFine entity extension lookup");
    }

    private static void retargetStage(MethodNode initializer, String fieldName) {
        FieldInsnNode destination = null;
        for (AbstractInsnNode instruction : initializer.instructions) {
            if (instruction instanceof FieldInsnNode field && field.getOpcode() == Opcodes.PUTSTATIC
                    && OWNER.equals(field.owner) && fieldName.equals(field.name)) {
                if (destination != null) throw new IllegalStateException("Duplicate " + fieldName);
                destination = field;
            }
        }
        if (destination == null) throw new IllegalStateException("Missing " + fieldName);
        FieldInsnNode forgeSource = null;
        int nativeSource = 0;
        boolean named = false;
        for (AbstractInsnNode instruction = destination.getPrevious(); instruction != null;
                instruction = instruction.getPrevious()) {
            if (instruction instanceof FieldInsnNode field && field.getOpcode() == Opcodes.PUTSTATIC) break;
            if (instruction instanceof LdcInsnNode literal && "dispatchRenderStage".equals(literal.cst)) named = true;
            if (instruction instanceof LdcInsnNode literal && Type.getObjectType(CLIENT_HOOKS).equals(literal.cst))
                nativeSource++;
            if (instruction instanceof FieldInsnNode field && field.getOpcode() == Opcodes.GETSTATIC
                    && OWNER.equals(field.owner) && "ForgeHooksClient".equals(field.name)) {
                if (forgeSource != null) throw new IllegalStateException("Duplicate Forge stage source");
                forgeSource = field;
            }
        }
        if (!named) throw new IllegalStateException("Unexpected OptiFine stage lookup " + fieldName);
        if (forgeSource == null) {
            if (nativeSource != 1) throw new IllegalStateException("Missing native stage source " + fieldName);
            return;
        }
        if (nativeSource != 0) throw new IllegalStateException("Mixed stage sources " + fieldName);
        InsnList replacement = new InsnList();
        replacement.add(new TypeInsnNode(Opcodes.NEW, "net/optifine/reflect/ReflectorClass"));
        replacement.add(new InsnNode(Opcodes.DUP));
        replacement.add(new LdcInsnNode(Type.getObjectType(CLIENT_HOOKS)));
        replacement.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, "net/optifine/reflect/ReflectorClass",
                "<init>", "(Ljava/lang/Class;)V", false));
        initializer.instructions.insertBefore(forgeSource, replacement);
        initializer.instructions.remove(forgeSource);
    }

    private static void retargetTooltip(MethodNode initializer, String fieldName) {
        FieldInsnNode destination = findDestination(initializer, fieldName);
        FieldInsnNode forgeSource = null;
        int nativeSource = 0;
        for (AbstractInsnNode instruction = destination.getPrevious(); instruction != null;
                instruction = instruction.getPrevious()) {
            if (instruction instanceof FieldInsnNode field && field.getOpcode() == Opcodes.PUTSTATIC) break;
            if (instruction instanceof LdcInsnNode literal && Type.getObjectType(CLIENT_HOOKS).equals(literal.cst))
                nativeSource++;
            if (instruction instanceof FieldInsnNode field && field.getOpcode() == Opcodes.GETSTATIC
                    && OWNER.equals(field.owner) && "ForgeHooksClient".equals(field.name)) {
                if (forgeSource != null) throw new IllegalStateException("Duplicate Forge tooltip source " + fieldName);
                forgeSource = field;
            }
        }
        if (forgeSource == null) {
            if (nativeSource != 1) throw new IllegalStateException("Missing native tooltip source " + fieldName);
            return;
        }
        if (nativeSource != 0) throw new IllegalStateException("Mixed tooltip sources " + fieldName);
        InsnList replacement = new InsnList();
        replacement.add(new TypeInsnNode(Opcodes.NEW, "net/optifine/reflect/ReflectorClass"));
        replacement.add(new InsnNode(Opcodes.DUP));
        replacement.add(new LdcInsnNode(Type.getObjectType(CLIENT_HOOKS)));
        replacement.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, "net/optifine/reflect/ReflectorClass",
                "<init>", "(Ljava/lang/Class;)V", false));
        initializer.instructions.insertBefore(forgeSource, replacement);
        initializer.instructions.remove(forgeSource);
    }

    private static void retargetTooltipEvent(MethodNode initializer, String suffix) {
        String forgeName = "net.minecraftforge.client.event." + suffix;
        String neoName = "net.neoforged.neoforge.client.event." + suffix;
        LdcInsnNode forgeLiteral = null;
        int neoLiterals = 0;
        for (AbstractInsnNode instruction : initializer.instructions) {
            if (!(instruction instanceof LdcInsnNode literal)) continue;
            if (forgeName.equals(literal.cst)) {
                if (forgeLiteral != null) throw new IllegalStateException("Duplicate Forge tooltip event " + suffix);
                forgeLiteral = literal;
            } else if (neoName.equals(literal.cst)) neoLiterals++;
        }
        if (forgeLiteral != null && neoLiterals == 0) forgeLiteral.cst = neoName;
        else if (forgeLiteral != null || neoLiterals != 1)
            throw new IllegalStateException("Unexpected OptiFine tooltip event " + suffix);
    }

    private static void selectTooltipBackground(MethodNode initializer) {
        FieldInsnNode destination = findDestination(initializer, "TooltipRenderUtil_renderTooltipBackground10");
        AbstractInsnNode call = destination.getPrevious();
        if (call instanceof MethodInsnNode method && method.getOpcode() == Opcodes.INVOKESPECIAL
                && method.owner.equals("net/optifine/reflect/ReflectorMethod")
                && method.name.equals("<init>")
                && method.desc.equals("(Lnet/optifine/reflect/ReflectorClass;Ljava/lang/String;[Ljava/lang/Class;)V"))
            return;
        AbstractInsnNode literal = call.getPrevious();
        AbstractInsnNode source = literal.getPrevious();
        if (!(call instanceof MethodInsnNode method) || method.getOpcode() != Opcodes.INVOKEVIRTUAL
                || !method.owner.equals("net/optifine/reflect/ReflectorClass")
                || !method.name.equals("makeMethod")
                || !method.desc.equals("(Ljava/lang/String;)Lnet/optifine/reflect/ReflectorMethod;")
                || !(literal instanceof LdcInsnNode name) || !"renderTooltipBackground".equals(name.cst)
                || !(source instanceof FieldInsnNode field) || field.getOpcode() != Opcodes.GETSTATIC
                || !field.owner.equals(OWNER) || !field.name.equals("TooltipRenderUtil"))
            throw new IllegalStateException("Unexpected OptiFine tooltip background lookup");
        InsnList replacement = new InsnList();
        replacement.add(new TypeInsnNode(Opcodes.NEW, "net/optifine/reflect/ReflectorMethod"));
        replacement.add(new InsnNode(Opcodes.DUP));
        replacement.add(new FieldInsnNode(Opcodes.GETSTATIC, OWNER, "TooltipRenderUtil",
                "Lnet/optifine/reflect/ReflectorClass;"));
        replacement.add(new LdcInsnNode("renderTooltipBackground"));
        replacement.add(new IntInsnNode(Opcodes.BIPUSH, 10));
        replacement.add(new TypeInsnNode(Opcodes.ANEWARRAY, "java/lang/Class"));
        for (int index = 0; index < 10; index++) {
            replacement.add(new InsnNode(Opcodes.DUP));
            if (index <= 5) replacement.add(new InsnNode(Opcodes.ICONST_0 + index));
            else replacement.add(new IntInsnNode(Opcodes.BIPUSH, index));
            if (index == 0) replacement.add(new LdcInsnNode(Type.getObjectType("net/minecraft/client/gui/GuiGraphics")));
            else replacement.add(new FieldInsnNode(Opcodes.GETSTATIC, "java/lang/Integer", "TYPE", "Ljava/lang/Class;"));
            replacement.add(new InsnNode(Opcodes.AASTORE));
        }
        replacement.add(new MethodInsnNode(Opcodes.INVOKESPECIAL, "net/optifine/reflect/ReflectorMethod",
                "<init>", "(Lnet/optifine/reflect/ReflectorClass;Ljava/lang/String;[Ljava/lang/Class;)V", false));
        initializer.instructions.insertBefore(source, replacement);
        initializer.instructions.remove(source);
        initializer.instructions.remove(literal);
        initializer.instructions.remove(call);
    }

    private static FieldInsnNode findDestination(MethodNode initializer, String fieldName) {
        FieldInsnNode destination = null;
        for (AbstractInsnNode instruction : initializer.instructions) {
            if (instruction instanceof FieldInsnNode field && field.getOpcode() == Opcodes.PUTSTATIC
                    && OWNER.equals(field.owner) && fieldName.equals(field.name)) {
                if (destination != null) throw new IllegalStateException("Duplicate " + fieldName);
                destination = field;
            }
        }
        if (destination == null) throw new IllegalStateException("Missing " + fieldName);
        return destination;
    }
}
