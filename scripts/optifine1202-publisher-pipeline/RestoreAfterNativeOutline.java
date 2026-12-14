import java.nio.file.Files;
import java.nio.file.Path;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Restore OptiFine's current program after a native outline draw. */
public final class RestoreAfterNativeOutline {
 public static void main(String[] args)throws Exception {
  if(args.length!=2)throw new IllegalArgumentException("input output");ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(c,0);
  if(!c.name.equals("com/mojang/blaze3d/vertex/VertexBuffer"))throw new IllegalStateException("wrong class");
  String desc="(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/ShaderInstance;)V";MethodNode target=null;
  for(MethodNode m:c.methods)if(m.name.equals("_drawWithShader")&&m.desc.equals(desc)){if(target!=null)throw new IllegalStateException("duplicate target");target=m;}
  if(target==null)throw new IllegalStateException("missing target");MethodInsnNode clear=null;int outlines=0,returns=0;
  for(AbstractInsnNode n:target.instructions){
   if(n instanceof LdcInsnNode l&&"rendertype_outline".equals(l.cst))outlines++;
   if(n instanceof MethodInsnNode m&&m.owner.equals("net/minecraft/client/renderer/ShaderInstance")&&m.name.equals("clear")&&m.desc.equals("()V")){if(clear!=null)throw new IllegalStateException("duplicate clear");clear=m;}
   if(n.getOpcode()==Opcodes.RETURN)returns++;
   if(n instanceof FieldInsnNode f&&f.owner.equals("net/optifine/shaders/Shaders")&&f.name.equals("activeProgramID"))throw new IllegalStateException("already applied");
  }
  if(clear==null||outlines!=1||returns!=1)throw new IllegalStateException("unexpected input");AbstractInsnNode end=clear.getNext();while(end!=null&&end.getOpcode()<0)end=end.getNext();if(end==null||end.getOpcode()!=Opcodes.RETURN)throw new IllegalStateException("clear not followed by return");
  LabelNode done=new LabelNode();InsnList x=new InsnList();x.add(new VarInsnNode(Opcodes.ILOAD,4));x.add(new JumpInsnNode(Opcodes.IFEQ,done));
  x.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/optifine/shaders/Shaders","isShadowPass","Z"));x.add(new JumpInsnNode(Opcodes.IFNE,done));
  x.add(new LdcInsnNode("rendertype_outline"));x.add(new VarInsnNode(Opcodes.ALOAD,3));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"net/minecraft/client/renderer/ShaderInstance","getName","()Ljava/lang/String;",false));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/String","equals","(Ljava/lang/Object;)Z",false));x.add(new JumpInsnNode(Opcodes.IFEQ,done));
  x.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/optifine/shaders/Shaders","activeProgramID","I"));x.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"com/mojang/blaze3d/platform/GlStateManager","_glUseProgram","(I)V",false));
  x.add(done);x.add(new FrameNode(Opcodes.F_SAME,0,null,0,null));target.instructions.insertBefore(end,x);ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);Files.write(Path.of(args[1]),w.toByteArray());
 }
}
