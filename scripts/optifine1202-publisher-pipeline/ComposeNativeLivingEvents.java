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
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Replace absent Forge reflective living events with pinned NeoForge dispatch. */
public final class ComposeNativeLivingEvents {
 private static final String OWNER="net/minecraft/client/renderer/entity/LivingEntityRenderer";
 private static final String DESC="(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
 private static final String BUS="net/neoforged/bus/api/IEventBus";
 private static final String EVENT="net/neoforged/neoforge/client/event/RenderLivingEvent$";
 private static final String CTOR="(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
 private static InsnList post(String kind, LabelNode continuation) {
  InsnList x=new InsnList();
  x.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/neoforged/neoforge/common/NeoForge","EVENT_BUS","L"+BUS+";"));
  x.add(new TypeInsnNode(Opcodes.NEW,EVENT+kind));x.add(new InsnNode(Opcodes.DUP));
  x.add(new VarInsnNode(Opcodes.ALOAD,1));x.add(new VarInsnNode(Opcodes.ALOAD,0));x.add(new VarInsnNode(Opcodes.FLOAD,3));
  x.add(new VarInsnNode(Opcodes.ALOAD,4));x.add(new VarInsnNode(Opcodes.ALOAD,5));x.add(new VarInsnNode(Opcodes.ILOAD,6));
  x.add(new MethodInsnNode(Opcodes.INVOKESPECIAL,EVENT+kind,"<init>",CTOR,false));
  x.add(new MethodInsnNode(Opcodes.INVOKEINTERFACE,BUS,"post","(Lnet/neoforged/bus/api/Event;)Lnet/neoforged/bus/api/Event;",true));
  if(kind.equals("Pre")) {
   x.add(new TypeInsnNode(Opcodes.CHECKCAST,EVENT+kind));
   x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,EVENT+kind,"isCanceled","()Z",false));
   x.add(new JumpInsnNode(Opcodes.IFEQ,continuation));x.add(new InsnNode(Opcodes.RETURN));
  } else x.add(new InsnNode(Opcodes.POP));
  return x;
 }
 private static void replace(MethodNode method,String kind) {
  String name="RenderLivingEvent_"+kind+"_Constructor"; FieldInsnNode start=null;
  for(AbstractInsnNode n:method.instructions) if(n instanceof FieldInsnNode f && f.owner.equals("net/optifine/reflect/Reflector") && f.name.equals(name)) {start=f;break;}
  if(start==null)throw new IllegalStateException("missing "+name);
  JumpInsnNode jump=null;
  for(AbstractInsnNode n=start.getNext();n!=null;n=n.getNext()) if(n instanceof JumpInsnNode j){jump=j;break;}
  if(jump==null||jump.getOpcode()!=Opcodes.IFEQ)throw new IllegalStateException("bad guard "+name);
  LabelNode end=jump.label;int postCount=0;boolean reached=false;
  for(AbstractInsnNode n=start;n!=null;n=n.getNext()){
   if(n==end){reached=true;break;}
   if(n instanceof MethodInsnNode m && m.owner.equals("net/optifine/reflect/Reflector") && m.name.equals("postForgeBusEvent"))postCount++;
   if(n instanceof JumpInsnNode j && j.label!=end)throw new IllegalStateException("unexpected branch "+name);
  }
  if(!reached||postCount!=1)throw new IllegalStateException("bad reflective span "+name);
  method.instructions.insertBefore(start,post(kind,end));
  for(AbstractInsnNode n=start;n!=end;){AbstractInsnNode next=n.getNext();method.instructions.remove(n);n=next;}
 }
 public static void main(String[] args)throws Exception {
  if(args.length!=2)throw new IllegalArgumentException("input output");ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(c,0);
  if(!c.name.equals(OWNER))throw new IllegalStateException("wrong class");MethodNode target=null;
  for(MethodNode m:c.methods)if(m.name.equals("render")&&m.desc.equals(DESC)){if(target!=null)throw new IllegalStateException("duplicate method");target=m;}
  if(target==null)throw new IllegalStateException("missing method");replace(target,"Pre");replace(target,"Post");ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);Files.write(Path.of(args[1]),w.toByteArray());
 }
}
