import java.nio.file.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Point the existing entity-extension reflective lookups at the pinned native interface. */
public final class RepairEntityReflector {
 public static void main(String[] args) throws Exception {
  ClassNode c=new ClassNode();new ClassReader(Files.readAllBytes(Path.of(args[0]))).accept(c,0);
  if(!c.name.equals("net/optifine/reflect/Reflector"))throw new IllegalStateException("unexpected owner");
  int count=0;
  for(MethodNode m:c.methods)if(m.name.equals("<clinit>"))for(AbstractInsnNode n:m.instructions.toArray())
   if(n instanceof LdcInsnNode literal&&"net.minecraftforge.common.extensions.IForgeEntity".equals(literal.cst)) {
    literal.cst="net.neoforged.neoforge.common.extensions.IEntityExtension";count++;
   }
  if(count!=1)throw new IllegalStateException("expected exactly one entity interface lookup, found "+count);
  ClassWriter out=new ClassWriter(0);c.accept(out);Files.write(Path.of(args[1]),out.toByteArray());
 }
}
