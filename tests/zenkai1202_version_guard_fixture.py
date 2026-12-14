#!/usr/bin/env python3
"""Check experimental runtime version guards against explicit versioned JARs."""
import argparse
import json
from pathlib import Path
import subprocess
import tempfile
import zipfile


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('prepared', type=Path)
    parser.add_argument('--java-home', type=Path, required=True)
    parser.add_argument('--minecraft-jar', type=Path, required=True)
    parser.add_argument('--neoforge-jar', type=Path, required=True)
    args = parser.parse_args()
    with tempfile.TemporaryDirectory(prefix='zenkai-version-') as directory:
        root = Path(directory)
        source = root / 'net/minecraft/SharedConstants.java'
        source.parent.mkdir(parents=True)
        source.write_text('''package net.minecraft; public class SharedConstants {
          public static final String VERSION_STRING="1.20.3";
          public static final int WORLD_VERSION=3578, RELEASE_NETWORK_PROTOCOL_VERSION=764;
        }''', encoding='utf-8')
        subprocess.run([str(args.java_home / 'bin/javac'), '-d', str(root), str(source)], check=True)
        bad_minecraft = root / 'wrong-minecraft.jar'
        with zipfile.ZipFile(bad_minecraft, 'w') as jar:
            jar.write(root / 'net/minecraft/SharedConstants.class', 'net/minecraft/SharedConstants.class')
        bad_neo = root / 'wrong-neoforge.jar'
        manifest = ('Manifest-Version: 1.0\n\n'
                    'Name: net/neoforged/neoforge/versions/neoform/\n'
                    'Specification-Version: 1.20.2\n'
                    'Implementation-Version: 1.20.2-20231019.002635\n\n'
                    'Name: net/neoforged/neoforge/internal/versions/neoforge/\n'
                    'Implementation-Version: 20.2.92\n\n')
        with zipfile.ZipFile(bad_neo, 'w') as jar:
            jar.writestr('META-INF/MANIFEST.MF', manifest)
        check = root / 'VersionCheck.java'
        check.write_text('''import java.nio.file.Path;
          public class VersionCheck {
            public static void main(String[] args) {
              ZenkaiBridgeAgent.verifyMinecraftVersion(Path.of(args[0]));
              ZenkaiBridgeAgent.verifyNeoForgeVersion(Path.of(args[1]));
              try { ZenkaiBridgeAgent.verifyMinecraftVersion(Path.of(args[2])); throw new AssertionError("wrong Minecraft accepted"); }
              catch (IllegalStateException expected) { System.out.println("wrong Minecraft rejected"); }
              try { ZenkaiBridgeAgent.verifyNeoForgeVersion(Path.of(args[3])); throw new AssertionError("wrong NeoForge accepted"); }
              catch (IllegalStateException expected) { System.out.println("wrong NeoForge rejected"); }
              System.out.println("pinned versions accepted");
            }
          }''', encoding='utf-8')
        agent = args.prepared / 'ZenkaiBridgeAgent.jar'
        subprocess.run([str(args.java_home / 'bin/javac'), '-cp', str(agent), '-d', str(root), str(check)], check=True)
        subprocess.run([str(args.java_home / 'bin/java'), '-Xverify:all', '-cp', str(root) + ':' + str(agent),
                        'VersionCheck', str(args.minecraft_jar), str(args.neoforge_jar),
                        str(bad_minecraft), str(bad_neo)], check=True)
        fake = root / 'net/minecraft/client/Minecraft.java'
        fake.parent.mkdir(parents=True)
        fake.write_text('package net.minecraft.client; public class Minecraft {}', encoding='utf-8')
        main_source = root / 'GuardedLoad.java'
        main_source.write_text('''public class GuardedLoad {
          public static void main(String[] args) throws Exception {
            try { Class.forName("net.minecraft.client.Minecraft"); throw new AssertionError("unnamed game accepted"); }
            catch (ClassFormatError expected) { System.out.println("unnamed game rejected"); }
          }
        }''', encoding='utf-8')
        subprocess.run([str(args.java_home / 'bin/javac'), '-d', str(root), str(fake), str(main_source)], check=True)
        record = json.loads((args.prepared / 'preparation.json').read_text())
        subprocess.run([str(args.java_home / 'bin/java'), *record['jvm_arguments'],
                        '-cp', str(root), 'GuardedLoad'], check=True)


if __name__ == '__main__':
    main()
