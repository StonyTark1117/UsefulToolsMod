import java.io.InputStream;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
public final class ShadeBundle {
 public static void main(String[] args)throws Exception {
  if(args.length!=7)throw new IllegalArgumentException("input asm commons tree output prefix premain");
  Manifest mf=new Manifest();mf.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION,"1.0");if(!args[6].equals("-"))mf.getMainAttributes().putValue("Premain-Class",args[6]);
  Set<String> names=new HashSet<>();Remapper r=new Remapper(){@Override public String map(String n){return n.startsWith("org/objectweb/asm/")?args[5]+n.substring("org/objectweb/asm/".length()):n;}};
  try(JarOutputStream out=new JarOutputStream(Files.newOutputStream(Path.of(args[4])),mf)){
   for(int i=0;i<4;i++)try(JarFile j=new JarFile(args[i])){var es=j.entries();while(es.hasMoreElements()){JarEntry e=es.nextElement();String n=e.getName();if(!n.endsWith(".class")||n.equals("module-info.class")||n.startsWith("META-INF/"))continue;
    try(InputStream in=j.getInputStream(e)){ClassReader cr=new ClassReader(in);String dest=r.mapType(cr.getClassName())+".class";if(!names.add(dest))throw new IllegalStateException("duplicate "+dest);ClassWriter cw=new ClassWriter(0);cr.accept(new ClassRemapper(cw,r),0);out.putNextEntry(new JarEntry(dest));out.write(cw.toByteArray());out.closeEntry();}
   }}
  }
 }
}
