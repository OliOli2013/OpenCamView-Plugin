"""Check the exact IPK and DEB served by installer.sh without installing them."""
from email.parser import BytesParser
import hashlib
import io
import json
from pathlib import Path
import shutil
import subprocess
import tarfile
import unittest

from OpenCamView import VERSION


ROOT = Path(__file__).resolve().parents[1]
PACKAGE = "enigma2-plugin-extensions-opencamview"
DEST = "usr/lib/enigma2/python/Plugins/Extensions/OpenCamView/"


def files_in(package, member):
    raw = subprocess.check_output(["ar", "p", str(package), member])
    files = {}
    with tarfile.open(fileobj=io.BytesIO(raw), mode="r:gz") as archive:
        for info in archive:
            if info.isdir():
                continue
            name = info.name[2:] if info.name.startswith("./") else info.name
            if not info.isfile() or name in files:
                raise ValueError("Unexpected archive member: " + name)
            files[name] = archive.extractfile(info).read()
    return files


class Packages(unittest.TestCase):
    def test_installer_and_manifest_follow_source_version(self):
        manifest = json.loads((ROOT / "version.json").read_text(encoding="utf-8"))
        self.assertEqual(manifest["version"], VERSION)
        installer = (ROOT / "installer.sh").read_text(encoding="utf-8").splitlines()
        self.assertIn("VERSION=" + VERSION, installer)
        self.assertIn("NAME=" + PACKAGE, installer)

    @unittest.skipUnless(shutil.which("ar"), "binutils required to inspect IPK and DEB")
    def test_both_packages_match_source_and_checksums(self):
        folder = ROOT / "packages"
        checksums = (folder / "SHA256SUMS").read_text(encoding="ascii").splitlines()
        source = ROOT / "OpenCamView"
        expected = {DEST + p.name: p.read_bytes() for p in source.glob("*.py")}
        expected[DEST + "plugin.png"] = (source / "plugin.png").read_bytes()
        for kind in ("ipk", "deb"):
            with self.subTest(kind=kind):
                package = folder / f"{PACKAGE}_{VERSION}_all.{kind}"
                digest = hashlib.sha256(package.read_bytes()).hexdigest()
                self.assertIn(f"{digest}  {package.name}", checksums)
                metadata = files_in(package, "control.tar.gz")
                self.assertEqual(set(metadata), {"control"})
                fields = BytesParser().parsebytes(metadata["control"])
                self.assertEqual(fields["Package"], PACKAGE)
                self.assertEqual(fields["Version"], VERSION)
                self.assertEqual(fields["Architecture"], "all")
                payload = files_in(package, "data.tar.gz")
                self.assertEqual(set(payload), set(expected))
                for name, content in expected.items():
                    self.assertTrue(payload[name] == content, f"Out of date: {name}")
