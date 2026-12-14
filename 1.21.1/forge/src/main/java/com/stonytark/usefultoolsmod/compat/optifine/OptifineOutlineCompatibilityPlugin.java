package com.stonytark.usefultoolsmod.compat.optifine;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** Applies the pinned OptiFine native-outline correction to its packaged renderer classes. */
public final class OptifineOutlineCompatibilityPlugin implements IMixinConfigPlugin {
    @Override public void onLoad(String mixinPackage) { }
    @Override public String getRefMapperConfig() { return null; }
    @Override public boolean shouldApplyMixin(String target, String mixin) { return true; }
    @Override public void acceptTargets(Set<String> mine, Set<String> other) { }
    @Override public List<String> getMixins() { return List.of(); }

    @Override public void preApply(String target, ClassNode node, String mixin, IMixinInfo info) {
        if (!isOptifineClass(node)) return;
        ClassWriter input = new ClassWriter(0);
        node.accept(input);
        byte[] changed = OptifineOutlineCompatibilityTransform.transform(target.replace('.', '/'), input.toByteArray());
        if (changed == null) throw new IllegalStateException("No native-outline transform for " + target);
        ClassNode transformed = new ClassNode();
        new ClassReader(changed).accept(transformed, 0);
        if (node.fields.size() != transformed.fields.size() || node.methods.size() != transformed.methods.size())
            throw new IllegalStateException("Native-outline transform changed member count of " + target);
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

    private static boolean isOptifineClass(ClassNode node) {
        if (node.name.equals("net/optifine/shaders/Shaders")) return true;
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
