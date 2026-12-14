#!/usr/bin/env python3
"""Preflight and launch the three saved, private spectral test recipes."""

import argparse
import hashlib
import json
import os
from pathlib import Path
import shutil
import subprocess
import sys
from datetime import datetime, timezone
from uuid import uuid4


ROOT = Path(__file__).resolve().parents[1]
BASE = ROOT / "validation/shader-support-2.3.2/recovery/implementation/runtime-preparation"
RECIPES = {
    "1.20.2-neoforge": "1.20.2-neoforge-private-bsl-20261207",
    "26.2-forge": "26.2-forge-private-community-20261207",
    "26.1.2-forge": "26.1.2-forge-private-iris-20261207",
}
JAVA_MAJOR = {"1.20.2-neoforge": 17, "26.2-forge": 25, "26.1.2-forge": 25}
VALUE_PATHS = ("--template", "--artifact", "--artifact-provenance", "--world-source",
               "--java-path", "--gpu-virtualgl", "--probe-agent", "--shader-pack",
               "--ocr-python", "--client-mod", "--fml-config-source")


def sha256(path):
    digest = hashlib.sha256()
    with path.open("rb") as source:
        for block in iter(lambda: source.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def value_after(args, flag):
    return args[args.index(flag) + 1]


def preflight(name, recipe):
    errors = []
    args = recipe["invocation"]
    wrapper = recipe["run_wrapper"]
    old_output = value_after(args, "--output")
    if recipe.get("status") != "runnable_verified_private_candidate":
        errors.append("recipe is not a verified private candidate")
    if Path(recipe.get("worktree", "")) != ROOT:
        errors.append("recipe belongs to another worktree")
    if wrapper[:6] != ["systemd-run", "--user", "--scope", "--quiet", "-p", "MemoryMax=8G"]:
        errors.append("missing expected bounded user scope")
    if "--display" in args or "--display" in wrapper:
        errors.append("recipe contains a display override")
    if old_output not in wrapper or "--output" not in wrapper:
        errors.append("wrapper output cannot be rewritten")
    for path_string, expected in recipe["hashes"].items():
        path = Path(path_string)
        if not path.is_file() or sha256(path) != expected:
            errors.append(f"missing or changed hashed input: {path}")
    for flag in VALUE_PATHS:
        positions = [i for i, arg in enumerate(args) if arg == flag]
        for i in positions:
            path = Path(args[i + 1])
            if not path.is_absolute():
                path = ROOT / path
            if not path.exists():
                errors.append(f"missing {flag}: {path}")
    java = value_after(args, "--java-path")
    try:
        result = subprocess.run([java, "-version"], capture_output=True, text=True, timeout=10)
        version_line = (result.stderr or result.stdout).splitlines()[0]
        if result.returncode or f'"{JAVA_MAJOR[name]}.' not in version_line:
            errors.append(f"unexpected Java for {name}: {version_line}")
    except (OSError, subprocess.TimeoutExpired, IndexError) as exc:
        errors.append(f"Java check failed: {exc}")
        version_line = "unavailable"
    if shutil.which("systemd-run") is None or shutil.which("Xvfb") is None:
        errors.append("systemd-run or Xvfb is missing")
    mem_kib = 0
    for line in Path("/proc/meminfo").read_text().splitlines():
        if line.startswith("MemAvailable:"):
            mem_kib = int(line.split()[1])
            break
    if mem_kib < 10 * 1024 * 1024:
        errors.append(f"less than 10 GiB available RAM ({mem_kib // 1024} MiB)")
    state = Path.home() / ".local/state/useful-tools-runs/spectral-runtime-preparation"
    state.mkdir(parents=True, exist_ok=True)
    disk_free = shutil.disk_usage(state).free
    if disk_free < 2 * 1024**3:
        errors.append(f"less than 2 GiB free output storage ({disk_free // 1024**2} MiB)")
    return errors, {"java": version_line, "available_memory_mib": mem_kib // 1024,
                    "output_free_mib": disk_free // 1024**2, "old_output": old_output,
                    "output_root": str(state / name)}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("action", choices=("list", "check", "run"))
    parser.add_argument("runtime", nargs="?", choices=tuple(RECIPES))
    opts = parser.parse_args()
    if opts.action == "list":
        for name, directory in RECIPES.items():
            print(f"{name}: {BASE / directory / 'prepared-command.json'}")
        return 0
    if not opts.runtime:
        parser.error("runtime is required for check and run")
    recipe_path = BASE / RECIPES[opts.runtime] / "prepared-command.json"
    recipe = json.loads(recipe_path.read_text())
    errors, facts = preflight(opts.runtime, recipe)
    print(json.dumps({"runtime": opts.runtime, "preflight": "pass" if not errors else "fail",
                      "errors": errors, **facts}, indent=2))
    if errors:
        return 1
    if opts.action == "check":
        return 0
    output_root = Path(facts["output_root"])
    output_root.mkdir(parents=True, exist_ok=True)
    output = output_root / (datetime.now(timezone.utc).strftime("%Y%m%dT%H%M%SZ") + "-" + uuid4().hex[:8])
    output.mkdir()
    old_output = facts["old_output"]
    command = [arg.replace(old_output, str(output)) for arg in recipe["run_wrapper"]]
    if old_output in " ".join(command) or value_after(command, "--output") != str(output):
        raise RuntimeError("output rewrite incomplete")
    receipt = {"runtime": opts.runtime, "recipe": str(recipe_path),
               "recipe_sha256": sha256(recipe_path), "started_utc": datetime.now(timezone.utc).isoformat(),
               "output": str(output), "command": command, "preflight": facts,
               "display": "fresh harness-owned Xvfb 1280x720x24", "audio": "ALSOFT_DRIVERS=null"}
    receipt_path = output / "launch-receipt.json"
    receipt_path.write_text(json.dumps(receipt, indent=2) + "\n")
    env = os.environ.copy()
    for key in ("DISPLAY", "WAYLAND_DISPLAY", "WAYLAND_SOCKET"):
        env.pop(key, None)
    env["ALSOFT_DRIVERS"] = "null"
    print(f"Launching into {output}", flush=True)
    with (output / "launcher.log").open("w") as log:
        result = subprocess.run(command, cwd=ROOT, env=env, stdout=log, stderr=subprocess.STDOUT)
    receipt["ended_utc"] = datetime.now(timezone.utc).isoformat()
    receipt["exit_code"] = result.returncode
    receipt["report_exists"] = (output / "report.json").is_file()
    receipt_path.write_text(json.dumps(receipt, indent=2) + "\n")
    print(f"Exit {result.returncode}; report={receipt['report_exists']}; evidence={output}")
    return result.returncode or (0 if receipt["report_exists"] else 1)


if __name__ == "__main__":
    sys.exit(main())
