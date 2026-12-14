package com.stonytark.usefultoolsmod.compat.client;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

/** Applies the pinned OptiFine native-outline correction to its packaged renderer classes. */
public final class OptifineOutlineCompatibilityPlugin implements IMixinConfigPlugin {
    private static final String COMPATIBLE_VERSION = "OptiFine_1.20.2_HD_U_I7_pre1";
    private static final Set<String> NATIVE_UTIL_FAMILY = Set.of(
            "net/minecraft/Util", "net/minecraft/Util$1", "net/minecraft/Util$2",
            "net/minecraft/Util$5", "net/minecraft/Util$6", "net/minecraft/Util$7",
            "net/minecraft/Util$8", "net/minecraft/Util$9", "net/minecraft/Util$10",
            "net/minecraft/Util$11", "net/minecraft/Util$IdentityStrategy",
            "net/minecraft/Util$OS", "net/minecraft/Util$OS$1", "net/minecraft/Util$OS$2");
    @Override public void onLoad(String mixinPackage) { }
    @Override public String getRefMapperConfig() { return null; }
    @Override public boolean shouldApplyMixin(String target, String mixin) { return true; }
    @Override public void acceptTargets(Set<String> mine, Set<String> other) { }
    @Override public List<String> getMixins() { return List.of(); }

    @Override public void preApply(String target, ClassNode node, String mixin, IMixinInfo info) {
        if (node.name.equals("net/minecraft/client/renderer/texture/SpriteContents")) {
            if (isCompatibleOptifine()) restoreNativeSpriteConstructor(node);
            return;
        }
        if (node.name.equals("net/neoforged/neoforge/client/loading/NeoForgeLoadingOverlay")) {
            if (isCompatibleOptifine()) avoidEarlyDisplayReentry(node);
            return;
        }
        if (node.name.equals("net/minecraft/client/resources/model/BakedModel")) {
            if (isCompatibleOptifine()) restoreNeoBakedModelExtension(node);
            return;
        }
        if (node.name.equals("net/minecraft/client/renderer/ScreenEffectRenderer")) {
            if (isCompatibleOptifine()) restoreNeoFluidOverlay(node);
            return;
        }
        if (node.name.equals("net/minecraft/client/server/IntegratedServer")) {
            if (isCompatibleOptifine()) restoreNeoIntegratedServerLifecycle(node);
            return;
        }
        if (node.name.equals("net/minecraft/world/level/block/state/BlockState")) {
            if (isCompatibleOptifine()) restoreNeoBlockStateExtension(node);
            return;
        }
        if (node.name.equals("net/minecraft/world/level/block/entity/BlockEntity")) {
            if (isCompatibleOptifine()) restoreNeoBlockEntityCapabilities(node);
            return;
        }
        if (node.name.equals("net/minecraft/client/model/geom/ModelPart")) {
            if (isCompatibleOptifine()) restoreNativeModelPartChild(node);
            return;
        }
        if (node.name.equals("net/minecraft/client/resources/model/ModelBaker")) {
            if (isCompatibleOptifine()) restoreNeoModelBakerExtension(node);
            return;
        }
        if (NATIVE_UTIL_FAMILY.contains(node.name)) {
            if (isCompatibleOptifine()) restoreNativeUtilClass(node);
            return;
        }
        if (node.name.equals("net/optifine/reflect/Reflector")) {
            if (isCompatibleOptifine()) OptifineReflectorCompatibilityTransform.apply(node);
            return;
        }
        if (node.name.equals("net/optifine/shaders/config/MacroState")) {
            if (isCompatibleOptifine()) OptifineMacroCompatibilityTransform.apply(node);
            return;
        }
        if (node.name.equals("net/minecraft/client/renderer/entity/EntityRenderer")) {
            if (isCompatibleOptifine() && OptifineNameplateCompatibilityTransform.hasOptifineHooks(node))
                OptifineNameplateCompatibilityTransform.apply(node);
            return;
        }
        if (!isOptifineClass(node)) return;
        if (!isCompatibleOptifine()) return;
        ClassWriter input = new ClassWriter(0);
        node.accept(input);
        byte[] changed = OptifineOutlineCompatibilityTransform.transform(target.replace('.', '/'), input.toByteArray());
        if (changed == null) throw new IllegalStateException("No native-outline transform for " + target);
        ClassNode transformed = new ClassNode();
        new ClassReader(changed).accept(transformed, 0);
        int addedFields = target.equals("net.minecraft.client.renderer.RenderStateShard") ? 2 : 0;
        if (node.fields.size() + addedFields != transformed.fields.size() || node.methods.size() != transformed.methods.size())
            throw new IllegalStateException("Native-outline transform changed member count of " + target);
        if (addedFields != 0) {
            String[] expected = {OptifineOutlineCompatibilityTransform.OUTLINE_DRAW_FRAMEBUFFER,
                                 OptifineOutlineCompatibilityTransform.OUTLINE_READ_FRAMEBUFFER};
            for (int index = 0; index < expected.length; index++) {
                var field = transformed.fields.get(node.fields.size() + index);
                if (!field.name.equals(expected[index]) || !field.desc.equals("I")
                        || field.access != (Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_SYNTHETIC))
                    throw new IllegalStateException("Unexpected native-outline state field in " + target);
            }
        }
        for (int index = 0; index < node.methods.size(); index++) {
            MethodNode before = node.methods.get(index);
            MethodNode after = transformed.methods.get(index);
            if (!before.name.equals(after.name) || !before.desc.equals(after.desc))
                throw new IllegalStateException("Native-outline transform changed signature of " + target);
        }
        node.access = transformed.access;
        node.fields = transformed.fields;
        node.methods = transformed.methods;
    }

    @Override public void postApply(String target, ClassNode node, String mixin, IMixinInfo info) { }

    private static void restoreNativeSpriteConstructor(ClassNode node) {
        String legacyType = "Lnet/minecraftforge/client/textures/ForgeTextureMetadata;";
        String four = "(Lnet/minecraft/resources/ResourceLocation;"
                + "Lnet/minecraft/client/resources/metadata/animation/FrameSize;"
                + "Lcom/mojang/blaze3d/platform/NativeImage;"
                + "Lnet/minecraft/server/packs/resources/ResourceMetadata;)V";
        String five = four.substring(0, four.length() - 2) + legacyType + ")V";
        org.objectweb.asm.tree.FieldNode legacy = null;
        MethodNode delegate = null;
        MethodNode constructor = null;
        for (var field : node.fields) {
            if (field.name.equals("forgeMeta") && field.desc.equals(legacyType)) {
                if (legacy != null) throw new IllegalStateException("Duplicate OptiFine sprite metadata field");
                legacy = field;
            }
        }
        for (MethodNode method : node.methods) {
            if (!method.name.equals("<init>")) continue;
            if (method.desc.equals(four)) {
                if (delegate != null) throw new IllegalStateException("Duplicate OptiFine sprite delegate");
                delegate = method;
            } else if (method.desc.equals(five)) {
                if (constructor != null) throw new IllegalStateException("Duplicate OptiFine sprite constructor");
                constructor = method;
            }
        }
        // An unchanged native class, or one already repaired by a published
        // integration, has the four-argument constructor and no Forge field.
        if (legacy == null && delegate != null && constructor == null) return;
        if (legacy == null || delegate == null || constructor == null)
            throw new IllegalStateException("Unexpected OptiFine sprite constructor shape");
        int calls = 0;
        for (AbstractInsnNode instruction : delegate.instructions) {
            if (instruction instanceof MethodInsnNode call && call.getOpcode() == Opcodes.INVOKESPECIAL
                    && call.owner.equals(node.name) && call.name.equals("<init>")
                    && call.desc.equals(five)) calls++;
        }
        if (calls != 1) throw new IllegalStateException("Unexpected OptiFine sprite constructor delegate");
        int stores = 0;
        for (AbstractInsnNode instruction : constructor.instructions.toArray()) {
            if (!(instruction instanceof org.objectweb.asm.tree.FieldInsnNode field)
                    || field.getOpcode() != Opcodes.PUTFIELD || !field.owner.equals(node.name)
                    || !field.name.equals("forgeMeta") || !field.desc.equals(legacyType)) continue;
            AbstractInsnNode value = instruction.getPrevious();
            AbstractInsnNode self = value == null ? null : value.getPrevious();
            if (!(value instanceof org.objectweb.asm.tree.VarInsnNode argument)
                    || argument.getOpcode() != Opcodes.ALOAD || argument.var != 5
                    || !(self instanceof org.objectweb.asm.tree.VarInsnNode receiver)
                    || receiver.getOpcode() != Opcodes.ALOAD || receiver.var != 0)
                throw new IllegalStateException("Unexpected OptiFine sprite metadata write");
            constructor.instructions.remove(self);
            constructor.instructions.remove(value);
            constructor.instructions.remove(instruction);
            stores++;
        }
        if (stores != 1) throw new IllegalStateException("Unexpected OptiFine sprite metadata store count");
        for (AbstractInsnNode instruction : constructor.instructions) {
            if (instruction instanceof org.objectweb.asm.tree.VarInsnNode variable && variable.var == 5)
                throw new IllegalStateException("OptiFine sprite still uses legacy metadata argument");
        }
        if (constructor.visibleParameterAnnotations != null || constructor.invisibleParameterAnnotations != null
                || constructor.parameters != null)
            throw new IllegalStateException("Unexpected OptiFine sprite parameter metadata");
        if (constructor.localVariables != null) constructor.localVariables.removeIf(variable -> variable.index == 5);
        node.fields.remove(legacy);
        node.methods.remove(delegate);
        constructor.desc = four;
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Restored NeoForge SpriteContents constructor for OptiFine I7 pre1");
    }

    private static void avoidEarlyDisplayReentry(ClassNode node) {
        MethodNode render = null;
        for (MethodNode method : node.methods) {
            if (method.name.equals("render")
                    && method.desc.equals("(Lnet/minecraft/client/gui/GuiGraphics;IIF)V"))
                render = method;
        }
        if (render == null) throw new IllegalStateException("Missing NeoForge loading overlay render");
        int earlyRenders = 0;
        for (AbstractInsnNode instruction : render.instructions) {
            if (instruction instanceof MethodInsnNode call
                    && call.owner.equals("net/neoforged/fml/earlydisplay/DisplayWindow")
                    && call.name.equals("render") && call.desc.equals("(I)V")) earlyRenders++;
        }
        if (earlyRenders != 2)
            throw new IllegalStateException("Unexpected NeoForge early-window render shape");
        for (AbstractInsnNode instruction = render.instructions.getFirst(); instruction != null;) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode call
                    && call.owner.equals("net/neoforged/fml/earlydisplay/DisplayWindow")
                    && call.name.equals("render") && call.desc.equals("(I)V"))
                render.instructions.set(instruction, new org.objectweb.asm.tree.InsnNode(Opcodes.POP2));
            instruction = next;
        }
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Prevented NeoForge early-display reentry under OptiFine I7 pre1");
    }

    private static void restoreNeoBakedModelExtension(ClassNode node) {
        String forge = "net/minecraftforge/client/extensions/IForgeBakedModel";
        String neo = "net/neoforged/neoforge/client/extensions/IBakedModelExtension";
        if (node.interfaces.equals(List.of(neo))) return;
        if (!node.interfaces.equals(List.of(forge)) || (node.access & Opcodes.ACC_INTERFACE) == 0
                || node.fields.size() != 0 || node.methods.size() != 8)
            throw new IllegalStateException("Unexpected OptiFine BakedModel interface shape");
        node.interfaces.set(0, neo);
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Restored NeoForge BakedModel extension for OptiFine I7 pre1");
    }

    private static void restoreNeoFluidOverlay(ClassNode node) {
        String forgeFluid = "net/minecraftforge/fluids/FluidType";
        String neoFluid = "net/neoforged/neoforge/fluids/FluidType";
        String forgeExtension = "net/minecraftforge/client/extensions/common/IClientFluidTypeExtensions";
        String neoExtension = "net/neoforged/neoforge/client/extensions/common/IClientFluidTypeExtensions";
        MethodNode overlay = null;
        for (MethodNode method : node.methods) {
            if (method.name.equals("renderScreenEffect")
                    && method.desc.equals("(Lnet/minecraft/client/Minecraft;Lcom/mojang/blaze3d/vertex/PoseStack;)V"))
                overlay = method;
        }
        if (overlay == null) throw new IllegalStateException("Missing OptiFine screen overlay method");
        int forgeReferences = 0;
        for (AbstractInsnNode instruction : overlay.instructions) {
            if (instruction instanceof org.objectweb.asm.tree.TypeInsnNode type
                    && type.desc.equals(forgeFluid)) forgeReferences++;
            if (instruction instanceof MethodInsnNode call
                    && (call.owner.equals(forgeFluid) || call.owner.equals(forgeExtension))) forgeReferences++;
        }
        if (forgeReferences == 0) return;
        if (forgeReferences != 4)
            throw new IllegalStateException("Unexpected OptiFine Forge fluid overlay shape");
        for (AbstractInsnNode instruction : overlay.instructions) {
            if (instruction instanceof org.objectweb.asm.tree.TypeInsnNode type
                    && type.desc.equals(forgeFluid)) type.desc = neoFluid;
            if (instruction instanceof MethodInsnNode call) {
                if (call.owner.equals(forgeFluid)) call.owner = neoFluid;
                if (call.owner.equals(forgeExtension)) {
                    call.owner = neoExtension;
                    call.desc = call.desc.replace(forgeFluid, neoFluid).replace(forgeExtension, neoExtension);
                }
            }
        }
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Restored NeoForge fluid overlay types for OptiFine I7 pre1");
    }

    private static void restoreNeoIntegratedServerLifecycle(ClassNode node) {
        MethodNode patched = null;
        int position = -1;
        for (int index = 0; index < node.methods.size(); index++) {
            MethodNode method = node.methods.get(index);
            if (method.name.equals("initServer") && method.desc.equals("()Z")) {
                patched = method;
                position = index;
                break;
            }
        }
        if (patched == null) throw new IllegalStateException("Missing IntegratedServer.initServer");
        boolean forgeLifecycle = false;
        for (AbstractInsnNode instruction : patched.instructions) {
            if (instruction instanceof org.objectweb.asm.tree.FieldInsnNode field
                    && field.owner.equals("net/optifine/reflect/Reflector")
                    && field.name.equals("ServerLifecycleHooks_handleServerAboutToStart"))
                forgeLifecycle = true;
        }
        if (!forgeLifecycle) return;
        var loader = Thread.currentThread().getContextClassLoader();
        try (var stream = loader.getResourceAsStream(node.name + ".class")) {
            if (stream == null) throw new IllegalStateException("Missing native IntegratedServer resource");
            ClassNode nativeClass = new ClassNode();
            new ClassReader(stream.readAllBytes()).accept(nativeClass, 0);
            if (!nativeClass.name.equals(node.name) || nativeClass.version != Opcodes.V17)
                throw new IllegalStateException("Unexpected native IntegratedServer class shape");
            for (MethodNode method : nativeClass.methods) {
                if (method.name.equals("initServer") && method.desc.equals("()Z")) {
                    boolean aboutToStart = false;
                    boolean starting = false;
                    for (AbstractInsnNode instruction : method.instructions) {
                        if (instruction instanceof MethodInsnNode call
                                && call.owner.equals("net/neoforged/neoforge/server/ServerLifecycleHooks")) {
                            if (call.name.equals("handleServerAboutToStart")) aboutToStart = true;
                            if (call.name.equals("handleServerStarting")) starting = true;
                        }
                    }
                    if (!aboutToStart || !starting)
                        throw new IllegalStateException("Native IntegratedServer lacks NeoForge lifecycle calls");
                    node.methods.set(position, method);
                    org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                            "Restored NeoForge IntegratedServer lifecycle for OptiFine I7 pre1");
                    return;
                }
            }
            throw new IllegalStateException("Missing native IntegratedServer.initServer");
        } catch (java.io.IOException failure) {
            throw new IllegalStateException("Cannot restore native IntegratedServer.initServer", failure);
        }
    }

    private static void restoreNeoBlockStateExtension(ClassNode node) {
        String forge = "net/minecraftforge/common/extensions/IForgeBlockState";
        String neo = "net/neoforged/neoforge/common/extensions/IBlockStateExtension";
        if (node.interfaces.equals(List.of(neo))) return;
        if (!node.interfaces.equals(List.of(forge))
                || !node.superName.equals("net/minecraft/world/level/block/state/BlockBehaviour$BlockStateBase")
                || (node.signature != null && !node.signature.contains(forge)))
            throw new IllegalStateException("Unexpected BlockState interface for OptiFine I7 pre1");
        node.interfaces.set(0, neo);
        if (node.signature != null) node.signature = node.signature.replace(forge, neo);
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Restored NeoForge BlockState extension for OptiFine I7 pre1");
    }

    private static void restoreNeoBlockEntityCapabilities(ClassNode node) {
        String forgeBase = "net/minecraftforge/common/capabilities/CapabilityProvider";
        String neoBase = "net/neoforged/neoforge/common/capabilities/CapabilityProvider";
        String forgeInterface = "net/minecraftforge/common/extensions/IForgeBlockEntity";
        String neoInterface = "net/neoforged/neoforge/common/extensions/IBlockEntityExtension";
        if (node.superName.equals(neoBase) && node.interfaces.equals(List.of(neoInterface))) return;
        if (!node.superName.equals(forgeBase) || !node.interfaces.equals(List.of(forgeInterface))
                || node.signature == null || !node.signature.contains(forgeBase)
                || !node.signature.contains(forgeInterface))
            throw new IllegalStateException("Unexpected BlockEntity hierarchy for OptiFine I7 pre1");
        int constructorCalls = 0;
        int capabilityCalls = 0;
        int dataKeys = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof MethodInsnNode call && call.owner.equals(forgeBase)) {
                    if (!method.name.equals("<init>") || !call.name.equals("<init>")
                            || !call.desc.equals("(Ljava/lang/Class;)V"))
                        throw new IllegalStateException("Unexpected Forge capability constructor call");
                    constructorCalls++;
                } else if (instruction instanceof MethodInsnNode call
                        && call.name.equals("getCapabilities")
                        && call.desc.equals("()Lnet/minecraftforge/common/capabilities/CapabilityDispatcher;")) {
                    if (!call.owner.equals(node.name))
                        throw new IllegalStateException("Unexpected BlockEntity capability receiver");
                    capabilityCalls++;
                } else if (instruction instanceof LdcInsnNode constant
                        && "ForgeData".equals(constant.cst)) {
                    dataKeys++;
                }
            }
        }
        if (constructorCalls != 1 || capabilityCalls != 2 || dataKeys != 3)
            throw new IllegalStateException("Unexpected BlockEntity capability body for OptiFine I7 pre1");
        node.superName = neoBase;
        node.interfaces.set(0, neoInterface);
        node.signature = node.signature.replace(forgeBase, neoBase)
                .replace(forgeInterface, neoInterface);
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof MethodInsnNode call && call.owner.equals(forgeBase)
                        && call.name.equals("<init>")) {
                    call.owner = neoBase;
                } else if (instruction instanceof MethodInsnNode call
                        && call.name.equals("getCapabilities")
                        && call.desc.equals("()Lnet/minecraftforge/common/capabilities/CapabilityDispatcher;")) {
                    call.desc = "()Lnet/neoforged/neoforge/common/capabilities/CapabilityDispatcher;";
                } else if (instruction instanceof LdcInsnNode constant
                        && "ForgeData".equals(constant.cst)) {
                    constant.cst = "NeoForgeData";
                }
            }
        }
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Restored NeoForge BlockEntity capability hierarchy for OptiFine I7 pre1");
    }

    private static void restoreNativeModelPartChild(ClassNode node) {
        String descriptor = "(Ljava/lang/String;)Lnet/minecraft/client/model/geom/ModelPart;";
        MethodNode patched = null;
        int position = -1;
        for (int index = 0; index < node.methods.size(); index++) {
            MethodNode method = node.methods.get(index);
            if (method.name.equals("getChild") && method.desc.equals(descriptor)) {
                patched = method;
                position = index;
                break;
            }
        }
        if (patched == null) throw new IllegalStateException("Missing OptiFine ModelPart.getChild");
        boolean usesUninitializedIds = false;
        for (AbstractInsnNode instruction : patched.instructions) {
            if (instruction instanceof MethodInsnNode call && call.owner.equals(node.name)
                    && call.name.equals("getId") && call.desc.equals("()Ljava/lang/String;"))
                usesUninitializedIds = true;
        }
        if (!usesUninitializedIds) return;
        var loader = Thread.currentThread().getContextClassLoader();
        try (var stream = loader.getResourceAsStream(node.name + ".class")) {
            if (stream == null) throw new IllegalStateException("Missing native ModelPart resource");
            ClassNode nativeClass = new ClassNode();
            new ClassReader(stream.readAllBytes()).accept(nativeClass, 0);
            if (!nativeClass.name.equals(node.name) || nativeClass.version != Opcodes.V17)
                throw new IllegalStateException("Unexpected native ModelPart class shape");
            for (MethodNode method : nativeClass.methods) {
                if (method.name.equals("getChild") && method.desc.equals(descriptor)) {
                    node.methods.set(position, method);
                    org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                            "Restored native ModelPart.getChild for OptiFine I7 pre1");
                    return;
                }
            }
            throw new IllegalStateException("Missing native ModelPart.getChild");
        } catch (java.io.IOException failure) {
            throw new IllegalStateException("Cannot restore native ModelPart.getChild", failure);
        }
    }

    private static void restoreNeoModelBakerExtension(ClassNode node) {
        String forge = "net/minecraftforge/client/extensions/IForgeModelBaker";
        String neo = "net/neoforged/neoforge/client/extensions/IModelBakerExtension";
        if (node.interfaces.equals(List.of(neo))) return;
        if (!node.interfaces.equals(List.of(forge)) || node.fields.size() != 0
                || node.methods.size() != 2)
            throw new IllegalStateException("Unexpected ModelBaker interface for OptiFine I7 pre1");
        node.interfaces.set(0, neo);
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Restored NeoForge ModelBaker extension for OptiFine I7 pre1");
    }

    private static void restoreNativeUtilClass(ClassNode node) {
        boolean optifineCapeExecutor = node.name.equals("net/minecraft/Util")
                && node.fields.stream().anyMatch(field -> field.name.equals("CAPE_EXECUTOR")
                    && field.desc.equals("Ljava/util/concurrent/ExecutorService;"))
                && node.methods.stream().anyMatch(method -> method.name.equals("getCapeExecutor")
                    && method.desc.equals("()Ljava/util/concurrent/ExecutorService;"));
        var loader = Thread.currentThread().getContextClassLoader();
        try (var stream = loader.getResourceAsStream(node.name + ".class")) {
            if (stream == null) throw new IllegalStateException("Missing native " + node.name + " resource");
            ClassNode nativeClass = new ClassNode();
            new ClassReader(stream.readAllBytes()).accept(nativeClass, 0);
            if (!nativeClass.name.equals(node.name) || nativeClass.version != Opcodes.V17)
                throw new IllegalStateException("Unexpected native Util class shape: " + node.name);
            if (node.name.equals("net/minecraft/Util$9")
                    && (!node.superName.equals("java/lang/Object")
                    || !node.interfaces.contains("java/util/function/BiFunction")
                    || !nativeClass.superName.equals("java/lang/Thread")
                    || nativeClass.fields.size() != 0 || nativeClass.methods.size() != 2))
                throw new IllegalStateException("Unexpected Util$9 class shape for OptiFine I7 pre1");
            node.version = nativeClass.version;
            node.access = nativeClass.access;
            node.signature = nativeClass.signature;
            node.superName = nativeClass.superName;
            node.interfaces = nativeClass.interfaces;
            node.sourceFile = nativeClass.sourceFile;
            node.sourceDebug = nativeClass.sourceDebug;
            node.module = nativeClass.module;
            node.outerClass = nativeClass.outerClass;
            node.outerMethod = nativeClass.outerMethod;
            node.outerMethodDesc = nativeClass.outerMethodDesc;
            node.visibleAnnotations = nativeClass.visibleAnnotations;
            node.invisibleAnnotations = nativeClass.invisibleAnnotations;
            node.visibleTypeAnnotations = nativeClass.visibleTypeAnnotations;
            node.invisibleTypeAnnotations = nativeClass.invisibleTypeAnnotations;
            node.attrs = nativeClass.attrs;
            node.innerClasses = nativeClass.innerClasses;
            node.nestHostClass = nativeClass.nestHostClass;
            node.nestMembers = nativeClass.nestMembers;
            node.permittedSubclasses = nativeClass.permittedSubclasses;
            node.recordComponents = nativeClass.recordComponents;
            node.fields = nativeClass.fields;
            node.methods = nativeClass.methods;
            if (optifineCapeExecutor) restoreCapeExecutor(node);
            org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                    "Restored native {} for OptiFine I7 pre1", node.name);
        } catch (java.io.IOException failure) {
            throw new IllegalStateException("Cannot restore native " + node.name + " resource", failure);
        }
    }

    private static void restoreCapeExecutor(ClassNode node) {
        String service = "Ljava/util/concurrent/ExecutorService;";
        node.fields.add(new org.objectweb.asm.tree.FieldNode(
                Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL,
                "CAPE_EXECUTOR", service, null, null));
        MethodNode getter = new MethodNode(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC,
                "getCapeExecutor", "()" + service, null, null);
        getter.instructions.add(new org.objectweb.asm.tree.FieldInsnNode(
                Opcodes.GETSTATIC, node.name, "CAPE_EXECUTOR", service));
        getter.instructions.add(new org.objectweb.asm.tree.InsnNode(Opcodes.ARETURN));
        getter.maxStack = 1;
        node.methods.add(getter);
        MethodNode initializer = null;
        MethodNode shutdown = null;
        for (MethodNode method : node.methods) {
            if (method.name.equals("<clinit>") && method.desc.equals("()V")) initializer = method;
            if (method.name.equals("shutdownExecutors") && method.desc.equals("()V")) shutdown = method;
        }
        if (initializer == null || shutdown == null)
            throw new IllegalStateException("Missing native Util executor lifecycle");
        org.objectweb.asm.tree.InsnList creation = new org.objectweb.asm.tree.InsnList();
        creation.add(new LdcInsnNode("Cape"));
        creation.add(new MethodInsnNode(Opcodes.INVOKESTATIC, node.name, "makeExecutor",
                "(Ljava/lang/String;)" + service, false));
        creation.add(new org.objectweb.asm.tree.FieldInsnNode(
                Opcodes.PUTSTATIC, node.name, "CAPE_EXECUTOR", service));
        int initReturns = 0;
        for (AbstractInsnNode instruction : initializer.instructions) {
            if (instruction.getOpcode() == Opcodes.RETURN) {
                initializer.instructions.insertBefore(instruction, creation);
                initReturns++;
            }
        }
        org.objectweb.asm.tree.InsnList stop = new org.objectweb.asm.tree.InsnList();
        stop.add(new org.objectweb.asm.tree.FieldInsnNode(
                Opcodes.GETSTATIC, node.name, "CAPE_EXECUTOR", service));
        stop.add(new MethodInsnNode(Opcodes.INVOKESTATIC, node.name, "shutdownExecutor",
                "(" + service + ")V", false));
        int shutdownReturns = 0;
        for (AbstractInsnNode instruction : shutdown.instructions) {
            if (instruction.getOpcode() == Opcodes.RETURN) {
                shutdown.instructions.insertBefore(instruction, stop);
                shutdownReturns++;
            }
        }
        if (initReturns != 1 || shutdownReturns != 1)
            throw new IllegalStateException("Unexpected native Util executor lifecycle shape");
        org.apache.logging.log4j.LogManager.getLogger("UsefulToolsCompat").info(
                "Preserved OptiFine cape executor in native Util for I7 pre1");
    }

    private static boolean isCompatibleOptifine() {
        final ClassNode config;
        try {
            config = MixinService.getService().getBytecodeProvider().getClassNode("net.optifine.Config", true);
        } catch (ClassNotFoundException absent) {
            return false;
        } catch (java.io.IOException failure) {
            throw new IllegalStateException("Cannot inspect optional OptiFine version", failure);
        }
        for (var field : config.fields) {
            if (field.name.equals("VERSION") && field.desc.equals("Ljava/lang/String;")
                    && field.value instanceof String version)
                return COMPATIBLE_VERSION.equals(version);
        }
        return false;
    }

    private static boolean isOptifineClass(ClassNode node) {
        if (node.name.equals("net/optifine/shaders/Shaders")) return true;
        // This output-state class contains no OptiFine calls, even in the
        // OptiFine replacement. Query bytecode without loading renderer classes
        // recursively during mixin application, and leave vanilla untouched.
        if (node.name.equals("net/minecraft/client/renderer/RenderStateShard")) {
            try {
                // ModLauncher only supports its transformed-bytecode lookup.
                // Config is not a target of this plugin, avoiding re-entry.
                MixinService.getService().getBytecodeProvider().getClassNode("net.optifine.Config", true);
                return true;
            } catch (ClassNotFoundException absent) {
                return false;
            } catch (java.io.IOException failure) {
                throw new IllegalStateException("Cannot inspect optional OptiFine renderer bytecode", failure);
            }
        }
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions) {
                if (instruction instanceof MethodInsnNode call
                        && call.owner.equals("net/optifine/Config")
                        && (call.name.equals("isShaders") || call.name.equals("isAntialiasing")))
                    return true;
            }
        }
        return false;
    }
}
