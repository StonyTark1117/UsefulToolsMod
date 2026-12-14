import java.lang.instrument.*;
import java.security.ProtectionDomain;
import java.security.MessageDigest;
import java.nio.file.*;
import java.net.URI;
import java.util.*;
import java.util.jar.JarFile;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
/** Installs a targeted bytecode-read bridge plus FML namespace probe. */
public final class ZenkaiBridgeAgent {
 private static final String OCULUS_SHA256="e566bf7783cd66b90fdb25f87f611b7eacb1f62e0b2a1fd122d07a294ce08327";
 private static final Map<String,Boolean> VERIFIED_SOURCES=new java.util.concurrent.ConcurrentHashMap<>();
 private static final Map<String,Boolean> VERIFIED_RUNTIME_SOURCES=new java.util.concurrent.ConcurrentHashMap<>();
 private static Path unionArchive(ProtectionDomain domain){
  if(domain==null||domain.getCodeSource()==null||domain.getCodeSource().getLocation()==null)throw new IllegalStateException("missing runtime source");
  String key=domain.getCodeSource().getLocation().toString();
  if(!key.startsWith("union:")||!key.matches(".*%23[0-9]+!/$"))throw new IllegalStateException("unexpected runtime source URL: "+key);
  return Path.of(URI.create("file:"+key.substring("union:".length(),key.lastIndexOf("%23"))));
 }
 /** Check the source JAR's own version constants, not transformed class bytes. */
 public static void verifyMinecraftVersion(Path path){
  try(JarFile jar=new JarFile(path.toFile())){
   var entry=jar.getJarEntry("net/minecraft/SharedConstants.class");if(entry==null)throw new IllegalStateException("Minecraft version class missing");
   ClassNode node=new ClassNode();try(var in=jar.getInputStream(entry)){new ClassReader(in).accept(node,ClassReader.SKIP_CODE|ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES);}
   Map<String,Object> fields=new HashMap<>();for(FieldNode f:node.fields)if(f.value!=null)fields.put(f.name,f.value);
   if(!"1.20.2".equals(fields.get("VERSION_STRING"))||!Integer.valueOf(3578).equals(fields.get("WORLD_VERSION"))||!Integer.valueOf(764).equals(fields.get("RELEASE_NETWORK_PROTOCOL_VERSION")))throw new IllegalStateException("unexpected Minecraft version constants");
  }catch(Exception e){throw new IllegalStateException("cannot verify Minecraft 1.20.2",e);}
 }
 /** Check the NeoForge and NeoForm version metadata from the loaded module. */
 public static void verifyNeoForgeVersion(Path path){
  try(JarFile jar=new JarFile(path.toFile())){
   var manifest=jar.getManifest();if(manifest==null)throw new IllegalStateException("NeoForge manifest missing");
   var neo=manifest.getAttributes("net/neoforged/neoforge/internal/versions/neoforge/");
   var game=manifest.getAttributes("net/neoforged/neoforge/versions/neoform/");
   if(neo==null||game==null||!"20.2.93".equals(neo.getValue("Implementation-Version"))||!"1.20.2".equals(game.getValue("Specification-Version"))||!"1.20.2-20231019.002635".equals(game.getValue("Implementation-Version")))throw new IllegalStateException("unexpected NeoForge or NeoForm version metadata");
  }catch(Exception e){throw new IllegalStateException("cannot verify NeoForge 20.2.93",e);}
 }
 private static void verifyRuntimeSource(Module module,ProtectionDomain domain,String expected){
  if(module==null||!expected.equals(module.getName()))throw new IllegalStateException("unexpected "+expected+" module");
  Path path=unionArchive(domain);String key=expected+":"+path.toAbsolutePath();
  VERIFIED_RUNTIME_SOURCES.computeIfAbsent(key,unused->{if(expected.equals("minecraft"))verifyMinecraftVersion(path);else verifyNeoForgeVersion(path);return true;});
 }
 /** Authenticate the actual named Oculus module's backing publisher JAR. */
 public static boolean publisherSource(Module module,ProtectionDomain domain){
  if(module==null||!"oculus".equals(module.getName()))return false;
  if(domain==null||domain.getCodeSource()==null||domain.getCodeSource().getLocation()==null)throw new IllegalStateException("Oculus module has no source");
  String url=domain.getCodeSource().getLocation().toString();
  return VERIFIED_SOURCES.computeIfAbsent(url,key->{
   try{
    if(!key.startsWith("union:")||!key.matches(".*%23[0-9]+!/$"))throw new IllegalStateException("unexpected Oculus source URL: "+key);
    int end=key.lastIndexOf("%23");Path path=Path.of(URI.create("file:"+key.substring("union:".length(),end)));
    MessageDigest digest=MessageDigest.getInstance("SHA-256");try(java.io.InputStream input=Files.newInputStream(path)){byte[] buffer=new byte[65536];for(int n;(n=input.read(buffer))!=-1;)digest.update(buffer,0,n);}
    if(!HexFormat.of().formatHex(digest.digest()).equals(OCULUS_SHA256))throw new IllegalStateException("unexpected Oculus JAR hash: "+path);
    return true;
   }catch(Exception e){throw new IllegalStateException("cannot verify Oculus source",e);}
  });
 }
 public static byte[] patchProvider(byte[] bytes){
  ClassNode c=new ClassNode();new ClassReader(bytes).accept(c,0);int count=0;
  for(MethodNode m:c.methods)if(m.name.equals("getClassNode")&&m.desc.equals("(Ljava/lang/String;Z)Lorg/objectweb/asm/tree/ClassNode;"))for(AbstractInsnNode n:m.instructions.toArray())if(n instanceof TypeInsnNode t&&t.getOpcode()==Opcodes.NEW&&t.desc.equals("org/spongepowered/asm/transformers/MixinClassReader")){
   AbstractInsnNode anchor=n;InsnList x=new InsnList();x.add(new LdcInsnNode("ZenkaiMixinBridge"));x.add(new InsnNode(Opcodes.ICONST_1));x.add(new InsnNode(Opcodes.ACONST_NULL));x.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"java/lang/Class","forName","(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;",false));
   x.add(new LdcInsnNode("remapProvider"));x.add(new InsnNode(Opcodes.ICONST_2));x.add(new TypeInsnNode(Opcodes.ANEWARRAY,"java/lang/Class"));x.add(new InsnNode(Opcodes.DUP));x.add(new InsnNode(Opcodes.ICONST_0));x.add(new LdcInsnNode(Type.getType("Ljava/lang/String;")));x.add(new InsnNode(Opcodes.AASTORE));x.add(new InsnNode(Opcodes.DUP));x.add(new InsnNode(Opcodes.ICONST_1));x.add(new LdcInsnNode(Type.getType("[B")));x.add(new InsnNode(Opcodes.AASTORE));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/Class","getMethod","(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;",false));
   x.add(new InsnNode(Opcodes.ACONST_NULL));x.add(new InsnNode(Opcodes.ICONST_2));x.add(new TypeInsnNode(Opcodes.ANEWARRAY,"java/lang/Object"));x.add(new InsnNode(Opcodes.DUP));x.add(new InsnNode(Opcodes.ICONST_0));x.add(new VarInsnNode(Opcodes.ALOAD,1));x.add(new InsnNode(Opcodes.AASTORE));x.add(new InsnNode(Opcodes.DUP));x.add(new InsnNode(Opcodes.ICONST_1));x.add(new VarInsnNode(Opcodes.ALOAD,5));x.add(new InsnNode(Opcodes.AASTORE));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/reflect/Method","invoke","(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;",false));x.add(new TypeInsnNode(Opcodes.CHECKCAST,"[B"));x.add(new VarInsnNode(Opcodes.ASTORE,5));m.instructions.insertBefore(anchor,x);count++;
  }
  if(count!=1)throw new IllegalStateException("expected single MixinClassReader "+count);ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);return w.toByteArray();
 }
 public static byte[] patchScanner(byte[] bytes){
  ClassNode c=new ClassNode();new ClassReader(bytes).accept(c,0);int count=0;
  if(!c.name.equals("net/neoforged/fml/loading/moddiscovery/ModClassVisitor"))throw new IllegalStateException("wrong scanner");
  if(c.fields.stream().anyMatch(f->f.name.equals("ut$publisher")))throw new IllegalStateException("scanner already patched");
  c.fields.add(new FieldNode(Opcodes.ACC_PUBLIC,"ut$publisher","Z",null,null));
  for(MethodNode m:c.methods)if(m.name.equals("visitAnnotation")&&m.desc.equals("(Ljava/lang/String;Z)Lorg/objectweb/asm/AnnotationVisitor;")){
   LabelNode end=new LabelNode();InsnList x=new InsnList();x.add(new VarInsnNode(Opcodes.ALOAD,0));x.add(new FieldInsnNode(Opcodes.GETFIELD,c.name,"ut$publisher","Z"));x.add(new JumpInsnNode(Opcodes.IFEQ,end));x.add(new LdcInsnNode("net.irisshaders.iris.Iris"));x.add(new VarInsnNode(Opcodes.ALOAD,0));x.add(new FieldInsnNode(Opcodes.GETFIELD,c.name,"asmType","Lorg/objectweb/asm/Type;"));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"org/objectweb/asm/Type","getClassName","()Ljava/lang/String;",false));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/String","equals","(Ljava/lang/Object;)Z",false));x.add(new JumpInsnNode(Opcodes.IFEQ,end));
   x.add(new VarInsnNode(Opcodes.ALOAD,1));x.add(new LdcInsnNode("Lnet/minecraftforge/fml/common/Mod;"));x.add(new LdcInsnNode("Lnet/neoforged/fml/common/Mod;"));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/String","replace","(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;",false));x.add(new VarInsnNode(Opcodes.ASTORE,1));x.add(end);x.add(new FrameNode(Opcodes.F_SAME,0,null,0,null));m.instructions.insert(x);count++;
  }
  if(count!=1)throw new IllegalStateException("expected scanner annotation visitor "+count);ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);return w.toByteArray();
 }
 public static byte[] patchFileScanner(byte[] bytes){
  ClassNode c=new ClassNode();new ClassReader(bytes).accept(c,0);int count=0;
  if(!c.name.equals("net/neoforged/fml/loading/moddiscovery/Scanner"))throw new IllegalStateException("wrong file scanner");
  for(MethodNode m:c.methods)for(AbstractInsnNode n:m.instructions.toArray())if(n instanceof LdcInsnNode value&&"publisherIrisAnnotation".equals(value.cst))throw new IllegalStateException("file scanner already patched");
  for(MethodNode m:c.methods)if(m.name.equals("fileVisitor")&&m.desc.equals("(Ljava/nio/file/Path;Lnet/neoforged/neoforgespi/language/ModFileScanData;)V"))for(AbstractInsnNode n:m.instructions.toArray())if(n instanceof MethodInsnNode call&&call.owner.equals("org/objectweb/asm/ClassReader")&&call.name.equals("accept")&&call.desc.equals("(Lorg/objectweb/asm/ClassVisitor;I)V")){
   InsnList x=new InsnList();x.add(new VarInsnNode(Opcodes.ALOAD,4));
   x.add(new LdcInsnNode("ZenkaiMixinBridge"));x.add(new InsnNode(Opcodes.ICONST_1));x.add(new InsnNode(Opcodes.ACONST_NULL));x.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"java/lang/Class","forName","(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;",false));
   x.add(new LdcInsnNode("publisherIrisAnnotation"));x.add(new InsnNode(Opcodes.ICONST_2));x.add(new TypeInsnNode(Opcodes.ANEWARRAY,"java/lang/Class"));
   for(int i=0;i<2;i++){x.add(new InsnNode(Opcodes.DUP));x.add(new InsnNode(i==0?Opcodes.ICONST_0:Opcodes.ICONST_1));x.add(new LdcInsnNode(Type.getType("Ljava/nio/file/Path;")));x.add(new InsnNode(Opcodes.AASTORE));}
   x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/Class","getMethod","(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;",false));x.add(new InsnNode(Opcodes.ACONST_NULL));x.add(new InsnNode(Opcodes.ICONST_2));x.add(new TypeInsnNode(Opcodes.ANEWARRAY,"java/lang/Object"));
   x.add(new InsnNode(Opcodes.DUP));x.add(new InsnNode(Opcodes.ICONST_0));x.add(new VarInsnNode(Opcodes.ALOAD,1));x.add(new InsnNode(Opcodes.AASTORE));
   x.add(new InsnNode(Opcodes.DUP));x.add(new InsnNode(Opcodes.ICONST_1));x.add(new VarInsnNode(Opcodes.ALOAD,0));x.add(new FieldInsnNode(Opcodes.GETFIELD,c.name,"fileToScan","Lnet/neoforged/fml/loading/moddiscovery/ModFile;"));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"net/neoforged/fml/loading/moddiscovery/ModFile","getFilePath","()Ljava/nio/file/Path;",false));x.add(new InsnNode(Opcodes.AASTORE));
   x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/reflect/Method","invoke","(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;",false));x.add(new TypeInsnNode(Opcodes.CHECKCAST,"java/lang/Boolean"));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/Boolean","booleanValue","()Z",false));x.add(new FieldInsnNode(Opcodes.PUTFIELD,"net/neoforged/fml/loading/moddiscovery/ModClassVisitor","ut$publisher","Z"));m.instructions.insertBefore(n,x);count++;
  }
  if(count!=1)throw new IllegalStateException("expected one file scanner accept "+count);ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);return w.toByteArray();
 }
 public static byte[] patchRefmapOwner(byte[] bytes){
  ClassNode c=new ClassNode();new ClassReader(bytes).accept(c,0);if(!c.name.equals("org/spongepowered/asm/mixin/refmap/RemappingReferenceMapper"))throw new IllegalStateException("wrong refmap");int count=0;
  for(MethodNode m:c.methods)for(AbstractInsnNode n:m.instructions.toArray())if(n instanceof LdcInsnNode value&&"net/irisshaders/iris/mixin/gui/MixinForgeGui".equals(value.cst))throw new IllegalStateException("refmap already patched");
  for(MethodNode m:c.methods)if((m.name.equals("remap")&&m.desc.equals("(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"))||(m.name.equals("remapWithContext")&&m.desc.equals("(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;")))for(AbstractInsnNode n:m.instructions.toArray())if(n.getOpcode()==Opcodes.ARETURN){
   // Only this publisher mixin has a ForgeGui owner in either refmap. The
   // class argument is #1 for remap and #2 for remapWithContext.
   LabelNode end=new LabelNode();InsnList x=new InsnList();x.add(new LdcInsnNode("net/irisshaders/iris/mixin/gui/MixinForgeGui"));x.add(new VarInsnNode(Opcodes.ALOAD,m.name.equals("remap")?1:2));x.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"java/lang/String","valueOf","(Ljava/lang/Object;)Ljava/lang/String;",false));x.add(new IntInsnNode(Opcodes.BIPUSH,'.'));x.add(new IntInsnNode(Opcodes.BIPUSH,'/'));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/String","replace","(CC)Ljava/lang/String;",false));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/String","equals","(Ljava/lang/Object;)Z",false));x.add(new JumpInsnNode(Opcodes.IFEQ,end));
   x.add(new LdcInsnNode("net/minecraftforge/client/gui/overlay/ForgeGui"));x.add(new LdcInsnNode("net/neoforged/neoforge/client/gui/overlay/ExtendedGui"));x.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/lang/String","replace","(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;",false));x.add(end);x.add(new FrameNode(Opcodes.F_SAME1,0,null,1,new Object[]{"java/lang/String"}));m.instructions.insertBefore(n,x);count++;
  }
  if(count!=2)throw new IllegalStateException("refmap returns "+count);ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(w);return w.toByteArray();
 }
 private static int makePublic(int flags,boolean removeFinal){return (flags & ~(Opcodes.ACC_PRIVATE|Opcodes.ACC_PROTECTED|(removeFinal?Opcodes.ACC_FINAL:0)))|Opcodes.ACC_PUBLIC;}
 public static byte[] patchAccess(byte[] bytes,List<String[]> rules){
  ClassNode c=new ClassNode();new ClassReader(bytes).accept(c,0);
  for(String[] rule:rules){boolean removeFinal=rule[0].equals("public-f");if(!rule[0].equals("public")&&!removeFinal)throw new IllegalStateException("unsupported rule");String member=rule[2];int found=0;
   if(member.equals("-")){c.access=makePublic(c.access,removeFinal);found=1;}
   else if(member.contains("(")){int i=member.indexOf('(');for(MethodNode m:c.methods)if(m.name.equals(member.substring(0,i))&&m.desc.equals(member.substring(i))){m.access=makePublic(m.access,removeFinal);found++;}}
   else for(FieldNode f:c.fields)if(f.name.equals(member)){f.access=makePublic(f.access,removeFinal);found++;}
   if(found!=1)throw new IllegalStateException("access anchor "+c.name+" "+member+" "+found);
  }
  ClassWriter w=new ClassWriter(0);c.accept(w);return w.toByteArray();
 }
 public static void premain(String bootstrapJar,Instrumentation inst)throws Exception {
  Map<String,List<String[]>> access=new HashMap<>();for(String line:java.nio.file.Files.readAllLines(java.nio.file.Path.of(System.getProperty("ut.zenkai.access")))){String[] r=line.split(" ");if(r.length!=3)throw new IllegalStateException("invalid access rule");access.computeIfAbsent(r[1],k->new ArrayList<>()).add(r);}
  inst.appendToBootstrapClassLoaderSearch(new JarFile(bootstrapJar));Class<?> helper=Class.forName("ZenkaiMixinBridge",true,null);Module helperModule=helper.getModule();
  inst.addTransformer(new ClassFileTransformer(){
   @Override public byte[] transform(Module module,ClassLoader loader,String name,Class<?> redef,ProtectionDomain domain,byte[] bytes){
    if(name==null)return null;
    try {
    if("net/minecraft/client/Minecraft".equals(name)){verifyRuntimeSource(module,domain,"minecraft");return null;}
    if("net/neoforged/neoforge/common/NeoForge".equals(name)){verifyRuntimeSource(module,domain,"neoforge");return null;}
    if(access.containsKey(name)){System.err.println("UT_ZENKAI_ACCESS "+name);return patchAccess(bytes,access.get(name));}
    if("org/spongepowered/asm/mixin/refmap/RemappingReferenceMapper".equals(name)){System.err.println("UT_ZENKAI_REFMAP_OWNER_BRIDGE active");return patchRefmapOwner(bytes);}
    if("net/neoforged/fml/loading/moddiscovery/ModClassVisitor".equals(name)){System.err.println("UT_ZENKAI_SCANNER_BRIDGE active");return patchScanner(bytes);}
    if("net/neoforged/fml/loading/moddiscovery/Scanner".equals(name)){inst.redefineModule(module,Set.of(helperModule),Map.of(),Map.of(),Set.of(),Map.of());return patchFileScanner(bytes);}
    if("org/spongepowered/asm/launch/MixinLaunchPluginLegacy".equals(name)){
     inst.redefineModule(module,Set.of(helperModule),Map.of(),Map.of(),Set.of(),Map.of());System.err.println("UT_ZENKAI_PROVIDER_BRIDGE active");return patchProvider(bytes);
    }
    if(!name.startsWith("net/irisshaders/"))return null;
    if(!publisherSource(module,domain))return null;
    return ZenkaiMixinBridge.remap(name,bytes);
    } catch (Throwable failure) {
     // The instrumentation API ignores exceptions from transformers. Returning
     // invalid class bytes instead makes definition of this target class fail.
     System.err.println("UT_ZENKAI_TRANSFORM_FAILED " + name);
     failure.printStackTrace(System.err);
     return new byte[]{0, 0, 0, 0};
    }
   }
  });
 }
}
