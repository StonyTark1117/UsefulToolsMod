import java.nio.file.Files;
import java.nio.file.Path;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/** Retarget only the two signature-checked render-stage lookups to NeoForge. */
public final class RepairRenderStageReflector {
 public static void main(String[] args)throws Exception {
  if(args.length!=2)throw new IllegalArgumentException("input output");
  ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(c,0);
  if(!c.name.equals("net/optifine/reflect/Reflector"))throw new IllegalStateException("wrong class");
  MethodNode init=null;for(MethodNode m:c.methods)if(m.name.equals("<clinit>")){if(init!=null)throw new IllegalStateException("duplicate initializer");init=m;}
  if(init==null)throw new IllegalStateException("missing initializer");int changes=0;
  for(String field:new String[]{"ForgeHooksClient_dispatchRenderStageS","ForgeHooksClient_dispatchRenderStageRT"}) {
   FieldInsnNode put=null;for(AbstractInsnNode n:init.instructions)if(n instanceof FieldInsnNode f&&f.getOpcode()==Opcodes.PUTSTATIC&&f.owner.equals(c.name)&&f.name.equals(field)){if(put!=null)throw new IllegalStateException("duplicate "+field);put=f;}
   if(put==null)throw new IllegalStateException("missing "+field);
   FieldInsnNode source=null;boolean named=false;
   for(AbstractInsnNode n=put.getPrevious();n!=null;n=n.getPrevious()){
    if(n instanceof LdcInsnNode l&&"dispatchRenderStage".equals(l.cst))named=true;
    if(n instanceof FieldInsnNode f&&f.getOpcode()==Opcodes.GETSTATIC&&f.owner.equals(c.name)&&f.name.equals("ForgeHooksClient")){source=f;break;}
    if(n instanceof FieldInsnNode f&&f.getOpcode()==Opcodes.PUTSTATIC)break;
   }
   if(source==null||!named)throw new IllegalStateException("unexpected lookup "+field);
   InsnList replacement=new InsnList();replacement.add(new TypeInsnNode(Opcodes.NEW,"net/optifine/reflect/ReflectorClass"));replacement.add(new InsnNode(Opcodes.DUP));replacement.add(new LdcInsnNode(Type.getObjectType("net/neoforged/neoforge/client/ClientHooks")));replacement.add(new MethodInsnNode(Opcodes.INVOKESPECIAL,"net/optifine/reflect/ReflectorClass","<init>","(Ljava/lang/Class;)V",false));
   init.instructions.insertBefore(source,replacement);init.instructions.remove(source);changes++;
  }
  if(changes!=2)throw new IllegalStateException("unexpected changes "+changes);ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);Files.write(Path.of(args[1]),w.toByteArray());
 }
}
