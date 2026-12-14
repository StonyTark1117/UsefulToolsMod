import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
public final class RemapDispatcherAndData {
 public static void main(String[] a) throws Exception {
  byte[] input=Files.readAllBytes(Path.of(a[0]));
  ClassWriter out=new ClassWriter(0);
  Remapper mapping=new Remapper(Opcodes.ASM9) {
   @Override public String map(String name) {
    return name.equals("net/minecraftforge/common/capabilities/CapabilityDispatcher") ? "net/neoforged/neoforge/common/capabilities/CapabilityDispatcher" : name;
   }
  };
  ClassVisitor remapped = new ClassRemapper(out,mapping);
  ClassVisitor keys = new ClassVisitor(Opcodes.ASM9, remapped) {
   @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
    MethodVisitor target=super.visitMethod(access,name,descriptor,signature,exceptions);
    return new MethodVisitor(Opcodes.ASM9,target) {
     @Override public void visitLdcInsn(Object value) {
      super.visitLdcInsn("ForgeData".equals(value) ? "NeoForgeData" : value);
     }
    };
   }
  };
  new ClassReader(input).accept(keys,0);
  Files.write(Path.of(a[1]),out.toByteArray());
 }
}
