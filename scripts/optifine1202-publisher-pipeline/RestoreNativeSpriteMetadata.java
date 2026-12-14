import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
/** Retain OptiFine sprite code while restoring NeoForge 20.2.93's constructor contract. */
public final class RestoreNativeSpriteMetadata {
 public static void main(String[] args)throws Exception {
  if(args.length!=2)throw new IllegalArgumentException();ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(c,0);
  String owner="net/minecraft/client/renderer/texture/SpriteContents",meta="Lnet/minecraftforge/client/textures/ForgeTextureMetadata;";
  String four="(Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/client/resources/metadata/animation/FrameSize;Lcom/mojang/blaze3d/platform/NativeImage;Lnet/minecraft/server/packs/resources/ResourceMetadata;)V";
  String five=four.substring(0,four.length()-2)+meta+")V";
  if(!c.name.equals(owner))throw new IllegalStateException("wrong class");
  FieldNode legacy=null;for(FieldNode f:c.fields)if(f.name.equals("forgeMeta")&&f.desc.equals(meta)){if(legacy!=null)throw new IllegalStateException("duplicate field");legacy=f;}
  MethodNode oldFour=null,oldFive=null;for(MethodNode m:c.methods)if(m.name.equals("<init>")){if(m.desc.equals(four)){if(oldFour!=null)throw new IllegalStateException("duplicate four");oldFour=m;}if(m.desc.equals(five)){if(oldFive!=null)throw new IllegalStateException("duplicate five");oldFive=m;}}
  if(legacy==null||oldFour==null||oldFive==null)throw new IllegalStateException("legacy shape missing or already patched");
  int delegate=0;for(AbstractInsnNode n:oldFour.instructions)if(n instanceof MethodInsnNode m&&m.getOpcode()==Opcodes.INVOKESPECIAL&&m.owner.equals(owner)&&m.name.equals("<init>")&&m.desc.equals(five))delegate++;
  if(delegate!=1)throw new IllegalStateException("not exact delegating constructor");
  int removed=0;for(AbstractInsnNode n:oldFive.instructions.toArray())if(n instanceof FieldInsnNode f&&f.owner.equals(owner)&&f.name.equals("forgeMeta")&&f.desc.equals(meta)&&f.getOpcode()==Opcodes.PUTFIELD){
   AbstractInsnNode b=n.getPrevious(),a=b==null?null:b.getPrevious();if(!(b instanceof VarInsnNode v)||v.getOpcode()!=Opcodes.ALOAD||v.var!=5||!(a instanceof VarInsnNode self)||self.getOpcode()!=Opcodes.ALOAD||self.var!=0)throw new IllegalStateException("unexpected field store");
   oldFive.instructions.remove(a);oldFive.instructions.remove(b);oldFive.instructions.remove(n);removed++;
  }
  if(removed!=1)throw new IllegalStateException("field stores "+removed);
  for(AbstractInsnNode n:oldFive.instructions)if(n instanceof VarInsnNode v&&v.var==5)throw new IllegalStateException("remaining legacy argument use");
  if(oldFive.visibleParameterAnnotations!=null||oldFive.invisibleParameterAnnotations!=null||oldFive.parameters!=null)throw new IllegalStateException("unexpected parameter annotations");
  if(oldFive.localVariables!=null)oldFive.localVariables.removeIf(v->v.index==5);
  c.fields.remove(legacy);c.methods.remove(oldFour);oldFive.desc=four;
  ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);byte[] bytes=w.toByteArray();
  if(new String(bytes,java.nio.charset.StandardCharsets.ISO_8859_1).contains("ForgeTextureMetadata"))throw new IllegalStateException("legacy reference remains");
  Files.write(Path.of(args[1]),bytes);
 }
}
