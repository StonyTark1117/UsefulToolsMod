import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
/** Private experiment: restore active shader after entity outline post-processing. */
public final class RestoreAfterEntityPostChain {
 public static void main(String[] a)throws Exception {
  if(a.length!=2)throw new IllegalArgumentException();ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(a[0]))).accept(c,0);
  String owner="net/minecraft/client/renderer/LevelRenderer", helper="ut$restoreAfterEntityPostChain";
  if(!c.name.equals(owner))throw new IllegalStateException("wrong owner");int found=0;
  for(MethodNode m:c.methods){if(m.name.equals(helper))throw new IllegalStateException("already patched");if(!m.name.equals("renderLevel"))continue;
   for(AbstractInsnNode n:m.instructions.toArray())if(n instanceof FieldInsnNode field&&field.owner.equals(owner)&&field.name.equals("entityEffect")&&field.desc.equals("Lnet/minecraft/client/renderer/PostChain;")){
    AbstractInsnNode f=n.getNext();while(f!=null&&f.getOpcode()<0)f=f.getNext();AbstractInsnNode call=f==null?null:f.getNext();while(call!=null&&call.getOpcode()<0)call=call.getNext();
    if(!(f instanceof VarInsnNode v)||v.getOpcode()!=Opcodes.FLOAD||!(call instanceof MethodInsnNode invoke)||!invoke.owner.equals("net/minecraft/client/renderer/PostChain")||!invoke.name.equals("process")||!invoke.desc.equals("(F)V"))continue;
    found++;m.instructions.insert(call,new MethodInsnNode(Opcodes.INVOKESTATIC,owner,helper,"()V",false));
   }
  }
  if(found!=1)throw new IllegalStateException("entity post chains "+found);
  MethodNode h=new MethodNode(Opcodes.ACC_PRIVATE|Opcodes.ACC_STATIC|Opcodes.ACC_SYNTHETIC,helper,"()V",null,null);LabelNode end=new LabelNode();InsnList x=h.instructions;
  x.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"net/optifine/Config","isShaders","()Z",false));x.add(new JumpInsnNode(Opcodes.IFEQ,end));
  x.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/optifine/shaders/Shaders","isRenderingWorld","Z"));x.add(new JumpInsnNode(Opcodes.IFEQ,end));
  x.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/optifine/shaders/Shaders","isShadowPass","Z"));x.add(new JumpInsnNode(Opcodes.IFNE,end));
  x.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/optifine/shaders/Shaders","activeProgramID","I"));x.add(new JumpInsnNode(Opcodes.IFLE,end));
  x.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/optifine/shaders/Shaders","activeProgramID","I"));x.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"com/mojang/blaze3d/platform/GlStateManager","_glUseProgram","(I)V",false));
  x.add(end);x.add(new FrameNode(Opcodes.F_SAME,0,null,0,null));x.add(new InsnNode(Opcodes.RETURN));c.methods.add(h);
  ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);Files.write(Path.of(a[1]),w.toByteArray());
 }
}
