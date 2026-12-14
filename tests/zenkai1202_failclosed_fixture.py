#!/usr/bin/env python3
"""Exercise the experimental agent's failure paths against synthetic classes.

Pass a directory produced by scripts/zenkai1202-bridge/prepare.py and a Java 17
JDK. This is an isolated JVM test, not a Minecraft compatibility test.
"""
import argparse
import json
from pathlib import Path
import subprocess
import tempfile


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('prepared', type=Path)
    parser.add_argument('--java-home', type=Path, required=True)
    args = parser.parse_args()
    record = json.loads((args.prepared / 'preparation.json').read_text())
    with tempfile.TemporaryDirectory(prefix='zenkai-failclosed-') as directory:
        root = Path(directory)
        sources = {
            'net/neoforged/fml/loading/moddiscovery/ModClassVisitor.java':
                'package net.neoforged.fml.loading.moddiscovery; public class ModClassVisitor {}',
            'net/minecraftforge/registries/ForgeRegistries.java':
                'package net.minecraftforge.registries; public class ForgeRegistries { public static Object OTHER; }',
            'net/irisshaders/BadRegistry.java':
                'package net.irisshaders; public class BadRegistry { Object value = net.minecraftforge.registries.ForgeRegistries.OTHER; }',
            'net/irisshaders/Unrelated.java':
                'package net.irisshaders; public class Unrelated { Object value = net.minecraftforge.registries.ForgeRegistries.OTHER; }',
            'Main.java': '''public class Main {
                public static void main(String[] args) throws Exception {
                    for (int i = 0; i < args.length - 1; i++) {
                        String name = args[i];
                        try { Class.forName(name); throw new AssertionError("unexpected load: " + name); }
                        catch (ClassFormatError expected) { System.out.println("rejected " + name); }
                    }
                    byte[] bytes = Main.class.getClassLoader().getResourceAsStream("net/irisshaders/BadRegistry.class").readAllBytes();
                    try {
                        Class.forName("ZenkaiMixinBridge", true, null).getMethod("remap", String.class, byte[].class)
                            .invoke(null, "net/irisshaders/BadRegistry", bytes);
                        throw new AssertionError("unexpected registry transformation success");
                    } catch (java.lang.reflect.InvocationTargetException expected) {
                        if (!(expected.getCause() instanceof IllegalStateException)) throw expected;
                        System.out.println("rejected registry transformation");
                    }
                    Class<?> helper = Class.forName("ZenkaiMixinBridge", true, null);
                    java.lang.reflect.Method provider = helper.getMethod("remapProvider", String.class, byte[].class);
                    try (java.util.zip.ZipFile jar = new java.util.zip.ZipFile(System.getProperty("ut.zenkai.fixturePublisher"))) {
                        byte[] original = jar.getInputStream(jar.getEntry("net/irisshaders/iris/Iris.class")).readAllBytes();
                        java.nio.file.Path entry = java.nio.file.Files.createDirectories(java.nio.file.Path.of(args[1], "net/irisshaders/iris")).resolve("Iris.class");
                        java.nio.file.Files.write(entry, original);
                        java.lang.reflect.Method scanner = helper.getMethod("publisherIrisAnnotation", java.nio.file.Path.class, java.nio.file.Path.class);
                        java.nio.file.Path publisher = java.nio.file.Path.of(System.getProperty("ut.zenkai.fixturePublisher"));
                        if (!(Boolean) scanner.invoke(null, entry, publisher)) throw new AssertionError("publisher annotation rejected");
                        if ((Boolean) scanner.invoke(null, entry, java.nio.file.Path.of(args[1], "other.jar"))) throw new AssertionError("wrong archive accepted");
                        byte[] transformed = (byte[]) provider.invoke(null, "net.irisshaders.iris.Iris", original);
                        byte[] expected = (byte[]) helper.getMethod("remap", String.class, byte[].class)
                            .invoke(null, "net/irisshaders/iris/Iris", original);
                        if (!java.util.Arrays.equals(transformed, expected)) throw new AssertionError("publisher mapping mismatch");
                        original[original.length - 1] ^= 1;
                        java.nio.file.Files.write(entry, original);
                        if ((Boolean) scanner.invoke(null, entry, publisher)) throw new AssertionError("wrong class accepted");
                        System.out.println("scanner source verified");
                        try { provider.invoke(null, "net.irisshaders.iris.Iris", original); throw new AssertionError("changed provider bytes accepted"); }
                        catch (java.lang.reflect.InvocationTargetException failure) {
                            if (!(failure.getCause() instanceof IllegalStateException)) throw failure;
                            System.out.println("provider bytes verified");
                        }
                    }
                    System.out.println("unrelated " + Class.forName("net.irisshaders.BadRegistry").getName());
                    System.out.println("unrelated " + Class.forName("net.minecraftforge.registries.ForgeRegistries").getName());
                    System.out.println("unrelated " + Class.forName("net.irisshaders.Unrelated").getName());
                }
            }''',
        }
        paths = []
        for name, content in sources.items():
            path = root / name
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(content, encoding='utf-8')
            paths.append(str(path))
        subprocess.run([str(args.java_home / 'bin/javac'), '-d', str(root), *paths], check=True)
        targets = ['net.neoforged.fml.loading.moddiscovery.ModClassVisitor']
        flags = record['jvm_arguments'][:]
        flags.append('-Dut.zenkai.fixturePublisher=' + record['inputs']['oculus']['path'])
        for index, flag in enumerate(flags):
            if flag.startswith('-Dut.zenkai.classes='):
                classes = root / 'classes.txt'
                classes.write_text(Path(flag.split('=', 1)[1]).read_text() + 'net/irisshaders/BadRegistry\n')
                flags[index] = '-Dut.zenkai.classes=' + str(classes)
                break
        else:
            raise SystemExit('Prepared bridge has no publisher-class list')
        (root / 'other.jar').write_bytes(b'not the publisher')
        run = subprocess.run([str(args.java_home / 'bin/java'), *flags,
                              '-cp', str(root), 'Main', *targets, str(root)], capture_output=True, text=True)
        print(run.stdout, end='')
        print(run.stderr, end='')
        if run.returncode or any('rejected ' + name not in run.stdout for name in targets):
            raise SystemExit('Expected transformation failures did not reject both classes')
        if any('UT_ZENKAI_TRANSFORM_FAILED ' + name.replace('.', '/') not in run.stderr for name in targets):
            raise SystemExit('Missing transformation failure diagnostic')
        if 'rejected registry transformation' not in run.stdout or 'unrelated net.irisshaders.BadRegistry' not in run.stdout:
            raise SystemExit('Registry rejection or unnamed-module control failed')
        if 'provider bytes verified' not in run.stdout:
            raise SystemExit('Publisher byte verification did not run')
        if 'scanner source verified' not in run.stdout:
            raise SystemExit('Scanner source verification did not run')
        if 'unrelated net.minecraftforge.registries.ForgeRegistries' not in run.stdout:
            raise SystemExit('Unrelated class failed to load')
        if 'unrelated net.irisshaders.Unrelated' not in run.stdout:
            raise SystemExit('Unrelated class in publisher namespace failed to load')

        bad_manifest = root / 'bad-manifest.txt'
        manifest_flag = next(flag for flag in flags if flag.startswith('-Dut.zenkai.classHashes='))
        bad_manifest.write_bytes(Path(manifest_flag.split('=', 1)[1]).read_bytes() + b'changed\n')
        check_manifest = root / 'ManifestCheck.java'
        check_manifest.write_text('''public class ManifestCheck {
          public static void main(String[] args) throws Exception {
            try { Class.forName("ZenkaiMixinBridge"); throw new AssertionError("changed manifest accepted"); }
            catch (ExceptionInInitializerError expected) { System.out.println("changed manifest rejected"); }
          }
        }''', encoding='utf-8')
        subprocess.run([str(args.java_home / 'bin/javac'), '-d', str(root), str(check_manifest)], check=True)
        helper = args.prepared / 'ZenkaiMixinBridge.jar'
        properties = [flag for flag in flags if flag.startswith(('-Dut.zenkai.mapping=', '-Dut.zenkai.classes='))]
        subprocess.run([str(args.java_home / 'bin/java'), *properties, '-Dut.zenkai.classHashes=' + str(bad_manifest),
                        '-cp', str(root) + ':' + str(helper), 'ManifestCheck'], check=True)

        module_source = root / 'module-src'
        (module_source / 'marker').mkdir(parents=True)
        (module_source / 'module-info.java').write_text('module oculus { exports marker; }\n')
        (module_source / 'marker/A.java').write_text('package marker; public class A { public A() {} }\n')
        module_dir = root / 'modules/oculus'
        subprocess.run([str(args.java_home / 'bin/javac'), '-Xlint:all', '-Werror', '-d', str(module_dir),
                        str(module_source / 'module-info.java'), str(module_source / 'marker/A.java')], check=True)
        check = root / 'SourceCheck.java'
        check.write_text('''import java.lang.module.*; import java.net.*; import java.nio.file.*;
            import java.security.*; import java.security.cert.Certificate; import java.util.*;
            public class SourceCheck {
              static ProtectionDomain domain(Path p) throws Exception {
                URL url = new URL(null, "union:" + p.toUri().getRawPath() + "%23174!/",
                  new URLStreamHandler() { protected URLConnection openConnection(URL x) { throw new UnsupportedOperationException(); } });
                return new ProtectionDomain(new CodeSource(url, (Certificate[]) null), null);
              }
              public static void main(String[] args) throws Exception {
                ModuleFinder f = ModuleFinder.of(Path.of(args[0]));
                Configuration c = ModuleLayer.boot().configuration().resolve(f, ModuleFinder.of(), Set.of("oculus"));
                Module m = ModuleLayer.boot().defineModulesWithOneLoader(c, ClassLoader.getSystemClassLoader()).findModule("oculus").orElseThrow();
                if (!ZenkaiBridgeAgent.publisherSource(m, domain(Path.of(args[1])))) throw new AssertionError("publisher rejected");
                try { ZenkaiBridgeAgent.publisherSource(m, domain(Path.of(args[0]))); throw new AssertionError("wrong source accepted"); }
                catch (IllegalStateException expected) { System.out.println("wrong source rejected"); }
                if (ZenkaiBridgeAgent.publisherSource(SourceCheck.class.getModule(), domain(Path.of(args[1])))) throw new AssertionError("unnamed module accepted");
                System.out.println("publisher source and unnamed module checked");
              }
            }''', encoding='utf-8')
        agent = args.prepared / 'ZenkaiBridgeAgent.jar'
        subprocess.run([str(args.java_home / 'bin/javac'), '-Xlint:all', '-Werror', '-cp', str(agent),
                        '-d', str(root), str(check)], check=True)
        subprocess.run([str(args.java_home / 'bin/java'), '-cp', str(root) + ':' + str(agent), 'SourceCheck',
                        str(module_dir), record['inputs']['oculus']['path']], check=True)


if __name__ == '__main__':
    main()
