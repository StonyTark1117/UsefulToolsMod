"""Focused checks for the experimental publisher-bridge input gate."""
import importlib.util
from pathlib import Path
import tempfile
import unittest


SOURCE = Path(__file__).resolve().parents[1] / 'scripts/zenkai1202-bridge/prepare.py'
SPEC = importlib.util.spec_from_file_location('zenkai1202_prepare', SOURCE)
PREPARE = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(PREPARE)


class BridgePreparationTests(unittest.TestCase):
    def test_mapping_parser_translates_fields_and_methods(self):
        with tempfile.TemporaryDirectory() as directory:
            mapping = Path(directory) / 'mapping.tsrg'
            mapping.write_text(
                'tsrg2 left right\n'
                'net/minecraft/resources/ResourceLocation net/minecraft/resources/ResourceLocation\n'
                '\tm_135841_ (Ljava/lang/String;)Z isValidPath\n'
                '\tf_123_ SOME_FIELD\n'
                'com/mojang/blaze3d/shaders/Program com/mojang/blaze3d/shaders/Program\n'
                '\tm_166618_ ()I getId\n', encoding='utf-8')
            rows, names = PREPARE.mappings(mapping)
            self.assertEqual(names['m_135841_'], 'isValidPath')
            self.assertEqual(names['f_123_'], 'SOME_FIELD')
            self.assertIn(('m_166618_',
                           'MD: com/mojang/blaze3d/shaders/Program/m_166618_ ()I '
                           'com/mojang/blaze3d/shaders/Program/getId ()I'), rows)

    def test_mapping_parser_rejects_ambiguous_names(self):
        with tempfile.TemporaryDirectory() as directory:
            mapping = Path(directory) / 'mapping.tsrg'
            mapping.write_text('tsrg2 left right\na a\n\tm_7_ ()V first\n'
                               'b b\n\tm_7_ ()V second\n', encoding='utf-8')
            with self.assertRaisesRegex(ValueError, 'Ambiguous SRG name'):
                PREPARE.mappings(mapping)

    def test_wrong_publisher_bytes_are_rejected(self):
        with tempfile.TemporaryDirectory() as directory:
            jar = Path(directory) / 'oculus.jar'
            jar.write_bytes(b'not the publisher jar')
            with self.assertRaisesRegex(ValueError, 'Unexpected oculus input'):
                PREPARE.checked(jar, 'oculus')


if __name__ == '__main__':
    unittest.main()
