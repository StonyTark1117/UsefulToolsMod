#!/usr/bin/env python3
"""Prepare the experimental Oculus 1.20.2 NeoForge bridge from verified inputs."""
import argparse
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
import zipfile

HERE = Path(__file__).resolve().parent
EXPECTED = {
    'oculus': 'e566bf7783cd66b90fdb25f87f611b7eacb1f62e0b2a1fd122d07a294ce08327',
    'mappings': 'a165bf17e26038540ae3925ce9e93d617796503c0ff47524345a2beda08bae55',
    'asm': '3c6fac2424db3d4a853b669f4e3d1d9c3c552235e19a319673f887083c2303a1',
    'asm_tree': 'c43ecf17b539c777e15da7b5b86553b377e2d39a683de6285567d5283888e7ef',
    'asm_commons': '7aefd0d5c0901701c69f7513feda765fb6be33af2ce7aa17c5781fc87657c511',
}


def digest(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()


def checked(path, key):
    path = path.expanduser().resolve(strict=True)
    if not path.is_file() or digest(path) != EXPECTED[key]:
        raise ValueError('Unexpected ' + key + ' input: ' + str(path))
    return path


def mappings(path):
    owners = None
    rows = []
    names = {}
    for line in path.read_text(encoding='utf-8').splitlines():
        if not line.startswith('\t'):
            parts = line.split()
            owners = parts[0] if len(parts) == 2 and parts[0] != 'tsrg2' else None
            continue
        if owners is None or line.startswith('\t\t'):
            continue
        parts = line.strip().split()
        if len(parts) == 3 and parts[0].startswith('m_'):
            old, descriptor, new = parts
            row = f'MD: {owners}/{old} {descriptor} {owners}/{new} {descriptor}'
        elif len(parts) == 2 and parts[0].startswith('f_'):
            old, new = parts
            row = f'FD: {owners}/{old} {owners}/{new}'
        else:
            continue
        if old in names and names[old] != new:
            raise ValueError('Ambiguous SRG name: ' + old)
        names[old] = new
        rows.append((old, row))
    if names.get('m_135841_') != 'isValidPath' or names.get('m_166618_') != 'getId':
        raise ValueError('Mappings do not match the pinned target')
    return rows, names


def main():
    p = argparse.ArgumentParser(description=__doc__)
    for name in ('oculus', 'mappings', 'asm', 'asm-tree', 'asm-commons', 'output'):
        p.add_argument('--' + name, type=Path, required=True)
    p.add_argument('--java-home', type=Path, required=True, help='Java 17 JDK')
    a = p.parse_args()
    inputs = {key: checked(getattr(a, key), key) for key in EXPECTED}
    java_home = a.java_home.expanduser().resolve(strict=True)
    java, javac, jar = (java_home / 'bin' / name for name in ('java', 'javac', 'jar'))
    version = subprocess.run([str(java), '-version'], check=True, capture_output=True, text=True).stderr
    if not re.search(r'version "17(?:[.\"]|$)', version):
        raise ValueError('Java 17 JDK required: ' + version.splitlines()[0])
    rows, names = mappings(inputs['mappings'])
    with zipfile.ZipFile(inputs['oculus']) as source:
        classes = sorted(name[:-6] for name in source.namelist()
                         if name.startswith('net/irisshaders/') and name.endswith('.class'))
        if len(classes) != len(set(classes)) or not classes:
            raise ValueError('Unexpected publisher class set')
        class_hashes = {name: hashlib.sha256(source.read(name + '.class')).hexdigest()
                        for name in classes}
        refs = [name for name in source.namelist() if name.endswith('refmap.json')]
        if set(refs) != {'oculus-mixins-refmap.json', 'sodiumCompatibility-oculus-mixins-refmap.json'}:
            raise ValueError('Unexpected publisher refmap set')
        needed = set()
        for name in refs:
            needed.update(re.findall(r'\b[fm]_\d+_', source.read(name).decode('utf-8')))
        missing = needed - names.keys()
        if missing:
            raise ValueError('Unmapped publisher refmap names: ' + ', '.join(sorted(missing)))
        access_lines = source.read('META-INF/accesstransformer.cfg').decode('utf-8').splitlines()
    access = []
    for line in access_lines:
        parts = line.split()
        if len(parts) not in (2, 3) or parts[0] not in ('public', 'public-f'):
            raise ValueError('Unsupported access rule: ' + line)
        member = parts[2] if len(parts) == 3 else '-'
        old, sep, desc = member.partition('(')
        if re.fullmatch(r'[fm]_\d+_', old) and old not in names:
            raise ValueError('Unmapped access rule: ' + old)
        access.append(' '.join((parts[0], parts[1].replace('.', '/'),
                                names.get(old, old) + ('(' + desc if sep else ''))))
    output = a.output.expanduser().resolve()
    output.mkdir(parents=True, exist_ok=False)
    all_map = output / 'srg-to-official.srg'
    ref_map = output / 'oculus-refmaps.srg'
    access_map = output / 'access-rules.txt'
    class_map = output / 'oculus-classes.txt'
    class_hash_map = output / 'oculus-class-sha256.txt'
    all_map.write_text(''.join(row + '\n' for _, row in rows), encoding='utf-8')
    ref_map.write_text(''.join(row + '\n' for name, row in rows if name in needed), encoding='utf-8')
    access_map.write_text(''.join(row + '\n' for row in access), encoding='utf-8')
    class_map.write_text(''.join(name + '\n' for name in classes), encoding='utf-8')
    class_hash_map.write_text(''.join(name + ' ' + class_hashes[name] + '\n' for name in classes), encoding='utf-8')
    with tempfile.TemporaryDirectory(prefix='bridge-build-', dir=output) as temp:
        temp = Path(temp)
        cp = ':'.join(map(str, (inputs['asm'], inputs['asm_commons'], inputs['asm_tree'], temp)))
        sources = [HERE / (name + '.java') for name in ('ZenkaiBridgeAgent', 'ZenkaiMixinBridge', 'ShadeBundle')]
        subprocess.run([str(javac), '-Xlint:all', '-Werror', '-cp', cp, '-d', str(temp), *map(str, sources)], check=True)
        for name, prefix, premain in (
                ('ZenkaiMixinBridge', 'utzenkaiboot/shaded/asm/', '-'),
                ('ZenkaiBridgeAgent', 'utzenkaiagent/shaded/asm/', 'ZenkaiBridgeAgent')):
            raw = temp / (name + '-raw.jar')
            subprocess.run([str(jar), 'cf', str(raw), '-C', str(temp), name + '.class',
                            '-C', str(temp), name + '$1.class'], check=True)
            subprocess.run([str(java), '-cp', cp, 'ShadeBundle', str(raw), str(inputs['asm']),
                            str(inputs['asm_commons']), str(inputs['asm_tree']), str(output / (name + '.jar')),
                            prefix, premain], check=True)
    flags = [
        '-javaagent:' + str(output / 'ZenkaiBridgeAgent.jar') + '=' + str(output / 'ZenkaiMixinBridge.jar'),
        '-Dmixin.env.remapRefMap=true',
        '-Dmixin.env.refMapRemappingFile=' + str(ref_map),
        '-Dut.zenkai.mapping=' + str(all_map),
        '-Dut.zenkai.access=' + str(access_map),
        '-Dut.zenkai.classes=' + str(class_map),
        '-Dut.zenkai.classHashes=' + str(class_hash_map),
    ]
    record = {'status': 'experimental; not a full compatibility certification',
              'target': 'Minecraft 1.20.2 / NeoForge 20.2.93',
              'inputs': {key: {'path': str(path), 'sha256': EXPECTED[key]} for key, path in inputs.items()},
              'refmaps': refs, 'mapped_refmap_names': len(needed), 'access_rules': len(access),
              'publisher_classes': len(classes),
              'jvm_arguments': flags,
              'outputs': {path.name: digest(path) for path in output.iterdir() if path.is_file()}}
    (output / 'preparation.json').write_text(json.dumps(record, indent=2) + '\n', encoding='utf-8')
    print(output / 'preparation.json')


if __name__ == '__main__':
    main()
