#!/usr/bin/env python3
"""Check the experimental refmap transform in a separate Java 17 JVM."""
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
    with tempfile.TemporaryDirectory(prefix='zenkai-refmap-') as directory:
        root = Path(directory)
        mapper = root / 'org/spongepowered/asm/mixin/refmap/RemappingReferenceMapper.java'
        mapper.parent.mkdir(parents=True)
        mapper.write_text('''package org.spongepowered.asm.mixin.refmap;
          public class RemappingReferenceMapper {
            public String remap(String mixin, String value) { return value; }
            public String remapWithContext(String context, String mixin, String value) { return value; }
          }''', encoding='utf-8')
        main_source = root / 'Main.java'
        main_source.write_text('''import org.spongepowered.asm.mixin.refmap.RemappingReferenceMapper;
          public class Main {
            public static void main(String[] args) {
              RemappingReferenceMapper mapper = new RemappingReferenceMapper();
              String old = "Lnet/minecraftforge/client/gui/overlay/ForgeGui;render";
              String corrected = "Lnet/neoforged/neoforge/client/gui/overlay/ExtendedGui;render";
              for (String name : new String[]{"net/irisshaders/iris/mixin/gui/MixinForgeGui",
                  "net.irisshaders.iris.mixin.gui.MixinForgeGui", "another/Mod", null}) {
                String expected = name != null && name.replace('.', '/').equals(
                    "net/irisshaders/iris/mixin/gui/MixinForgeGui") ? corrected : old;
                if (!expected.equals(mapper.remap(name, old)) ||
                    !expected.equals(mapper.remapWithContext("named", name, old)))
                  throw new AssertionError("wrong refmap for " + name);
                System.out.println("verified " + name);
              }
            }
          }''', encoding='utf-8')
        subprocess.run([str(args.java_home / 'bin/javac'), '-d', str(root), str(mapper), str(main_source)], check=True)
        subprocess.run([str(args.java_home / 'bin/java'), *record['jvm_arguments'],
                        '-cp', str(root), 'Main'], check=True)


if __name__ == '__main__':
    main()
