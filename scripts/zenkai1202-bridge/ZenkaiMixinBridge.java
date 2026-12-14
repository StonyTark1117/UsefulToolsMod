import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;
/** Bootstrap helper; reads only Mixin bytecode belonging to the Oculus publisher. */
public final class ZenkaiMixinBridge {
 private static final Map<String,String> NAMES=load();
 private static final Set<String> CLASSES=loadClasses();
 private static final Map<String,String> CLASS_HASHES=loadClassHashes();
 /** Restrict the loader's annotation rewrite to the actual publisher archive. */
 public static boolean publisherIrisAnnotation(Path entry,Path archive){
  if(entry==null||archive==null||!entry.toString().replace('\\','/').endsWith("net/irisshaders/iris/Iris.class"))return false;
  try{
   if(!sha256(Files.readAllBytes(entry)).equals(CLASS_HASHES.get("net/irisshaders/iris/Iris")))return false;
   return sha256(Files.readAllBytes(archive)).equals("e566bf7783cd66b90fdb25f87f611b7eacb1f62e0b2a1fd122d07a294ce08327");
  }catch(Exception e){throw new IllegalStateException("cannot verify scanned Oculus source",e);}
 }
 private static String sha256(byte[] bytes){
  try{return HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(bytes));}
  catch(java.security.NoSuchAlgorithmException e){throw new IllegalStateException(e);}
 }
 private static Map<String,String> loadClassHashes(){
  try{
   byte[] bytes=Files.readAllBytes(Path.of(System.getProperty("ut.zenkai.classHashes")));
   if(!sha256(bytes).equals("2b018f3d102a7e7879d851da993c1d5d8950acbca7c3aba25d4f79fa4cea8255"))throw new IllegalStateException("unexpected publisher class hash manifest");
   Map<String,String> result=new HashMap<>();for(String line:new String(bytes,StandardCharsets.UTF_8).split("\\n")){
    String[] parts=line.split(" ");if(parts.length!=2||result.put(parts[0],parts[1])!=null)throw new IllegalStateException("invalid publisher class hash entry");
   }return Map.copyOf(result);
  }catch(Exception e){throw new IllegalStateException("publisher class hashes load failed",e);}
 }
 /** The Mixin reader has no module/source handle, so verify its input bytes. */
 public static byte[] remapProvider(String name,byte[] bytes){
  if(name==null||bytes==null)return bytes;String internal=name.replace('.','/');
  if(!CLASSES.contains(internal))return bytes;
  if(!sha256(bytes).equals(CLASS_HASHES.get(internal)))throw new IllegalStateException("unexpected Mixin reader bytes: "+internal);
  return remap(name,bytes);
 }
 private static Set<String> loadClasses(){
  try {
   List<String> names=Files.readAllLines(Path.of(System.getProperty("ut.zenkai.classes")),StandardCharsets.UTF_8);
   if(names.isEmpty() || names.stream().anyMatch(n -> !n.startsWith("net/irisshaders/") || n.endsWith(".class")))throw new IllegalStateException("invalid publisher class list");
   Set<String> result=Set.copyOf(names);if(result.size()!=names.size())throw new IllegalStateException("duplicate publisher class");return result;
  } catch(Exception e){throw new IllegalStateException("publisher class list load failed",e);}
 }
 private static Map<String,String> load(){
  Map<String,String> r=new HashMap<>();try{
   for(String line:Files.readAllLines(Path.of(System.getProperty("ut.zenkai.mapping")),StandardCharsets.UTF_8)){
    String[] x=line.split(" ");int i=line.startsWith("MD: ")?3:line.startsWith("FD: ")?2:-1;if(i<0||x.length<=i)continue;
    String a=x[1].substring(x[1].lastIndexOf('/')+1),b=x[i].substring(x[i].lastIndexOf('/')+1),old=r.putIfAbsent(a,b);if(old!=null&&!old.equals(b))throw new IllegalStateException("ambiguous "+a);
   }
  }catch(Exception e){throw new IllegalStateException("mapping load failed",e);}return r;
 }
 public static byte[] remap(String name,byte[] bytes){
  if(bytes==null||name==null||!CLASSES.contains(name.replace('.','/')))return bytes;
  Remapper remapper=new Remapper(){
   @Override public String map(String n){
    if(n.equals("net/minecraftforge/client/gui/overlay/ForgeGui"))return "net/neoforged/neoforge/client/gui/overlay/ExtendedGui";
    if(n.startsWith("net/minecraftforge/forgespi/"))return "net/neoforged/neoforgespi/"+n.substring("net/minecraftforge/forgespi/".length());
    if(n.startsWith("net/minecraftforge/eventbus/api/"))return "net/neoforged/bus/api/"+n.substring("net/minecraftforge/eventbus/api/".length());
    if(n.equals("net/minecraftforge/common/MinecraftForge"))return "net/neoforged/neoforge/common/NeoForge";
    if(n.startsWith("net/minecraftforge/fml/"))return "net/neoforged/fml/"+n.substring("net/minecraftforge/fml/".length());
    if(n.startsWith("net/minecraftforge/api/"))return "net/neoforged/api/"+n.substring("net/minecraftforge/api/".length());
    if(n.equals("net/minecraftforge/client/model/data/ModelData")||n.equals("net/minecraftforge/client/ChunkRenderTypeSet")||n.startsWith("net/minecraftforge/client/event/InputEvent")||n.equals("net/minecraftforge/client/event/RegisterKeyMappingsEvent")||n.startsWith("net/minecraftforge/client/ConfigScreenHandler"))return "net/neoforged/neoforge/"+n.substring("net/minecraftforge/".length());
    return n;
   }
   @Override public Object mapValue(Object value){
    if(value instanceof String s){for(String n:new String[]{"client/model/data/ModelData","client/ChunkRenderTypeSet","client/event/InputEvent","client/event/RegisterKeyMappingsEvent","client/ConfigScreenHandler"})s=s.replace("net/minecraftforge/"+n,"net/neoforged/neoforge/"+n);return s;}
    return super.mapValue(value);
   }
   @Override public String mapMethodName(String owner,String n,String desc){if(owner.equals("net/minecraft/core/Holder$Reference")&&n.equals("get")&&desc.equals("()Ljava/lang/Object;"))return "value";return NAMES.getOrDefault(n,n);}
   @Override public String mapFieldName(String owner,String n,String desc){return NAMES.getOrDefault(n,n);}
   @Override public String mapInvokeDynamicMethodName(String n,String desc){return NAMES.getOrDefault(n,n);}
  };
  ClassReader reader=new ClassReader(bytes);ClassNode c=new ClassNode();reader.accept(new ClassRemapper(c,remapper),0);int fields=0,calls=0;
  for(MethodNode method:c.methods)for(AbstractInsnNode x:method.instructions.toArray()){
   if(x instanceof FieldInsnNode f&&f.owner.equals("net/minecraftforge/registries/ForgeRegistries")){
    if(!f.name.equals("BLOCKS")||!f.desc.equals("Lnet/minecraftforge/registries/IForgeRegistry;")||f.getOpcode()!=Opcodes.GETSTATIC)throw new IllegalStateException("unexpected registry field "+f.name);
    method.instructions.set(f,new FieldInsnNode(Opcodes.GETSTATIC,"net/minecraft/core/registries/BuiltInRegistries","BLOCK","Lnet/minecraft/core/DefaultedRegistry;"));fields++;
   }
   if(x instanceof MethodInsnNode call&&call.owner.equals("net/minecraftforge/registries/IForgeRegistry")){
    if(call.name.equals("getDelegate")&&call.desc.equals("(Lnet/minecraft/resources/ResourceLocation;)Ljava/util/Optional;")){
     InsnList add=new InsnList();add.add(new FieldInsnNode(Opcodes.GETSTATIC,"net/minecraft/core/registries/Registries","BLOCK","Lnet/minecraft/resources/ResourceKey;"));add.add(new InsnNode(Opcodes.SWAP));add.add(new MethodInsnNode(Opcodes.INVOKESTATIC,"net/minecraft/resources/ResourceKey","create","(Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;",false));method.instructions.insertBefore(call,add);
     method.instructions.set(call,new MethodInsnNode(Opcodes.INVOKEINTERFACE,"net/minecraft/core/Registry","getHolder","(Lnet/minecraft/resources/ResourceKey;)Ljava/util/Optional;",true));calls++;
    }else if(call.name.equals("getDelegateOrThrow")&&call.desc.equals("(Ljava/lang/Object;)Lnet/minecraft/core/Holder$Reference;")){
     InsnList add=new InsnList();add.add(new InsnNode(Opcodes.SWAP));add.add(new InsnNode(Opcodes.DUP_X1));add.add(new InsnNode(Opcodes.SWAP));
     add.add(new MethodInsnNode(Opcodes.INVOKEINTERFACE,"net/minecraft/core/Registry","getResourceKey","(Ljava/lang/Object;)Ljava/util/Optional;",true));
     Handle bootstrap=new Handle(Opcodes.H_INVOKESTATIC,"java/lang/invoke/LambdaMetafactory","metafactory","(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;",false);
     add.add(new InvokeDynamicInsnNode("get","()Ljava/util/function/Supplier;",bootstrap,Type.getType("()Ljava/lang/Object;"),new Handle(Opcodes.H_NEWINVOKESPECIAL,"java/lang/IllegalArgumentException","<init>","()V",false),Type.getType("()Ljava/lang/IllegalArgumentException;")));
     add.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL,"java/util/Optional","orElseThrow","(Ljava/util/function/Supplier;)Ljava/lang/Object;",false));add.add(new TypeInsnNode(Opcodes.CHECKCAST,"net/minecraft/resources/ResourceKey"));method.instructions.insertBefore(call,add);
     method.instructions.set(call,new MethodInsnNode(Opcodes.INVOKEINTERFACE,"net/minecraft/core/Registry","getHolderOrThrow","(Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;",true));calls++;
    }else throw new IllegalStateException("unexpected Forge registry call "+call.name+call.desc);
   }
  }
  if(fields!=calls)throw new IllegalStateException("registry field/call mismatch "+fields+"/"+calls);
  ClassWriter writer=new ClassWriter(ClassWriter.COMPUTE_MAXS);c.accept(writer);return writer.toByteArray();
 }
}
