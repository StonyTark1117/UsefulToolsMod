#!/usr/bin/env python3
"""Reproduce the tested private NeoForge 1.20.2 nameplate experiment.

This is a narrow transformation of a specific previously derived loader. It is
not a builder for the publisher release or a public compatibility installer.
"""
import argparse
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
import zipfile

HERE = Path(__file__).resolve().parent
ENTRY = 'optifineoforge/patched/net/minecraft/client/renderer/entity/EntityRenderer.class'
EXPECTED = {
    'loader': '9d70447a4d03970fa7b02e8d485b9af3dda8f0f47dab2daf3270feb209b915b3',
    'asm': '3c6fac2424db3d4a853b669f4e3d1d9c3c552235e19a319673f887083c2303a1',
    'asm_tree': 'c43ecf17b539c777e15da7b5b86553b377e2d39a683de6285567d5283888e7ef',
}
INPUT_CLASS = 'e4601402ebf7c7668d4c56d97b7b6c2c21d11b7021b838d5d1f8d590693e14ae'
EVENT_CLASS = '34e8cca0c9f1be939e6be3174ee7d22a36a0f31a4ed9efbac94f715dfce7a075'
OUTPUT_CLASS = 'ac443dfcd598e6fc64344eb2867fb685884cc755c3f9aa18384ce79f4f2e379f'


def digest(path):
    h = hashlib.sha256()
    with path.open('rb') as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b''):
            h.update(chunk)
    return h.hexdigest()


def checked(path, key):
    path = path.expanduser().resolve(strict=True)
    if not path.is_file() or digest(path) != EXPECTED[key]:
        raise ValueError('Unexpected ' + key + ' input: ' + str(path))
    return path


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    for name in ('loader', 'asm', 'asm-tree', 'java-home', 'output-dir'):
        parser.add_argument('--' + name, type=Path, required=True)
    args = parser.parse_args()
    inputs = {key: checked(getattr(args, key), key) for key in EXPECTED}
    java_home = args.java_home.expanduser().resolve(strict=True)
    java, javac = (java_home / 'bin' / name for name in ('java', 'javac'))
    version = subprocess.run([str(java), '-version'], capture_output=True, text=True, check=True).stderr
    if not re.search(r'version "17(?:[.\"]|$)', version):
        raise ValueError('Java 17 JDK required')
    with zipfile.ZipFile(inputs['loader']) as source:
        if source.namelist().count(ENTRY) != 1:
            raise ValueError('Expected exactly one target class')
        original = source.read(ENTRY)
    if hashlib.sha256(original).hexdigest() != INPUT_CLASS:
        raise ValueError('Unexpected target class')
    output = args.output_dir.expanduser().resolve()
    output.mkdir(parents=True, exist_ok=False)
    with tempfile.TemporaryDirectory(prefix='nameplate-build-', dir=output) as directory:
        temporary = Path(directory)
        original_path, event_path, final_path = (temporary / name for name in ('original.class', 'event.class', 'final.class'))
        original_path.write_bytes(original)
        cp = ':'.join(map(str, (inputs['asm'], inputs['asm_tree'], temporary)))
        sources = [HERE / 'ComposeNativeNameEvent.java', HERE / 'ComposeNativeNameDistance.java']
        subprocess.run([str(javac), '-Xlint:all', '-Werror', '-cp', cp, '-d', str(temporary), *map(str, sources)], check=True)
        subprocess.run([str(java), '-cp', cp, 'ComposeNativeNameEvent', str(original_path), str(event_path)], check=True)
        if digest(event_path) != EVENT_CLASS:
            raise ValueError('Unexpected event transformation output')
        subprocess.run([str(java), '-cp', cp, 'ComposeNativeNameDistance', str(event_path), str(final_path)], check=True)
        if digest(final_path) != OUTPUT_CLASS:
            raise ValueError('Unexpected distance transformation output')
        artifact = output / 'private-nameplate-candidate.jar'
        with zipfile.ZipFile(inputs['loader']) as source, zipfile.ZipFile(artifact, 'x') as result:
            for info in source.infolist():
                result.writestr(info, final_path.read_bytes() if info.filename == ENTRY else source.read(info.filename))
        with zipfile.ZipFile(inputs['loader']) as source, zipfile.ZipFile(artifact) as result:
            if source.namelist() != result.namelist():
                raise ValueError('Archive entry order or names changed')
            changed = [name for name in source.namelist() if source.read(name) != result.read(name)]
            if changed != [ENTRY]:
                raise ValueError('Unexpected archive changes: ' + repr(changed))
    record = {'status': 'private experiment; not a public compatibility installer',
              'target': 'Minecraft 1.20.2 / NeoForge 20.2.93',
              'inputs': {key: {'path': str(path), 'sha256': EXPECTED[key]} for key, path in inputs.items()},
              'entry': ENTRY, 'input_class_sha256': INPUT_CLASS, 'event_class_sha256': EVENT_CLASS,
              'output_class_sha256': OUTPUT_CLASS, 'artifact': str(artifact), 'artifact_sha256': digest(artifact)}
    (output / 'preparation.json').write_text(json.dumps(record, indent=2) + '\n', encoding='utf-8')
    print(output / 'preparation.json')


if __name__ == '__main__':
    main()
