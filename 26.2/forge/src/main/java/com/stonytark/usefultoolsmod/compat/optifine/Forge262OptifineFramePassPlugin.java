package com.stonytark.usefultoolsmod.compat.optifine;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

/** Repairs pinned OptiFine K2 pre5 frame passes and options-button dispatch. */
public final class Forge262OptifineFramePassPlugin implements IMixinConfigPlugin {
    private static final String LEVEL = "net/minecraft/client/renderer/LevelRenderer";
    private static final String EXTRACTOR = "net/minecraft/client/renderer/extract/LevelExtractor";
    private static final String ENCODER = "com/mojang/blaze3d/opengl/GlCommandEncoder";
    private static final String SHADERS = "net/optifine/shaders/Shaders";
    private static final String VIDEO_SETTINGS = "net/minecraft/client/gui/screens/options/VideoSettingsScreen";
    private static final String VERSION = "OptiFine_26.2_HD_U_K2_pre5";

    @Override public void onLoad(String mixinPackage) { }
    @Override public String getRefMapperConfig() { return null; }
    @Override public boolean shouldApplyMixin(String target, String mixin) { return true; }
    @Override public void acceptTargets(Set<String> mine, Set<String> other) { }
    @Override public List<String> getMixins() { return List.of(); }
    @Override public void postApply(String target, ClassNode node, String mixin, IMixinInfo info) { }

    @Override
    public void preApply(String target, ClassNode node, String mixin, IMixinInfo info) {
        if (!LEVEL.equals(node.name) && !VIDEO_SETTINGS.equals(node.name)
                && !EXTRACTOR.equals(node.name) && !ENCODER.equals(node.name)
                && !SHADERS.equals(node.name)) return;
        String installedVersion = optifineVersion();
        if (installedVersion == null) return;
        if (!VERSION.equals(installedVersion)) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.WARNING,
                    "OptiFine " + installedVersion + " has no Useful Tools Forge 26.2 frame-pass repair");
            return;
        }
        int changed = LEVEL.equals(node.name) ? appendDeltaTracker(node)
                : EXTRACTOR.equals(node.name) ? allowShaderOutlines(node)
                : ENCODER.equals(node.name) ? repairNativeProgramCache(node)
                : SHADERS.equals(node.name) ? addShaderInvalidation(node)
                : routeVideoSettingsButtons(node);
        if (changed == 0) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.WARNING,
                    "OptiFine K2 pre5 compatibility site was not present in " + node.name);
            return;
        }
        if (changed != 1) throw new IllegalStateException(
                "OptiFine K2 pre5 bytecode differs from the supported Forge 65.1.2 shape in "
                        + node.name + ": " + changed);
        System.getLogger(getClass().getName()).log(System.Logger.Level.INFO,
                "Applied OptiFine K2 pre5 / Forge 65.1.2 compatibility repair in " + node.name);
    }

    private static String optifineVersion() {
        final ClassNode config;
        try {
            config = MixinService.getService().getBytecodeProvider().getClassNode("net.optifine.Config", true);
        } catch (ClassNotFoundException absent) {
            return null;
        } catch (IOException failure) {
            throw new IllegalStateException("Cannot inspect optional OptiFine version", failure);
        }
        for (var field : config.fields) {
            if (field.name.equals("VERSION") && field.desc.equals("Ljava/lang/String;")
                    && field.value instanceof String version) return version;
        }
        throw new IllegalStateException("OptiFine Config is present without a constant VERSION field");
    }

    private static int appendDeltaTracker(ClassNode type) {
        int changed = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("render") || !method.desc.startsWith(
                    "(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;"))
                continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof FieldInsnNode field)
                        || field.getOpcode() != Opcodes.GETSTATIC
                        || !field.owner.equals("net/optifine/reflect/Reflector")
                        || !field.name.equals("FramePassManager_insertForgePasses")) continue;
                AbstractInsnNode size = nextCode(instruction);
                AbstractInsnNode array = nextCode(size);
                if (size instanceof MethodInsnNode exists
                        && exists.owner.equals("net/optifine/reflect/ReflectorMethod")
                        && exists.name.equals("exists")
                        && exists.desc.equals("()Z")) continue;
                if (size == null || size.getOpcode() != Opcodes.ICONST_3
                        || !(array instanceof TypeInsnNode cast)
                        || cast.getOpcode() != Opcodes.ANEWARRAY
                        || !cast.desc.equals("java/lang/Object"))
                    throw new IllegalStateException("OptiFine frame-pass argument array shape changed");
                int stores = 0;
                AbstractInsnNode third = null;
                AbstractInsnNode cursor = nextCode(array);
                while (cursor != null && !(cursor instanceof MethodInsnNode call
                        && call.owner.equals("net/optifine/reflect/ReflectorMethod")
                        && call.name.equals("call"))) {
                    if (cursor.getOpcode() == Opcodes.AASTORE) {
                        stores++;
                        if (stores == 3) third = cursor;
                    }
                    cursor = nextCode(cursor);
                }
                if (cursor == null || stores != 3 || third == null
                        || !(third.getPrevious() instanceof FieldInsnNode state)
                        || !state.owner.equals(type.name)
                        || !state.name.equals("levelRenderState")
                        || !state.desc.equals("Lnet/minecraft/client/renderer/state/level/LevelRenderState;")
                        || cursor != nextCode(third))
                    throw new IllegalStateException("OptiFine three-argument Forge pass call shape changed");
                method.instructions.set(size, new InsnNode(Opcodes.ICONST_4));
                InsnList fourth = new InsnList();
                fourth.add(new InsnNode(Opcodes.DUP));
                fourth.add(new InsnNode(Opcodes.ICONST_3));
                fourth.add(new VarInsnNode(Opcodes.ALOAD, 2));
                fourth.add(new InsnNode(Opcodes.AASTORE));
                method.instructions.insert(third, fourth);
                changed++;
            }
        }
        return changed;
    }

    private static int allowShaderOutlines(ClassNode type) {
        int changed = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("shouldShowEntityOutlines")
                    || !method.desc.equals("(Lnet/minecraft/client/Camera;)Z")) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode call)
                        || call.getOpcode() != Opcodes.INVOKESTATIC
                        || !call.owner.equals("net/optifine/Config")
                        || !call.name.equals("isShaders") || !call.desc.equals("()Z")) continue;
                AbstractInsnNode branch = nextCode(instruction);
                if (!(branch instanceof JumpInsnNode jump) || jump.getOpcode() != Opcodes.IFNE)
                    throw new IllegalStateException("Pinned OptiFine outline guard shape changed");
                method.instructions.set(instruction, new FieldInsnNode(Opcodes.GETSTATIC,
                        "net/optifine/shaders/Shaders", "isShadowPass", "Z"));
                changed++;
            }
        }
        return changed;
    }

    private static int repairNativeProgramCache(ClassNode type) {
        int guards = 0;
        int binds = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("trySetup") || !method.desc.equals(
                    "(Lcom/mojang/blaze3d/opengl/GlRenderPass;Ljava/util/Collection;)Z")) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction instanceof VarInsnNode store
                        && store.getOpcode() == Opcodes.ISTORE && store.var == 5
                        && previousCode(instruction).getOpcode() == Opcodes.ICONST_0) {
                    LabelNode matches = new LabelNode();
                    InsnList guard = new InsnList();
                    guard.add(new VarInsnNode(Opcodes.ALOAD, 4));
                    guard.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                            "com/mojang/blaze3d/opengl/GlProgram", "getProgramId", "()I", false));
                    guard.add(new org.objectweb.asm.tree.LdcInsnNode(35725));
                    guard.add(new MethodInsnNode(Opcodes.INVOKESTATIC,
                            "org/lwjgl/opengl/GL11", "glGetInteger", "(I)I", false));
                    guard.add(new JumpInsnNode(Opcodes.IF_ICMPEQ, matches));
                    guard.add(new InsnNode(Opcodes.ICONST_1));
                    guard.add(new VarInsnNode(Opcodes.ISTORE, 5));
                    guard.add(matches);
                    method.instructions.insert(instruction, guard);
                    guards++;
                }
                if (instruction instanceof MethodInsnNode call
                        && call.owner.equals("com/mojang/blaze3d/opengl/GlStateManager")
                        && call.name.equals("_glUseProgram") && call.desc.equals("(I)V")
                        && previousCode(instruction) instanceof MethodInsnNode programId
                        && programId.owner.equals("com/mojang/blaze3d/opengl/GlProgram")
                        && programId.name.equals("getProgramId")
                        && previousCode(programId) instanceof VarInsnNode programLoad
                        && programLoad.getOpcode() == Opcodes.ALOAD && programLoad.var == 4) {
                    method.instructions.insert(instruction, new MethodInsnNode(Opcodes.INVOKESTATIC,
                            SHADERS, "usefulToolsInvalidateActiveProgram", "()V", false));
                    binds++;
                }
            }
            method.maxStack += 2;
        }
        if (guards != 1 || binds != 1)
            throw new IllegalStateException("Pinned native program boundary changed: " + guards + "/" + binds);
        return 1;
    }

    private static int addShaderInvalidation(ClassNode type) {
        boolean active = false;
        boolean none = false;
        boolean id = false;
        boolean uniforms = false;
        boolean customUniforms = false;
        for (var field : type.fields) {
            if (field.name.equals("activeProgram")
                    && field.desc.equals("Lnet/optifine/shaders/Program;")) active = true;
            if (field.name.equals("ProgramNone")
                    && field.desc.equals("Lnet/optifine/shaders/Program;")) none = true;
            if (field.name.equals("activeProgramID") && field.desc.equals("I")) id = true;
            if (field.name.equals("shaderUniforms")
                    && field.desc.equals("Lnet/optifine/shaders/uniform/ShaderUniforms;")) uniforms = true;
            if (field.name.equals("customUniforms")
                    && field.desc.equals("Lnet/optifine/shaders/uniform/CustomUniforms;")) customUniforms = true;
        }
        if (!active || !none || !id || !uniforms || !customUniforms || type.methods.stream().anyMatch(method ->
                method.name.equals("usefulToolsInvalidateActiveProgram")))
            throw new IllegalStateException("Pinned OptiFine shader program cache shape changed");
        MethodNode method = new MethodNode(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "usefulToolsInvalidateActiveProgram", "()V", null, null);
        method.instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, SHADERS,
                "ProgramNone", "Lnet/optifine/shaders/Program;"));
        method.instructions.add(new FieldInsnNode(Opcodes.PUTSTATIC, SHADERS,
                "activeProgram", "Lnet/optifine/shaders/Program;"));
        method.instructions.add(new InsnNode(Opcodes.ICONST_M1));
        method.instructions.add(new FieldInsnNode(Opcodes.PUTSTATIC, SHADERS, "activeProgramID", "I"));
        LabelNode noUniforms = new LabelNode();
        method.instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, SHADERS,
                "shaderUniforms", "Lnet/optifine/shaders/uniform/ShaderUniforms;"));
        method.instructions.add(new JumpInsnNode(Opcodes.IFNULL, noUniforms));
        method.instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, SHADERS,
                "shaderUniforms", "Lnet/optifine/shaders/uniform/ShaderUniforms;"));
        method.instructions.add(new InsnNode(Opcodes.ICONST_0));
        method.instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                "net/optifine/shaders/uniform/ShaderUniforms", "setProgram", "(I)V", false));
        method.instructions.add(noUniforms);
        LabelNode noCustomUniforms = new LabelNode();
        method.instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, SHADERS,
                "customUniforms", "Lnet/optifine/shaders/uniform/CustomUniforms;"));
        method.instructions.add(new JumpInsnNode(Opcodes.IFNULL, noCustomUniforms));
        method.instructions.add(new FieldInsnNode(Opcodes.GETSTATIC, SHADERS,
                "customUniforms", "Lnet/optifine/shaders/uniform/CustomUniforms;"));
        method.instructions.add(new InsnNode(Opcodes.ICONST_0));
        method.instructions.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                "net/optifine/shaders/uniform/CustomUniforms", "setProgram", "(I)V", false));
        method.instructions.add(noCustomUniforms);
        method.instructions.add(new InsnNode(Opcodes.RETURN));
        method.maxLocals = 0;
        method.maxStack = 2;
        type.methods.add(method);
        return 1;
    }

    private static int routeVideoSettingsButtons(ClassNode type) {
        boolean hasAction = false;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("actionPerformed")
                    || !method.desc.equals("(Lnet/optifine/gui/GuiButtonOF;I)V")) continue;
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof TypeInsnNode ctor
                        && ctor.getOpcode() == Opcodes.NEW
                        && ctor.desc.equals("net/optifine/shaders/gui/GuiShaders")) hasAction = true;
            }
        }
        if (!hasAction) return 0;
        int changed = 0;
        for (MethodNode method : type.methods) {
            if (!method.name.equals("mouseClicked")
                    || !method.desc.equals("(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z")) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode parent)
                        || parent.getOpcode() != Opcodes.INVOKESPECIAL
                        || !parent.owner.equals("net/minecraft/client/gui/screens/options/OptionsSubScreen")
                        || !parent.name.equals("mouseClicked")
                        || !parent.desc.equals(method.desc)) continue;
                AbstractInsnNode guard = nextCode(instruction);
                if (!(guard instanceof JumpInsnNode jump) || jump.getOpcode() != Opcodes.IFEQ)
                    throw new IllegalStateException("OptiFine video click guard changed");
                for (AbstractInsnNode candidate : method.instructions) {
                    if (candidate instanceof MethodInsnNode call
                            && call.owner.equals(type.name)
                            && call.name.equals("actionPerformed")) return 0;
                }
                LabelNode skip = new LabelNode();
                InsnList hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, type.name, "getFocused",
                        "()Lnet/minecraft/client/gui/components/events/GuiEventListener;", false));
                hook.add(new TypeInsnNode(Opcodes.INSTANCEOF, "net/optifine/gui/GuiButtonOF"));
                hook.add(new JumpInsnNode(Opcodes.IFEQ, skip));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, type.name, "getFocused",
                        "()Lnet/minecraft/client/gui/components/events/GuiEventListener;", false));
                hook.add(new TypeInsnNode(Opcodes.CHECKCAST, "net/optifine/gui/GuiButtonOF"));
                hook.add(new InsnNode(Opcodes.ICONST_1));
                hook.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, type.name, "actionPerformed",
                        "(Lnet/optifine/gui/GuiButtonOF;I)V", false));
                hook.add(skip);
                method.instructions.insert(guard, hook);
                method.maxStack = Math.max(method.maxStack, 3);
                changed++;
            }
        }
        return changed;
    }

    private static AbstractInsnNode nextCode(AbstractInsnNode node) {
        if (node == null) return null;
        node = node.getNext();
        while (node != null && node.getOpcode() < 0) node = node.getNext();
        return node;
    }

    private static AbstractInsnNode previousCode(AbstractInsnNode node) {
        if (node == null) return null;
        node = node.getPrevious();
        while (node != null && node.getOpcode() < 0) node = node.getPrevious();
        return node;
    }
}
