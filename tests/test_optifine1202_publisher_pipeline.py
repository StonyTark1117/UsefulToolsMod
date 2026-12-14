import runpy
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
SCRIPT = ROOT / 'scripts/optifine1202-publisher-pipeline/prepare.py'


class PublisherInputGateTest(unittest.TestCase):
    def test_unexpected_input_is_rejected_before_creating_output(self):
        names = runpy.run_path(str(SCRIPT))['INPUTS']
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            fake = root / 'wrong.jar'
            fake.write_bytes(b'not a publisher input')
            output = root / 'output'
            args = [sys.executable, str(SCRIPT)]
            for name in names:
                args += ['--' + name.replace('_', '-'), str(fake)]
            args += ['--java-home', str(root), '--output-dir', str(output)]
            result = subprocess.run(args, capture_output=True, text=True)
            self.assertNotEqual(result.returncode, 0)
            self.assertIn('Unexpected publisher input', result.stderr)
            self.assertFalse(output.exists())


if __name__ == '__main__':
    unittest.main()
