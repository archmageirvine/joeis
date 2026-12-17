"""Select affected jOEIS tests from two Git checkouts. Run from the jOEIS root."""
import argparse
import os
from pathlib import Path
import re
import subprocess
import sys
import threading


def git(root, *args):
    return subprocess.check_output(["git", "-C", root, *args]).decode("utf-8").splitlines()


def changes(root, base, *paths):
    return git(root, "diff", "--name-only", "--no-renames", base, "--", *paths)


def affected(base, oeis, previous):
    paths = changes(".", base, "src", "test/irvine/oeis/test-terms.dat")
    if any(not p.endswith(".java") for p in paths):
        raise SystemExit("Resource or test-limit change: run all-tests.")
    frontier = {Path(p).stem for p in paths}
    if previous:
        for path in changes(oeis, previous, "seq", "files"):
            m = re.search(r"/[Ab](\d{6})(?:_\d+)?\.(?:seq|txt)$", path)
            if m:
                frontier.add("A" + m[1])
    seen = set()
    while frontier:
        seen.update(frontier)
        # Exact Java identifiers, including literal SequenceFactory lookups.
        # Comments and ambiguous class names can add harmless extra tests.
        result = subprocess.run(["git", "grep", "-l", "-F", "-w", "-f", "-", "--", "src/**/*.java"],
                                input="\n".join(sorted(frontier)) + "\n", text=True,
                                stdout=subprocess.PIPE, check=False)
        if result.returncode not in (0, 1):
            raise SystemExit("Dependency scan failed")
        frontier = {Path(p).stem for p in result.stdout.splitlines()} - seen
    return sorted(a for a in seen if re.fullmatch(r"A\d{6}", a)
                  and Path("src/irvine/oeis", a[:4].lower(), a + ".java").exists())


def vector(root, a):
    path = root / "seq" / a[:4] / (a + ".seq")
    fields = path.read_text(encoding="utf-8").splitlines()
    offset, = [line[11:].split(",")[0] for line in fields if line.startswith("%O " + a + " ")]
    terms = "".join(line[11:] for line in fields if line.startswith(("%S ", "%T ", "%U ")))
    if not re.fullmatch(r"-?\d+(,-?\d+)*", terms):
        raise ValueError(f"{a}: missing or malformed DATA")
    return f"{a} {int(offset)} {terms}\n"


def run(ids, oeis, timeout):
    # A worker can be stuck inside next(), where checking elapsed time afterwards
    # cannot help. Kill only that subprocess, never interrupt a shared test JVM.
    cp = os.pathsep.join(("build.tmp/classes", "test", "resources", "src", "lib/*", "tools/reeltwo_junit.jar"))
    command = ["java", "-cp", cp, "irvine.oeis.ChangedSequences"]
    failed = []
    pos = 0
    while pos < len(ids):
        with subprocess.Popen(command, stdin=subprocess.PIPE, stdout=subprocess.PIPE, text=True) as worker:
            try:
                while pos < len(ids):
                    a = ids[pos]
                    row = vector(oeis, a)
                    expired = threading.Event()

                    def expire():
                        expired.set()
                        worker.kill()

                    started = False
                    timer = threading.Timer(timeout, expire)
                    timer.start()
                    try:
                        worker.stdin.write(row)
                        worker.stdin.flush()
                        for line in worker.stdout:
                            if line.startswith(("PASS " + a + " ", "SKIP " + a + "\n")):
                                print(line.rstrip())
                                break
                            if line.rstrip() == "START " + a:
                                started = True
                            else:
                                print(line.rstrip(), file=sys.stderr)
                        else:
                            if not started:
                                raise SystemExit("Worker failed before starting " + a)
                            failed.append(a)
                            print("TIMEOUT" if expired.is_set() else "FAIL", a, file=sys.stderr)
                            pos += 1
                            break
                    finally:
                        timer.cancel()
                        timer.join()
                    pos += 1
            finally:
                if worker.poll() is None:
                    worker.kill()
    if failed:
        raise SystemExit("Failed: " + ", ".join(failed))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("base", help="previously tested jOEIS commit")
    parser.add_argument("oeis", type=Path, help="OEIS oeisdata checkout")
    parser.add_argument("--oeis-base", help="previously tested oeisdata commit")
    parser.add_argument("--timeout", type=int, default=30, help="seconds per sequence")
    parser.add_argument("--list", action="store_true", help="only print selected A-numbers")
    args = parser.parse_args()
    ids = affected(args.base, args.oeis, args.oeis_base)
    if args.list:
        for a in ids:
            print(a)
        return
    print(f"{len(ids)} affected sequences", file=sys.stderr)
    if args.timeout <= 0:
        parser.error("--timeout must be positive")
    run(ids, args.oeis, args.timeout)


if __name__ == "__main__":
    main()
