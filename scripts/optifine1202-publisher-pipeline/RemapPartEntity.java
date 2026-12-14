import java.nio.file.*;
import org.objectweb.asm.*;

public final class RemapPartEntity {
 public static void main(String[] args) throws Exception {
  byte[] input=Files.readAllBytes(Path.of(args[0]));ClassWriter out=new ClassWriter(0);int[] count={0};
  ClassVisitor visitor=new ClassVisitor(Opcodes.ASM9,out) {
   @Override public MethodVisitor visitMethod(int access,String name,String descriptor,String signature,String[] exceptions) {
    MethodVisitor target=super.visitMethod(access,name,descriptor,signature,exceptions);
    return new MethodVisitor(Opcodes.ASM9,target) {
     @Override public void visitMethodInsn(int opcode,String owner,String method,String desc,boolean itf) {
      if(owner.equals("net/neoforged/neoforge/entity/PartEntity")&&method.equals("m_19879_")&&desc.equals("()I")) {
       if(opcode!=Opcodes.INVOKEVIRTUAL||itf)throw new IllegalStateException("unexpected invocation");
       if(!name.equals("onTrackingStart")&&!name.equals("onTrackingEnd"))throw new IllegalStateException("unexpected enclosing method");
       count[0]++;method="getId";
      }
      super.visitMethodInsn(opcode,owner,method,desc,itf);
     }
    };
   }
  };
  new ClassReader(input).accept(visitor,0);
  if(count[0]!=2)throw new IllegalStateException("expected exactly two call sites, found "+count[0]);
  Files.write(Path.of(args[1]),out.toByteArray());
 }
}
