#!/usr/bin/env python3
"""Reproduce a narrow, private NeoForge 1.20.2 tooltip experiment."""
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
    'loader': '17cf47ab6ec3221d6268d013290eda37953d9c9affeec54a15e046c66455de9c',
    'optifine': 'f3b3e8daa679410d9fafb4908acbb8155d992013d840099cc2c1d28607ad78e4',
    'asm': '3c6fac2424db3d4a853b669f4e3d1d9c3c552235e19a319673f887083c2303a1',
    'asm_tree': 'c43ecf17b539c777e15da7b5b86553b377e2d39a683de6285567d5283888e7ef',
}
GUI = 'optifineoforge/patched/net/minecraft/client/gui/GuiGraphics.class'
REFLECTOR = 'srg/net/optifine/reflect/Reflector.class'
CLASS_HASHES = {
    'gui-in': '38cb93fe5b5d92066b757080aefcdc52fc06f352e2c4b529c4c8f452892e1981',
    'gui-out': 'c578c810268856b8c2f88ae92cf9fa58cbcbbcebe33d3572773dc394397c429e',
    'reflector-in': '26d72a5fb8e3f95d6576809c4afbc4b2cd0040aa62dd1d524a10c71a733cccec',
    'reflector-mid': 'd692d35d2e5b4512ecc31373a3f0fbef0d53ce0bf6edc2ce8caf628f50d324b3',
    'reflector-out': 'fdc0adf2eca334e469a69aee5853d13c64dfc2b81fe6f105066961013ed33a4e',
}


def sha(data):
    return hashlib.sha256(data).hexdigest()


def read_class(archive, entry, key):
    with zipfile.ZipFile(archive) as source:
        if source.namelist().count(entry) != 1:
            raise ValueError('Expected exactly one ' + entry)
        data = source.read(entry)
    if sha(data) != CLASS_HASHES[key]:
        raise ValueError('Unexpected class: ' + key)
    return data


def repack(source_path, entry, data, output_path):
    with zipfile.ZipFile(source_path) as source, zipfile.ZipFile(output_path, 'x') as result:
        for info in source.infolist():
            result.writestr(info, data if info.filename == entry else source.read(info.filename))
    with zipfile.ZipFile(source_path) as source, zipfile.ZipFile(output_path) as result:
        if source.namelist() != result.namelist():
            raise ValueError('Archive entries changed')
        changed = [name for name in source.namelist() if source.read(name) != result.read(name)]
        if changed != [entry]:
            raise ValueError('Unexpected archive changes: ' + repr(changed))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    for name in ('loader', 'optifine', 'asm', 'asm-tree', 'java-home', 'output-dir'):
        parser.add_argument('--' + name, required=True, type=Path)
    args = parser.parse_args()
    inputs = {}
    for key, expected in EXPECTED.items():
        path = getattr(args, key).expanduser().resolve(strict=True)
        if not path.is_file() or sha(path.read_bytes()) != expected:
            raise ValueError('Unexpected ' + key + ' input')
        inputs[key] = path
    home = args.java_home.expanduser().resolve(strict=True)
    java, javac = (home / 'bin' / name for name in ('java', 'javac'))
    version = subprocess.run([str(java), '-version'], capture_output=True, text=True, check=True).stderr
    if not re.search(r'version "17(?:[.\"]|$)', version):
        raise ValueError('Java 17 JDK required')
    gui = read_class(inputs['loader'], GUI, 'gui-in')
    reflector = read_class(inputs['optifine'], REFLECTOR, 'reflector-in')
    output = args.output_dir.expanduser().resolve()
    output.mkdir(parents=True, exist_ok=False)
    with tempfile.TemporaryDirectory(prefix='tooltip-build-', dir=output) as directory:
        temp = Path(directory)
        cp = ':'.join(map(str, (inputs['asm'], inputs['asm_tree'], temp)))
        sources = [HERE / ('RepairTooltip' + suffix + '.java') for suffix in ('Cancellation', 'Reflector', 'BackgroundLookup')]
        subprocess.run([str(javac), '-Xlint:all', '-Werror', '-cp', cp, '-d', str(temp), *map(str, sources)], check=True)
        def transform(class_name, data, expected):
            src, dst = temp / 'input.class', temp / 'output.class'
            src.write_bytes(data)
            subprocess.run([str(java), '-cp', cp, class_name, str(src), str(dst)], check=True)
            result = dst.read_bytes()
            if sha(result) != CLASS_HASHES[expected]:
                raise ValueError('Unexpected output: ' + expected)
            return result
        gui = transform('RepairTooltipCancellation', gui, 'gui-out')
        reflector = transform('RepairTooltipReflector', reflector, 'reflector-mid')
        reflector = transform('RepairTooltipBackgroundLookup', reflector, 'reflector-out')
        loader_out, optifine_out = output / 'private-tooltip-loader.jar', output / 'private-tooltip-optifine.jar'
        repack(inputs['loader'], GUI, gui, loader_out)
        repack(inputs['optifine'], REFLECTOR, reflector, optifine_out)
    record = {'status': 'private diagnostic; not a public compatibility installer',
              'target': 'Minecraft 1.20.2 / NeoForge 20.2.93',
              'inputs': {key: {'path': str(path), 'sha256': EXPECTED[key]} for key, path in inputs.items()},
              'class_sha256': CLASS_HASHES,
              'outputs': {str(path): sha(path.read_bytes()) for path in (loader_out, optifine_out)}}
    (output / 'preparation.json').write_text(json.dumps(record, indent=2) + '\n', encoding='utf-8')
    print(output / 'preparation.json')


if __name__ == '__main__':
    main()
