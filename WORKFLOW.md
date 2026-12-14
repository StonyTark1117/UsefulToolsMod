# Agent run and handoff procedure

Updated 2026-11-27. [AGENTS.md](AGENTS.md) owns project rules and full target
coverage; [README.md](README.md) and [COMPATIBILITY.md](COMPATIBILITY.md) describe
supported targets. Use the current task's referenced checklist and evidence for
assignments and acceptance. This guide adds no feature, new target, test campaign
or publishing permission. Existing CurseForge author-operation authorization in
AGENTS remains separate from private Minecraft testing.

## Runtime and launch selection

Read the selected target in [build-matrix.sh](scripts/build-matrix.sh),
[smoke-client.py](scripts/smoke-client.py), [smoke-server.py](scripts/smoke-server.py)
or the actual packaged launcher being used. Inspect its build toolchain and
runtime metadata before changing any JVM selection. Current game requirements:

| Game target | Game / artifact Java level |
| --- | --- |
| 1.7.10 | 8 |
| 1.20.1 / 1.20.2 | 17 |
| 1.21.1 | 21 |
| 26.1.2 / 26.2 | 25 |

These are not universal Gradle launcher settings. For example, the classic
matrix build uses Java 21 while its client harness selects a Java 17 preparation
JVM and Java 8 game runtime. Several modern wrappers also start on a different
JVM from their game toolchain. Check the actual launcher's `java -version`,
the target wrapper's `--version` when starting/troubleshooting a run, and the
game process executable/arguments. Set the intended `JAVA_HOME` and `PATH` in
each preparation/runtime context. A toolchain declaration alone does not select
Gradle's JVM. Do not blindly substitute the shell default or Java 27.

Prefer existing target-native launch procedures. Fourth Dimension's `fd*`
properties, helper commands and Java-21-only launcher are not Useful Tools
interfaces. For packaged runs, inspect the exact mod JAR, loader metadata,
classpath, native libraries, game directory and runtime options. A successful
development launch does not prove packaged shader/mod discovery. Copy selected
artifacts and stopped saved worlds into owned storage; do not mutate another
task's active launcher, world or build output.

## Memory and concurrent runs

Before a large build or client run, inspect `free -h`, current and ancestor
cgroup `memory.max` / `memory.current`, other Java/build/agent processes, and
RAM-backed scratch use. Budget all simultaneous clients, servers, Gradle/native
work and the user's desktop. If headroom is insufficient, reduce concurrency
or wait; do not start another run expecting a per-process heap to protect the host.

For a new ordinary client configuration, start with **1536M game heap** and a
**6 GiB Minecraft-only process-group cap**, where appropriate to the target.
The former 3 GiB ceiling is retired. Preserve an established target/shader
profile's justified higher heap rather than lowering it just to match a default.
For example, the packaged spectral launcher currently specifies 2048M; inspect
all inherited/explicit JVM options and the effective heap. A heap limit does
not bound native, renderer or child-process memory.

Use an owned cgroup/systemd service or equivalent process-group limit, and
verify its live membership and limit. Prepare Gradle separately and prefer a
direct game launch inside the client group. If a target's development harness
must retain Gradle with the game, budget and cap the **combined** workload with
explicit additional headroom; do not call that a Minecraft-only 6 GiB cap or
repeat the known error of squeezing Gradle and Minecraft into the game budget.
Record the distinction and limit. Do not launch graphical clients unbounded.

Increase heap for observed Java heap pressure and the group cap for measured
RSS/cgroup pressure, before repeated OOM kills. Check host headroom, reduce
concurrency first, and record reason, selected limits and peak. Agents may make
these measured adjustments without another approval. Keep unrelated runs at
their appropriate defaults. Apply finite budgets to separate servers/preparation
as well. Resource policies do not retroactively invalidate successful evidence.

## Persistent storage and disk cleanup

Check `findmnt -T <path>` and `df -h <path>` before large operations. `/tmp` and
`/dev/shm` are not durable run storage and may consume RAM. Keep builds, reusable
worlds, extracted runtimes, shader assets, long logs and evidence on persistent
storage, for example a task directory under `~/.local/state/useful-tools-runs/`.
Keep needed worlds outside directories removed by Gradle `clean` or harness
temporary-directory cleanup. Tiny disposable scratch and X11 lock/socket files
may still use temporary storage.

**Known harness gap at this inspection:** `smoke-client.py` explicitly creates
its temporary game directory under `/dev/shm`. Setting `TMPDIR` or changing
`--output-dir` does not relocate that world. Inspect/fix that allocation to use
owned persistent storage before a run needing substantial or retained game
data, or select an existing appropriate persistent packaged-run procedure.
Do not invent an unsupported CLI option. Budget any unavoidable bounded
RAM-backed disposable scratch explicitly and preserve necessary data before
the harness exits. Such a setup adjustment is ordinary authorized work, not
an external blocker or permission to skip the required target.

When disk is low, inspect project-owned build/run roots with `du -x -h
--max-depth=2`, preserve needed evidence/worlds, confirm no process uses a
candidate directory, then remove disposable data from completed runs you own.
The matrix build invokes `clean`: check that the selected build tree is idle
and valuable run data is elsewhere before using it. Record what was reclaimed
and recheck space. Never use blanket cleanup of `validation/`, Git untracked
files, caches, archived worktrees or another task's runs. Preserve unique
source/history and raw evidence; ask the owner about ambiguous storage.

## Input and observed results

Use owned Xvfb with explicit `DISPLAY` and isolated audio as AGENTS requires.
Verify display PID/cgroup, window identity and fresh geometry after restart,
reload, resize or an early-loader window replacement. On a display without a
window manager, prefer window-targeted focus/input instead of assuming
`windowactivate` works. Never use host `ydotool` or `/dev/uinput` for private
input: `DISPLAY` does not isolate kernel-device events.

Before diagnosing in-world input, confirm the client is actually in-world. For
multiplayer, also confirm that player in the owned server's current state/log.
A visible window or Java process may be sitting at a disconnect screen. Check
server process, port and log, reconnect to the recorded endpoint, then confirm
the join. Direct Connection does not create a saved server-list entry. Repeated
timeouts need connection diagnosis, not control remapping. Check that server
ticks advance during a timed GUI scenario; singleplayer can pause in menus.

Inspect the selected version's options/bindings before and after startup.
Record and revert diagnostic remaps before interpreting normal controls. Do not
copy modern option encodings or raw-input assumptions into 1.7.10 blindly.
Establish camera movement and reachable in-world use separately once for a new
input configuration; a menu click is not evidence of world interaction. Reuse
the successful method while diagnosing later misses against actual game state.

For each state-changing action, name the expected result, send one input, then
inspect fresh screen/log/state before continuing. Check focus, held item, reach,
obstruction, hit shape and permissions/handler guards on a miss. F3 target names
alone do not establish reach. Sneaking changes eye height; target in the same
pose as the action. Menu coordinates are invalid after a screen change. A
helper's success code, expected-result label or typed command is not proof that
the handler accepted it. Avoid blind repeated clicks and guessed pointer warps.
Preserve failed input/captures and diagnose after two inconclusive attempts;
a corrected precondition permits a targeted retry.

## Evidence and source handoffs

Keep one current per-target acceptance record. Plans define requested outcomes;
procedures explain execution; dated logs/captures record observations. A guide
step is not an extra gate or automatic new run. Preserve each required
version/loader/integration/shader row and its original configuration when reusing
evidence. Never infer another target's pass from common source or a shared name.

Select an integrated source/artifact baseline. Inspect dirty changes before
building; the same HEAD/version string does not mean the same code or JAR.
Document intended overlays and artifact identity rather than silently calling a
dirty rebuild accepted. Shared API/persistence/network changes have a coordinated
owner and integrated handoff before consumers depend on them. This is not an
input lock; independent work and separate clients may proceed. Capture required
real player/synchronization behavior early when a new shared interface needs it,
then reuse that evidence downstream instead of rediscovering defects at release.

Visual captures must depict the relevant current asset/state and actually be
inspected. Record renderer/backend and shader state; software-rendered Xvfb
timings do not establish GPU smoothness. Performance reports identify hardware,
load, settings, sampling duration, units, peaks/distribution and concurrent work.
Mod callback time is not whole-frame or whole-tick time. Use the task's actual
budgets, not Fourth Dimension's workload, numbers or arbitrary repetition counts.

## Completion and runtime handoff

Before declaring completion, quit the owned client, save and stop its server
cleanly, then stop its display, virtual audio resources and run services/scopes.
Verify exact PIDs/descendants, units and ports are inactive/released; launcher
exit alone does not prove cleanup. Existing run markers help identify reparented
children. Never use a global `killall java`, stop shared audio, or treat every
old-looking process as abandoned. Report any process that could not be stopped.

Preserve needed saved worlds/logs/captures on disk. Apply the same cleanup when
abandoning or blocking a run without a continuing owner. A live handoff requires
a named task's explicit acceptance of the exact client, server/world, display,
audio route, units, ports and resource budget; "left running for inspection" is
insufficient. A coordinator may stop a verified orphan from a completed case only
after confirming no task/client uses it, the world/logs are saved, and the exact
unit belongs to that run. Record verification and cleanup; coordinate ambiguous
or active runs with their owner.

## Local reference workflows

These are background methodology; Useful Tools' own rules and target matrix
remain authoritative. The sibling checkout need not be available to follow the
instructions above, and its commands/properties are not imported interfaces.

- [Fourth Dimension operating rules](<../Documents/Coasters: Fourth Dimension/AGENTS.md>)
- [Fourth Dimension evidence and stopping policy](<../Documents/Coasters: Fourth Dimension/docs/VALIDATION-POLICY.md>)
- [Fourth Dimension input diagnosis](<../Documents/Coasters: Fourth Dimension/docs/FD403-RUN-PREPARATION.md>)
- [Launch Systems document ownership and handoffs](<../Documents/Coasters: Launch Systems/docs/ROADMAP-EXECUTION.md>)
