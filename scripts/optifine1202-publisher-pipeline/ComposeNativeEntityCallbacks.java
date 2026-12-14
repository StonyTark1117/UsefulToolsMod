import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Retain NeoForge tracking/lifecycle methods and the OptiFine removal notification. */
public final class ComposeNativeEntityCallbacks {
 private static final String OWNER="net/minecraft/client/multiplayer/ClientLevel$EntityCallbacks";
 private static final String DESC="(Lnet/minecraft/world/entity/Entity;)V";
 private static MethodNode get(ClassNode c,String name) {
  MethodNode found=null;for(MethodNode m:c.methods)if(m.name.equals(name)&&m.desc.equals(DESC)){if(found!=null)throw new IllegalStateException("duplicate "+name);found=m;}
  if(found==null)throw new IllegalStateException("missing "+name);return found;
 }
 private static boolean contains(MethodNode m,String owner,String name) {
  for(AbstractInsnNode i:m.instructions)if(i instanceof MethodInsnNode n&&n.owner.equals(owner)&&n.name.equals(name))return true;
  return false;
 }
 public static void main(String[] args) throws Exception {
  ClassNode candidate=new ClassNode(),nativeClass=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(candidate,0);new ClassReader(Files.readAllBytes(Path.of(args[1]))).accept(nativeClass,0);
  if(!candidate.name.equals(OWNER)||!nativeClass.name.equals(OWNER))throw new IllegalStateException("wrong input class");
  MethodNode oldStart=get(candidate,"onTrackingStart"),oldEnd=get(candidate,"onTrackingEnd"),nativeStart=get(nativeClass,"onTrackingStart"),nativeEnd=get(nativeClass,"onTrackingEnd");
  if(!contains(oldStart,"net/optifine/reflect/Reflector","callBoolean")||!contains(oldEnd,"net/minecraft/client/multiplayer/ClientLevel","onEntityRemoved")||!contains(nativeEnd,"net/minecraft/world/entity/Entity","onRemovedFromWorld")||!contains(nativeEnd,"net/neoforged/bus/api/IEventBus","post"))throw new IllegalStateException("input method shape mismatch");
  int exits=0;
  for(AbstractInsnNode i:nativeEnd.instructions.toArray())if(i.getOpcode()==Opcodes.RETURN) {
   InsnList extra=new InsnList();extra.add(new VarInsnNode(Opcodes.ALOAD,0));extra.add(new FieldInsnNode(Opcodes.GETFIELD,OWNER,"this$0","Lnet/minecraft/client/multiplayer/ClientLevel;"));extra.add(new VarInsnNode(Opcodes.ALOAD,1));extra.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"net/minecraft/client/multiplayer/ClientLevel","onEntityRemoved",DESC,false));nativeEnd.instructions.insertBefore(i,extra);exits++;
  }
  if(exits!=1)throw new IllegalStateException("unexpected return count "+exits);
  candidate.methods.set(candidate.methods.indexOf(oldStart),nativeStart);candidate.methods.set(candidate.methods.indexOf(oldEnd),nativeEnd);
  ClassWriter out=new ClassWriter(ClassWriter.COMPUTE_MAXS);candidate.accept(out);Files.write(Path.of(args[2]),out.toByteArray());
 }
}
