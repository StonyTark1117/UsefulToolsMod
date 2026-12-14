#!/usr/bin/env python3
"""Reproduce publisher OptiFine payload, remapping, and plan stages.

The outputs require further adaptation; they are not an installable stack.
"""
import argparse
import hashlib
import json
import re
import subprocess
import tempfile
from pathlib import Path
from zipfile import ZIP_DEFLATED, ZipFile

INPUTS = {
    'publisher': 'af2b48b335072c8f8add0de5e17a1587cbb29ae5a7c0f591c67f42905d204198',
    'client': 'fa1a19be56a506426308abbc1cad85f299a7fc6dae4335559351ba0246713fda',
    'optifine': '6b2293a6eeed777f56620154369b660d2632303660f85a0577ffac1443738223',
    'asm': 'ed825d10ab1399c8c0cb669e688cf0c8c82629b4c8399b58352b68e92ca10fcb',
    'asm_tree': '3dfb0d5b6a106cd40b5b250e39935fbf2f927f4477546a5369a3ac609cf0506b',
    'asm_commons': '6d0abefb7cbf972ea16edb37ec14835372505063a45f976ab7ea889ed9497895',
    'asm_analysis': 'dede75a21306b65974ecd8f87114ff6970f09fb794157a4ca09ab25c888c2bfc',
    'asm_util': '1bb99d091fba2597dc6d51193e9bbcf0d8447e7ed96bd8f0198b18152f09655c',
    'srg_mapping': 'f107ebaac9d11914c5763be487a11103f17a76390693041235491ff8d3d1d49f',
    'neo_mapping': '38ecee33acad4dc464af354af8d38dfa866b2e25a1b2c76e7fe91d19f637b587',
    'game_donor': '2c999aa7b435aababa854da7c3e039ee1eb10f20024d9a40e28f55da6e82f510',
    'neo_donor': '14738ecbf2b5322536c78c0a1de678ba457b3244a891f31efb5bac89eadee172',
    'neo_client': 'f3490c884ea442e5581ef2305f17c2a1bfa469d2a3c70a5b54b4853e84a9af45',
}
FIXED_CLASSES = {
    'optifine/OptiFineJar.class': ('32e70cb71d2a5ee97958c2df5d1be6a6b3ef1a14c333510cb7c492d1fdf9bdda',
                                    '9d840f03c24f319165735d0ce96009e15d68762ca8c7e9bb1f368288e24a9110'),
    'optifine/OptiFineTransformationService.class': ('430f6132b8bb053a3144140222591597aadb0e4bcb0454f9ba57cc6b4f79f60d',
                                                       '1353cf3f984ec730b55ef632fa6686da6d5e64a7a30a4eb4ea40d1f0ffec0442'),
}


def digest(path):
    h = hashlib.sha256()
    with path.open('rb') as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b''):
            h.update(chunk)
    return h.hexdigest()


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    for name in INPUTS:
        parser.add_argument('--' + name.replace('_', '-'), type=Path, required=True)
    parser.add_argument('--java-home', type=Path, required=True)
    parser.add_argument('--output-dir', type=Path, required=True)
    args = parser.parse_args()
    paths = {}
    for name, expected in INPUTS.items():
        path = getattr(args, name).expanduser().resolve(strict=True)
        if not path.is_file() or digest(path) != expected:
            raise ValueError('Unexpected ' + name + ' input')
        paths[name] = path
    java_home = args.java_home.expanduser().resolve(strict=True)
    java = java_home / 'bin' / 'java'
    version = subprocess.run([str(java), '-version'], text=True, capture_output=True, check=True).stderr
    if not re.search(r'version "17(?:[.\"]|$)', version):
        raise ValueError('Java 17 required')
    output = args.output_dir.expanduser().resolve()
    output.mkdir(parents=True, exist_ok=False)
    classpath = ':'.join(str(paths[n]) for n in ('publisher', 'asm', 'asm_tree', 'asm_commons', 'asm_analysis', 'asm_util'))
    prefix = [str(java), '-Xmx2G', '-cp', classpath]
    commands = [
        prefix + ['kynarain.cn.optifineoforge.optifine.OptifinePipeline', str(paths['client']), str(paths['optifine']), str(output)],
        prefix + ['kynarain.cn.optifineoforge.optifine.SrgRemap', str(paths['srg_mapping']), str(paths['neo_mapping']),
                  str(output / 'optifine-patched.jar'), str(output / 'optifine-published-remapped.jar'),
                  str(paths['game_donor']), str(paths['neo_donor'])],
        prefix + ['kynarain.cn.optifineoforge.optifine.MemberRestorePlan', str(output / 'optifine-published-remapped.jar'),
                  str(paths['game_donor']), str(output / 'member-restores-published.txt'), str(output / 'donors-published')],
        prefix + ['kynarain.cn.optifineoforge.optifine.HierarchyPlan', str(output / 'optifine-published-remapped.jar'),
                  str(output / 'reparents-published.txt'), str(paths['game_donor']), str(paths['neo_donor'])],
    ]
    for command, name in zip(commands, ('pipeline.log', 'remap.log', 'member.log', 'hierarchy.log')):
        with (output / name).open('x', encoding='utf-8') as log:
            subprocess.run(command, stdout=log, stderr=subprocess.STDOUT, check=True, timeout=180)
    artifacts = {}
    for name in ('optifine-classpath.jar', 'optifine-patched.jar', 'optifine-published-remapped.jar'):
        path = output / name
        with ZipFile(path) as archive:
            if not archive.namelist() or archive.testzip() is not None:
                raise ValueError('Invalid output archive: ' + name)
        artifacts[name] = digest(path)
    for name in ('member-restores-published.txt', 'reparents-published.txt'):
        artifacts[name] = digest(output / name)
    donors = output / 'donors-published'
    donor_hashes = {str(path.relative_to(donors)): digest(path) for path in sorted(donors.rglob('*.class'))}
    if (len(donor_hashes) != 77 or
            artifacts['member-restores-published.txt'] != '22068cab8395499d534b762aff02ed8c4068379c12371a01a26ec2ddfe0f1f92' or
            artifacts['reparents-published.txt'] != '07bb1d34266740b2bac3bbe56dc28af4817e0938ed65700315c863fa696fc035'):
        raise ValueError('Unexpected publisher plans or donor count')
    loader = output / 'publisher-derived-loader-intermediate.jar'
    with ZipFile(paths['publisher']) as publisher, ZipFile(output / 'optifine-published-remapped.jar') as remapped, \
            ZipFile(loader, 'x', compression=ZIP_DEFLATED) as assembled:
        names = publisher.namelist()
        if len(names) != len(set(names)):
            raise ValueError('Duplicate publisher archive entry')
        for info in publisher.infolist():
            if not info.is_dir():
                assembled.writestr(info, publisher.read(info.filename))
        game_classes = [name for name in remapped.namelist()
                        if name.endswith('.class') and name.startswith(('srg/net/minecraft/', 'srg/com/mojang/blaze3d/'))]
        if len(game_classes) != 423 or len(set(game_classes)) != 423:
            raise ValueError('Unexpected patched game class set')
        for name in game_classes:
            assembled.writestr('optifineoforge/patched/' + name[4:], remapped.read(name))
        assembled.writestr('optifineoforge/patched-index.txt', ''.join(name[4:-6] + '\n' for name in game_classes))
        assembled.writestr('optifineoforge/member-restores.txt', (output / 'member-restores-published.txt').read_bytes())
        assembled.writestr('optifineoforge/reparent.txt', (output / 'reparents-published.txt').read_bytes())
        for name in donor_hashes:
            assembled.writestr('optifineoforge/donors/' + name, (donors / name).read_bytes())
    artifacts[loader.name] = digest(loader)
    runtime = output / 'publisher-derived-runtime-intermediate.jar'
    with ZipFile(output / 'optifine-published-remapped.jar') as remapped, ZipFile(paths['optifine']) as original:
        runtime_entries = {}
        for name in remapped.namelist():
            if name.endswith('/') or name.startswith('notch/'):
                continue
            stripped = name[4:] if name.startswith('srg/') else name
            if stripped.endswith('.class') and stripped.startswith(('net/minecraft/', 'com/mojang/')):
                continue
            if stripped.startswith(('optifine/Installer', 'optifine/Differ')):
                continue
            destination = 'srg/' + stripped if stripped.startswith('net/optifine/') and stripped.endswith('.class') else stripped
            if destination in runtime_entries:
                raise ValueError('Duplicate runtime entry: ' + destination)
            runtime_entries[destination] = remapped.read(name)
        for name in original.namelist():
            if name == 'optifine/Patcher.class' or name.startswith(('optifine/json/', 'optifine/xdelta/')):
                if not name.endswith('/'):
                    runtime_entries[name] = original.read(name)
        with ZipFile(runtime, 'x', compression=ZIP_DEFLATED) as assembled:
            for name, data in sorted(runtime_entries.items()):
                assembled.writestr(name, data)
    artifacts[runtime.name] = digest(runtime)
    fixed_runtime = output / 'publisher-fixed-runtime-intermediate.jar'
    with tempfile.TemporaryDirectory(prefix='publisher-fixer-', dir=output) as tmp_name:
        tmp = Path(tmp_name)
        source_dir = Path(__file__).resolve().parent
        source = source_dir / 'ApplyPublishedOptifineFixer.java'
        aliases = source_dir / 'aliases-face-data.properties'
        if digest(aliases) != 'a7e27d9ee1009867d23045e5c9ad88f5abec8814c9b6d5be629887e2c71ed385':
            raise ValueError('Unexpected native alias plan')
        subprocess.run([str(java_home / 'bin' / 'javac'), '-Xlint:all', '-Werror', '-cp', classpath,
                        '-d', str(tmp), str(source), str(source_dir / 'NativeApiAlias.java'),
                        str(source_dir / 'NativeFieldRelocation.java'),
                        str(source_dir / 'OptifineNativeGuiInheritance.java'),
                        str(source_dir / 'RemapDispatcherAndData.java'),
                        str(source_dir / 'RemapPartEntity.java'),
                        str(source_dir / 'ComposeNativeEntityCallbacks.java'),
                        str(source_dir / 'RestoreNativeAddEntity.java'),
                        str(source_dir / 'RepairNativeFluidRenderer.java'),
                        str(source_dir / 'ComposeNativeScreenOverlay.java'),
                        str(source_dir / 'ComposeNativeLivingEvents.java'),
                        str(source_dir / 'FixNativeOutlineUniforms.java'),
                        str(source_dir / 'RestoreAfterNativeOutline.java'),
                        str(source_dir / 'RestoreAfterEntityPostChain.java'),
                        str(source_dir / 'RespectInactiveMacros.java'),
                        str(source_dir / 'RestoreNativeSpriteMetadata.java'),
                        str(source_dir / 'RepairEntityReflector.java'), str(source_dir / 'RepairRenderStageReflector.java'),
                        str(source_dir.parent / 'optifine1202-nameplate' / 'ComposeNativeNameEvent.java'),
                        str(source_dir.parent / 'optifine1202-nameplate' / 'ComposeNativeNameDistance.java'),
                        str(source_dir.parent / 'optifine1202-tooltip' / 'RepairTooltipCancellation.java'),
                        str(source_dir.parent / 'optifine1202-tooltip' / 'RepairTooltipReflector.java'),
                        str(source_dir.parent / 'optifine1202-tooltip' / 'RepairTooltipBackgroundLookup.java')], check=True, timeout=180)
        fixed = {}
        with ZipFile(runtime) as archive, (output / 'fixer.log').open('x', encoding='utf-8') as log:
            for name, (expected_input, expected_output) in FIXED_CLASSES.items():
                data = archive.read(name)
                if hashlib.sha256(data).hexdigest() != expected_input:
                    raise ValueError('Unexpected fixer input: ' + name)
                input_class, output_class = tmp / 'input.class', tmp / 'output.class'
                input_class.write_bytes(data)
                subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), 'ApplyPublishedOptifineFixer',
                                name, str(input_class), str(output_class)], stdout=log, stderr=subprocess.STDOUT,
                               check=True, timeout=180)
                fixed[name] = output_class.read_bytes()
                if hashlib.sha256(fixed[name]).hexdigest() != expected_output:
                    raise ValueError('Unexpected fixer output: ' + name)
        with ZipFile(runtime) as archive, ZipFile(fixed_runtime, 'x', compression=ZIP_DEFLATED) as assembled:
            for info in archive.infolist():
                assembled.writestr(info, fixed.get(info.filename, archive.read(info.filename)))
        artifacts[fixed_runtime.name] = digest(fixed_runtime)
        for source_archive, name in ((loader, 'publisher-alias-loader-intermediate.jar'),
                                     (fixed_runtime, 'publisher-alias-runtime-intermediate.jar')):
            destination = output / name
            with (output / (name + '.log')).open('x', encoding='utf-8') as log:
                subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), 'NativeApiAlias', str(aliases),
                                str(source_archive), str(destination)], stdout=log, stderr=subprocess.STDOUT,
                               check=True, timeout=180)
            artifacts[name] = digest(destination)
        keep_plan = source_dir / 'keep-runtime.txt'
        if digest(keep_plan) != '993e027f7bd5bac6be24661d304d5ae949ab712eeaea86a3967a4e8a81259de9':
            raise ValueError('Unexpected keep-runtime plan')
        alias_loader = output / 'publisher-alias-loader-intermediate.jar'
        keep_loader = output / 'publisher-keep-loader-intermediate.jar'
        with ZipFile(alias_loader) as original, ZipFile(keep_loader, 'x', compression=ZIP_DEFLATED) as assembled:
            if 'optifineoforge/keep-runtime.txt' in original.namelist():
                raise ValueError('Keep-runtime plan already present')
            for info in original.infolist():
                assembled.writestr(info, original.read(info.filename))
            assembled.writestr('optifineoforge/keep-runtime.txt', keep_plan.read_bytes())
        artifacts[keep_loader.name] = digest(keep_loader)
        frustum = 'optifineoforge/patched/net/minecraft/client/renderer/culling/Frustum.class'
        with ZipFile(keep_loader) as archive:
            if hashlib.sha256(archive.read(frustum)).hexdigest() != 'b4b0887594d92fdf84b863288cf3d8191a853ec75afad725f390031bf5441094':
                raise ValueError('Unexpected Frustum relocation input')
        field_loader = output / 'publisher-field-loader-intermediate.jar'
        with (output / 'field-relocation.log').open('x', encoding='utf-8') as log:
            subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), 'NativeFieldRelocation',
                            str(keep_loader), str(field_loader)], stdout=log, stderr=subprocess.STDOUT,
                           check=True, timeout=180)
        with ZipFile(keep_loader) as original, ZipFile(field_loader) as result:
            if original.namelist() != result.namelist():
                raise ValueError('Field relocation changed archive entries')
            changed = [name for name in original.namelist() if original.read(name) != result.read(name)]
            if changed != [frustum] or hashlib.sha256(result.read(frustum)).hexdigest() != '9b7db09494f31bfec627dbc8b59c79b06317e10ec13e0a28d85f47e2f17b2a65':
                raise ValueError('Unexpected field relocation output')
        artifacts[field_loader.name] = digest(field_loader)
        donor_entry = 'optifineoforge/donors/net/minecraft/client/gui/screens/VideoSettingsScreen.class'
        parent_entry = 'srg/net/optifine/gui/GuiScreenOF.class'
        plan_entry = 'optifineoforge/member-restores.txt'
        plan_row = b'M net/minecraft/client/gui/screens/VideoSettingsScreen mouseClicked (DDI)Z\n'
        with ZipFile(field_loader) as archive, ZipFile(output / 'publisher-alias-runtime-intermediate.jar') as parent_archive:
            donor_data, parent_data, plan_data = archive.read(donor_entry), parent_archive.read(parent_entry), archive.read(plan_entry)
        if (hashlib.sha256(donor_data).hexdigest() != '8abce029e3e4a446be98772fc4cc273e5fd3bbfb0525b550db1e7f20fd28e2af' or
                hashlib.sha256(parent_data).hexdigest() != 'f76a93869df3d3de6ea54a925e0c7866c653baea7e66f97684acc7f13fb4bdc2' or
                plan_data.count(plan_row) != 1):
            raise ValueError('Unexpected video screen inheritance inputs')
        donor_file, parent_file, fixed_donor = tmp / 'donor.class', tmp / 'parent.class', tmp / 'fixed-donor.class'
        donor_file.write_bytes(donor_data)
        parent_file.write_bytes(parent_data)
        subprocess.run([str(java), '-cp', classpath + ':' + str(tmp),
                        'com.stonytark.usefultoolsmod.spectralqa.OptifineNativeGuiInheritance',
                        str(donor_file), str(parent_file), str(fixed_donor)], check=True, timeout=180)
        if digest(fixed_donor) != '3cffc55d00d34f532f5dc00dbc2fa50accb47380074568e980b25ca4868f20d1':
            raise ValueError('Unexpected video screen donor output')
        gui_loader = output / 'publisher-gui-loader-intermediate.jar'
        with ZipFile(field_loader) as original, ZipFile(gui_loader, 'x', compression=ZIP_DEFLATED) as result:
            for info in original.infolist():
                data = original.read(info.filename)
                if info.filename == donor_entry:
                    data = fixed_donor.read_bytes()
                elif info.filename == plan_entry:
                    data = plan_data.replace(plan_row, b'')
                result.writestr(info, data)
        with ZipFile(field_loader) as original, ZipFile(gui_loader) as result:
            if original.namelist() != result.namelist():
                raise ValueError('GUI adaptation changed archive entries')
            changed = {name for name in original.namelist() if original.read(name) != result.read(name)}
            if changed != {donor_entry, plan_entry}:
                raise ValueError('Unexpected GUI adaptation changes')
        artifacts[gui_loader.name] = digest(gui_loader)
        block_entity = 'optifineoforge/patched/net/minecraft/world/level/block/entity/BlockEntity.class'
        with ZipFile(gui_loader) as archive:
            block_data = archive.read(block_entity)
        if hashlib.sha256(block_data).hexdigest() != 'bcaef00487929054b3f53f5f9c224a0b7143345a36e25680f8a69aa530c449eb':
            raise ValueError('Unexpected BlockEntity data adaptation input')
        block_input, block_output = tmp / 'block-input.class', tmp / 'block-output.class'
        block_input.write_bytes(block_data)
        subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), 'RemapDispatcherAndData',
                        str(block_input), str(block_output)], check=True, timeout=180)
        if digest(block_output) != '866c7e7f3d7cb5c221c01892baa74fcb6572ae494f585daa612cdd2c4e16dbcf':
            raise ValueError('Unexpected BlockEntity data adaptation output')
        data_loader = output / 'publisher-native-data-loader-intermediate.jar'
        with ZipFile(gui_loader) as original, ZipFile(data_loader, 'x', compression=ZIP_DEFLATED) as result:
            for info in original.infolist():
                result.writestr(info, block_output.read_bytes() if info.filename == block_entity else original.read(info.filename))
        with ZipFile(gui_loader) as original, ZipFile(data_loader) as result:
            if original.namelist() != result.namelist() or [name for name in original.namelist()
                    if original.read(name) != result.read(name)] != [block_entity]:
                raise ValueError('Unexpected BlockEntity archive changes')
        artifacts[data_loader.name] = digest(data_loader)
        callbacks = 'optifineoforge/patched/net/minecraft/client/multiplayer/ClientLevel$EntityCallbacks.class'
        with ZipFile(data_loader) as archive:
            callbacks_data = archive.read(callbacks)
        if hashlib.sha256(callbacks_data).hexdigest() != '43066f0d4a3f70919371d356bdf9b5df9bf234c8d29158a00ba1243e3d985cc9':
            raise ValueError('Unexpected multipart adaptation input')
        callback_input, callback_output = tmp / 'callback-input.class', tmp / 'callback-output.class'
        callback_input.write_bytes(callbacks_data)
        subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), 'RemapPartEntity',
                        str(callback_input), str(callback_output)], check=True, timeout=180)
        if digest(callback_output) != '7a7d14f6e5cca38fa0112420c6864c3dd77d8a544056cef87cf13b6b46afae73':
            raise ValueError('Unexpected multipart adaptation output')
        multipart_loader = output / 'publisher-multipart-loader-intermediate.jar'
        with ZipFile(data_loader) as original, ZipFile(multipart_loader, 'x', compression=ZIP_DEFLATED) as result:
            for info in original.infolist():
                result.writestr(info, callback_output.read_bytes() if info.filename == callbacks else original.read(info.filename))
        with ZipFile(data_loader) as original, ZipFile(multipart_loader) as result:
            if original.namelist() != result.namelist() or [name for name in original.namelist()
                    if original.read(name) != result.read(name)] != [callbacks]:
                raise ValueError('Unexpected multipart archive changes')
        artifacts[multipart_loader.name] = digest(multipart_loader)
        def compose_native(source_archive, entry, native_entry, native_hash, input_hash, output_hash, helper, output_name):
            with ZipFile(source_archive) as archive, ZipFile(paths['neo_client']) as native:
                current, donor = archive.read(entry), native.read(native_entry)
            if hashlib.sha256(current).hexdigest() != input_hash or hashlib.sha256(donor).hexdigest() != native_hash:
                raise ValueError('Unexpected native lifecycle input: ' + entry)
            input_file, donor_file, result_file = tmp / 'lifecycle-input.class', tmp / 'lifecycle-native.class', tmp / 'lifecycle-output.class'
            input_file.write_bytes(current)
            donor_file.write_bytes(donor)
            subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), helper, str(input_file),
                            str(donor_file), str(result_file)], check=True, timeout=180)
            if digest(result_file) != output_hash:
                raise ValueError('Unexpected native lifecycle output: ' + entry)
            destination = output / output_name
            with ZipFile(source_archive) as archive, ZipFile(destination, 'x', compression=ZIP_DEFLATED) as result:
                for info in archive.infolist():
                    result.writestr(info, result_file.read_bytes() if info.filename == entry else archive.read(info.filename))
            with ZipFile(source_archive) as archive, ZipFile(destination) as result:
                if archive.namelist() != result.namelist() or [name for name in archive.namelist()
                        if archive.read(name) != result.read(name)] != [entry]:
                    raise ValueError('Unexpected lifecycle archive changes: ' + entry)
            artifacts[output_name] = digest(destination)
            return destination
        callback_loader = compose_native(multipart_loader, callbacks,
            'net/minecraft/client/multiplayer/ClientLevel$EntityCallbacks.class',
            '29a870fdb259ea7f209922070d30b78f06aa690c1af3dc07b3849ed889ad3008',
            '7a7d14f6e5cca38fa0112420c6864c3dd77d8a544056cef87cf13b6b46afae73',
            '6b6a586fc60cfb1a6a603aacc288a76f907e575f589e19b8d79e8adc9aac694d',
            'ComposeNativeEntityCallbacks', 'publisher-callback-loader-intermediate.jar')
        lifecycle_loader = compose_native(callback_loader, 'optifineoforge/patched/net/minecraft/client/multiplayer/ClientLevel.class',
            'net/minecraft/client/multiplayer/ClientLevel.class',
            '5b123eaf46db3b125a9580030fc92f79f85055aeda0c740f9359c19274298aa9',
            'c178ab7fa70f24e14e45f6614aeeddc4e4aec44e8e78a5ddbda716960d8ab76a',
            '28c54f6c68339f8587bacdc63c689b3de3e08779fb043119d704bfe5492d9e85',
            'RestoreNativeAddEntity', 'publisher-lifecycle-loader-intermediate.jar')
        fluid_entry = 'optifineoforge/patched/net/minecraft/client/renderer/block/LiquidBlockRenderer.class'
        with ZipFile(lifecycle_loader) as archive:
            fluid_data = archive.read(fluid_entry)
        if hashlib.sha256(fluid_data).hexdigest() != 'b4527757ae504651ddfa398d33ea3a85f99aa48bed1e5351fb6a4db91e09d665':
            raise ValueError('Unexpected fluid renderer input')
        fluid_input, fluid_output = tmp / 'fluid-input.class', tmp / 'fluid-output.class'
        fluid_input.write_bytes(fluid_data)
        subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), 'RepairNativeFluidRenderer',
                        str(fluid_input), str(fluid_output)], check=True, timeout=180)
        if digest(fluid_output) != '6d1f2eab9e8730bfaced386e8fd7afe23241c773e0e0f09990a277e67eacc15a':
            raise ValueError('Unexpected fluid renderer output')
        fluid_loader = output / 'publisher-fluid-loader-intermediate.jar'
        with ZipFile(lifecycle_loader) as original, ZipFile(fluid_loader, 'x', compression=ZIP_DEFLATED) as result:
            for info in original.infolist():
                result.writestr(info, fluid_output.read_bytes() if info.filename == fluid_entry else original.read(info.filename))
        with ZipFile(lifecycle_loader) as original, ZipFile(fluid_loader) as result:
            if original.namelist() != result.namelist() or [name for name in original.namelist()
                    if original.read(name) != result.read(name)] != [fluid_entry]:
                raise ValueError('Unexpected fluid renderer archive changes')
        artifacts[fluid_loader.name] = digest(fluid_loader)
        overlay_loader = compose_native(fluid_loader, 'optifineoforge/patched/net/minecraft/client/renderer/ScreenEffectRenderer.class',
            'net/minecraft/client/renderer/ScreenEffectRenderer.class',
            'fedaf9d848aa7178e0190ad0efe270f9eb452851c524d2c33700149d8ad8f8e5',
            'cf5fba14d67de8ccdaa6ad9e99cfaf7ad40d490485ebdf011341b4cd405f6a9e',
            '7fce21989fd5f36a65bf09ea14186fba89f02c41cea616a102b9d0153a850045',
            'ComposeNativeScreenOverlay', 'publisher-overlay-loader-intermediate.jar')
        living_entry = 'optifineoforge/patched/net/minecraft/client/renderer/entity/LivingEntityRenderer.class'
        with ZipFile(overlay_loader) as archive:
            living_data = archive.read(living_entry)
        if hashlib.sha256(living_data).hexdigest() != '2685bfd041d47a9d52bbf3452cb3bfcc47f1b036c44cedd75a2757b8ded5418a':
            raise ValueError('Unexpected living event input')
        living_input, living_output = tmp / 'living-input.class', tmp / 'living-output.class'
        living_input.write_bytes(living_data)
        subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), 'ComposeNativeLivingEvents',
                        str(living_input), str(living_output)], check=True, timeout=180)
        if digest(living_output) != '1701f253ec954b069684436d038a1d9881ea5ee30c57a73565ab6106feec7503':
            raise ValueError('Unexpected living event output')
        living_loader = output / 'publisher-living-loader-intermediate.jar'
        with ZipFile(overlay_loader) as original, ZipFile(living_loader, 'x', compression=ZIP_DEFLATED) as result:
            for info in original.infolist():
                result.writestr(info, living_output.read_bytes() if info.filename == living_entry else original.read(info.filename))
        with ZipFile(overlay_loader) as original, ZipFile(living_loader) as result:
            if original.namelist() != result.namelist() or [name for name in original.namelist()
                    if original.read(name) != result.read(name)] != [living_entry]:
                raise ValueError('Unexpected living event archive changes')
        artifacts[living_loader.name] = digest(living_loader)
        def transform_class(source_archive, entry, input_hash, output_hash, helper, output_name):
            with ZipFile(source_archive) as archive:
                current = archive.read(entry)
            if hashlib.sha256(current).hexdigest() != input_hash:
                raise ValueError('Unexpected rendering adaptation input: ' + entry)
            input_file, result_file = tmp / 'render-input.class', tmp / 'render-output.class'
            input_file.write_bytes(current)
            subprocess.run([str(java), '-cp', classpath + ':' + str(tmp), helper,
                            str(input_file), str(result_file)], check=True, timeout=180)
            if digest(result_file) != output_hash:
                raise ValueError('Unexpected rendering adaptation output: ' + entry)
            destination = output / output_name
            with ZipFile(source_archive) as archive, ZipFile(destination, 'x', compression=ZIP_DEFLATED) as result:
                for info in archive.infolist():
                    result.writestr(info, result_file.read_bytes() if info.filename == entry else archive.read(info.filename))
            with ZipFile(source_archive) as archive, ZipFile(destination) as result:
                if archive.namelist() != result.namelist() or [name for name in archive.namelist()
                        if archive.read(name) != result.read(name)] != [entry]:
                    raise ValueError('Unexpected rendering archive changes: ' + entry)
            artifacts[output_name] = digest(destination)
            return destination
        vertex = 'optifineoforge/patched/com/mojang/blaze3d/vertex/VertexBuffer.class'
        outline_loader = transform_class(living_loader, vertex,
            '346d77665bf758c8aebec628279b814c4c9bfebb911570f720dce1c77f92bd6d',
            '7a5b9ac7a15698476c99a908eed30dfc1c4e68ad527dc9c1cc25704e070a3e58',
            'FixNativeOutlineUniforms', 'publisher-outline-uniform-intermediate.jar')
        restored_loader = transform_class(outline_loader, vertex,
            '7a5b9ac7a15698476c99a908eed30dfc1c4e68ad527dc9c1cc25704e070a3e58',
            '72fca1144bf2b27b4d481fc2cf216ba11f24a12863592a702db14b0e17f06fd5',
            'RestoreAfterNativeOutline', 'publisher-outline-restored-intermediate.jar')
        clean_loader = transform_class(restored_loader, 'optifineoforge/patched/net/minecraft/client/renderer/LevelRenderer.class',
            'ba431b01e2ba0e260283caa8a19ee5dadf8bc348b519046e637efc06756d3569',
            '6afc4cfe356abb9e3dee31800fb392e670a5f49a4c2631aad719cf89dbfbe9e5',
            'RestoreAfterEntityPostChain', 'publisher-outline-clean-intermediate.jar')
        reflector = 'srg/net/optifine/reflect/Reflector.class'
        entity_runtime = transform_class(output / 'publisher-alias-runtime-intermediate.jar', reflector,
            'ad71ab8ffbe6fee304870a8401fb168c4a5722144a9626f5fbdefa8ec19b4dd3',
            'c4404db9434a22a905d24b25bf6d65349e615a1d0f03eebb790245434adb3832',
            'RepairEntityReflector', 'publisher-entity-runtime-intermediate.jar')
        stage_runtime = transform_class(entity_runtime, reflector,
            'c4404db9434a22a905d24b25bf6d65349e615a1d0f03eebb790245434adb3832',
            '26d72a5fb8e3f95d6576809c4afbc4b2cd0040aa62dd1d524a10c71a733cccec',
            'RepairRenderStageReflector', 'publisher-stage-runtime-intermediate.jar')
        tooltip_runtime = transform_class(stage_runtime, reflector,
            '26d72a5fb8e3f95d6576809c4afbc4b2cd0040aa62dd1d524a10c71a733cccec',
            'd692d35d2e5b4512ecc31373a3f0fbef0d53ce0bf6edc2ce8caf628f50d324b3',
            'RepairTooltipReflector', 'publisher-tooltip-runtime-intermediate.jar')
        tooltip_background_runtime = transform_class(tooltip_runtime, reflector,
            'd692d35d2e5b4512ecc31373a3f0fbef0d53ce0bf6edc2ce8caf628f50d324b3',
            'fdc0adf2eca334e469a69aee5853d13c64dfc2b81fe6f105066961013ed33a4e',
            'RepairTooltipBackgroundLookup', 'publisher-tooltip-background-runtime-intermediate.jar')
        transform_class(tooltip_background_runtime, 'srg/net/optifine/shaders/config/MacroState.class',
            '6d40b771bdc57375a858d1f790b319485dd451459949af820a6da0ec4496eb71',
            'c49de06621f58f67ce7fe218e2e2905483df18b461bd255ff27878bc3e1ea200',
            'RespectInactiveMacros', 'publisher-final-runtime-candidate.jar')
        renderer = 'optifineoforge/patched/net/minecraft/client/renderer/entity/EntityRenderer.class'
        name_event = transform_class(clean_loader, renderer,
            'e4601402ebf7c7668d4c56d97b7b6c2c21d11b7021b838d5d1f8d590693e14ae',
            '34e8cca0c9f1be939e6be3174ee7d22a36a0f31a4ed9efbac94f715dfce7a075',
            'ComposeNativeNameEvent', 'publisher-name-event-intermediate.jar')
        name_distance = transform_class(name_event, renderer,
            '34e8cca0c9f1be939e6be3174ee7d22a36a0f31a4ed9efbac94f715dfce7a075',
            'ac443dfcd598e6fc64344eb2867fb685884cc755c3f9aa18384ce79f4f2e379f',
            'ComposeNativeNameDistance', 'publisher-name-distance-intermediate.jar')
        tooltip_loader = transform_class(name_distance, 'optifineoforge/patched/net/minecraft/client/gui/GuiGraphics.class',
            '38cb93fe5b5d92066b757080aefcdc52fc06f352e2c4b529c4c8f452892e1981',
            'c578c810268856b8c2f88ae92cf9fa58cbcbbcebe33d3572773dc394397c429e',
            'RepairTooltipCancellation', 'publisher-tooltip-loader-intermediate.jar')
        transform_class(tooltip_loader, 'optifineoforge/patched/net/minecraft/client/renderer/texture/SpriteContents.class',
            '750618e1a2746ae771806e7563893cf589f27ad6c418c8e63042c002c9dcc92e',
            '0ab6e5d8cbb2115ca5fa17d7880eea26aeae8061a703e8cc9abe0a9901c8cda7',
            'RestoreNativeSpriteMetadata', 'publisher-final-loader-candidate.jar')
    record = {'status': 'partial diagnostic preparation only; not installable',
              'target': 'Minecraft 1.20.2 / NeoForge 20.2.93',
              'inputs': {key: {'path': str(path), 'sha256': INPUTS[key]} for key, path in paths.items()},
              'commands': commands, 'outputs': artifacts, 'donor_class_sha256': donor_hashes}
    (output / 'preparation.json').write_text(json.dumps(record, indent=2) + '\n', encoding='utf-8')
    print(output / 'preparation.json')


if __name__ == '__main__':
    main()
