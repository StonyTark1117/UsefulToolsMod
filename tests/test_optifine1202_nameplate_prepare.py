"""Input protection for the private 1.20.2 nameplate reproducer."""
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest


SCRIPT = Path(__file__).resolve().parents[1] / 'scripts/optifine1202-nameplate/prepare.py'


class NameplatePreparationTests(unittest.TestCase):
    def test_wrong_loader_is_rejected_before_creating_output(self):
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            loader, asm, tree = (root / name for name in ('loader.jar', 'asm.jar', 'tree.jar'))
            for path in (loader, asm, tree):
                path.write_bytes(b'not the pinned input')
            output = root / 'output'
            result = subprocess.run([sys.executable, str(SCRIPT), '--loader', str(loader),
                                     '--asm', str(asm), '--asm-tree', str(tree),
                                     '--java-home', str(root), '--output-dir', str(output)],
                                    text=True, capture_output=True)
            self.assertNotEqual(result.returncode, 0)
            self.assertIn('Unexpected loader input', result.stderr)
            self.assertFalse(output.exists())
            self.assertEqual(loader.read_bytes(), b'not the pinned input')


if __name__ == '__main__':
    unittest.main()
