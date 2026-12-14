import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Compose pinned NeoForge fluid sprites and tint with OptiFine's rendering body. */
public final class RepairNativeFluidRenderer {
 private static AbstractInsnNode previous(AbstractInsnNode n) {do{n=n.getPrevious();}while(n!=null&&n.getOpcode()<0);return n;}
 private static AbstractInsnNode next(AbstractInsnNode n) {do{n=n.getNext();}while(n!=null&&n.getOpcode()<0);return n;}
 private static boolean load(AbstractInsnNode n,int var){return n instanceof VarInsnNode v&&v.getOpcode()==Opcodes.ALOAD&&v.var==var;}
 public static void main(String[] args) throws Exception {
  ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(c,0);
  if(!c.name.equals("net/minecraft/client/renderer/block/LiquidBlockRenderer"))throw new IllegalStateException("wrong class");
  int reload=0,sprites=0,tint=0;
  for(MethodNode m:c.methods)for(AbstractInsnNode i:m.instructions)if(i instanceof MethodInsnNode call&&call.owner.equals("net/neoforged/neoforge/client/textures/FluidSpriteCache"))throw new IllegalStateException("native fluid hook already present");
  for(MethodNode m:c.methods) {
   if(m.name.equals("setupSprites")&&m.desc.equals("()V"))for(AbstractInsnNode i:m.instructions.toArray())if(i.getOpcode()==Opcodes.RETURN){
    m.instructions.insertBefore(i,new MethodInsnNode(Opcodes.INVOKESTATIC,"net/neoforged/neoforge/client/textures/FluidSpriteCache","reload","()V",false));reload++;
   }
   if(!m.name.equals("tesselate")||!m.desc.equals("(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/material/FluidState;)V"))continue;
   for(AbstractInsnNode i:m.instructions.toArray()) {
    if(i instanceof MethodInsnNode call&&call.owner.equals("com/mojang/blaze3d/vertex/VertexConsumer")&&call.name.equals("getRenderEnv")) {
     AbstractInsnNode a2=previous(i),a6=previous(a2),a3=previous(a6);if(!load(a2,2)||!load(a6,6)||!load(a3,3))throw new IllegalStateException("render env anchor mismatch");
     InsnList extra=new InsnList();extra.add(new VarInsnNode(Opcodes.ALOAD,1));extra.add(new VarInsnNode(Opcodes.ALOAD,2));extra.add(new VarInsnNode(Opcodes.ALOAD,5));extra.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"net/neoforged/neoforge/client/textures/FluidSpriteCache","getFluidSprites","(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/material/FluidState;)[Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",false));extra.add(new VarInsnNode(Opcodes.ASTORE,8));m.instructions.insertBefore(a3,extra);sprites++;
    }
    if(i instanceof FieldInsnNode f&&f.getOpcode()==Opcodes.GETSTATIC&&f.owner.equals("net/optifine/reflect/Reflector")&&f.name.equals("ForgeHooksClient")){
     AbstractInsnNode n=next(i);if(!(n instanceof MethodInsnNode call)||!call.owner.equals("net/optifine/reflect/ReflectorClass")||!call.name.equals("exists")||!call.desc.equals("()Z")||next(n).getOpcode()!=Opcodes.IFEQ)throw new IllegalStateException("tint guard mismatch");
     m.instructions.set(i,new InsnNode(Opcodes.ICONST_1));m.instructions.remove(n);tint++;
    }
   }
  }
  if(reload!=1||sprites!=1||tint!=1)throw new IllegalStateException("anchor counts "+reload+","+sprites+","+tint);
  ClassWriter out=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(out);Files.write(Path.of(args[1]),out.toByteArray());
 }
}
