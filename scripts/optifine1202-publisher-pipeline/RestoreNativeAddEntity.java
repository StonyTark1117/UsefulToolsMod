import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Restore pinned client entity join event and onAddedToWorld lifecycle. */
public final class RestoreNativeAddEntity {
 private static final String OWNER="net/minecraft/client/multiplayer/ClientLevel",DESC="(Lnet/minecraft/world/entity/Entity;)V";
 private static MethodNode get(ClassNode c) {MethodNode found=null;for(MethodNode m:c.methods)if(m.name.equals("addEntity")&&m.desc.equals(DESC)){if(found!=null)throw new IllegalStateException("duplicate");found=m;}if(found==null)throw new IllegalStateException("absent");return found;}
 private static boolean contains(MethodNode m,String owner,String name) {for(AbstractInsnNode i:m.instructions)if(i instanceof MethodInsnNode n&&n.owner.equals(owner)&&n.name.equals(name))return true;return false;}
 public static void main(String[] args) throws Exception {
  ClassNode candidate=new ClassNode(),nativeClass=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(candidate,0);new ClassReader(Files.readAllBytes(Path.of(args[1]))).accept(nativeClass,0);
  if(!candidate.name.equals(OWNER)||!nativeClass.name.equals(OWNER))throw new IllegalStateException("wrong owner");
  MethodNode old=get(candidate),source=get(nativeClass);
  if(contains(old,"net/minecraft/world/entity/Entity","onAddedToWorld")||!contains(source,"net/minecraft/world/entity/Entity","onAddedToWorld")||!contains(source,"net/neoforged/bus/api/IEventBus","post")||!contains(old,"net/minecraft/world/level/entity/TransientEntitySectionManager","addEntity"))throw new IllegalStateException("unexpected input shape");
  candidate.methods.set(candidate.methods.indexOf(old),source);ClassWriter out=new ClassWriter(ClassWriter.COMPUTE_MAXS);candidate.accept(out);Files.write(Path.of(args[2]),out.toByteArray());
 }
}
