import java.nio.file.Files;
import java.nio.file.Path;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Do not upload pack uniforms while OptiFine's native outline shader is bound. */
public final class FixNativeOutlineUniforms {
 public static void main(String[] args)throws Exception {
  if(args.length!=2)throw new IllegalArgumentException("input output");
  ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(c,0);
  if(!c.name.equals("com/mojang/blaze3d/vertex/VertexBuffer"))throw new IllegalStateException("wrong class");
  MethodNode target=null;String desc="(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/ShaderInstance;)V";
  for(MethodNode m:c.methods)if(m.name.equals("_drawWithShader")&&m.desc.equals(desc)){if(target!=null)throw new IllegalStateException("duplicate target");target=m;}
  if(target==null)throw new IllegalStateException("missing target");MethodInsnNode model=null;int uniforms=0;
  for(AbstractInsnNode n:target.instructions)if(n instanceof MethodInsnNode call&&call.owner.equals("net/optifine/shaders/Shaders")){
   if(call.name.equals("setModelViewMatrix")){if(model!=null)throw new IllegalStateException("duplicate model matrix");model=call;}
   if(call.name.equals("setModelViewMatrix")||call.name.equals("setProjectionMatrix")||call.name.equals("setTextureMatrix")||call.name.equals("setColorModulator"))uniforms++;
  }
  if(model==null||uniforms!=4)throw new IllegalStateException("uniform anchors changed");
  AbstractInsnNode load=model.getPrevious();if(!(load instanceof VarInsnNode var)||var.getOpcode()!=Opcodes.ALOAD||var.var!=1)throw new IllegalStateException("bad model load");
  AbstractInsnNode branch=load.getPrevious();while(branch!=null&&branch.getOpcode()<0)branch=branch.getPrevious();
  if(!(branch instanceof JumpInsnNode guard)||guard.getOpcode()!=Opcodes.IFEQ)throw new IllegalStateException("bad shaders guard");
  for(AbstractInsnNode n:target.instructions)if(n instanceof LdcInsnNode l&&"rendertype_outline".equals(l.cst))throw new IllegalStateException("already applied");
  InsnList check=new InsnList();check.add(new LdcInsnNode("rendertype_outline"));check.add(new VarInsnNode(Opcodes.ALOAD,3));
  check.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"net/minecraft/client/renderer/ShaderInstance","getName","()Ljava/lang/String;",false));
  check.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/String","equals","(Ljava/lang/Object;)Z",false));
  check.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/optifine/shaders/Shaders","isShadowPass","Z"));check.add(new InsnNode(Opcodes.ICONST_1));check.add(new InsnNode(Opcodes.IXOR));check.add(new InsnNode(Opcodes.IAND));
  check.add(new JumpInsnNode(Opcodes.IFNE,guard.label));target.instructions.insertBefore(load,check);
  ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);Files.write(Path.of(args[1]),w.toByteArray());
 }
}
