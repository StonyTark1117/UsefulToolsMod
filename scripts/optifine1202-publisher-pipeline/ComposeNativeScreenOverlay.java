import java.nio.file.Files;
import java.nio.file.Path;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/** Preserve OptiFine drawing methods while using the pinned native overlay dispatch. */
public final class ComposeNativeScreenOverlay {
 private static final String OWNER = "net/minecraft/client/renderer/ScreenEffectRenderer";
 private static final String DESC = "(Lnet/minecraft/client/Minecraft;Lcom/mojang/blaze3d/vertex/PoseStack;)V";
 private static MethodNode method(ClassNode node) {
  MethodNode result = null;
  for (MethodNode m : node.methods) if (m.name.equals("renderScreenEffect") && m.desc.equals(DESC)) {
   if (result != null) throw new IllegalStateException("duplicate method");
   result = m;
  }
  if (result == null) throw new IllegalStateException("missing method");
  return result;
 }
 private static int calls(MethodNode method, String owner, String name) {
  int count = 0;
  for (AbstractInsnNode instruction : method.instructions)
   if (instruction instanceof MethodInsnNode call && call.owner.equals(owner) && call.name.equals(name)) count++;
  return count;
 }
 public static void main(String[] args) throws Exception {
  if (args.length != 3) throw new IllegalArgumentException("candidate native output");
  ClassNode candidate = new ClassNode(), donor = new ClassNode();
  new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(candidate, 0);
  new ClassReader(Files.readAllBytes(Path.of(args[1]))).accept(donor, 0);
  if (!candidate.name.equals(OWNER) || !donor.name.equals(OWNER)) throw new IllegalStateException("wrong owner");
  MethodNode before = method(candidate), nativeMethod = method(donor);
  if (calls(before,"net/optifine/reflect/ReflectorMethod","callBoolean") != 3
      || calls(before,"net/neoforged/neoforge/client/ClientHooks","renderWaterOverlay") != 0
      || calls(nativeMethod,"net/neoforged/neoforge/client/ClientHooks","renderBlockOverlay") != 1
      || calls(nativeMethod,"net/neoforged/neoforge/client/ClientHooks","renderWaterOverlay") != 1
      || calls(nativeMethod,"net/neoforged/neoforge/client/ClientHooks","renderFireOverlay") != 1
      || calls(before,OWNER,"renderWater") != 1 || calls(nativeMethod,OWNER,"renderWater") != 1
      || calls(before,OWNER,"renderFire") != 1 || calls(nativeMethod,OWNER,"renderFire") != 1
      || calls(before,OWNER,"renderTex") != 2 || calls(nativeMethod,OWNER,"renderTex") != 1)
   throw new IllegalStateException("unexpected input method shape");
  // The recorded donor method uses these parameter names and local-variable
  // ordering. Normalize debug metadata only; instructions and frames come
  // directly from the hash-verified packaged NeoForge client method.
  if (nativeMethod.parameters != null || nativeMethod.localVariables == null) throw new IllegalStateException("unexpected donor debug metadata");
  nativeMethod.parameters = new java.util.ArrayList<>();
  nativeMethod.parameters.add(new org.objectweb.asm.tree.ParameterNode("arg", 0));
  nativeMethod.parameters.add(new org.objectweb.asm.tree.ParameterNode("arg2", 0));
  org.objectweb.asm.tree.LocalVariableNode first = null, second = null;
  for (var local : nativeMethod.localVariables) {
   if (local.index == 0 && local.name.equals("p_110719_")) first = local;
   if (local.index == 1 && local.name.equals("p_110720_")) second = local;
  }
  if (first == null || second == null) throw new IllegalStateException("unexpected donor locals");
  nativeMethod.localVariables.remove(first); nativeMethod.localVariables.remove(second);
  first.name = "arg"; second.name = "arg2";
  nativeMethod.localVariables.add(first); nativeMethod.localVariables.add(second);
  candidate.methods.set(candidate.methods.indexOf(before), nativeMethod);
  ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
  candidate.accept(writer);
  Files.write(Path.of(args[2]), writer.toByteArray());
 }
}
