## Latest Forge 26.2 delivery — December 13, 2026

Current checkout: `/home/braydon/Useful-Tools`, branch
`codex/recovery-checkpoint-20261010`, HEAD
`64e24b9e01a4ac5f496a7a5feee63d03339b07ed`. This continuation changed
the guarded Forge 26.2 plugin, release assembler, compatibility documents and
the production records; it preserved the pre-existing dirty work and all
untracked validation directories. Requested scope remains the maintained
16-target release and normal OptiFine installation where a working published
stack exists. Accepted new rows and artifact identities are in the linked
production record. The Forge 26.2 loaded version gate now has a
[synthetic differential packaged-client check](production-install/forge262-loaded-version-guard-20261213.md):
the repair method appears for official K2 pre5 and is absent when only the
loaded `Config.VERSION` constant differs. The selected OptiFine rows are now
reconciled in the [production disposition](production-install/optifine-release-disposition-20261213.md),
including byte-identical entry carry-forward for five released Forge JARs and
the exact private launch inputs on two historical rows. The OptiFine delivery
decision is complete for the checked published pairings: Forge 26.2 is
qualified for the scoped BSL/Complementary behavior; Forge 26.1.2 and
NeoForge 1.20.2 may release with public OptiFine compatibility explicitly
untested. The separate private Iris/Sodium and Oculus shader profiles retain
their recorded setup identities and are not public-install claims. NeoForge
1.20.2 public OptiFine stays explicitly untested until a working published
loader is available; do not call its pre-transform failure a mod pass.

The [guarded in-mod uniform handoff](production-install/forge262-uniform-reset-20261213.md)
now clears OptiFine's uniform program when Minecraft binds a native program.
The earlier GL warnings were reproduced with the mod, absent in an OptiForge
control and absent when the repair registration was removed; published-stack
BSL and Complementary rechecks of the corrected JAR have no shader backend
errors. Both packs passed 73/73 fresh surface commands with seven visually
reviewed images, 26/26 native Ghost/Wraith on/off/on toggle commands, and 62/62
entity-state/outline commands with 21 principal images visually reviewed.
Both packs also passed 44/44 full-scene commands across Ghost/Wraith day,
night, rain, dark and bright backdrops and indoor scenes; all twelve originals
per pack were visually reviewed, with no backend or compile errors.
OptiFine-absent client and server smokes passed. The rebuilt Forge 26.2 binary
is in the locally audited 32-file release bundle. Actual public
unsupported-version shader compatibility remains untested. The NeoForge
1.20.2 published pairing remains
public OptiFine compatibility untested under the release disposition below.
The same disposition now records a separate
[Forge 26.1.2 publisher probe](production-install/forge2612-published-optiforge-probes-20261213.md):
on pinned Forge 64.0.8, OptiForge 1.4.0 did not load K1 pre2, and the
publisher-listed 1.0.2 archive failed SecureJar validation. Its old private
bridge/donor captures are not public-install evidence; the maintained JAR
may release with public OptiFine compatibility marked untested.

## December 13 production installation and release continuation

The exact NeoForge 1.20.2 I7 pre1 sprite constructor repair is now packaged in
Useful Tools, alongside the earlier guarded macro, Reflector, tooltip,
nameplate and outline work. The published OptifiNeoforge 2.0.0 loader still
fails in its early SecureJarHandler linkage before those mod transforms can
run. Under the [release disposition](../../../../COMPATIBILITY.md#optifine-installation-decision-december-8-2026), an otherwise qualified target can
ship with this exact public OptiFine pairing marked **untested**, while the
failed published attempt and successful private-derived checks retain their
distinct identities. This is not a public OptiFine compatibility pass.

Forge 26.2 published OptiForge 1.4.0 + OptiFine K2 pre5 needs no private bridge
for the scoped BSL and Complementary surface scenarios. Fresh direct-launch
runs accepted 73/73 commands per pack and captured seven images each; their
[BSL](production-install/forge262-optiforge140-bsl-surfaces-direct-20261213/visual-review.md)
and [Complementary](production-install/forge262-optiforge140-complementary-surfaces-direct-20261213/visual-review.md)
reviews record visibility, input identities and cleanup. Shader backend errors
remain in both logs, including a BSL `CameraOffset` uniform mismatch with an
OptiForge/OptiFine call path. Attribution and unsupported-version behavior
remain open; these scoped visual results are not a clean full-stack pass.

The [camera control](production-install/forge262-optiforge140-bsl-camera-control-20261213.md)
reproduced the same BSL camera move with and without Useful Tools. Early
`entityColor` and `renderStage` warnings occurred with the mod installed but
not in the OptiForge-only control; the later `CameraOffset` mismatch did not
recur in either camera-only run. The copied world lacks its mod blocks without
Useful Tools, so this narrows the trigger without proving which code owns it.
The [local release record](production-install/release-assembly-20261213.md)
documents a passing 16-target build, catalog audit and 32-file package audit.
The bundle is assembled locally; no public OptiFine pass was assigned to the
failing NeoForge 1.20.2 publisher pairing.

## December 13 NeoForge delivery continuation

The exact OptiFine I7 pre1 `SpriteContents` constructor repair has been moved
from the private publisher-derived loader into the NeoForge 1.20.2 Useful Tools
client Mixin plugin. Its [scoped handoff](production-install/neoforge1202-sprite-inmod-20261213.md)
records the strict build, exact-byte fixture, fresh absent-client/server controls,
artifact identity, setup failures and cleanup. Published OptifiNeoforge still
fails before mod transforms at SecureJarHandler linkage; this change does not
qualify normal OptiFine installation. All prior accepted selected rows keep
their original input identities; production delivery remains incomplete.

## Current delivery decision and reconciled totals — December 8, 2026

**Latest Forge 26.2 continuation:** The current guarded in-mod K2 pre5 repair
also dispatches OptiFine video-menu clicks to its existing Shaders action.
The strict-warning build produced JAR SHA-256
`1438dde9a9869552ce2e66d35f28449a984d2bd076f5259b9a3680cabed2c5c5`.
On the published OptiForge 1.4.0 stack, packaged BSL v24 and Complementary
v27 clients completed native on/off/on shader-menu sequences with clean exits.
The v27 Wraith torso is less visible with shaders off because the existing
normal texture has less opaque torso area than its shader texture; the renderer
selected the normal texture when the pack was disabled. New-artifact OptiFine-absent
client and dedicated-server smokes passed (v25/v26). Those Prism runs used
diagnostic version/base-path hints. A later isolated direct-launcher v4 used
the conventional `26.2-forge-65.1.2` profile ID and vanilla base layout with
no `optiforge.*` properties; its packaged BSL Ghost indoor toggle passed
21/21 commands and exited cleanly. Stock-launcher installation remains open.
Most NeoForge 1.20.2 private dependency changes remain unported. See the linked
inventory for exact evidence and limitations. Production delivery is incomplete.

**Latest NeoForge 1.20.2 continuation:** Useful Tools now packages exact I7
pre1-only macro-parser and Reflector entity/render-stage/tooltip repairs
alongside its outline hook. The latest pinned strict-warning build passed;
absent-OptiFine client and dedicated-server smokes passed. A packaged
Complementary tooltip diagnostic using the pre-tooltip private runtime
recorded native callbacks, visible modified text and magenta background,
cancellation, and restoration with 24/24 accepted commands and clean exit.
The compiled in-mod Reflector transform reproduces the accepted final private
class byte for byte offline. The previous packaged BSL diagnostic observed 11
native render-stage event types with the earlier JAR. The earlier Complementary
rain diagnostic showed the in-mod macro guard executing against the original
parser; its images retain that earlier JAR identity. Other private loader/runtime
repairs remain, so these are not public-stack installation passes. Exact hashes
and limits are in the linked production inventory.

**Latest continuation:** [production delivery inventory](research/optifine-production-delivery-inventory-20261208.md)
now records a guarded Forge 26.2 frame-pass repair inside the mod and a
warning-gated build of that artifact. A published OptiForge Reforged 1.4.0 +
official OptiFine K2 pre5 stack passed packaged-client smoke, then all 12
basic Ghost/Wraith visual scenes with each of Complementary r5.7.1 and BSL
10.1.2; both full-scene runs have directly reviewed captures and clean exits.
The earlier Prism test layout needed diagnostic version/base-path hints. Later
v24/v27 and no-hint direct-launcher v4 runs cover indoor shader toggles at
limited depth; outline, remaining entity-state behavior, performance and stock-launcher
installation checks remain open. NeoForge 1.20.2 still needs its published
stack and private-delta qualification. The selected historical 60/60 is not
a production-delivery completion claim.

**Selected validation: 60/60 checks and 21/21 runtime targets complete. Production
installation qualification: incomplete.** These are separate claims. The matrix
now explicitly lists selected and historical stack indices per runtime; the two
superseded NeoForge placeholders remain historical incomplete records and no
longer make the selected runtime rollup read 20/21. All 60 selected stack-row
hashes are unchanged. There are still 62 raw records, not 62 requirements.

The [successor bookkeeping record](research/remedy-01a25559-neoforge-optifine/bookkeeping-and-installation-decision-20261208.json)
binds the updated matrix. The prior final reconciliation retains its original
matrix hash as a historical snapshot; its selected-row hashes still verify.
No old report, capture or acceptance requirement was deleted or rewritten.

[Installation decision](../../../../COMPATIBILITY.md#optifine-installation-decision-december-8-2026):
normal user installation must work without private Java agents, donor archives,
patched-runtime recipes or repair flags. Prefer a working published runtime;
indispensable owned fixes must be packaged in Useful Tools and activated only
for a compatible optional OptiFine client configuration. Keep observers out.

Inspection found the accepted Forge 26.2 v72 invocation loads `bridge.jar` via
`-javaagent` with an external donor. Its `OptifineGuiBridge.premain` reads donor
classes and registers a transformer; runtime sampler/frame/outline repairs are
mixed with tracing. Forge 26.2 main sources/build do not package this bridge.
NeoForge's existing packaged outline plugin does not include every repair in
its private I7-derived runtime/loader. Therefore 60/60 test-setup acceptance
must not be advertised as bare-mod/public-runtime compatibility or release
readiness. Necessity of every individual prototype transformation has not been
proven; do not blindly promote the whole diagnostic bridge.

Next: extract a source-backed inventory of required runtime repairs, choose
supported early integration or a working published replacement, then verify the
final normal installation on affected targets. Preserve accepted unchanged
behavior and all 16 artifact / 21 runtime / 60 selected requirements, including
Quilt. No code integration, build or client launch was performed for this
bookkeeping/architecture decision. Branch and worktree remain
`codex/recovery-checkpoint-20261010`, `/home/braydon/Useful-Tools`, HEAD
`64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; dirty-file inventory is in the
successor record. Existing implementation and validation evidence is preserved.

## Current status — selected 60/60 complete (2026-12-08)

The user's selected stack-check goal is complete: **60/60 selected requirements accepted**. The matrix has 62 records because it also preserves two generic NeoForge 1.20.2 placeholders as incomplete historical bookkeeping; those are outside the selected 60. Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed` were preserved.

Final mapping and row hashes: [original-60-final-reconciliation-20261208.json](research/remedy-01a25559-neoforge-optifine/original-60-final-reconciliation-20261208.json). Final selected Forge 26.2 compositions: [BSL](research/remedy-01a25559-neoforge-optifine/forge262-bsl-selected-stack-composition-20261208.json) and [Complementary](research/remedy-01a25559-neoforge-optifine/forge262-complementary-selected-stack-composition-20261208.json). Both identify the publisher OptiFine K2 pre5 binary together with the private compatibility bridge/donor. Complementary full scenes and visual review carry forward from v71; v72 supplies a fresh bounded attachment trace, four directly reviewed outline/timing images, and twelve matched 1,800-frame samples. The reported outline medians increase by 9.385% for Ghost and 10.631% for Wraith; the criterion specifies no arbitrary cutoff, and the measurements are retained as descriptive matched-run data rather than a zero-regression claim.

Final Complementary runtime cleanup is verified in [v72 terminal handoff](stack-revisit/26.2-forge-optifine-K2-pre5-Complementary571-observer-attachment-bound-v72/offline/v72-terminal-handoff.json): game clean exit, scope and processes stopped, isolated Xvfb :92 removed, null audio, and shared render/GPU locks free. Prism launcher wrapper was force-stopped only after the game exited. No client, display, audio resource, scope or lock remains owned by this validation.

## Historical continuation snapshot before final Forge rows — 2026-12-08 14:03 UTC

Original scope remains all 60 stack checks across every maintained target and loader. Now 58 accepted, 2 incomplete: Forge 26.2 BSL and Complementary. Stable branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; dirty-file snapshot `research/remedy-01a25559-neoforge-optifine/current-checkout-state.json`. No live resources owned by this chat. BSL timing enabled PIDs 2518134/2518159/2518212/2518441 and control PIDs 2522774/2522804/2522854/2523033 are gone; both scopes inactive and X92 absent before release. Null audio, no Wayland, isolated Xvfb 1280x720. Exact cleanup JSONs retained.

Selected Neo main 20395f0b / runtime 7cc48339 / loader d6bced28, pinned NeoForge20.2.93. Both packs qualified in `complementary-final-acceptance-v4.json` and `bsl-final-acceptance-v4.json`, matrix stack_checks[7] and [6]. Truthful private-derived identities replace unchanged-publisher labels; original failures preserved. Complementary uses v3 scoped outdoor plus v4 indoor/state/surface evidence and matched control; 49 reviewed capture hashes. BSL full v4 has 133/133 accepted commands and 48 reviewed scene images plus 8 reviewed timing images. Both have native damage proof, shader toggles, fixed sheep wool, material/GUI surfaces and verified lifecycle.

BSL matched indoor-only enabled/control each passed 34/34 commands and 12 native-frame batches of 1800 samples, without shader compile errors. Outline medians enabled/control: Ghost 1.636/1.501 ms, Wraith 1.582/1.490 ms; raw p95 and maxima retained. Descriptive separate ordered runs, not randomized causal inference or zero-regression proof. Full functional run timings remain historical descriptive data and are excluded from this comparison because prior scene history differed. Baseline/disabled scoped carry-forward retains old artifact identities; no accepted row rerun without a specific invalidation.

Next: coordinate remaining Forge 26.2 work with chat `01a25367-9885-7ac2-a140-9e06079eb38d`, which accepted renderer release for v56. No more Neo launches needed. Forge v56 direct native-order buffer observer reached final sampling/draw without the v55 native crash, but its fresh Wraith/day image is fully black. Clean game exit reported; Forge owner verifies exact cleanup. Trace: final colortex1 samples texture872 (A), while attached readback sampled texture878 (B); that mismatch in observation does not itself establish a runtime binding defect. Final draw uses program223/FBO5 and main texture22 remains black. Forge owner is tracing bound-input content and producer/flip mapping before a targeted retry. Original-60 mapping is now recorded in `research/remedy-01a25559-neoforge-optifine/original-60-selected-row-map.json`: original47 plus explicit13, mapping generic Neo0/1 requirements to selected8/9;60 unique selected rows,58 complete and2 incomplete. This is mapping verification, not fresh behavioral certification. Forge v57 readback NaN and pack-stride findings were fixed and narrowly reviewed; independent whole-probe review then found post-flip writer attribution used the next write bank instead of the completed output. Forge is correcting that exact diagnostic issue offline before launch. This chat's renderer release remains in effect; both Neo timing scopes and all eight PIDs were reverified stopped. Complete original-60 evidence reconciliation and every remaining Forge scenario before goal completion. Do not treat 58/60 as complete.


## Active continuation — December 8, 2026, 12:59 UTC

Continue branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`. User goal remains all60 original stack checks across16 artifacts/21 runtimes. Accepted56 rows are preserved; the four OptiFine active-pack checks remain incomplete until final qualification. Current chat `01a25559-10cc-7f11-b4c5-50068d06eada` owns NeoForge1.20.2; coordinating chat `01a25367-9885-7ac2-a140-9e06079eb38d` owns Forge26.2. Preserve all existing dirty source/build/harness/evidence files; the current tracked/untracked summary is in `research/remedy-01a25559-neoforge-optifine/current-checkout-state.json`.

Two NeoForge defects now have targeted fixes and fresh evidence. Main artifact `20395f0b2a58f7f5e5026d16ab0677db37625f722b267c3ff81141387be9eb3a` preserves the actual read/draw framebuffer around native outline callbacks; the plugin now detects optional OptiFine through supported Config bytecode lookup, because RenderStateShard itself has no OptiFine calls. Strict pinned build and actual-plugin present/absent fixtures pass. V6 fresh Complementary sheep before/Glowing/off retains pale wool, with wool draw restored to framebuffer5: [scoped review](research/remedy-01a25559-neoforge-optifine/framebuffer-v6-review.json).

Private I7-derived runtime `7cc48339a4e3b5f4bb006992c53145e0b269cb6e615839bf0c46e9011924abb9` guards define/undef in inactive macro branches. V9 proved rain drew into the wrong auxiliary target; exact original/repaired parser fixtures select12 versus04 on the same expanded weather shader. Only MacroState.class changed. Strict helper compilation, nested conditional fixtures, independent review and full preparation reproduction pass. The loader stays `d6bced282a0f1dc7e92ee8ad5692a190fbf9377464e6d16e22f8c24f2cb671dc`. V10 fresh rain visibly passes at default opacity100 with Complementary5.9.3 and `IMPROVED_RAIN_DEFINE=0`: [review](research/remedy-01a25559-neoforge-optifine/weather-v10-review.json). Shader ZIP unchanged. Earlier failures and their cleanup remain preserved; no historical capture is relabeled as fresh. All diagnostic runs throughv10 are stopped with exact cleanup JSONs.

**Current live run:** `research/remedy-01a25559-neoforge-optifine/complementary-final-full-v3`, full affected scenes/states/surfaces/shader toggles and ordinary/Glowing native frame trials, no diagnostic observer. Scope `ut-remedy-neo1202-complementary-final-full-v3.scope`,6GiB; harness2443235, Xvfb2443263, Prism2443313, Java17game2443514; isolated `:92` at1280x720x24, null audio, no Wayland. Workdir `/home/braydon/.cache/useful-tools-spectral-active-runs/spectral-prism-c9uyy7nz`. Inspect `complementary-final-full-v3-live.json`, latest captures/logs and actual ownership before acting. Startup reached; final behavioral and performance results pending. Forge owner notified this slot is occupied and will be released for interleaving after cleanup.

Next: inspect fresh full Complementary evidence and native timing, verify terminal cleanup; run paired hook-disabled timing control and the prepared BSL full/control cases on the same final runtime. Main/helper source changes and macro parser behavior require those affected active-pack checks; baseline/disabled previously accepted rows retain scoped evidence rather than an unrelated whole-matrix rerun. Reconcile all60 original requirements before completion, including Forge's two outstanding packs. No matrix row promoted yet. Prepared full/control v3 manifests are under this task's research directory; earlier v1/v2 timing manifests are stale/unrun. Retain all failure evidence and saved worlds.

## Dependency-version authority correction — December 7, 2026

The user clarified that only Minecraft versions were user-provided. Loader and dependency mod versions were selected by agents and can change as needed for compatibility. Earlier references to immutable “exact publisher” preview requirements, including the demand for permission to replace K2 pre1, were an unsupported interpretation. Exact versions identify what evidence tested; they do not freeze future candidate selection. This correction supersedes conflicting historical instructions below and in the dated expansion audit.

Continue all four active-pack requirements. For Forge 26.2, qualify published K2 pre5 or a newer compatible release, adjusting agent-selected loader/bridge versions if needed. For NeoForge 1.20.2, pursue a correctly prepared compatible publisher runtime. Preserve all Minecraft targets, required behavior, historical failures and original evidence identities. Current accepted coverage remains 56/60; a version selection alone adds no passes. Same branch/worktree/HEAD as the linked path-forward audit; this correction changes documentation and acceptance interpretation, not runtime results.

## NeoForge OptiFine setup repair — December 7, 2026

The prior active NeoForge retries were correctly reclassified as incomplete
installs because they selected the synthetic game-layer jar as the OptiFine
archive and logged `Targets: 0`. A fresh pinned 20.2.93 run now uses the real
I7 archive after the retained publisher fixer rewrites
`SimpleJarMetadata(String,String,Set,List)` to the runtime's
`Supplier<Set>` signature. Its startup log records the repaired archive and
`Targets: 423`, proving the setup defect is fixed. The fresh BSL run still
fails before world entry with a later `NoSuchFieldError: CODEC`; it produced no
captures and is not an acceptance pass. A second private native-plan candidate
also failed before world entry and remains diagnostic. Current accepted counts
remain 21/21 runtimes and 56/60 stack checks.

## Black-screen classification — December 8, 2026

Recent 26.2 Forge / OptiFine K2 pre5 / BSL retries do not show an incomplete
launcher or display setup. Runs `v21g` and `v21h` reached the world under
isolated Xvfb `:91` at `1280x720x24` with `ALSOFT_DRIVERS=null`, accepted the
scene commands, produced a non-black `world-entry-5.png`, and shut down
cleanly. Their fresh `wraith-indoor.png` captures are exactly all-zero pixels,
so the harness correctly records `visual_failed`, `failure_layer: shader`, and
`black_entity_scenes: ["wraith-indoor.png"]`. This remains an unresolved BSL
shader-pipeline failure; it is not a runtime-setup pass and must not be
reclassified as one.

## Remaining four: path-forward audit — December 7, 2026

The [source and evidence audit](research/remaining-four-path-forward-20261207.json) preserves 21/21 runtimes and 56/60 stack checks. The earlier NeoForge exact retries logged `Targets: 0` because they selected an incomplete synthetic install; that setup failure is now repaired for the pinned 20.2.93 retry, whose saved client log records the real patched I7 archive and `Targets: 423`. The repaired run still has a separate runtime linkage failure before world entry, so no stack check is promoted. Continue comparing each stage with the tagged publisher installation contract and distinguish prescribed preparation from custom semantic repairs before another launch. Require actual renderer replacement readback.

For Forge, the original K2 pre1 archive and shader-class hashes were rechecked against the saved bytecode audit: its unconditional disable flag prevents normal pack loading even after the constructor mismatch is repaired. The private counterbalance v12 restored terrain but not entities; resume there for private repair research. Published pre5 has readable matched diagnostic scenes and may be selected without further permission; full qualification is still required. No exact row was promoted, no runtime was launched, and the reported 68 tests were not rerun. Branch, HEAD, dirty-path inventory, original scope and evidence hashes are in the linked audit.

## Reusable runtime preflight and publisher staging — December 7, 2026

Run `python3 scripts/prepare-spectral-runtime.py list` to see the three saved
private candidates. Before launching, run `python3 scripts/prepare-spectral-runtime.py
check <runtime>`; `run <runtime>` repeats preflight, reserves a fresh durable
output directory, rewrites all output arguments (including embedded JVM agent
paths), and invokes the saved bounded `systemd-run` wrapper without inheriting
the host display or Wayland route. It records the command, preflight, exit code,
and report presence in `launch-receipt.json`; inspect the new report and captures
and verify owned process/display cleanup before claiming a test result. Runtime
names are `1.20.2-neoforge`, `26.2-forge`, and `26.1.2-forge`. All three
preflights passed on December 7 against their frozen artifact hashes and Java
17/25 pins. No new client launch was needed for this launcher preparation.

The [publisher diagnostic profiles](runtime-preparation/publisher-diagnostic-profiles.json)
stage hash-identified published inputs and retained failure evidence for exact
NeoForge 1.20.2 OptifiNeoforge/OptiFine, Forge 26.2 OptiForge/OptiFine, and
Forge 26.2 original Oculus Community Port. These are diagnostic inputs, not
active-pack passes or replacements for the three runnable private candidates.
The exact publisher work is now **21/21 runtimes and 56/60 stack checks**;
NeoForge 1.20.2 is closed for its selected Oculus publisher stacks. The completed Forge 26.2 evidence is recorded
in the fresh causal-gbuffer runs below; the remaining failure layers are in
the NeoForge profiles.

## Forge 26.1.2 reusable runtime prepared — December 7, 2026

The [private Iris QA8 recipe](runtime-preparation/26.1.2-forge-private-iris-20261207/prepared-command.json) now gives future agents a reproducible focused launch on pinned Forge 64.0.8. Its [readiness result](runtime-preparation/26.1.2-forge-private-iris-20261207/readiness-result.json) records hash-verified inputs, Java 25, private Iris QA8/Sodium QA5 and BSL 10.1.2, an owned Xvfb `:90` at 1280x720x24, null audio, VirtualGL EGL1 and an 8 GiB combined process scope. The fresh run acknowledged 26/26 native commands, logged BSL activation, and produced visually inspected indoor Ghost/Wraith captures with both entities visible. The client saved and exited; its game/display PIDs, display socket and scope were verified gone.

Forge 26.1.2 was **already accepted for its selected private QA8 stack**. This targeted readiness run leaves the prior full evidence and accepted counts intact. With the two prepared runtimes below, all three formerly unprepared configurations have a reproducible private test entry point. The broader matrix is now **21/21 runtimes and 56/60 exact stack checks**; four exact OptiFine publisher checks remain separately incomplete.

## Forge 26.2 runtime prepared — December 7, 2026

The [private community renderer recipe](runtime-preparation/26.2-forge-private-community-20261207/prepared-command.json) now gives a reproducible focused launch on pinned Forge 65.1.2. Its [readiness result](runtime-preparation/26.2-forge-private-community-20261207/readiness-result.json) records verified input hashes, Java 25, the v63 private Oculus community candidate and geometry agent, exact Complementary Reimagined 5.7.1, owned Xvfb `:90` at 1280x720x24, null audio, VirtualGL EGL0, and an 8 GiB combined process scope. All 26 native commands were accepted; shader activation was logged; fresh indoor Ghost and Wraith images were visually inspected with both entities and chamber visible. The game saved and exited. Owned game/display PIDs, display socket and scope were verified gone.

This remains a **runnable private candidate for further testing**, separate from
the exact-publisher result below. Current acceptance is **21/21 runtimes and
56/60 stack checks**. NeoForge 1.20.2 is complete for its selected exact
Oculus publisher stacks; preserve
the separate failed K2 pre1 and private counterbalance evidence.

## Forge 26.2 exact community row closed — December 7, 2026

The exact Oculus Community Port 0.3.0-beta.1 on pinned Forge 65.1.2 now passes
both required active-pack rows: [BSL 10.1.1](runtime-preparation/26.2-forge-community-publisher-gbuffer-bsl-20261207/roadmap-full-v3/report.json)
and [Complementary 5.7.1](runtime-preparation/26.2-forge-community-publisher-gbuffer-complementary-20261207/roadmap-full-v1/report.json).
Each fresh isolated run includes full lighting/entity/surface/toggle coverage,
visual review, clean shutdown, and causal terrain/entity gbuffer evidence:
pack source preparation, OpenGL compilation, render-pass binding, and nonzero
draws with matching program hashes. Together with the accepted installed-disabled
OptiFine check, this closes the 26.2 Forge runtime row without changing the
publisher archives.

## NeoForge 1.20.2 runtime prepared — December 7, 2026

The [private BSL runtime recipe and preflight](runtime-preparation/1.20.2-neoforge-private-bsl-20261207/prepared-command.json) is now reproducible from the frozen v47 harness source on this branch/worktree/HEAD. Its [focused readiness result](runtime-preparation/1.20.2-neoforge-private-bsl-20261207/readiness-result.json) records ten verified input hashes, pinned NeoForge 20.2.93, Java 17, a fresh owned `:90` Xvfb at 1280x720x24, null audio, VirtualGL EGL1, an 8 GiB combined process scope, 26/26 accepted commands, logged BSL 10.1.2 activation, and two newly captured and visually inspected indoor entities. Game and display PIDs, display socket, and scope were verified stopped. The first launch attempt failed before profile creation due to the saved harness layout; the recorded wrapper repairs that precondition.

This establishes **one runnable private candidate for future testing**. The
selected exact Oculus publisher runtime row is now closed; the remaining
OptiFine/generic checks stay separate. Current accepted counts are **21/21
runtimes and 56/60 stack checks**.

## Current status after usage interruption — December 7, 2026

The accepted spectral/shader matrix is **21/21 runtime targets and 56/60 exact
stack checks complete**. Forge 26.1.2, Forge 26.2, and NeoForge 1.20.2 are complete for their recorded selected
stacks, including the explicitly private Iris QA8 integration; that does not
make the private packages a public installation recommendation. NeoForge
The four exact OptiFine publisher checks remain incomplete: NeoForge 1.20.2 BSL and Complementary, plus Forge 26.2 BSL and Complementary. Forge 26.2's official OptiFine
installed-disabled check and both exact community active-pack checks are accepted.
Preserve all accepted rows and their original artifact identities.

The [December 7 reconciliation](research/usage-interruption-reconciliation-20261207.json)
checks the terminal reports left by the usage-limited agents, all 332 capture
hashes across the three latest runs, and 42 declared references in the two
Forge 26.1.2 closure records. No mismatch was found. This is documentation
and evidence reconciliation, not a new build or full visual campaign.

- NeoForge combined private OptiFine candidate **BSL v47 finished**, despite
  the last agent message saying it was queued: 121/121 commands, 158 matching
  capture files, logged shader activation and recorded clean client exit.
  Its report still says visual review not performed. Review the saved scenes,
  states, toggles, surfaces and diagnostics before any acceptance decision;
  do not rerun it just because the agent stopped before reading the result.
- NeoForge **Complementary v46 finished** with 121/121 commands and 156 matching
  capture files. Preserve its existing partial visual review. Default-pack rain
  lacks clear visible streaks. The shader-off transparent Wraith torso matches
  the saved baseline; it is not a newly introduced opaque-torso requirement.
  Earlier Zenkai/Oculus BSL v35, Complementary v36, disabled v41 and option-specific
  rain v38 evidence remains distinct and reusable within its recorded scope.
- Forge 26.2 **private counterbalance v12 finished** with 26/26 commands and
  18 matching capture files. The runtime log confirms the counter repair applied.
  Direct December 7 inspection of both indoor originals confirms chamber terrain
  is restored but Ghost/Wraith remain absent. This is a partial repair and a
  failed entity visual check, not a successful active shader configuration.
  Next diagnose entity submission/rendering from the retained commands, logs
  and captures before another targeted experiment. Keep the existing private
  community-adapter v62/v63 evidence separate from the exact publisher rows.

All three reports record clean client exits; v46 and v12 separately record
forced launcher cleanup, while v47 records no forced kill. On December 7 no
Java, Prism, Xvfb or matching validation process, loaded `ut-*` unit, or X90
socket/lock was present, and recorded game/display/forced-launcher PIDs were
absent. No runtime was launched or stopped during this reconciliation.

The separate [dynamic-lighting coverage](../../../dynamic-lighting-2.3.2/coverage.json)
records its applicable target checks complete, with no unresolved entries.
That recorded scope does not close the broader spectral/publisher-stack work.
Likewise, **94/110 is a historical configuration audit**, not the current
remaining-work count: accepted scoped supersessions must not be reopened from
its old gaps. Older dated entries below preserve chronology, not current totals.

Continuation: same branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
The linked reconciliation records the 29 pre-existing tracked dirty paths and
untracked inventory count; all implementation and run data was preserved.
Full scope remains 16 artifacts / 21 runtimes / 60 stack checks. The current
open runtime row is NeoForge 1.20.2; Forge 26.2 is closed for its recorded
selected stacks.

## Current owner state — December 3, 2026

Branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
The original scope is 16 maintained artifact targets, 21 runtime rows (including
five Fabric-on-Quilt configurations), 60 exact stack checks and 110 historical
configurations. The [acceptance matrix](../acceptance-matrix.json) currently
accepts **21/21 runtimes and 56/60 stack checks**; the
[historical audit](current-matrix-audit.json) accepts **94/110**. NeoForge
1.20.2 runtime row is complete for its selected exact Oculus stacks. Keep the
existing branch and dirty evidence; the repository has prunable historical
`/tmp` worktree entries that must not be deleted as a cleanup shortcut.
The [current worktree inventory](current-worktree-inventory.json) records the
dirty tracked paths and summarizes the extensive untracked validation evidence.

The exact official OptiFine 26.2 K2 pre1 [bytecode audit](research/forge262-k2pre1-bytecode-audit/bytecode-audit.json)
identified an unconditional shader-pack disable flag in both published
`Shaders.class` variants at bytecodes 154–155. A private two-byte NOP copy of
that same archive, tested with pinned Forge 65.1.2, published OptiForge 1.4.0
and BSL 10.1.2, did load the pack. Its [isolated diagnostic result](research/forge262-k2pre1-bytecode-audit/active-bsl1012-v1/result.json)
records 26/26 acknowledged commands, two active shader-state probes and fresh
Ghost/Wraith indoor captures, but both reviewed scenes lack the intended
geometry and entities. The log also deactivated OptiFine's Forge frame-pass
and nameplate reflection hooks because the supplied argument counts differ
from the Forge signatures. The client saved and exited; original owned game,
launcher and Xvfb PIDs are gone. Display `:90` was subsequently reused by the
separate NeoForge owner and must be left alone. The modified preview is only a
diagnostic: the official unmodified K2 pre1 active BSL and Complementary rows
and the Forge 26.2 runtime remain incomplete. Inspection then compared the
reflection warnings and native draw path. A subsequent [generated-class comparison](research/forge262-k2pre1-bytecode-audit/pre1-pre5-render-path-comparison-20261203.json)
found that later K2 pre5 adds a larger main-pass hand/particle/water path while
retaining terrain and solid-feature calls in both previews. A prior pre5 BSL
indoor scene was readable despite the same three reflection argument-count
warnings, so those warnings alone do not explain pre1's sky-only scene. The
matched [file-backed draw comparison](research/forge262-k2pre1-bytecode-audit/pre1-pre5-matched-draw-comparison-20261203.json)
now supplies that readback. Both isolated BSL 10.1.2 runs acknowledged the
same 26 commands and exited cleanly. Guard-neutralized pre1 logged only 18
nonzero chunk-index groups out of 2,972 and nine terrain draw calls; after its
last nonzero group, 1,946 further groups were empty. Its fresh Ghost/Wraith
images remained sky-only. Official later pre5 logged 3,728 nonzero groups out
of 3,744 and 1,864 terrain draw calls; both fresh entities appeared in the
lit chamber. Entity prepared-frame submissions continued in pre1, but did
not yield visible entities. The generated chunk renderer/extractor classes
and `LevelRenderer.prepareChunkRenders` body are identical across the pair,
which directed the follow-up visible-section and chunk-index producer probe.
The readback identifies a
failure layer, not its causal instruction or a repair. The latest
publisher listings still have only Oculus 0.3.0-beta.1 for 26.2 and OptiFine
K2 pre5 as the newest 26.2 preview; neither substitutes for named exact rows.
The community Oculus port's missing world/entity stages are a separate open
path.

The follow-up [matched terrain-producer comparison](research/forge262-k2pre1-bytecode-audit/pre1-pre5-matched-chunkproducer-comparison-20261203.json)
adds a read-only `LevelRenderer.prepareChunkRenders` list-size probe under the
same pinned Forge, main/lighting artifacts, BSL 10.1.2, world and 26 commands.
Both isolated runs acknowledged every command, showed active shader state,
saved nine fresh captures and exited cleanly. The private guard-neutralized
pre1 list was empty in **1,556/1,564** preparation calls, with only eight
terrain draws; its reviewed Ghost/Wraith indoor captures remained sky-only.
The published later pre5 list was populated in **1,678/1,686** calls, with
1,678 terrain draws and both entities visible in the lit chamber. The next
changed-precondition diagnostic sampled `visibleSections`, normal and shadow
terrain lists, and their selection within the same frame. The comparison
does not identify the causal instruction or close an official pre1 row: that
run still uses a private guard modification, and pre5 is a later preview.
Retain all four open Forge 26.2 active stack checks and its runtime row.

The [matched list-boundary comparison](research/forge262-k2pre1-bytecode-audit/pre1-pre5-matched-listboundary-comparison-20261203.json)
narrows this further. In pre1, `visibleSections` was populated in
**1,398/1,402** sampled calls, while both `renderInfosTerrainNormal` and
`renderInfosTerrainShadow` stayed empty in **all 1,402**. Only brief transient
selected lists held up to four sections. In the published later pre5 control,
visibility was populated in **1,424/1,428** calls and both cached terrain lists
in **1,420/1,428**. All 26 native commands were accepted in each run; active
shader state, fresh hash-checked captures and clean exits were verified. Direct
review again found pre1 sky-only and pre5's lit chamber with both entities.
This places the pre1 loss after section visibility and before sustained
normal/shadow terrain-list use. Next trace, on the same frame,
`clearRenderInfosTerrain`, `getRenderInfosTerrain`, `setShadowRenderInfos`, the
caller appending sections, `renderEntitiesCounter`, and selected/normal/shadow
list identity. Compare call order with pre5 before designing a version-native
repair. Official pre1 shader activation and community-port world/entity stages
remain separate required work; no acceptance counts change from these private
diagnostics.

The [generated-bytecode audit](research/forge262-k2pre1-bytecode-audit/pre1-pre5-render-counter-static-audit-20261203.json)
found a concrete candidate for that list loss: pre1 increments
`renderEntitiesCounter` in the main pass but lacks pre5's decrement after
translucent features. When positive, `clearRenderInfosTerrain` replaces the
selected list, which can leave the cached normal/shadow lists empty. This is a
causal hypothesis until a controlled intervention restores the lists and
scenes. Private intervention attempts v9/v10 [did not apply](research/forge262-k2pre1-bytecode-audit/pre1-counterbalance-v9-v10-rejected-interventions-20261203.json);
Forge's runtime LevelRenderer has two same-named main-pass lambda overloads,
and the name-only guard rejected the wrong one. The read-only v11 dump saved
the exact incoming class (SHA `8c8dd944...`), whose original overload retains
the single increment. A descriptor-specific, offline-verified v12 private
trial is prepared and queued behind the shared GPU lock. Require its explicit
application marker, terrain-list readback, fresh visuals, command receipts and
clean shutdown before deciding whether the candidate repair works. Neither
the private guard nor a private counter patch qualifies the official K2 pre1
active BSL/Complementary rows. Keep the community-port active rows separate.

The Forge 26.1.2 [published OptiForge composition](research/forge2612-publisher-stack-scoped-integration-20261203.json)
closed checks 2–4. Its generic separate shader integration checks 0–1 now
select an exact **private experimental** native Iris QA8/Sodium QA5 stack with
BSL 10.1.2 and Complementary 5.9.3. The [scoped integration audit](research/forge2612-private-iris-qa8-scoped-integration-20261203.json)
binds final-mod baseline and installed-disabled controls, QA6 broad active
scenes under their original hashes, QA8 changed-path captures, source/package
delta, a [byte-identical offline QA8 rebuild](research/forge2612-iris-qa8-rebuild-v1/result.json),
and lifecycle evidence to all original scenarios. This closes the Forge
26.1.2 runtime row **for that selected private stack**; it does not certify a
public Iris/Oculus publisher binary or recommend public installation. QA6's
missing-outline errors remain recorded; QA8 fixed the affected path. The
earlier [publisher-file recheck](research/forge2612-separate-shader-integration-release-search-20261203.json)
found no 26.1.2 Forge file among named publishers, a bounded search rather
than an incompatibility verdict. A publisher release was not an original
prerequisite for generic checks 0–1. Continue the NeoForge 1.20.2 and Forge
26.2 rows. The separate NeoForge 1.20.2 owner is validating its exact
publisher stacks; preserve that task's resources. The [Forge 26.2 publisher
binary-path audit](research/forge262-community-publisher-binary-path-audit-20261203.json)
confirms that its beta supplies only a full-screen frame-graph path, with no
terrain/entity gbuffer routing. The earlier BSL `#extension` compile failure
is a separate first fault. Next, investigate a new exact publisher release or
implement and verify the missing world/entity stages against the named stack;
then run only uncovered or changed BSL/Complementary scenarios. Keep the K2
pre1 forced-off active-pack path separate. Accepted hash-bound rows carry
forward unless a named relevant input, artifact behavior or evidence defect
invalidates them. A missing disposable `/tmp` launcher, script or world calls
for reconstructing that setup only when an uncovered check needs it; it does
not turn accepted, durable evidence into a failed test or require a full replay.
At completion, audit every original row and verify owned client, display,
audio and service cleanup.

The targeted private Iris QA8 [installed-disabled control](research/forge2612-iris-qa8-disabled-full-v1/result.json)
fills a missing control in that private evidence set. On pinned Forge 64.0.8 it
accepted 119/119 commands, saved 40 hash-checked captures and framebuffer
pairs, and kept all 12 report shader-state probes inactive. Correlated direct
reviews of all 33 behavior originals covered both entities across
lighting/weather scenes, native states, affected surfaces and the shutdown
title. The game saved and exited;
the exact owned game, launcher, Xvfb and service processes and display socket
were verified gone. Earlier QA6 broad active-pack captures retain their QA6
identity; QA8 focused active-pack captures address the changed outline path.
This control contributes to the qualified private checks 0–1 above and does
not qualify a published Forge shader integration. The QA8 ordinary offline
build still emits 11 upstream warnings, and the prior `-Werror` diagnostic
failed; neither result is relabeled a clean strict release build.

The Forge 26.2 K2 pre5 [v16 two-cache diagnostic](research/forge262-pre5-programcache-two-layer-v16-result.json)
ran against pinned Forge 65.1.2 with active BSL in an isolated Xvfb/null-audio
client. All 21 commands were acknowledged and the client exited, but its fresh
Wraith capture was entirely black. No second-cache mismatch was logged, 46
positive-program mismatches remained in the bounded OptiFine trace, and the
client logged 1,463 raw GL 1282 errors. This is a failed private alternate-stack
experiment, not an accepted K2 pre1 result. Next, measure the requested pack
program, actual GL binding and publisher integer cache at the same positive-ID
return and after binding, then inspect native encoder ownership. The other open
runtime and stack rows remain required. The v16 service, game, launcher, Xvfb
and display socket were verified stopped/released; evidence remains on disk.

The subsequent read-only [v17 same-point trace](research/forge262-pre5-same-point-cache-trace-v17-result.json)
measured those three values without either repair enabled. In all 72 bounded
samples the publisher integer cache equaled the actual GL binding; 54
positive-program samples still differed from OptiFine's requested program.
The fresh Wraith image remained black and 265 raw GL 1282 lines were logged.
This narrows the next 26.2 investigation to the native renderer's program
ownership and post-transition readback, rather than another blind integer-cache
retry. V17 and exact owned processes exited; display `:90` was then reused by
the separate NeoForge 1.20.2 task, whose live resources must be preserved.

The targeted [v18 positive-program bind trial](research/forge262-pre5-positive-program-bind-v18-result.json)
also failed: active BSL and the acknowledged Wraith scene produced a fresh
entirely black frame, with 1,512 raw GL 1282 lines versus 265 in the read-only
v17 control. Its positive-ID-only bind left ProgramNone fallback intact, but
did not establish a rendering fix; the trace logs are prebind observations.
The actual v18 harness exited with visual failure while the game saved and
exited cleanly. Owned PIDs are gone; another task subsequently reused display
`:90`. Stop repeating return-point binding trials until the earlier failing GL
call and native/OptiFine draw-state boundary are identified. In v17, the first
logged `entityColor` GL error followed a matching requested/actual/cache sample
for program 208; the adjacent trace does not prove that program was still bound
at the uniform call. The next targeted readback belongs immediately around that
uniform call, including its compiled location and program owner.

The read-only [v19 entityColor probe](research/forge262-pre5-entitycolor-readonly-v19-result.json)
resolved that local call: program 208 owned the stored and freshly queried
uniform location 18, while GL and its publisher integer cache held program 92,
which had no `entityColor` location. The following uniform call reported a GL
invalid operation. This explains that specific error but not the entire black
frame. The original K2 pre1 required checks remain separate. Two attempts
at its installed-disabled full run failed before any game/display launch:
one called a non-executable script directly; one froze an incomplete `/tmp`
script set. The durable private `launch.py` repaired that setup for v3. These
prelaunch failures do not invalidate unrelated accepted captures.

The exact published OptiForge 1.4.0 / official K2 pre1 installed-disabled
[full run](research/forge262-pre1-disabled-full-v3-result.json) now closes only
the 26.2 Forge disabled stack check. It used the current mod artifact on pinned
Forge 65.1.2, acknowledged 121/121 commands, retained 44 hash-checked captures
and framebuffer pairs, and passed the per-capture visual and scoped evidence
audits. Ghost and Wraith day/night/rain/background/indoor scenes, native damage,
invisibility, white Glowing rims and audited surfaces were reviewed. The game
saved and exited; exact owned PIDs and cgroup were verified gone. Nonfatal
publisher reflection warnings for a decorated-pot atlas hook and name-tag
callback are retained in the run result. Active K2 pre1 BSL/Complementary,
community-port active packs, and the full 26.2 Forge runtime row remain open.
The private OptiForge harness now freezes all imported local modules to
persistent run storage; its six focused tests pass. The two earlier prelaunch
failures remain recorded and did not invalidate accepted captures.

For the two open Forge 26.2 community-port active rows, current publisher
[file listings](https://www.curseforge.com/minecraft/mc-mods/oculus-community-port/files/all)
still show 0.3.0-beta.1 as the 26.2 release. Its documented scope is a
full-screen stage rather than complete terrain/entity gbuffers. The newer
[private v62 source checkpoint](reconciliation-assist-20261128/prepared-audit/pack-body-repair/stage24/source-v62-checkpoint/manifest.json)
supersedes the early frontend-only experiment: 431 source/donor inputs are
archived and a strict offline rebuild reproduced both v62 JAR hashes. Its
BSL 10.1.1 and Complementary 5.7.1 entity/surface/control captures and
installed-disabled run have separate visual and terminal reviews under their
original artifact identity. The matched no-proof timing pair measured about
0.834 ms disabled and 154.215 ms Complementary-active median whole-frame
intervals on the constrained Xvfb client. A [v62 JFR capture](research/forge262-v62-comp571-jfr-v2/active-profile.jfr)
located repeated shader-source color-directive extraction in 589 of 1,105
unique active render-thread samples; this identifies a CPU hot path, not its
exact share of the interval or GPU cost. The [private v63 repair and run](research/forge262-v63-directive-reuse/result.json)
reuse the committed directives in the shadow producer. Strict offline tests
passed; the fresh Complementary 5.7.1 Wraith image was reviewed and the game
saved and exited with owned resources released. The first v63 timing trial
measured 33.333 ms median of medians, but two repeats clustered at 30 FPS,
consistent with the retained `inactivityFpsLimit:afk` setting and pinned
runtime's AFK limiter. The [matched minimized-only comparison](research/forge262-v63-directive-reuse/matched-minimized-result.json)
then used the same frozen harness and actual option hash for both private
versions: three 1,800-frame repeats gave 151.644 ms for v62 and 23.748 ms for
v63, an 84.34% lower median whole-frame interval in this scene. All six raw
arrays, shader activation, fresh captures and exact owned-resource cleanup
were verified. This is a bounded private diagnostic, not a GPU-only or release
performance verdict. It does not certify unchanged publisher stacks.
The next 26.2 work is to reconcile the original community requirements
against the v45/v57-to-v62 scoped carry-forward and current v62/v63 captures,
package identities and native proof, then investigate only uncovered behavior.
Keep the corrected minimized-only control for further uncapped 26.2 timing
trials and verify it in the live client. The unchanged publisher Oculus
BSL/Complementary checks still need their own qualification.
Active K2 pre1 still needs a changed shader-loader precondition: its published
class forces `shaderPackLoaded=false` before pack loading. A private guard
neutralization confirmed pack activation but failed the visible scenes, as
recorded above. Repeating the unchanged official setup would add no lighting
evidence. Keep all four active checks and the Forge 26.2 runtime row
incomplete; run only uncovered or invalidated checks.

The recovery is still in progress. The original 16 artifact targets and five
Quilt 0.30.0 runtimes remain required. Publishing is outside this work.
The executable [configuration manifest](precipitation-control-configurations.json)
and [evidence audit](current-matrix-audit.json) identify each exact attempted
configuration. Failed and previous commands remain in the manifest. A completed
capture sequence needs a manual, hash-bound review before the audit accepts it.

## Current task handoff — November 28, 2026

Branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e0`. The requested scope remains all
16 maintained artifacts, five Fabric-on-Quilt runtimes and 60 exact stack checks.
The [current audit](current-matrix-audit.json) accepts 94 named entries with
`complete: true`; entries 31, 52, 73, 74, 87–89, 92–98 and 100–101 remain incomplete.
The original [acceptance matrix](../acceptance-matrix.json) retains all 21
runtime rows and their remaining scenarios.

The tracked dirty state at this handoff includes `AGENTS.md`, `CONTRIBUTING.md`,
the spectral audit and capture scripts, the two probe bridge/check sources,
their focused tests, this handoff and audit JSON, and four corrected historical
report/review files. `WORKFLOW.md` and substantial validation captures, research,
candidate archives and scoped run records are untracked; preserve them. The
next owner actions are to investigate the reopened OptiFine/Complementary
white-outline failures on exact Forge 1.20.1, 1.20.2 and 1.21.1, and to trace Forge
26.2 K2 pre5's native encoder/OptiFine program transition at the measured
`entityColor` mismatch. The pre5 hand-rendering bridge still produces a black
frame; original K2 pre1 rows remain open independently.
The [signature assessment](research/forge262-pre5-hand-renderer-signature-assessment-20261128.json)
records the exact missing getters, overloaded hand method and publisher-only
field initialization. The new pre5-only [bridge candidate](research/forge262-optifine-k2-pre5-offline-assessment-20261128.json)
copies that call path and passes strict compilation, ASM method-stack checks,
and transformed self-member resolution. Its [v4 packaged run](research/forge262-pre5-v4-visual-review.json)
acknowledged active BSL and the Wraith summon, then produced an entirely black
fresh indoor frame with 270 logged OpenGL invalid operations. The game exited
cleanly; no active-pack visual acceptance was gained.
The [v5 forced-bind control](research/forge262-pre5-v5-visual-review.json)
also entered the world and exited cleanly, with a fresh entirely black frame.
Repeated `gbuffers_entities` errors were 257 versus 259 in v4, so forced GL
program binding did not materially change the failure. The
`pre-useProgram` log point checks an error left by an earlier GL call; it is
not itself proof that program binding caused the error.
The [v6 uniform-program probe](stack-revisit/26.2-forge-optifine-K2-pre5-BSL-indoor-uniformtrace-v6/report.json)
transformed both exact publisher uniform classes, reached the active BSL scene,
and exited cleanly. Its fresh Wraith frame is fully black. It logged no
stored-versus-bound program mismatch; that readback cannot yet distinguish
matching IDs from a setter path that did not execute. The
[research record](research/forge262-optifine-k2-pre5-offline-assessment-20261128.json)
retains the failed capture, hashes, and verified runtime cleanup.
The [v7 sample](stack-revisit/26.2-forge-optifine-K2-pre5-BSL-indoor-uniformsample-v7/report.json)
also failed visually, but its `System.err` trace did not enter the retained
Minecraft log. The [v8 game-log probe](stack-revisit/26.2-forge-optifine-K2-pre5-BSL-indoor-uniformlog-v8/report.json)
captured 21 bounded uniform writes. The first 20 integer writes had matching
stored and bound program IDs; `entityColor` expected program 208 while OpenGL
had 156 bound, immediately followed by a `glUniform` invalid-operation error.
Its fresh scene remained entirely black, so this is a measured mismatch, not
visual acceptance. The v8 game and Xvfb processes exited; pre1 rows stay open.
The [v9 conditional rebind trial](stack-revisit/26.2-forge-optifine-K2-pre5-BSL-indoor-rebind-v9/report.json)
also remained fully black and increased logged GL invalid operations from 790
to 2,281. That private rebind is rejected as a fix. Its game and Xvfb exited
cleanly; the exact pre1 requirements remain incomplete.

The [Forge 1.20.1 outline diagnostic](research/optifine1201-native-outline-srg-label-candidate-20261128.json)
patched the exact OptiFine I6 payload offline and verified the private bridge
against its four shader/outline classes. I6 names the outline output field
`f_110124_`; the bridge now selects it by the `outline_target` state label and
passes the saved 1.20.2/1.21.1 bytecode checks too. A fresh isolated
[candidate client](stack-revisit/1.20.1-forge-optifine-native-outline-srg-label-v1/report.json)
captured a continuous white Wraith rim under Complementary with native Glowing
acknowledged, active-pack off/restored controls, and clean shutdown. The
[spot review](stack-revisit/1.20.1-forge-optifine-native-outline-srg-label-v1/visual-spot-review.json)
is deliberately scoped; the private agent is not a production integration or
an accepted pass for the original unmodified index31 stack.

The audit scripts, their focused tests and generated audit JSON remain dirty
from the preceding recovery turn. The published OptifiNeoforge release JAR and
its provenance were added in the next turn. This turn restored OCR for future
client menu navigation to persistent storage and changed the spectral and
dynamic-lighting harness defaults to use it. `AGENTS.md`, `CONTRIBUTING.md` and
the untracked `WORKFLOW.md` predated these turns. Existing untracked validation
captures remain in place. The next 1.20.2 NeoForge shader-loader action is to
keep the published Forge-only Zenkai stack separate from the private NeoForge
QA2 adaptation and research a version-matched publisher port. For the OptiFine
I7 pre1 row (entry 93), diagnose the prior private candidate's unresolved
runtime failures against pinned 20.2.93 signatures; the newly published bridge
changes no implementation code relative to that candidate. The remaining 26.x
OptiFine and community active stacks still require their named scenarios.

The separate [Forge 26.2 K2 pre5 diagnostic](research/forge262-optifine-k2-pre5-offline-assessment-20261128.json)
used the publisher's newer preview on pinned Forge 65.1.2. Its rebuilt private
donor and bridge passed strict Java/ASM offline checks. Three isolated,
6 GiB-capped Xvfb/null-audio attempts are retained: the first exposed an OCR
alias gap at the experimental-world confirmation; after that repair the pack
loaded BSL and created shader framebuffers, then crashed on a private bridge
field-access error; the targeted field repair advanced to hand rendering, where
the private bridge lacks `GameRenderer.getHandAndScreenSubmitNodeStorage()`.
The current pre5 diagnosis is a Forge bridge method/field mismatch, not an
accepted scene. The scope was diagnostic because the publisher says pre5 is
not Forge compatible. Required K2 pre1 rows 100 and 101 remain incomplete.
All three runs exited and their owned display/client resources were released.

The November 28 reconciliation assistant independently reproduced 97/110,
then inspected the exact saved Ghost/Wraith outline captures for entries 52
and 92. Neither pair shows the previously claimed white native rim. Those four
embedded reviews and their two overall visual verdicts are now incomplete;
all other capture reviews and artifact identities are retained. The
[correction record](reconciliation-assist-20261128/outline-review-corrections.json)
preserves original reports and hashes. At that checkpoint, the audit was
**95/110**, with 15 configurations open; the later index31 outline correction
reduced the current count to 94/110. This is saved-evidence review, not a new
runtime run.
The [crosswalk](reconciliation-assist-20261128/acceptance-crosswalk.json) maps
all 21 runtimes, 60 original stack checks and 110 configurations without
promoting any full-goal acceptance status. It records source-pin versus Quilt
runtime differences, resolved classic BSL 8.2.09, exact dependencies, private
candidate limitations, and remaining current-source/conditional-performance
reconciliation. The assistant changed only these evidence reports, audit and
handoff documentation on the branch/HEAD above; it acquired no client, server,
display, audio route or port. Next: retain these reopened outline requirements,
reconcile the crosswalk with current-source carry-forward and conditional gates,
and continue the owner's outstanding exact-stack runtime repairs.

The assistant's [source comparison](reconciliation-assist-20261128/source-carry-forward.json)
finds that all 110 original manifest reports precede the shader-only Wraith
texture selection. For all 16 renderers, removing only the new texture constant
and conditional selection reconstructs the exact historical source hash in the
[scoped difference proof](reconciliation-assist-20261128/renderer-scoped-difference.json).
The [scenario carry-forward](reconciliation-assist-20261128/scoped-carry-forward.json)
therefore preserves 47 passing baseline/disabled configurations on their recorded
artifacts and unchanged no-shader paths. All 60 active configurations require
current-texture Wraith scene/state/restored-toggle evidence or matched later
reports; unchanged Ghost and surface evidence remains usable. Three failed
disabled configurations remain open. The 26.2 Forge companion source also
changed, but none of these 110 reports loads that companion artifact. The
**94/110 count describes historical-input audit coverage**, not current-source
full acceptance. Later private-stack captures cannot silently replace original
publisher rows. Next assistant action: match newer current-artifact reports to
the affected scenario list before scheduling any missing captures; retain the
original full scope and existing outline/pipeline failures. This comparison
launched no game resources and made no production source changes.

The [later-report index](reconciliation-assist-20261128/later-evidence-index.json)
searched all 663 saved `report.json` files in this implementation tree and found
42 active reports recording the current Wraith renderer. Seven have an overall
`pass` visual verdict, but each changes dependencies or introduces a private
Java agent relative to the original matching runtime/pack rows. They remain
useful exact-candidate evidence, not substitutions for the publisher rows.
All 16 frozen main artifacts in the shader-texture build inventory still match
their saved hashes in the [artifact recheck](reconciliation-assist-20261128/current-frozen-artifact-check.json).
Next assistant action is to prepare current-artifact Wraith-only scene/state/
toggle coverage for unchanged exact publisher stacks, with the original
unaffected evidence carried forward and the owner's failed-stack work kept
separate. No game resources were acquired by this reconciliation turn.

The assistant has now completed one fresh current-texture overlay: classic
Forge 10.13.4.1614, OptiFine E7 and publisher BSL 8.2.09 on main artifact
`d96d06ef…`. Its [scoped audit](reconciliation-assist-20261128/runs/classic-bsl8209-current-wraith-v1/scoped-evidence-audit.json)
passes all 11 reviewed Wraith captures (six scenes, off/restored shader states,
movement, damage and invisibility), with native classic outline/spectator API
dispositions. The [cleanup verification](reconciliation-assist-20261128/runs/classic-bsl8209-current-wraith-v1/verified-cleanup.json)
records clean native game saves/exit, a forced Prism launcher cleanup, no
remaining run-marker processes, and released Xvfb PID/socket/service. The
[overlay ledger](reconciliation-assist-20261128/current-wraith-overlays.json)
retains the old unchanged Ghost/surface evidence rather than relabeling it fresh.
At that first-overlay checkpoint, 59 of the original 60 active configurations
still lacked an accepted current Wraith overlay. Full-goal conditional and exact-stack requirements remain open.

The Complementary 5.9.3 overlay now also passes its
[11-capture scoped audit](reconciliation-assist-20261128/runs/classic-complementary593-current-wraith-v1/scoped-evidence-audit.json).
Both classic overlays are linked directly in the original acceptance matrix;
all original requirements and incomplete full-goal statuses are retained.
58 active configurations remain without an accepted current Wraith overlay.
The Complementary native game and launcher exited cleanly. Its original Xvfb
PID 1750084 and all run-marker processes are gone; display `:90` was subsequently
reused by the owner's `useful-tools-spectral-pre5-bsl-v4.scope` (Xvfb 1755442),
which the assistant has not touched. That reuse is recorded in the cleanup file.

Sildur's first bounded admission attempt exited 75 without creating a profile.
After the owner's scope became inactive and a nonblocking lock check succeeded,
the new v2 service completed the
[Sildur 1.14 Fast scoped audit](reconciliation-assist-20261128/runs/classic-sildur114fast-current-wraith-v1/scoped-evidence-audit.json)
with all 11 Wraith captures manually reviewed and hash-bound. The output path
retains `v1` because the rejected admission created no output directory; the
successful service was `usefultools-assist-classic-sildur114fast-20261128-v2`.
All three classic current-texture overlays (indices 23–25) now pass. The ledger
has **3/60 active configuration overlays complete, 57 remaining**; this is
separate from the historical-input audit's 94/110 and the original 60 stack
checks. All three are linked in the original acceptance matrix, with full-goal
statuses and original requirements unchanged.

All assistant clients, Xvfb processes and run services have stopped. Native
Minecraft saved and exited cleanly in all three; BSL and Sildur needed a forced
Prism launcher cleanup, retained in their cleanup records. Any reuse of `:90`
by the owner's later diagnostic was observed but left untouched. No owned audio
server or external server endpoint was created.

The [prepared modern commands](reconciliation-assist-20261128/prepared-modern-current-wraith.json)
retain all 45 historically passing modern active configurations, with exact
recorded shader dependencies and current immutable main artifacts. They are
prepared, not run. Seven deleted temporary world-source references were replaced
for future runs with a [hash-verified frozen Minecraft 1.21.1 fixture](reconciliation-assist-20261128/modern1211-world-fixture-replacement.json);
all 19 files match its saved provenance and `level.dat` identifies 1.21.1,
DataVersion 3955. This is a fresh-run fixture replacement, not historical world
recovery. No missing input paths remain in these 45 prepared commands.
Next assistant action: coordinate the shared slot, verify Java/resource/input
state, and run the prepared 1.20.1 Forge Oculus/BSL Wraith overlay (index 27),
then continue the remaining modern configurations. The owner's 12 failed active
configuration rows remain independent required work. No production source was
changed by this assistant.

## Durable recovery revalidation — October 7

Deleted temporary inputs reopened previously reviewed configurations. The
[current matrix audit](current-matrix-audit.json) verifies 94 of 110 required
configurations; all 21 artifact/runtime targets remain present. It resolves
historical `/tmp` inputs through recorded, hash-checked durable copies and accepts
an artifact's old or relocated path only when its filename and SHA-256 agree.
Missing temporary files alone do not require another client run. This count
does not replace the original requirements or qualify repaired private stacks.
The [durable input index](research/durable-original-matrix-input-index.json),
[publisher restorations](research/original-matrix-publisher-input-restoration.json)
and individual reproduction records retain exact hashes. Both native Forge 26.x
Iris/Sodium pairs rebuilt to their original archive hashes. The original 1.20.2
NeoForge main artifact was recovered with its exact recorded SHA-256 by restoring
ZIP timestamps; its contents match the fresh maintained rebuild in the
[payload comparison](build/neoforge1202-original-recovered-payload-comparison.json).
The exact classic main artifact and QA jar were subsequently recovered from the
matching source payload/timestamp and original Gradle cache entry. Their five
hash-bound configurations now pass the executable evidence audit; the
[reconstruction record](research/classic-exact-artifact-reconstruction.json)
retains the exact hashes and bounded search details.
The exact 1.20.1 Forge main artifact was also reconstructed after five isolated
builds established stable payload, order and compression and recovered the
original two timestamp groups. Its seven original reports now pass the audit;
the [forensic record](research/forge1201-original-artifact-reconstruction-2026-10-07.json)
documents the 4,572 matching source hashes and exact-byte search.
The exact 1.20.1 NeoForge artifact was recovered by the same payload-first
method after all 4,567 recorded source hashes and five isolated builds agreed.
Its four reports now pass; the
[reconstruction record](research/neoforge1201-original-artifact-reconstruction-2026-10-07.json)
retains the timestamp membership and cache search evidence.
The missing 1.20.2 Forge and 1.21.1 Forge archives remain unresolved rather
than being replaced with nonmatching rebuilds. The
[1.20.2 forensic record](research/forge1202-original-artifact-reconstruction-2026-10-07.json)
retains 60 pinned builds and 17,760 rejected timestamp variants. The
[1.21.1 forensic record](research/forge1211-original-artifact-reconstruction-2026-10-07.json)
retains its payload comparison, 38,520 rejected archive variants and complete
Gradle cache search. Their historical reports remain open until exact inputs are
recovered or equivalent configurations receive new hash-bound evidence.

The exact recovered 1.20.2 NeoForge artifact has fresh installed/shaders-disabled
evidence with a **private OptiFine compatibility loader** in the
[row 93 diagnostic run](durable-non262-lane/neoforge1202-optifine-disabled-3df68c-index93-20261007/report.json).
Both entities' six scenes, native states, material/GUI controls, damage and rain
checks, and native clean shutdown completed. All 39 fresh captures have
capture-specific hash-bound reviews, and the
[scoped audit](durable-non262-lane/neoforge1202-optifine-disabled-3df68c-index93-20261007/scoped-matrix-audit.json)
passes without gaps for that private stack. The publisher OptiFine I7 pre1
disabled row remains incomplete, as do its active BSL and Complementary rows.

The private Forge 1.20.2 Complementary outline candidate now has a
[full v6 behavioral trial](stack-revisit/1.20.2-forge-optifine-native-outline-mask-shader-full-v6/report.json):
78 fresh captures, six scenes for both entities, native states, materials and GUI
controls, menu toggles, and clean shutdown. All required behavioral frames have
hash-bound visual review, and its
[scoped evidence audit](stack-revisit/1.20.2-forge-optifine-native-outline-mask-shader-full-v6/scoped-evidence-audit.json)
has no gaps. The
[same-scene v5 entity pair](stack-revisit/1.20.2-forge-optifine-native-outline-mask-shader-scoped-v5-paired-interiors/report.json)
retains Ghost's gray face and Wraith's dark purple interior with white outlines.
The [fresh paired performance trial](research/optifine1202-outline-paired-performance-v3.json)
completed six hash-verified 1,800-frame batches per candidate with active
Complementary, native Glowing acknowledgment, 10-second warmups and clean game
exits. All three Glowing repeat medians increased with the outline agent by
0.409–0.453 ms; the median of repeat medians rose 2.13%. Ordinary frame times
were approximately flat. The paired active-pack frames show a restored outline
but darker Wraith interiors, so this private extra pass is rejected. The
same-active vanilla interior control, Forge 1.21.1 coverage, and production
integration remain unfinished. The settled active sheep is warmer than its disabled comparison;
that comparison alone does not establish why. A fresh paired active control also
requires acknowledged native HurtTime zero.

The NeoForge active BSL native candidate reached 11 entity-scene captures before
its shader-menu transition failed. Inspection found an accidental default-return
`VideoSettingsScreen.mouseClicked` donor overriding the actual publisher parent's
button dispatch. The
[inheritance repair](research/optifineoforge-publisher/1.20.x/native-gui-inheritance-candidate.json)
removes that exact donor override and preserves the real parent implementation.
The [fresh BSL v3 trial](stack-revisit/1.20.2-neoforge-optifine-native-util-family-candidate-BSL_v10.1.2-durable-native-inherited-ui-v3/report.json)
then opened Shaders and disabled the pack using actual controls. Restoration
failed because full-frame OCR misread its filename. Contrast OCR and the observed
`v`/`4` prefix alias now preserve the complete numeric version and ZIP suffix;
incorrect versions and suffixes remain rejected. That failed run does not certify
the changed loader. The earlier OFF v6 pass also does not certify it.

The [native donor audit](research/neoforge1202-native-default-body-audit.json)
found 21 constant-return donor methods requiring semantic investigation, excluding
four matching legitimate native constant bodies. Four GL backup/restore methods
were deliberately empty in the old builder. A
[real GL-state prototype](research/neoforge1202-real-gl-backup-candidate.json)
now retains actual pinned native cache operations and thread guards, verifies
publisher cache ABI and method stacks, and scopes current-thread registration
only before render initialization with an actual current GLFW context. It restores
the previous registration on normal and exceptional exit. Runtime validation
has not started because its admission attempt returned 75 with no profile. Two
additional null-return donor methods for sign and skull render bounds now carry
their [exact pinned NeoForge bodies](research/neoforge1202-native-gl-bbox-candidate.json).
Their [offline check](research/neoforge1202-native-bbox-body-check.json) passed
strict Java compilation, publisher member-signature checks and ASM method-stack
verification; the private candidate is also frozen under its verified hash in
`candidate-dependencies/`. Its [fresh BSL v5 scoped run](stack-revisit/1.20.2-neoforge-optifine-native-real-gl-bbox-BSL-v5-scoped/report.json)
entered the world normally, captured 56 fresh frames, acknowledged 95 scene
commands, observed active/OFF/restored states for both entities, completed
native state and surface controls, and exited the game cleanly. The
[scoped audit](research/neoforge1202-private-bsl-v5-scoped-audit.json) found no
gaps; every captured framebuffer was visually reviewed and hash-bound. This
is a private candidate and only an indoor BSL diagnostic, not an original-stack
or full six-scene pass. Fifteen other donor findings still require investigation.
The old builder's no-new-class-
stubs flag did not establish that all retained donor method bodies were real.
Original exact configurations remain unfinished.

Forge 26.x native compatibility trials advanced through actual atlas-format and
sprite-ownership failures, retaining each failed launch. The latest
[mipmap repair](research/optifine26-native-mipmap-blender-candidate.json)
adds the exact publisher color-blender overload while retaining all native
mipmap methods. The actual transformed native atlas, loader and mipmap methods
pass bytecode stack verification on both pinned Forge archives in the
[offline check](research/optifine26-mipmap-blender-offline-check.json).
A [native-method preservation check](research/optifine26-native-method-preservation-check.json)
also verifies byte-identical unrelated native method bodies on both pins.
The [v6 entry trial](stack-revisit/26.2-forge-optifine-native-durable-options-quad-mipmap-blender-v6-entry-control/report.json)
acknowledged the exact confirmation button and entered the world, then failed
terrain tessellation on `BlockState.hasEmissive()`. The
[native emissive-state candidate](research/optifine26-native-emissive-state-candidate.json)
retains the native constructor and Forge interfaces and merges the actual
publisher's guarded emissive predicate comparison and getter. It uses the
native public `properties()` accessor for the real property object. Its
[second offline check](research/optifine26-native-emissive-state-offline-check-v2.json)
passes strict compilation, actual method stack verification and unrelated-native
method preservation on both pins. The first offline attempt rejected an end-label
handling error and remains recorded. The [v7 native runtime](stack-revisit/26.2-forge-optifine-native-durable-options-quad-mipmap-blender-v7-emissive-state/report.json)
then logged the player joining the world and advanced beyond that failure, before
terrain compilation failed on `FluidRenderer.getFluidModels()`. The
[fluid-model accessor candidate](research/optifine26-native-fluid-model-candidate.json)
returns the real pinned renderer field; it preserves all 14 original native
fluid methods byte-identically on each pin in the
[offline verification](research/optifine26-native-fluid-model-offline-check.json).
The [v8 isolated diagnostic](stack-revisit/26.2-forge-optifine-native-durable-options-quad-mipmap-blender-v8-fluid-model/report.json)
accepted native world commands and captured Wraith indoors. Its fresh full
framebuffer was visually inspected. The native world then saved all dimensions
and returned to the actual title menu, but full-frame OCR missed Quit Game;
that run remains failed with cleanup evidence and no clean-exit claim. A
contrast pass over the full fresh pixels now recognizes the exact label with
its actual detected bounds. The guarded rule does not infer a button position.
The [fresh v9 diagnostic](stack-revisit/26.2-forge-optifine-native-durable-options-quad-mipmap-blender-v9-title-control/report.json)
completed the same native indoor capture and menu-driven Minecraft shutdown.
Its current full framebuffer and title frame were inspected, shader state was
observed false, and the game PID is absent after cleanup. Forced private Prism
launcher cleanup is recorded separately from the native game exit. This scoped
private pass does not qualify full OFF scenes, active packs, state controls or
material/GUI coverage. Full behavioral and active-pack coverage remains unfinished.
An initial active BSL v10 launch failed in diagnostic-agent premain because its
log path retained a stale output directory; the [saved exception](research/forge262-optifine-v10-agent-log-failure.json)
classifies it as setup failure. The serial-runner preflight now rejects an
unavailable agent-log parent before client setup, with focused tests. The
corrected [v11 active attempt](stack-revisit/26.2-forge-optifine-native-fluid-v11-BSL-indoor/report.json)
entered the world on pinned Forge 65.1.2 but did not activate BSL. Its client
log identifies OptiFine's three-argument reflective call to
`FramePassManager.insertForgePasses`; this pinned Forge method takes four
arguments, with `DeltaTracker` fourth. Forge 64.0.8 still takes three. A
[26.2-only private bridge](research/forge262-optifine-framepass-v12-candidate.json)
now appends the existing render argument. The
[offline checker](research/forge262-optifine-framepass-offline-check.json)
verified both exact Forge signatures, one changed call and valid method stacks.
Further [v11 bytecode inspection](research/forge262-optifine-v11-active-failure-analysis.json)
found the original K2 preview also sets its shader-pack blocked flag
unconditionally. Its own K1 preview lacks that instruction. The
[v14 private bridge](research/forge262-optifine-pack-enable-v14-candidate.json)
removes only K2's forced-disable pair while retaining the antialiasing and
Fabulous Graphics checks. Its shader-class selection requires an explicit
26.2-only diagnostic opt-in; the older preview's shader class remains native.
The [offline check](research/forge262-optifine-pack-enable-offline-check-v14.json)
passes strict compilation, pinned-signature comparison and method-stack
verification. It has not passed a client run or qualified the original
publisher stack.
The first v14 launch failed earlier in agent premain because its generated
donor argument included a second `-javaagent:` prefix. The
[saved failure](research/forge262-optifine-v14-agent-donor-failure.json) is a
manifest error, not a pack test. The runner now checks both private agent and
donor archive paths before profile creation; the corrected v15 manifest passes
that preflight. The [v15 run](stack-revisit/26.2-forge-optifine-native-pack-enable-v15-BSL-indoor/report.json)
logged BSL v10.1.2 as loaded, then crashed before game input while creating its
first dynamic texture. The [crash analysis](research/forge262-optifine-v15-gltexture-crash-analysis.json)
traces the null shader texture ID to the private bridge omitting K2's
`GlTexture` additions. A v17 private candidate grafts the exact shader ID
members and publisher cleanup call onto pinned Forge 65.1.2's native texture
class while preserving its other lifecycle bodies. Its [offline bytecode check](research/forge262-gltexture-v17-offline-check.json)
passes. The [v17 client](stack-revisit/26.2-forge-optifine-native-gltexture-v17-BSL-indoor/report.json)
loaded BSL and passed the earlier texture crash, then stopped before game input
at the missing `FogRenderer.setShadersFog` hook. The
[version-matched fog analysis](research/forge262-optifine-v17-fog-crash-analysis.json)
also identifies the required `GpuBuffer` and `GpuBufferSlice` metadata path. A
v18 private bridge carries that metadata and passes
[strict offline verification](research/forge262-fog-v18-offline-check.json).
The [v18 client](stack-revisit/26.2-forge-optifine-native-fog-v18-BSL-indoor/report.json)
loaded BSL and reached GUI rendering, then failed at K2's missing
`GuiRenderer.isRenderGui` hook. The [saved crash](research/forge262-optifine-v18-gui-crash-analysis.json)
is still a failed run with zero behavioral captures. A v19 private candidate
adds the exact publisher GUI state accessor around pinned native rendering and
passes [offline verification](research/forge262-gui-v19-offline-check.json);
the [v19 runtime](stack-revisit/26.2-forge-optifine-native-gui-v19-BSL-indoor/report.json)
exposed a missing GUI class-selection entry and crashed before input. The v20
bridge selected that class, passed its [offline check](research/forge262-gui-v20-offline-check.json),
then reached GUI drawing before a native `GameRenderer.hudProjection` access
error. The v21 bridge exposed that exact pinned field and passed its
[offline check](research/forge262-gui-v21-offline-check.json). Its
[active-BSL run](stack-revisit/26.2-forge-optifine-native-gui-v21-BSL-indoor/report.json)
reached normal-menu world entry, then crashed on the first world frame because
`Shaders.dfb` was null. The [crash analysis](research/forge262-optifine-v21-framebuffer-crash-analysis.json)
records the fresh menu frames and zero entity captures. None of these private
runs qualifies the original publisher stack or closes its active-pack rows.
The [v22 diagnostic bridge](research/forge262-gui-v22-offline-check.json)
adds the publisher's shader frame lifecycle calls around the pinned native
`GameRenderer.renderLevel` body. Strict compile and offline bytecode checks pass.
Its [active BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v22-BSL-indoor/report.json)
reached shader initialization before a missing pinned
`GlDevice.getGlCommandEncoder` method crashed the first world frame. The
[crash analysis](research/forge262-optifine-v22-encoder-crash-analysis.json)
retains the six fresh menu frames and zero entity captures. A v23 private
candidate exposed the exact native encoder field through the publisher getter
and passed [offline verification](research/forge262-gui-v23-offline-check.json).
Its [packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v23-BSL-indoor/report.json)
reached normal-menu world entry, then crashed because publisher `Shaders` could
not access the pinned package-private `GlCommandEncoder` class. The
[v23 failure analysis](research/forge262-gui-v23-failure-analysis.json) retains
six fresh menu frames and zero entity captures. A v24 private bridge exposed
that native class as public and passed [offline verification](research/forge262-gui-v24-offline-check.json).
Its [packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v24-BSL-indoor/report.json)
reached shader initialization before failing on missing native
`GlCommandEncoder.useVanillaProgram()`. The [v24 failure analysis](research/forge262-gui-v24-failure-analysis.json)
retains five fresh menu frames and zero entity captures. A v25 private bridge
copied that exact publisher method into the native encoder and passed
[offline verification](research/forge262-gui-v25-offline-check.json). Its
[packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v25-BSL-indoor/report.json)
advanced into framebuffer setup before failing on missing native
`RenderTarget.hasFramebuffer(int)`. The [v25 failure analysis](research/forge262-gui-v25-failure-analysis.json)
retains six fresh menu frames and zero entity captures. A v26 private bridge
copied the publisher's framebuffer-query methods into the matching pinned
native classes and passed [offline verification](research/forge262-gui-v26-offline-check.json).
Its [packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v26-BSL-indoor/report.json)
reached shader `beginRender` before failing on missing native
`BossHealthOverlay.getBossName()`. The [v26 failure analysis](research/forge262-gui-v26-failure-analysis.json)
retains five fresh menu frames and zero entity captures. A v27 private bridge
copied that exact publisher HUD method into the native class and passed
[offline verification](research/forge262-gui-v27-offline-check.json). Its
[packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v27-BSL-indoor/report.json)
reached shadow-map rendering, then failed because publisher `ShadersRender`
could not access pinned private `Camera.createProjectionMatrixForCulling()`.
The [v27 failure analysis](research/forge262-gui-v27-failure-analysis.json)
retains five fresh menu frames and zero entity captures. A v28 private bridge
exposed that exact pinned method and passed [offline verification](research/forge262-gui-v28-offline-check.json).
Its [packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v28-BSL-indoor/report.json)
reached shader shadow-frustum setup before failing on missing native
`GameRenderer.getRenderDistance()`. The [v28 failure analysis](research/forge262-gui-v28-failure-analysis.json)
retains six fresh menu frames and zero entity captures. A v29 private bridge
copied that exact publisher getter into the pinned renderer and passed
[offline verification](research/forge262-gui-v29-offline-check.json). Its
[packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v29-BSL-indoor/report.json)
reached shader shadow-map rendering before failing on missing native
`Camera.isDebugFrustum()`. The [v29 failure analysis](research/forge262-gui-v29-failure-analysis.json)
retains six fresh menu frames and zero entity captures. A v30 private bridge
copied that exact publisher getter into the pinned camera and passed
[offline verification](research/forge262-gui-v30-offline-check.json). Its
[packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v30-BSL-indoor/report.json)
advanced through shadow rendering to the final shader composite, then failed
on missing native `GlCommandEncoder.bindFramebuffer(RenderTarget)`. The
[v30 failure analysis](research/forge262-gui-v30-failure-analysis.json) retains
four fresh menu frames and zero entity captures. A v31 private bridge copies
that exact publisher method into the pinned encoder and passes
[offline verification](research/forge262-gui-v31-offline-check.json). Its
[packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v31-BSL-indoor/report.json)
reached terrain tessellation before failing on missing native
`BlockState.getBlockId()`. The [v31 failure analysis](research/forge262-gui-v31-failure-analysis.json)
retains five fresh menu frames and zero entity captures. A v32 private bridge
copied the publisher's block ID, metadata and location getters with their cache
fields into the native state and passed [offline verification](research/forge262-gui-v32-offline-check.json).
Its [packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v32-BSL-indoor/report.json)
reached entity submission, then failed because OptiFine's player-items layer
received a null `EntityRenderState.entity`. The [v32 failure analysis](research/forge262-gui-v32-failure-analysis.json)
retains five fresh menu frames and zero entity captures. A v33 private bridge
populates that field in the pinned native entity-state extractor and passes
[offline verification](research/forge262-gui-v33-offline-check.json). Its
[packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v33-BSL-indoor/report.json)
then crashed at the player cape layer on the missing publisher
`AbstractClientPlayer.getLocationCape()` API. A v34 private bridge grafts the
publisher cape methods, fields and constructor initialization onto the pinned
native player class. Its [offline check](research/forge262-gui-v34-offline-check.json)
passes strict compilation and method-stack verification. The
[v34 packaged BSL trial](stack-revisit/26.2-forge-optifine-native-gui-v34-BSL-indoor/report.json)
entered the world, acknowledged the Wraith summon and active shader state, and
exited cleanly. Both fresh indoor entity and full-framebuffer captures are
entirely black. The [hash-bound visual analysis](research/forge262-gui-v34-runtime-analysis.json)
retains that failure and the logged OpenGL uniform errors. This is no entity
visual pass or low-light readability evidence. The
[v35 encoder diagnostic](research/forge262-gui-v35-runtime-analysis.json)
replaced the pinned encoder with the exact publisher class and exposed a missing
`GlTexture.sampler` constructor initialization before any input. The v36 bridge
added that exact publisher initialization to the native texture constructor;
[offline checks](research/forge262-gui-v36-offline-check.json) passed and the
[packaged runtime](research/forge262-gui-v36-runtime-analysis.json) entered the
world and exited cleanly, but both active-pack entity/framebuffer images remained
black. A guarded v37 forced program-bind diagnostic also passed offline checks,
entered the world and exited cleanly, with the same black captures in its
[runtime analysis](research/forge262-gui-v37-runtime-analysis.json). Encoder
substitution and a forced bind are therefore insufficient; the render target
and composite path remain under investigation. None of these private diagnostics
qualifies the original publisher stack. The
[v39 final-composite trace](research/forge262-gui-v39-runtime-analysis.json)
records 1,647 entries and exits with complete draw framebuffers and matching
actual/expected shader programs. The
[v40 framebuffer trace](research/forge262-gui-v40-runtime-analysis.json)
records 1,640 entries and exits: its center source read returned zero before
the final composite and its center game read returned opaque black afterward.
Later error checkpoints showed this per-frame pixel read could raise an OpenGL
invalid operation, so its source-pixel value does not establish attachment
contents. Both fresh game and full-framebuffer captures remain black. These traces are
private diagnostics, not an active-pack entity pass. The
[v41 startup failure](research/forge262-gui-v41-offline-check.json)
exposed an omitted publisher `GlDevice` donor in the private bridge. The
[corrected v42 trial](research/forge262-gui-v42-runtime-analysis.json)
applied the exact K2 shader-mode emulated direct-state and vertex-array
accessors on pinned Forge 65.1.2, entered the world, and exited cleanly.
Its fresh entity and framebuffer captures remain entirely black. The
[v43 composite-quad check](research/forge262-gui-v43-runtime-analysis.json)
reported no error immediately after the draw. The
[v44 checkpoint trial](research/forge262-gui-v44-runtime-analysis.json)
revealed that the per-frame pixel-read probe itself could introduce the
repeated `composite7` invalid operation. With that read removed, the
[v45 run](research/forge262-gui-v45-runtime-analysis.json) had no repeated
`composite7` errors, but its fresh active-pack Wraith capture remained fully
black. Three one-time initialization/stage errors remain. The shader-mode
device adapter and clean diagnostics narrowed the failure; they did not
repair active-pack rendering. The
[publisher input freeze](research/forge262-optifine-publisher-input-freeze.json)
retains hash-verified local copies of the exact K2 preview and extracted patched
classes used by these trials under `candidate-dependencies/`; it does not change
the pinned Forge runtime or qualify shader rendering. The
[shader-reference audit](research/forge262-shader-reference-diff.json) records
254 direct publisher calls absent from pinned class declarations, including
calls that may be inherited or supplied by OptiFine's own replacements. It is
diagnostic scope only; each relevant call still needs exact API and runtime
verification. None of these private runs qualifies the original publisher
stack or closes its active-pack rows.
The v5 isolated runtime reached the rendered main menu and normal world selection
before an unrecognized experimental-confirmation label stopped entry. Its
[failed entry report](stack-revisit/26.2-forge-optifine-native-durable-options-quad-mipmap-blender-v5/report.json)
retains the actual frame and OCR text. The owned run was interrupted; cleanup
required SIGKILL after SIGTERM, so clean shutdown is not claimed. A guarded
recognition rule accepts the exact observed button alias only beside the native
confirmation title and backup control. A fresh run is required. These checks
do not qualify shader activation or entity rendering.

The current Forge 1.21.1 checkout passed its
[fresh strict build](build/forge1211-outline-current-strict-build.log), including
the lighting companion. Its
[frozen artifacts](build/forge1211-outline-current-frozen-artifacts.json)
retain source hashes and an unchanged-source check across the build.
The [server record](build/forge1211-outline-current-server/1.21.1-forge.json)
shows readiness, native world saves, no remaining owned processes and a released
port. Gradle exited 1 after the harness's stdin/SIGINT stop and TERM fallback;
that launcher outcome is retained separately from the native shutdown evidence.
The [Forge 1.21.1 outline bytecode check](research/forge1211-outline-all-bytecode-check.json)
accepts all four exact publisher transformation sites and verifies every method
stack and retained signature. Its prepared client trial now uses a
[durable version-native world](research/forge1211-outline-frozen-world.json) and
a separate evidence log. It remains prepared, not runtime-tested.

Ordinary clients acquire the admission lock before profile creation. A busy slot
returns 75 without preparing a profile. At most one bounded admission wait is
used; GPU captures remain serial and isolated. The fresh paired performance
manifests measured ordinary and acknowledged native `Glowing=1` entities
separately; their result is linked above. Earlier prepared manifests measured
only the ordinary state before later controls enabled outlines. OCR retains exact recognized labels/versions, uses inspected pixel-font
aliases and fresh menu tiles, and is frozen per future run. Failed menu attempts
and cleanup evidence remain saved. The latest
[focused lighting/evidence/harness check](build/durable-recovery-focused-tests-exact-bsl-menu.log)
passed 46 tests; no acceptance assertion was removed.

## Implementation and checked code

Wraith has an independent shader block-light floor, selected as 13 after
comparing 10 through 15. Ghost retains its established floor of 10. The native
no-shader paths remain separate. Classic brightness overrides, modern renderer
hooks including Fabric 1.20.x/1.21.1, and 26.x render-state paths query optional
integrations during rendering. The community port uses its actual active-state
service rather than an assumed Iris API.

The [floor comparison](floor-full-scenes-comparison.json) records the actual
pack/scene trials. The [mask rejection](mask-full-scenes-rejection.json) records
the restrained facial-mask experiment, repeated frame-time measurements and
visual limitations. The trial did not improve the full face or silhouette
sufficiently; no additional emissive pass was added to production renderers.

The actual checkout has passed all 16 repository-pinned builds with its warning
gates and all 16 server smoke checks. Subsequent classic UV and Forge 26.x
Infuser changes, and the Forge 1.21.1 neighbor-update compatibility hook, have
their own strict rebuilds and server checks. The
[current artifact inventory](build/matrix-current-artifacts.json) records those
artifacts, source hashes and build evidence. The latest
[source recheck](build/current-source-recheck-outline-trials.json) finds a concurrent
Forge 1.21.1 lighting-companion mixin change. Its
[current pinned rebuild](build/forge1211-current-companion-build-result.json) passes
and every main-jar entry matches the tested immutable artifact; ZIP packaging
metadata changes its archive hash. All seven main-mod configurations have fresh
capture sequences, while Complementary’s original active outline verdict remains
reopened. Main-only captures do not certify changed companion rendering. The
[focused checks](build/focused-current-recovery-tests.log) pass 32 tests for
lighting, optional integrations, transitions, harness failures and evidence.

Classic shader-only Wraith geometry now uses native UV offsets while preserving
its original no-shader model. Both Forge 26.x Infusers use the target's native
container synchronization so the client receives the input and fuel slots.
Fresh captures verify the populated GUI; opening an empty screen is not accepted.

## Behavioral evidence

All 21 no-integration baseline configurations currently meet the hash-bound
evidence checks. At the latest reconciled audit, 94 of 110 exact
configurations pass. The 1.20.2 and 1.21.1 Forge baselines were rerun against
their current immutable artifacts and provenance, and each set of 33 behavioral
captures passed a fresh hash-bound review. The 1.20.2 Forge publisher-preview
OptiFine installed/shaders-disabled row was likewise rerun with all 33 behavior
captures reviewed and exact runtime inputs bound. The matching 1.20.2 Forge
publisher Oculus/Embeddium installed/shaders-disabled row now has equivalent
fresh reviewed current-artifact evidence. The 26.2 Forge OptiFine
installed/shaders-disabled row also passes after its admission bridge selected
the publisher-matched `BlockOutlineRenderState` with `LevelExtractor`. The
1.20.2 Forge publisher Oculus/Embeddium active BSL 10.1.2 row now passes with
all shader off/restored controls and 37 behavioral captures reviewed. The matching
Complementary Reimagined 5.9.3 row also passes with its full shader off/restored
sequence and 37 fresh, hash-bound reviewed behavioral captures. The 1.20.2 Forge
publisher OptiFine preview with BSL 10.1.2 active now also passes its complete
toggle sequence and 57 required hash-bound reviewed captures; its matching
Complementary Reimagined 5.9.3 row also passes with 57 required hash-bound
reviewed captures. The 1.21.1 Forge
publisher Oculus/Beddium installed/shaders-disabled row now passes against the
current immutable artifact with 33 hash-bound reviewed behavioral captures; its
BSL 10.1.2 active successor also passes the full off/restored toggle sequence
with 37 hash-bound reviewed captures, and its Complementary Reimagined 5.9.3
successor passes the same sequence with 37 reviewed captures. The 1.21.1 Forge
publisher OptiFine J1 installed/shaders-disabled row also passes with 33
hash-bound reviewed captures and all native controls acknowledged; its BSL
10.1.2 active successor passes the complete off/restored toggle sequence with
57 hash-bound reviewed captures, and the matching Complementary Reimagined
5.9.3 successor passes the same sequence with 57 reviewed captures.
That count is not all-target shader
completion. Each accepted report binds commands, live shader state, native
entity controls, surface fixtures, fresh screenshots and framebuffer captures,
visual reviews, exact dependencies and artifacts, isolation and clean exit.

Classic BSL's compatible-version placeholder is resolved by the unmodified
publisher BSL 8.2.09 archive. Its publisher metadata explicitly includes 1.7.10.
The [full classic report](classic-native-uv-final/1.7.10-forge-bsl8209-publisher-native-full-controls/report.json)
has 49 reviewed captures covering both entities, six scenes, shader toggles,
native states and surfaces. Earlier BSL shader compilation failures and the
modified syntax trial remain separate evidence, not passes for their archives.

All client runs use owned Xvfb displays at 1280×720×24, unset Wayland routing,
null audio and verified isolated GPU routes. Runs on each GPU are serialized.
The [VirtualGL 3.1.5 Debian input](research/durable-virtualgl-tooling.json)
is retained under its publisher SHA-256 in `candidate-dependencies/`, and a
fresh extraction matches the `vglrun` binary used by the test harness.
The reboot also removed the old `/tmp` OCR environment. A Python 3.12 OCR
environment now lives under `~/.local/state/useful-tools-spectral/ocr`; its
[setup record](research/persistent-ocr-recovery-20261128.json) includes package
versions and a successful read of a saved framebuffer. The harness defaults to
this persistent path and still accepts an explicit `--ocr-python` override.
This repairs setup for future runs; it does not invalidate or rerun accepted
captures.
The harness now keeps one copied test world visible, verifies native command
receipts and actual hurt ticks, clears menu tooltips, waits for the real title
screen after saving, and cleans only owned resources. Rejected commands,
missing captures and premature shutdown attempts remain failures.

## Outstanding configurations

The audit retains every unverified or failed row. Required original OptiFine
combinations remain present while exact packaged-runtime repairs and maintained
ports are investigated. Private diagnostic agents and prepared dependency
payloads are recorded separately and cannot certify an unchanged publisher jar.

The [1.20.2 NeoForge Zenkai audit](research/zenkai1202-neoforge-publisher-audit-20261128.json)
classifies the latest publisher binary failure at dependency loading: its
Forge-only Oculus mixin requests Forge `LoadingModList` on pinned NeoForge
20.2.93. The publisher labels its 1.20.2 file Forge, and the separate private
NeoForge QA2 adaptation does not certify that publisher configuration. Rows
87–89 remain incomplete while version-matched alternatives are investigated.

The published 26.2 Forge community port's lack of terrain/entity gbuffers remains
an active-pipeline coverage gap. Its installed-disabled native controls pass on
Forge 65.1.2; that does not establish full active entity-pipeline coverage.
Additional native Iris port evidence is a separate configuration.

The ongoing OptifiNeoforge 1.20.2 experiment builds publisher source specifically
for NeoForge 20.2.93, with exact mapping inputs and native member donors. The
[candidate provenance](research/optifineoforge-publisher/1.20.x/prepared-native-candidate.json)
retains unresolved references and explicitly does not certify the candidate.
Build success, remapping success and a shader menu alone do not replace the
required fresh behavioral evidence.

A [published OptifiNeoforge 2.0.0+mc1.20.2 release](research/optifineoforge-publisher/1.20.x/published-release-20261001.json)
now provides a version-matched bridge: its metadata permits the pinned NeoForge
20.2.93, and its release JAR is retained with a verified hash. The publisher's
installation instructions require rebuilding the user's original I7 pre1
OptiFine archive into a patched payload. The bridge contains no OptiFine
classes. This supplies a reproducible diagnostic route, but no client was run
with this release here and the transformed payload cannot be counted as a pass
for the untouched publisher-archive row. A source comparison with the previous
private candidate shows only a documentation change, so this release does not
itself repair that candidate's runtime gaps. That row remains incomplete.

The Forge 1.21.1 client compatibility mixin restores the exact pinned native
`Direction.getUpdateOrder()` hook only if it is absent after class replacement.
Its cached immutable order and preservation of an existing hook pass the
[focused JVM check](build/forge-direction-compatibility-tests.log).
[Fresh packaged runs](forge1211-production-native-direction-configurations.json)
use the original OptiFine J1 archive without the diagnostic repair agent.

Private community-port source trials on Forge 65.1.2 preserve matching GLSL
interpolation qualifiers and extension-directive order. The first qualifier
candidate compiled and executed Complementary's fullscreen stage, but the
harness rejected the publisher's activation label without its `.zip` suffix.
The exact-label check now accepts that documented form and rejects a different
pack or mere execution message. Original failed reports remain failures; fresh
runs with the corrected harness are required. These changes do not add the
missing entity or terrain gbuffers.

The [Forge 1.20.2 outline control](research/optifine1202-outline-native-disposition.json)
compares an unchanged vanilla sheep under active and disabled OptiFine shaders.
OptiFine’s native `shouldShowEntityOutlines()` returns false while shaders are
active. Both sheep and Wraith match that behavior; their native white outlines
return when disabled. The active Complementary row retains its outline
disposition for acceptance reconciliation.

The private community fullscreen correction now has a [complete native trial](research/community262-fullscreen-native-result.json)
and a [reproducible source patch](research/community262-source-compatibility.patch).
It retains original publisher failures and does not certify entity/terrain gbuffers.

The Forge 1.21.1 Complementary active outline captures were re-inspected and the unsupported white-outline verdict reopened. BSL has an actual glowing shader program; Complementary does not show that rim. The guard-only trial was rejected because ordinary models disappeared. A subsequent [framebuffer trial](research/optifine1202-outline-framebuffer-result.json) restores the rim but still darkens Complementary’s outlined interior; it has not been promoted to production. Paired native frame-time trials are in progress. The previous report is retained beside the corrected report.

### Reconciliation assistant: modern retry and independent audits (2026-11-28)

Continues `/home/braydon/Useful-Tools`, branch `codex/recovery-checkpoint-20261010`,
HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`, preserving existing dirty
shared harness/probe, instructions and evidence files. Full scope remains all
16 artifacts / 21 runtimes / 60 stack checks; the 110-configuration historical
manifest and current-Wraith overlays are separate evidence dimensions.
Classic current-Wraith overlays 23–25 remain accepted; 57 active configuration
overlays remain before any later acceptance reconciliation.

The assistant's index27 v1 (1.20.1 Forge 47.4.10, Oculus 1.8.0,
Embeddium 0.3.31, BSL 10.1.2) failed before scenes: the copied player started
flying at Y91.75 and died after the initial survival transition. Permissions
were enabled. This is a fixture/automation failure, not shader incompatibility.
[Diagnosis](reconciliation-assist-20261128/modern-diagnosis/index27-v1-diagnosis.json)
and verified failure cleanup retain the original failure. The v2 retry uses a
new helper-owned frozen harness, adding an acknowledged landing platform before
survival; no shared harness or source world was changed. Its input record is
[prepared-modern-retry.json](reconciliation-assist-20261128/prepared-modern-retry.json).
Next action: verify both native mode acknowledgements, then inspect fresh Wraith
captures and native state/toggle readbacks; record cleanup before promoting any
scoped evidence. v2 service and exact owned processes are recorded in
`reconciliation-assist-20261128/resources-retry-index27.jsonl`.

[Independent preflight](reconciliation-assist-20261128/prepared-audit/audit.json)
verified all 45 prepared modern rows, 107 dependency references and 45 pack
hashes. Rows108/109 retain known 26.2 Forge companion-source drift and private
QA inputs retain their candidate qualification.
[Acceptance analysis](reconciliation-assist-20261128/acceptance-analysis/findings.json)
retains original conditional extra-pass gates: the unchanged single-pass design
does not require a new all-target mask/performance campaign. Existing native
outline failures and missing exact-stack runtime/surface evidence stay open;
this analysis does not promote their status.

Index27 v2 subsequently passed all 15 scoped current-Wraith captures and native audit with no gaps. Native save/exit and exact process/display cleanup verified; Prism launcher SIGKILL retained separately. Ledger is now 4/60 current overlays, 56 remaining. The next prepared run is index28: same exact Forge/Oculus/Embeddium stack, Complementary Reimagined 5.9.3, using the verified helper-only landing precondition.

Index28 first service exited75 at09:34 local because the other task owned admission; no test profile/output/client/display was created. See `reconciliation-assist-20261128/index28-v1-admission.json`. Next launch requires owner diagnostic completion and verified free admission; use a new service name and retain the unused output path. No helper runtime remains live.

The independent [four-stack composition](reconciliation-assist-20261128/acceptance-analysis/composed-four-stack-crosswalk.json)
verified 188 retained/current capture-review hashes and found no concrete
remaining behavioral capture for exact configurations23/24/25/27 after combining
unchanged historical evidence with fresh Wraith overlays. Classic baseline21 and
disabled22 plus all three active packs cover its enumerated runtime requirements,
including explicit native-state/no-extra-pass dispositions. Forge1.20.1 still
requires current overlays28/30/31. This recommendation was sent to the main
validation owner for integrated closure; it does not claim other configurations
passed or change their remaining requirements.

Index28 admission retry servicev2 passed all15 current-Wraith captures and native audit. Native rain, mode/scene, loader, removal and save/exit acknowledgements verified. Serviceinactive/MainPID0, markedPIDs empty and owned Xvfb gone; launcher-only SIGKILL recorded separately. Current ledger5/60,55remaining. Reusable `acceptance-analysis/verify_composition.py` supports23/24/25/27/28 without composition gaps. Remaining43 modern commands and strict nonempty-output guards are in `prepared-modern-safe-landing.json` and `launch-modern-safe.py`; next target index30 Forge1.20.1 OptiFine I6 BSL.

Index30 Forge1.20.1/OptiFineI6/BSL10.1.2 passed15 visually inspected current-Wraith captures and native audit with no gaps. Native shutdown and exact cleanup verified; launcher also exited without SIGKILL. Composition verifier supports23/24/25/27/28/30. Ledger6/60,54remaining. Next index31 is the exact historical OptiFineI6 Complementary payload (C59.zip), retaining its pack hash and candidate qualification if any; use `launch-modern-safe.py 31` after checking admission and resource headroom.

Index31 safeland-v1 reached admission-only exit75: main task pre5-bsl-v8.scope owns live game1807317. No helper client/profile created. Admission record retained. Retry after exact owner completion with new service/preflight identity, preserving unused output and prior attempt.

Index31 retry completed runtime but failed visible outline: all15 captures were
inspected,14 pass, and Wraith has no white rim. Native rain/loader/state/save-exit
checks succeeded; serviceinactive/MainPID0/markerPIDs empty and original Xvfb gone.
Launcher-only SIGKILL retained. Main task v9 reused display90 after cleanup;
its resources were verified distinct and left untouched. Fresh scoped audit is
incomplete and the current ledger stays6/60 (54remaining).

Historical index31 Ghost/Wraith outline images were also directly re-inspected:
both lack the rim. Their earlier notes admitted absence but marked glowing-state
exercise pass. The original report is preserved as
`reconciliation-assist-20261128/original-31-report.json`; only those two reviews
and overall visual verdict were reopened. The rerun historical audit is94/110,
with all21 runtimes still represented. Details are in
`reconciliation-assist-20261128/index31-outline-reconciliation.json`.
The exact outline gap remains with the main validation owner's related52/92
investigation. Do not repeat31 unchanged. Next independent helper run is index33
Fabric1.20.1 BSL, via `launch-modern-safe.py 33` after verified admission release
and resource checks; all remaining target/loader/stack scope is retained.

Index33 Fabric1.20.1 BSL passed all15 current-Wraith visuals and native audit; composition verifier supports it with no gaps. Game saved/exited, serviceinactive/MainPID0/markedPIDs empty/Xvfb gone, launcher-only SIGKILL recorded. Ledger7/60,53remaining. Next independent row34 Fabric1.20.1 Complementary via launch-modern-safe.py after live ownership/resource verification. Outline31 remains failed; no unchanged retry planned.

Index34 Fabric1.20.1 Complementary passed15 fresh visual captures and native audit with no gaps, including visible outline/native rain acknowledgement. Native game/launcher/display cleanly exited; no forced launcher kill. Composition verifier now supports23/24/25/27/28/30/33/34; classic and Fabric1.20.1 have no remaining prepared stack compositions, while full all-target goal remains incomplete. Ledger8/60,52remaining. Next independent helper row36 NeoForge1.20.1 BSL via launch-modern-safe.py after current ownership/admission/resource checks. Preserve failed31 and other unresolved exact stacks.

Index36 NeoForge1.20.1 BSL passed15 current-Wraith visual/native checks and composed evidence audit, no gaps. Game saved/exited; serviceinactive/MainPID0/markedPIDs empty/originalXvfb gone. Launcher-only SIGKILL retained; replacementdisplay90 belongs to main outline-1201-srg-label-v1.scope and was untouched. Ledger9/60,51remaining. Next independent helper37 NeoForge1.20.1 Complementary awaits exact main-owner completion/freeadmission; use launch-modern-safe.py37. Scope and reopened31/52/92 retained.

Index37 NeoForge1.20.1 Complementary passed15 visual/native checks, native precipitation/state/loader/save-exit verified. Serviceinactive/MainPID0/markedPIDs empty/Xvfbgone; launcher-only SIGKILL retained separately. Composition verifier supports10 completed overlays; NeoForge1.20.1 now has no remaining prepared stack compositions. Ledger10/60,50remaining. Next39 Quilt1.20.1 BSL then40 Complementary, requiring their own runtime evidence. `acceptance-analysis/exact-stack-identities.json` now maps all60stackchecks/21runtimes to saved exact reports/pins/packs and40 hashverified dependency archives, preserving privatecandidate status and31 original→revised continuity. No full matrix completion claimed.

Index39 Quilt1.20.1 BSL passed 15 current-Wraith visual/native checks and exact cleanup; service inactive, MainPID 0, marked PIDs empty, original Xvfb gone, launcher-only SIGKILL retained. Ledger 11/60, 49 remaining. The helper composition verifier's Quilt artifact lookup is repaired: it selects the documented unchanged Fabric JAR while retaining independent exact Quilt runtime, integration, baseline and disabled checks. The rerun supports all 11 completed overlays with no composition gaps; index39 uses Quilt baseline3 and disabled38. This does not promote full-matrix acceptance. Next40 Quilt Complementary.

Index40 Quilt1.20.1 Complementary passed all15 fresh Wraith visuals and native audit, including outline, precipitation/state/loader/save-exit. Exact marked game1857275/Xvfb1856798 gone; serviceinactive/MainPID0. Launcher1856843 SIGKILL retained separately; replacementdisplay90 belongs to main Mixinpilotv2 and was untouched. Composition verifier now supports12 completed overlays without gaps; ledger12/60,48remaining. Branch codex/recovery-checkpoint-20261010 at /home/braydon/Useful-Tools HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed retained; shared dirty harness/probe/docs and corrected31/52/92 reports preserved. Next helper row42 Fabric1.20.2 BSL, then43 Complementary, after main pilot completion and verified free admission/resources. Full16artifacts/21runtimes/60stackchecks/110configuration scope remains. prepared-audit/remaining-active-gap-inventory.json accounts for all60 active rows and12 omitted historical failures; no exact publisher passes inferred from private diagnostics.

The corrected private packaged Mixin pilot for 1.20.1 Forge47.4.10 +
OptiFine I6 + Complementary C59 completed on owned Xvfb :90
(1280x720x24, `ALSOFT_DRIVERS=null`). Its report has 32 fresh captures,
active pack/readback, accepted native `Glowing:1b` and `Glowing:0b` commands,
shader-off/restored controls, no shader compile errors or black entity scenes,
and clean client exit. Direct review of `wraith-outline.png` found the white
rim around the visible Wraith with purple interior retained; the indoor and
shader-toggle images were also reviewed. Exact hashes and the earlier v1
resource-pack packaging failure are in
`research/optifine1201-outline-mixin-pilot-20261128.json`. This private pilot
proves the loader route only; it is not acceptance for the original publisher
stack or a maintained artifact.

The corresponding transform is now integrated into the maintained 1.20.1
Forge main mod source through an OptiFine-conditional Mixin plugin, without
requiring the optional lighting companion. `scripts/build-matrix.sh
1.20.1-forge` passed its strict warning gate and catalog audit on Java17;
`research/optifine1201-production-build-20261128.log` records the result.
The rebuilt main JAR is preserved with source provenance under
`candidate-dependencies/cf75db187b9ccaa37474f9cb80ca86c78e437fda540b9474fb6a0c700994e4fd/`.
The source integration and build do not yet establish runtime behavior;
`optifine1201-outline-production-v1-single.json` is the prepared exact
packaged-client test. Keep index31 and all other unfinished rows open until
fresh evidence from the rebuilt artifact is visually and mechanically verified.

Index42 Fabric1.20.2 BSL v1 failed setup because execute-wrapped zero-change landing fill produced no acknowledgement. All9 source blocks were already smoothstone; retained diagnosis/NBT/capture and verified-failure-cleanup.json record failure, notshader incompatibility. Helper-only directfill harness adds explicit directfill feedback plus SPECTRAL_SAFE_LANDING_READY support assertion; frozenmanifest+34 remaining commands in prepared-direct-fill.json. v2 verified both acknowledgements, all15 fresh visual reviews, native audit and composition gapfree. Exactgame1872636/Xvfb1872332 gone/serviceinactive/MainPID0; launcher1872378SIGKILL separate. Main productionv2 owns replacementdisplay90, untouched. Ledger13/60,47remaining. Next helper43 Fabric1.20.2 Complementary via launch-direct-fill.py43 after mainownerterminal/freeadmission/resource checks. Branch/worktree/HEAD unchanged; full original16artifacts/21runtimes/60stackchecks/110configurations retained. Sourcepreflight snapshot17:29:49UTC preserved in prepared-audit/current-source-drift.json; subsequent main productionoutline edits require fresh scopedcomparison, notblanket invalidation.

Index43 Fabric1.20.2 Complementary passed15 freshWraithvisuals+nativeaudit/composition; directfill/support assertions retained. Game1877897/Xvfb1877555 gone,serviceinactive/MainPID0,no launcherforcedkill. Replacementdisplay90 belongs mainproductionv3,untouched. Ledger14/60 overlays on recorded frozenartifacts,46remaining. New Forge1.20.1 productionJAR changes scoped separately in prepared-audit/outline-scope-20261128T174048Z.json:existingclass/resource bytes unchanged;27/28 need requiredmixin load/no-op check;30/31 need targetedoutline/interior/framebuffer/shadow/toggle evidence. Oldcaptures keep oldartifactidentity; do not certify newhooks using them. Next helper45 Quilt1.20.2BSL via launch-direct-fill.py45 aftermainterminal/freeadmission/resources. Originalfullscope and branch/worktree/HEAD unchanged.

The first maintained 1.20.1 Forge packaged build (`cf75db18`) failed before
gameplay because its Mixin config claimed the helper transform class as a
mixin-package class. The exact `IllegalClassLoadError`, failed report and
owned cleanup are preserved in
`stack-revisit/1.20.1-forge-optifine-outline-production-v1/`; no shader
verdict comes from that run. Marker mixins were moved to a dedicated
`compat.client.mixin` package, leaving the plugin and transform outside it.
The corrected strict Java17 build and catalog audit passed; its immutable
main JAR is `candidate-dependencies/d9c178e5605a91f661f5ef9f45ac0f04fe7e0288f67fcbd610344b85500db8ee/`.

The corrected maintained artifact completed its exact Forge47.4.10 +
OptiFine I6 + Complementary C59 packaged run with 32 fresh captures, active
shader and native Glowing readbacks, shader-off/restored controls, no shader
compile errors or fully black entity scenes, and clean native save/exit.
The owned scope, game PID1882084 and Xvfb PID1881701 are gone. Direct review
found the Wraith's continuous white rim and readable purple interior; the
other 14 Wraith scene captures were reviewed on a hash-linked contact sheet.
Evidence is under
`stack-revisit/1.20.1-forge-optifine-outline-production-v2/`,
including `visual-review.json` and the report. This closes the observed
1.20.1 Complementary outline defect for the rebuilt artifact; keep the old
artifact's failed capture and do not infer all-stack completion. Targeted BSL
and Oculus no-OptiFine checks are prepared/running because the new Mixin
configuration must be qualified on those exact stacks before their prior
accepted evidence is carried forward. Forge1.20.2 and1.21.1 OptiFine outline
gaps remain independent.

Index45 Quilt1.20.2 BSL passed15 freshWraith visuals/nativeaudit and composed evidence. ExactJava1890953/Xvfb1890646/Prism1890695 gone; native save/serverstop/clientStopping verified,serviceinactive/MainPID0. LauncherSIGKILL aftergameexit retained separately; replacementdisplay90 belongs mainBSLproduction-v1,untouched. Ledger15/60 frozenartifactoverlays,45remaining; newForgeproduction qualification remains separate in acceptance-analysis/current-artifact-qualifications.json. Next46 Quilt1.20.2Complementary via launch-direct-fill.py46 afterverifiedmainownerterminal/freeadmission/resourcechecks. Fullscope,branch/worktree/HEAD unchanged.

The same rebuilt 1.20.1 Forge main JAR passed the targeted OptiFine I6 +
BSL10.1.2 run: 31 fresh captures, active shader and accepted native Glowing,
white Wraith rim with readable interior, ordinary day/night/rain/background/
indoor/state scenes, shader-off/restored readbacks, no compile/black-entity
failures, and clean native exit. All15 named Wraith scenes were visually
reviewed on a hash-linked sheet. Its game PID1893715 and Xvfb PID1893390
are gone; launcher-only SIGKILL is recorded separately. The no-OptiFine
Oculus1.8.0/Embeddium0.3.31/BSL10.1.2 package check also passed with 22
fresh captures, including all15 Wraith scenes, active/shader-off/restored
states and clean exit. Its log selected the new Mixin config and explicitly
skipped the absent `net.optifine.shaders.Shaders` target. The owned game
PID1901417/Xvfb PID1901078 and scope are gone. Exact artifact, report,
visual-review and carry-forward identities are in
`research/optifine1201-production-qualification-20261128.json`.

This scoped qualification establishes the rebuilt 1.20.1 Forge outline fix
for exact OptiFine BSL and Complementary stacks and the required Mixin
package loading on the Oculus stack. The old artifact's incomplete index31
remains historically true; its result must be superseded by the new artifact
with explicit evidence links when recomputing the exact-configuration audit.
Do not turn the 94/110 historical audit or the full 21-runtime/60-stack
acceptance matrix green merely from this change. Existing unrelated
1.20.1 Forge behavior may carry forward with old artifact identity and the
unchanged-entry comparison; 1.20.2/1.21.1 OptiFine rows remain open.

Current branch/worktree/HEAD, dirty-file summary, retained scoped passes,
full requested scope and next exact action are recorded in
`research/current-owner-state-20261128.json`. At the latest ledger read,
15/60 current frozen-artifact Wraith overlays were accepted; the historical
exact-configuration audit was 94/110. The authoritative full acceptance
matrix still marks all 21 runtime targets and 60 exact stack checks incomplete
until compositional evidence and unresolved stacks are reconciled. The
1.20.1 production qualification is a scoped improvement, not a relabeling of
old artifact captures. Next investigate the actual 1.20.2 Forge48.1.0 /
OptiFine I7 pre1 native outline pipeline: the prior private bridge produced
head/arm rim but left the torso/tail missing under Complementary; unchanged
Wraith model and texture bytes across 1.20.1/1.20.2 suggest a version-specific
OptiFine behavior, but the mechanism remains a hypothesis. Keep that result
failed/unverified and test any version-native correction on the exact pinned
stack before porting to 1.21.1 or updating counts.

Index46 Quilt1.20.2 Complementary passed15 freshWraithvisuals/nativeaudit/composition; both Quilt1.20.2pack compositions now supported on frozenartifacts. Native save/shutdown verified,serviceinactive/exit0,markedPIDsempty,exactharness1906092/Xvfb1906119/Prism1906164/game1906427 gone. Ledger16/60 frozenoverlays,44remaining. NewForgeproduction qualification staysseparate; main owns its repair/revalidation. Next48 Forge1.21.1BSL via launch-direct-fill.py48 aftercheckingexactcurrentmainowner/freeadmission/resources. Full16artifact/21runtime/60stack/110configuration scope retained, samebranch codex/recovery-checkpoint-20261010 at /home/braydon/Useful-Tools HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed; sharednewForgecode/build andpriorharness/probe/docs changes preserved.

Index48 Forge1.21.1/Oculus1.8.8/Beddium1.0.11/BSL10.1.2 passed15 freshWraithvisuals/nativeaudit; activefullbody/whiteoutline verified. Shaderoff retains originaltransparenttorso; no baselinegeometryrepair claimed. ExactJava1913922/Xvfb1913451/Prism1913522/harness1913327 gone,serviceinactive/exit0,nativesave/shutdown; launcherSIGKILLseparate. MainForge1202diagnostic replacementdisplay1917357 untouched. Ledger17/60 frozenoverlays,43remaining. Next49 exactsameOculusstackComplementary via launch-direct-fill.py49 aftermainownerterminal/freeadmission/resources. MainnewForgeoutline qualification and baselinealphaquestion stayseparate: acceptance-analysis/wraith-original-alpha-investigation.json proves matchingUVs/transparenttexels and helperFabric42shaderoffalso lacks torso, while intendedappearance requires originalrequirements. prepared-audit/production-qualification-update-20261128T180438Z.json verifies new1.20.1ForgeWraith/loading evidence but retains original targetedGhostoutline/interior requirement for changedglobalhooks. Fullscope/branch/worktree/HEAD unchanged.

A new 1.20.2 Forge diagnostic separated the transparent baseline from the
private native-outline bridge regression. The original `wraith.png` torso UV
is transparent (106/110 pixels), while `wraith_shader.png` is opaque there
(110/110). This is the intended shaders-off versus active texture difference;
no baseline geometry defect has been established. The unmodified exact
Forge48.1.0/OptiFine I7 pre1/Complementary active capture already shows a
full Wraith body. A temporary strict-built diagnostic artifact without the
outline bridge also captured the full body indoors, active pack, clean exit;
its `System.err` mask messages were not retained by the launcher, so it does
not prove the exact detector value. The diagnostic source was reverted.
The private bridge's paired pre-Glowing image is the darkened one; isolate
which bridge hook changes ordinary rendering before any 1.20.2 production
port. Evidence and limits are in
`research/forge1202-outline-bridge-body-regression-20261128.json`.

The global outline hooks added to the 1.20.1 Forge main JAR also affect the
original Ghost. Its exact OptiFine I6 BSL and Complementary checks are
recorded below. Earlier Ghost gameplay evidence retains its original artifact
identity, with fresh outline/interior evidence attached for the new JAR.

Index49 Forge1.21.1/OculusComplementary passed15 freshvisual/nativechecks/composition, including activeindoorbody/face andwhiteoutline. Shaderofftransparenttorso matches intendedbaseline per mainownerclarification; no newbaselinefixgate. Exactharness1924883/Xvfb1924912/Prism1924962/game1925203 gone,serviceinactiveexit0,nativesave/shutdown; mainreplacementXvfb1927871 untouched. Ledger18/60 frozenoverlays,42remaining. Next51 Forge1.21.1OptiFineBSL via launch-direct-fill.py51 afterexactmainownerterminal/freeadmission/resources; its independentOptiFinestack doesnotinheritOculuspass. Baselinealpha helperreport updated with ownerclarification; activeindoor/partialoutline remain requiredwhereunresolved. Fullscope/branch/worktree/HEAD unchanged.

Both targeted original Ghost checks on the corrected maintained 1.20.1
Forge artifact completed: exact OptiFine I6 + Complementary C59 and +
BSL10.1.2 each have 32 fresh captures, accepted native `Glowing:1b/0b`
commands, active pack/shader-off/restored readbacks, no compile/black-entity
failures, and clean native save/exit. Direct outline review found a white
rim around the Ghost head with pale interior and cyan flames retained; all15
named Ghost scenes per pack were reviewed on hash-linked contact sheets.
The two owned scopes are inactive and their game/Xvfb PIDs released; each
launcher-only SIGKILL is separately recorded. Their reports and reviews are
added to `research/optifine1201-production-qualification-20261128.json`.
This closes the newly affected Ghost visual requirement for the rebuilt
1.20.1 Forge OptiFine BSL/Complementary stacks. Prior Ghost gameplay and
other surfaces may be composed with old-artifact identity; no old capture is
renamed as new. The scoped supersession below records this qualification;
all unrelated stack/runtime requirements stay open.

The [scoped supersession](research/forge1201-optifine-outline-scoped-supersession-20261128.json)
now links the original 1.20.1 Forge OptiFine BSL and Complementary rows to the
rebuilt artifact's hash-verified Wraith and Ghost reports. It preserves the
original 94/110 historical audit and index31's old-artifact failure. The new
artifact's affected visuals are qualified separately. `/tmp` loss is not itself a reason to
repeat a retained, hash-bound check.

Exact 1.20.2 publisher bytecode inspection found that the private bridge
enables the outline-target clear during `renderLevel`; the publisher rebind
restores the framebuffer binding but not viewport or draw-buffer state by
itself. A later same-scene negative control corrected the visual diagnosis:
the original unmodified OptiFine outline capture already has the dark back
wall and weak Wraith torso. The earlier indoor-versus-outline comparison did
not establish a bridge-caused ordinary-body regression. The private
clear-isolation run produced 33 captures and clean shutdown, but its log did
not confirm the intended `LevelRenderer` transform; it is retained only as
same-scene control evidence. The actual unresolved defect is the prior bridge's
partial white rim, covering head/arms but not torso/tail. The updated
[research record](research/forge1202-outline-bridge-body-regression-20261128.json)
links both captures and narrows the next test to outline-mask texture/alpha.
No 1.20.2 production change or acceptance pass is claimed.

The [owner's scoped acceptance integration](research/seven-runtime-acceptance-integration-20261128.json)
verified the saved original controls, source-difference proof, current Wraith
overlays, and new 1.20.1 Forge production Ghost/Wraith qualification before
marking seven exact runtime rows and their 17 stack checks complete in the
[authoritative matrix](../acceptance-matrix.json). The original requirements
and 110-row historical audit were not changed. **14 runtime rows and 43 stack
checks remain incomplete**, including Forge 1.20.2 OptiFine and Forge 1.21.1
OptiFine Complementary. The full lighting goal is still open.

Index51 Forge1.21.1/OptiFineBSL v1 failed restore-menu OCR:actualBSL_v10.1.2.zip readBSL_v1@.1.2.zip three times;7captures/failure/cleanup preserved. Helper-only frozenmatcherdiff[0a]to[0a@] retainedsuffix/unique/nativeassertions, prepared-ocr-at51-retry.json. v2passeduniqueobservedlabelmatch andnativetrue-false-true shaderstate, all15freshvisual/nativeaudit+composition,indoorbody/face+thinwhiteoutline verified. Exactharness1948474/Xvfb1948501/Prism1948551/game1948895 gone,serviceinactiveexit0,nativeshutdown;launchercleanup separatelyrecorded. Ledger19/60 frozenoverlays,41remaining. Next54 Fabric1.21.1BSL via launch-direct-fill.py54 afteractualowner/freeadmission/resources;52Complementaryfailedoutline remainsmainrepair-owned,notcoveredby51. Fullscope/branch/worktree/HEAD unchanged.

Index54 Fabric1.21.1BSL passed15freshvisual/nativechecks/composition;indoor/fullbody/whiteoutline verified,intendedoffbaseline retained. AllfourownedPIDs1954624/1954649/1954699/1955020 gone,serviceinactive0,nativeshutdown; mainclear-isolation-v1 replacementdisplay untouched. Ledger20/60 frozenoverlays,40remaining. Reviewer ownsnext55 after exactmainclear-isolation-v1Python1955332/Java1958376/Xvfb1958022terminal+locksfree. Reconciliation acceptance-analysis/runtime-completion-recommendation-19-overlays.json supports7runtimeclosure recommendations including newForgeGhost+Wraithproductionqualification;14othersretainexplicitmissingindices,notblanketnewcampaign. Sharedstatusnotpromotedpendingmainintegration. Scope/branch/worktree/HEADunchanged.

Index55 Fabric1.21.1 Complementary passed all 15 fresh visual/native checks and composition, including indoor body/face and white outline. Intended shader-off baseline retained. Exact harness1966868, Xvfb1966894, Prism1966945 and game1967180 are gone; service inactive/exit0, native shutdown verified, launcher cleanup recorded separately. Ledger21/60 frozen overlays,39 remaining. Both Fabric1.21.1 active stacks now have composed evidence. Next57 NeoForge1.21.1 BSL via launch-direct-fill.py57 after actual owner/admission/resource checks. Full original scope, branch/worktree/HEAD unchanged.

Index57 NeoForge1.21.1 BSL passed all15 fresh visual/native checks and composition, including indoor body and white outline. Exact harness1971039/Xvfb1971086/Prism1971185/game1971354 gone; service inactive/exit0, native shutdown verified, launcher cleanup separately recorded. Ledger22/60 frozen overlays,38 remaining. Reviewer proceeds58 only after current owner/lock/resource checks. Recommendation runtime-completion-recommendation-21-overlays.json adds Fabric1.21.1 to prior7 supported runtimes using exact baseline9/disabled53; main owns shared closure promotion. Full original scope and branch/worktree/HEAD unchanged.

Index58 NeoForge1.21.1 Complementary passed all 15 fresh visual/native checks and scoped composition, including indoor body/face and white outline. Exact harness1975795/Xvfb1975820/Prism1975876/game1976172 are gone; service inactive/exit0, native shutdown verified, launcher cleanup recorded separately. Main mask-class-dump-v2 display1978733 remains main-owned and untouched. Ledger23/60 frozen overlays,37 remaining. runtime-completion-recommendation-23-overlays.json supports nine runtime closures, adding Fabric1.21.1 and NeoForge1.21.1 to the seven already integrated by the main owner; helper does not promote shared statuses. Next60 then61 Quilt1.21.1 after the live main diagnostic releases admission/render locks. Full 16-artifact/21-runtime/60-stack/110-configuration scope retained. Branch codex/recovery-checkpoint-20261010, worktree /home/braydon/Useful-Tools, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed; existing dirty source/build/harness/probe/docs and captures preserved.

The completed 1.20.2 Forge OptiFine publisher class dump exposed an artifact
mismatch in the earlier private outline trials: their old `a4e535` JAR's
`WraithRenderer.getTextureLocation` always returns `wraith.png`, whose torso
and tail UVs are mostly transparent. The current source selects opaque
`wraith_shader.png` while a shader pack is active. Therefore the old trial's
head-and-arms-only rim does not establish the current source's result. The
strict pinned 1.20.2 Forge build passed and its `a0a9bd` artifact is frozen in
`candidate-dependencies/` with source hashes and build log. An exact Forge
48.1.0 / OptiFine I7 pre1 / Complementary C59 retest using that artifact and
the private outline bridge is in progress on isolated Xvfb with null audio.
No 1.20.2 production hook or acceptance pass is claimed from this diagnostic.

The [subsequent scoped acceptance integration](research/nine-runtime-acceptance-integration-20261128.json)
independently checked the frozen 1.21.1 Fabric and NeoForge BSL and
Complementary overlays against the exact original controls, report hashes,
source proof, and artifact identities. The authoritative matrix now records
**9/21 runtime rows and 21/60 stack checks complete**; 12 runtime rows and 39
stack checks remain incomplete. The historical exact-configuration audit stays
94/110. The ongoing Forge 1.20.2 diagnostic cannot close its stack row.

The 1.20.2 Forge current-texture diagnostic finished on the exact OptiFine
I7 pre1/Complementary C59 publisher stack: accepted native `Glowing:0b/1b/0b`,
active shader readback, clean save/exit and a visually reviewed continuous
white Wraith rim around head, torso, arms and tail. Its private Java agent is
diagnostic evidence only. The corresponding native outline hook is now in the
maintained 1.20.2 Forge source, and a strict pinned build passed; the rebuilt
`a39285` artifact and provenance are frozen. The first server smoke hit the
service's 256-task limit during world preparation, with its logs retained;
the retry using 1024 tasks and two active processors passed with clean save,
shutdown, empty owned PID set and released port. Exact production packaged
OptiFine BSL and Complementary Ghost/Wraith runs are in progress; 1.20.2
acceptance remains incomplete pending their visual and runtime review.

The production Complementary run has now finished on the exact `a39285`
artifact: 78 fresh captures, all 121 native commands accepted, active/off/
restored shader readbacks, no shader compile or black-entity errors, and clean
native save/exit. The [visual review](stack-revisit/1.20.2-forge-optifine-production-outline-complementary-v1/visual-review.json)
inspected all 15 named Ghost and Wraith scenes plus seven other affected
surfaces; both entities have continuous native white rims with visible
interiors, and the vanilla sheep outline control is intact. Owned PIDs and
display were released. The queued BSL attempt failed before scene input at
Forge's early-window `FMLConfig` null Boolean; its report/crash are retained
as launcher failure. A retry with an explicit private `fml.toml` source is
waiting for renderer admission. BSL and no-OptiFine loading still need their
own evidence before the 1.20.2 Forge runtime can close.

The acceptance matrix's five Quilt loader pins were stale at its creation:
it listed 0.18.4/0.19.x even though the same revision's repository
`README.md` and `COMPATIBILITY.md` already specified Quilt 0.30.0 for all
five unchanged Fabric binaries. The [pin reconciliation](research/quilt-matrix-pin-reconciliation-20261128.json)
preserves each original value and updates only that mistaken loader metadata;
all targets, scenarios, stack rows and statuses were unchanged in that step.
After a separate owner recheck of original Quilt 1.21.1 baseline, disabled,
Solas, BSL and Complementary evidence, the [scoped integration](research/ten-runtime-acceptance-integration-20261128.json)
closed its runtime row. The matrix now records **10/21 runtime rows and
23/60 stack checks complete**; 11 runtime rows and 37 stack checks remain.
The historical 94/110 audit is unchanged and the full goal remains open.

The Forge 1.20.2 production BSL retry passed after explicitly copying the
private `fml.toml`. Its exact OptiFine I7 pre1/BSL10.1.2 run produced 80 fresh
captures, all 121 native commands accepted, shader active/off/restored state,
no shader compile or black-entity errors, and clean native save/exit. The
[BSL review](stack-revisit/1.20.2-forge-optifine-production-outline-bsl-v2/visual-review.json)
covers all 15 named Ghost and Wraith scenes and seven other affected surfaces;
both full native white outlines and their interiors, plus vanilla sheep,
were visually checked. Exact owned client/launcher/Xvfb PIDs were released.
The first BSL launch remains a saved launcher failure. A production-artifact
Oculus/Embeddium no-OptiFine loading check is now active; Forge 1.20.2
acceptance is not yet promoted.

The exact Oculus/Embeddium + Complementary C59 current-artifact Wraith run
also passed 15 visually reviewed scenes, native commands/toggles, and clean
shutdown. The [Forge 1.20.2 production integration](research/forge1202-production-acceptance-integration-20261128.json)
checks both Oculus packs and both OptiFine packs, historic controls and
unaffected captures, the added shader texture inside the rebuilt JAR, source
proof, strict build, and server smoke. It found one erroneous carry-forward
label: old index92 `ghost-outline.png` was marked incomplete, so it is excluded
from retained evidence and replaced by the fresh production Ghost outline.
The old index92 audit remains failed. The authoritative matrix now records
**11/21 runtime rows and 26/60 stack checks complete**; 10 runtime rows and
34 stack checks remain. The historical exact-configuration audit stays
94/110, and the full lighting goal remains incomplete.

Index60 Quilt1.21.1 BSL passed all 15 fresh visual/native checks and scoped composition. Exact harness1989036/Xvfb1989061/Prism1989114/game1989349 are gone; service inactive/exit0 and native shutdown verified, launcher cleanup separately recorded. Ledger24/60 frozen overlays,36 remaining. Next61 Quilt Complementary, then original20 Solas using separately prepared direct-fill helper, each after exact owner/lock/resource checks. No whole Quilt-runtime completion until all required evidence composes. Six subsequent26.1.2 rows64/65/67/68/70/71 passed static frozen-input/Java25 readiness; no runtime claim. Full scope, branch/worktree/HEAD and existing dirty files remain as recorded above.

Index61 Quilt1.21.1 Complementary passed all 15 fresh visual/native checks and scoped composition, including indoor full body and white outline. Exact harness2002823/Xvfb2002849/Prism2002899/game2003194 are gone; service inactive/exit0, native shutdown verified, launcher cleanup recorded separately. Ledger25/60 overlays,35 remaining. Original20 Quilt/Solas remains required before whole-runtime recommendation; it waits on verified main Forge1202 production-outline-complementary-v1 ownership, then uses the row20 direct-fill helper. Full original scope and stable branch/worktree/HEAD retained. Main now also owns1.20.2/forge/build.gradle and new compatibility source changes; prior dirty state preserved.

Independent helper community causal test (prepared-audit/community-causal-test/result.json) compiled/invoked the unchanged extracted Java adapter under Java25 against original BSL10.1.1 and saved red-entity probe inputs: all four comment-stripped executable shader outputs were identical. This is offline method-level proof that the private adapter passes hashes rather than pack bodies, not full preprocessing/Gradle/GL validation. Exact inputs and commands retained; interface-requirements.json documents actual body/interface/uniform/MRT work needed. No original publisher73/74 or private108/109 acceptance is claimed, and no shared source/runtime was changed by the test.

Index20 Quilt1.21.1 Solas3.7b passed all 15 fresh visual/native checks, including indoor full body and white outline; review retains Solas grain/weather observations. Exact harness2028476/Xvfb2028500/Prism2028551/game2028796 are gone; service inactive/exit0, native shutdown and no marked children verified. Replacement main BSLv2 display2032988 untouched. Ledger26/60 overlays,34 remaining. All three original Quilt active configurations20/60/61 now have scoped overlays; whole-runtime composition refresh pending. Index20 is linked as additional configuration evidence without replacing either original BSL/Complementary stack. Next64/65 Fabric26.1.2 via direct-fill helpers after main BSLv2 ownership/lock checks; exact Java25 and frozen inputs required. Same branch/worktree/HEAD and full original scope retained.

The helper26-overlay composition refresh supports10 of21 runtime closure recommendations: Quilt1.21.1 adds original baseline11/disabled59/Solas20/BSL60/Complementary61 with no gaps. Recommendation is acceptance-analysis/runtime-completion-recommendation-26-overlays.json under the helper output; main owns final shared promotion. Eleven runtime rows remain incomplete. Community repair work continues only in a helper-owned isolated copy, using actual pack-body compilation; offline successful syntax checks do not establish rendering, vertex/uniform/MRT plumbing, or publisher compatibility.

Helper independent Forge1202 recommendations now verify production91/92 (37 reviewed hashes each) and Oculus85 (15 Wraith hashes plus absent-OptiFine mixin skip/loading logs), with zero scoped reconciliation gaps. Reports are forge1202-index91-production-supersession-recommendation.json, forge1202-index92-production-supersession-recommendation.json and forge1202-index85-production-composition-recommendation.json in helper acceptance-analysis. Original historical identities retained;86 remains separate before whole-runtime closure. No helper duplicate85/91/92 runs are needed after main integrates these exact records.

The isolated community port frontend stage is saved under helper prepared-audit/pack-body-repair (REVIEW.txt, repair.diff, changed-files.json, final-test-results.json, cleanup.json). Actual pack bodies replace the prior hash-only synthetic adaptation; strict private pinned build and27 tests pass,12 actual prepared shader stages compile and6pairs link, and red-entity probe changes executable GLSL. Explicit semantic guards cover observed shadow/matrix inputs; runtime installation deliberately rejects unfinished native vertex/uniform/sampler/MRT bindings. Private build65.1.0 does not certify required runtime65.1.2. All stage-one build units stopped; no GPU/runtime or acceptance claim. Helper prepared_matrix_audit continues stage-two real vertex data/writer/layout work only in that isolated copy, preserving stage-one snapshot. Main owns maintained sources. Full original scope and stable branch/worktree/HEAD retained; existing dirty source/build/harness/probe/docs and evidence preserved.

Index64 Fabric26.1.2 BSL passed all 15 fresh visual/native checks and scoped composition; indoor full body and white outline verified. Exact harness2071901/Xvfb2071928/Prism2071978/game2072234 gone; service inactive/exit0 and native shutdown verified. Ledger27/60 overlays,33 remaining. Next65 same exact Fabric stack with Complementary5.7.1 after main Forge1211 production Complementary/BSL owners release locks; main services and server smoke untouched. Main now owns1.21.1/forge/build.gradle and new compatibility files as well as prior dirty changes. Full original scope, branch codex/recovery-checkpoint-20261010, /home/braydon/Useful-Tools HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed retained.

Helper recommendation runtime-completion-recommendation-26-overlays-forge1202-20261128T193620007209Z.json supports11/21 runtime closures using separate hash-bound Forge1202 production qualification. It does not add invented frozen overlay rows; old92 outlines explicitly excluded in favor of fresh production evidence. Refresh rejects stale capture identity. Main owns shared runtime-status promotion.

Helper community stage2 is preserved in reconciliation-assist-20261128/prepared-audit/pack-body-repair/stage2/REVIEW.txt with strict build output, 33 passing tests, 12 offline shader compilations and 6 links. Native donor CPU tests verify actual pack material IDs, normals, lightmap/overlay, midpoint UVs and buffer reallocation. Donor hooks are not runtime-injected; no GPU/client or acceptance pass follows. Twenty inspected native source files match Forge65.1.0 and65.1.2, but the private pinned65.1.0 build does not certify required65.1.2. All recorded stage2 build units exited. Next private action is real injection plus selected-pack/worker/reload lifecycle and GPU vertex bindings; activation continues to reject incomplete matrices/uniforms/samplers/MRT. Main was informed and retains all maintained source ownership. Helper65 remains queued behind the observed main Forge1211 OptiFine Complementaryv2 owner, subject to fresh ownership checks before launch. Branch codex/recovery-checkpoint-20261010, worktree /home/braydon/Useful-Tools, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed and existing dirty files remain unchanged in scope. All16 targets/21 runtimes/60 stack checks/original110 configurations remain required; accepted evidence is retained, full goal incomplete.

Helper static preflight of the next original26.2 Fabric/NeoForge/Quilt configurations76/77/79/80/82/83 passed all six input checks (prepared-audit/preflight-262-next-20261128T194956Z.json): exact dependency/pack/loader identity, frozen harness/probe, artifact/source provenance, actual Java25.0.4.1, saved worlds and collision-free output/unit names. No client or GPU admission occurred; runtime verification remains required after65 and the remaining26.1.2 rows. Independent private stage2 review identified fluid tessellation inheriting a waterlogged containing block material ID; stage3 implementer confirmed and is repairing nested actual-fluid scope plus restoration/test. Stage2 CPU test passes do not cover that defect or establish runtime support. Same full target/configuration scope and stable branch/worktree/HEAD retained.

Forge 1.21.1 OptiFine production repair, 2026-11-28: the prior 7dbeda19 artifact passed the pinned build and dedicated server smoke but both OptiFine packaged clients stopped before input with a mixin `IllegalClassLoadError` (new outline helper placed under the existing direction-mixin package). Those runs remain startup failures, not shader verdicts. The new outline classes were moved to sibling `compat.optifine`; archive comparison confirms the six class moves plus mixin config reference are the only JAR entry changes. The strict pinned Forge build passed for frozen artifact `30f90f7716b6d81364149d0cb60b607e1591115f9eb4e08ef0946124534590f6`. Exact Forge52.1.10/OptiFine J1/Complementary r5.9.3 then completed 42 freshly reviewed Ghost/Wraith, outline, vanilla control and surface captures, accepted 122 native commands, observed shader active/off/restored, and saved/quit cleanly with exact client/Xvfb PIDs absent. See `research/forge1211-production-startup-failure-and-repair-20261128.json`, `research/forge1211-optifine-package-repair-scope-20261128.json`, and `stack-revisit/1.21.1-forge-optifine-production-outline-complementary-v2/{report,visual-review,verified-cleanup}.json`. BSL and Oculus current-artifact qualification remain pending; 1.21.1 Forge and the all-target goal stay incomplete. Historical failed index52 remains failed and is not relabeled from the new capture.

Helper independently verified fresh Forge1211 production Complementary52:42 reviewed capture hashes, exact loader/pack/dependencies,30f90f77 artifact/provenance, both native damage observations, toggles and recorded cleanup; zero reconciliation gaps. See helper acceptance-analysis/forge1211-index52-production-supersession-recommendation.json. Historical failed52 and both excluded old outlines retain their identities. Earlier OculusBSL16 independent visuals and standard evidence audit pass on7dbeda19, with separate native-damage/readback applicability and cleanup limits recorded; no automatic carry to revised package discovery. Main owns currentBSL51 and new-artifact no-OptiFine qualification. Helper65 awaits mainBSLv2 observed Python2123133/Xvfb2123188/Prism2123243/game2123572; fresh ownership check required before launch. Full original scope and stable branch/worktree/HEAD retained, no full-runtime promotion from this note.

Forge 1.21.1 OptiFine BSL 10.1.2 also completed on the same frozen production artifact: 42 reviewed Ghost/Wraith, native outlines, vanilla control and surface captures; all 122 scene commands accepted, active/off/restored states observed, no shader compile or black-entity failures, and clean client/Xvfb shutdown verified. The hash-bound integration in `research/forge1211-optifine-production-acceptance-integration-20261128.json` closes only the two exact OptiFine stack checks. The authoritative acceptance matrix now has 11/21 runtime rows and 28/60 stack checks complete; 1.21.1 Forge remains incomplete pending both exact ForgeOculus packs. Historical exact configurations remain 94/110, including failed index52. The repeat strict build produced byte-different ZIP metadata but all 4,686 archive entry names/content hashes match the frozen artifact actually tested; see `research/forge1211-production-rebuild-content-equivalence-20261128.json`.

Helper verified Forge1211 production BSL51 independently:42 reviewed hashes, exact30f90f77 artifact/provenance/stack, native damage for both entities, toggles and cleanup; zero gaps in helper acceptance-analysis/forge1211-index51-production-supersession-recommendation.json. Both OptiFine packs51/52 now independently reconciled; revised no-OptiFine qualification remains separate. Historical51/frozen51 overlay and failed52 retain identities. Helper65 Fabric26.1.2 Complementary launched in usefultools-assist-current-wraith-index65-20261128-directfill-v1.service, observed Python2149226 owning all three admission/render/GPU locks; runtime agent owns input/review/cleanup and must revalidate exact descendants before action. Private stage3 CPU checks now40 tests and25 hash-verified class injections with explicit negative mismatch reasons; final preservation/review underway, no GPU acceptance. Exact original-pack native binding mapping saved in helper acceptance-analysis/stage3-consumed-interface-native-mapping.json; real draw identity/matrices/lightmap/uniforms/samplers/MRT remain required. Stable branch codex/recovery-checkpoint-20261010, worktree /home/braydon/Useful-Tools and HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed retained; full16-target/21-runtime/60-stack/original110 scope remains open.

Forge 1.21.1 ForgeOculus 1.8.8/Beddium 1.0.11 no-OptiFine compatibility passed on repaired frozen artifact `30f90f...` under BSL: 16 fresh Wraith captures and native scene commands, shader off/restored, config registered with absent OptiFine target skipped, no mixin class-load error, clean shutdown, and exact client/Xvfb PIDs gone. The existing hash-bound BSL and Complementary Wraith overlays, historical Ghost/surface controls and baseline/disabled runs remain under their original artifact identities; direct archive comparison proves all pre-existing gameplay/renderer/resource entries byte-identical. `research/forge1211-oculus-production-acceptance-integration-20261128.json` records this scoped composition and closes the remaining two exact ForgeOculus stack checks. The authoritative matrix now has 12/21 runtime rows and 30/60 stack checks complete, while historical exact configurations remain 94/110. The 1.21.1 Forge runtime row is complete; the full all-target lighting goal remains open on nine runtime rows and thirty stacks.

Helper65 Fabric26.1.2 Complementary completed all15 actual visual checks, native audit and exact cleanup, reportSHAcf2c1035ce344107af50729b0631cef66362b9adf0a38c2bc518c6264cc93f6c. Active full indoor body/white outline, OFF/restored, red damage, translucent spectator-white control reviewed; dark spectator nearly indistinguishable is documented. Exact2149226/2149255/2149323/2149882 gone, unitinactive/MainPID0/exit0 and no markedPIDs. Live environment readback was missed; isolation claim uses recorded report/frozen harness only. Scoped65linked, ledger28/60 with32remaining; composition verifies28supported/gaps{}. Next67NeoForge26.1.2BSL then68Complementary after fresh owner/lock/resource checks. WholeForge1211 composition independently supports original8/47/48/49/50/51/52,100freshreviewedcaptures plusretainedexactchecks; mainownsstatuspromotion. Helperruntime refresh incorporating thisqualification andFabric26.1.2 ispending. Fulloriginalscope/stablebranchworktreeHEAD preserved.

Fabric 26.1.2 BSL and Complementary exact stacks now compose with fresh helper-owned current-Wraith runs index64/65 (15 reviewed/native scenarios each, shader toggles and clean owned-resource shutdown) and the unchanged historical baseline, disabled, Ghost and surface evidence. The owner reran the 28-overlay composition verifier with zero gaps and hash checked both reports, audits, captures and cleanup in `research/fabric2612-acceptance-integration-20261128.json`. The authoritative matrix is 13/21 runtime rows and 32/60 stack checks complete, with 8 runtime rows and 28 stack checks open. Historical exact configurations remain 94/110. Missing historical `/tmp` paths alone did not trigger reruns; these accepted rows use durable hash-bound records under their original artifact identities.


### Helper reconciliation — NeoForge 26.1.2 BSL row 67, 2026-11-28T20:20:48.707951+00:00
Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing source/harness/probe/shared evidence changes preserved. Full scope remains 16 artifacts, 21 runtimes, 60 stack checks and 110 original configurations. Linked scoped row 67 Wraith evidence only; matrix status unchanged. All 15 reviewed captures and native audit passed; report SHA256 `425dd58ef880a23d8734f6ded7b3bf4b790129d8af10cf7b31a16e03fb7b37ca`, audit `20dda3552ef26af83abf7a6b787367d96c16ee76937b0d13bb5ca897ef487949`. Saved cleanup records inactive service, MainPID 0, exit 0, no marked PIDs, Xvfb gone; launcher forced cleanup explicitly retained. Next: owned isolated Complementary row 68 underway; compose whole runtime only after its verified result. Private Forge 26.2 repair remains implementation work, not accepted runtime evidence.


### Helper reconciliation — NeoForge 26.1.2 pair complete, 2026-11-28T20:24:04.694849+00:00
Same branch/worktree/HEAD and full 16-artifact/21-runtime/60-stack/110-configuration scope as preceding entry. Linked row68 report `57297bbfe43c37505ef6f43d75936f08d99256f417615b2b45777eff0d456df5`, audit `a259950503ac1adf4a039ff236a5fac32125b30aa63c1217ff657fd7ae11cd7d`; all15 visual/native checks pass. Cleanup inactive/MainPID0/exit0/no marked processes/Xvfb2170196 gone; Prism2170242 forced cleanup retained separately. Parent independently reviewed white outline and redhurt captures. Composition now30/30 supported overlays; runtime-completion-recommendation-30-overlays-production-20261128T202347329869Z.json supports14/21 runtimes including26.1.2-neoforge. Shared statuses remain owner-controlled. Precise next action: runtime agent sequentially validates Quilt26.1.2 rows70/71 with fresh ownership checks; private Forge26.2 implementation continues. Existing dirty files preserved.

NeoForge 26.1.2 BSL and Complementary exact stacks now compose with helper-owned current-Wraith runs index67/68 (15 reviewed/native scenarios each, shader toggles and clean owned-resource shutdown) plus unchanged historical baseline, disabled, Ghost and surface evidence. The owner reran the 30-overlay verifier with zero gaps and hash checked reports, capture reviews, scoped audits and cleanup in `research/neoforge2612-acceptance-integration-20261128.json`. The authoritative matrix is 14/21 runtime rows and 34/60 stack checks complete; 7 runtime rows and 26 stack checks remain open. Historical exact configurations remain 94/110. The separate headless K1 pre2 publisher patch reconstruction for Forge 26.1.2 is only diagnostic and does not qualify that still-open runtime; official OptiFine downloads currently label K1 previews Forge N/A (`https://www.optifine.net/downloads`).


### Helper reconciliation — Quilt26.1.2 BSL row70, 2026-11-28T20:28:50.000280+00:00
Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty files preserved. Scope remains16 artifacts/21 runtimes/60 stack checks/110original configurations. Linked row70 scoped overlay only, no status promotion. All15 visual/native checks pass, report `06a084a6bbe6c6a7c75070ffd2cd50168a07ecf4596944088a90d6beaeed77a9`, audit `987897fd8c58acc7213092598ebfbced264419ee805d07f5bc5c8e9fbaabbc6f`. Cleanup inactive/MainPID0/exit0, no markedPIDs/Xvfb gone; launcher cleanup retained separately. Parent reviewed indoor/outline. Next exact action: runtime owner71 Complementary, then whole-runtime composition; private Forge26.2 binding/history implementation continues.

### Owner command-classifier diagnosis — November 28, 2026

Quilt 26.1.2 Complementary index71 v1 stopped before scene captures when the
harness marked a teleport rejected. Its fresh client log and failure frame show
the teleport succeeded; a same-second render-thread warning, `Received
passengers for unknown entity`, matched the generic `Unknown entity` rejection
rule. The failed run remains intact and index71 remains open. The shared
classifier now excludes only that exact warning while retaining genuine command
rejections; 53 focused unit tests pass. The runtime owner is preparing an
isolated retry with a frozen harness. This repair does not retroactively accept
v1, invalidate unrelated retained captures, or make lost `/tmp` inputs alone a
reason to repeat hash-bound checks.

Quilt 26.1.2 Complementary index71 v2 subsequently passed all 15 hash-checked
visual/native reviews, 46 accepted commands, active/off/restored shader states,
and clean owned client/display shutdown. The owner independently inspected
indoor, outline, day, night, rain and dark-background captures, then reran the
32-overlay composition verifier with zero gaps. The hash-bound
`research/quilt2612-acceptance-integration-20261128.json` closes the exact
Quilt 26.1.2 BSL and Complementary stacks. The authoritative matrix is now
**15/21 runtime rows and 36/60 stack checks complete**; six runtime rows and
24 stack checks remain. The historical exact-configuration audit stays 94/110,
including its original failed identities. Full lighting acceptance remains open.

Fabric 26.2 BSL index76 and Complementary index77 now each have 15 fresh,
hash-checked visual/native reviews, 46 accepted commands, active/off/restored
shader states, and verified client/display shutdown. The owner inspected both
indoor and outline captures and Complementary's red-damage state, then reran
the 34-overlay composition verifier with zero gaps. The scoped integration in
`research/26.2-fabric-acceptance-integration-20261128.json` closes only those
two exact stacks and the Fabric 26.2 runtime. The matrix is **16/21 runtimes
and 38/60 stacks complete**; five runtimes and 22 stacks remain. The historical
audit remains 94/110, and the full lighting goal remains open.

NeoForge 26.2 BSL index79 and Complementary index80 also passed 15 fresh,
hash-checked visual/native reviews each, 46 accepted commands each,
active/off/restored shader states, and verified owned shutdown. The owner
inspected both indoor/outline frames and Complementary's red-damage frame,
then reran the 36-overlay composition verifier with zero gaps. The scoped
integration in `research/26.2-neoforge-acceptance-integration-20261128.json`
closes those exact stacks and the NeoForge 26.2 runtime. The matrix is
**17/21 runtimes and 40/60 stacks complete**; four runtimes and 20 stacks
remain. The historical audit stays 94/110, and the full goal remains open.


### Helper reconciliation — Quilt26.1.2 Complementary71v2, 2026-11-28T20:39:55.508338+00:00
Same branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty source/harness/evidence preserved. Scope16 artifacts/21 runtimes/60 stackchecks/110original configs unchanged. Linked71v2 only, report `7864f96a8712c14472c10a9de0d35f377b2c3d77c0d4801e582332ec39148e8c`, audit `7ffbf23e4407f92f87928ec8a94b02f735e68831e1f1426110079b2d6e6a8a3d`; all15visual/native checks pass, cleanup inactiveMainPID0exit0/marked[]/Xvfbgone. Parent inspected outline/hurt. Failed71v1 preserved (successful tp falsely rejected due unrelated passenger warning). Private warning-only fix passed5regressions; v2 tp acknowledged, warning itself did not recur. No blanket runtime proof of warning recurrence. Next: compose wholeQuilt runtime and owner status review; runtime agent76/77 sequential26.2Fabric. Private shaderstage6 remains CPU-verified implementation, no runtime acceptance.


### Helper reconciliation — Fabric26.2 BSL76, 2026-11-28T20:45:38.523409+00:00
Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty source/harness/evidence preserved. Full scope16 artifacts/21 runtimes/60stackchecks/110originalconfigs. Linked76 BSL overlay only; shared statuses unchanged. All15visual/native checks pass, report `5af7a6c37e0b1f797f5e6138a2bf3d258713da26201e00ba2bb47bb0ed77a8b2`, audit `3301e04927e5d4280e6a3f983ee8084ccafe9a2ae99c2416186b2e5f91062192`. Cleanup inactiveMainPID0exit0/marked[]/Xvfbgone; launcher forcecleanup separately retained. Parent inspected outline/indoor. Next:77 exact Complementary then wholeFabric26.2 composition; native private shaderstage7CPUchecked, actual compile-env integration underway, no runtime acceptance.


### Helper reconciliation — Fabric26.2 Complementary77, 2026-11-28T20:50:48.358641+00:00
Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty files preserved. Scope16 artifacts/21runtimes/60stackchecks/110originalconfigs unchanged. Linked77 only, report `0043ab5f838d8178042ab26949becbd2a0416f02e4de7d88d1c1d9c083d74996`, audit `0f2875fe296318bc3f45bc3661a55ea55854819fc639a37c501353849243c4b4`; all15visual/native checks pass, cleanup inactiveMainPID0exit0/marked[]/Xvfbgone, launcher forcecleanup distinct. Parent reviewed outline/hurt. Next: wholeFabric26.2 composition/owner status review, runtime owner79/80NeoForge26.2 then82/83Quilt26.2 sequentially authorized after freshpreflight. Private shader shadow/native resource implementation remains open.

### Assist reconciliation — 2026-11-28T20:59:45.465576+00:00
Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing 23 tracked dirty files and validation captures preserved. Full scope remains 16 artifacts / 21 runtimes / 60 stack checks / 110 original configurations. Index79 NeoForge26.2 BSL current-Wraith overlay linked after all15 actual scene reviews, native states, hash verification and cleanup: report `b3f77288f045490fb7c859209cbf626d7ebb3a6342dfff1fd6fde40fdc4e33f4`, audit `4bd4aa014fb9509cc7bee9c6985308b5121b38d512ed41b7dae084d55bfe8905`. Unit inactive exit0, exact harness/Xvfb/Prism/game PIDs gone; forced launcher cleanup retained separately from native clean game exit. No whole-runtime promotion made here. Next: owner finalizes index80 Complementary, then sequential82/83 Quilt; reconcile completed pairs with original requirements. Private Forge262 shader work remains implementation/CPU evidence only.

### Assist index80 reconciliation 2026-11-28T21:04Z
Branch codex/recovery-checkpoint-20261010, absolute worktree /home/braydon/Useful-Tools, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed;23 tracked dirty files and45028 untracked evidence/source paths preserved. Scope16artifacts/21runtimes/60stackchecks/110originalconfigs retained. NeoForge26.2Complementary index80 all15reviewed captures/native checks accepted as scopedoverlay: report f3b492aa795f730457658d768318026dae632d3a2c2efa6aee8e6e6c1321c98d, audit0f49628d9e1d551e68f6bea2ee94d8dbdb6e456ff0f9bea7d5477205ab77aed6. Exact harness2215074/Xvfb2215100/Prism2215153/game2215397 gone; unitinactiveexit0, launcherforcedcleanup retained separately. Composition36supported/no gaps; runtime-completion-recommendation-36-overlays-production-20261128T210426392971Z.json supports17runtimes, mainagent ownswhole-row promotion. Next82/83Quilt26.2 sequentialisolatedruns; privateForge262actual options/propertiesenvironment investigation continues with stagedimplementation; original requiredForge65.1.2GPUacceptance stillopen.

### Assist Quilt BSL reconciliation 2026-11-28T21:12:07.686491+00:00
Branch codex/recovery-checkpoint-20261010, absolute worktree /home/braydon/Useful-Tools, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed;24tracked dirtyfiles/45031untrackedpaths retained. Full16artifact/21runtime/60stack/110originalconfig scope retained. Index82 actual15visual/native review accepted as scopedoverlay only: report ce4b8dc9dab756aa6cd3a83d57345ca0ce588d2a579fe0fa33fdd6c45119bee1, audit cf48cfdfe5ad5b8c56e7b4856c6122d17d5c479b6c9c2ff9a3421f3a9d4edc5a. Actual capturehashes verified; exactharness2223033/Xvfb2223062/Prism2223121/game2223365 gone, unitinactiveexit0. ForcedPrismcleanup separate fromnativegamecleanexit. Childliveenvreadback wasmissed: isolation provenance is savedreport/frozenharness, not retrospective liveinspection. Next83Complementary then wholepairrecommendation; privateForge262implementation ongoing with noGPUacceptance.

### Assist resumption 2026-12-02T23:50:52.852283+00:00
Samebranch codex/recovery-checkpoint-20261010, absolute worktree /home/braydon/Useful-Tools, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed;26tracked dirtyfiles and existingvalidation/source untrackedpaths retained. Full16artifact/21runtime/60stack/110originalconfiguration scope retained. Acceptedrows remain17/21and40/60; scopedWraithoverlayledger37 through82. Index83unit nowinactiveMainPID0exit0, reportexists/auditabsent; priorchildagentsnotlive. Recreated bounded runtime_recovery to review retained83captures/native/cleanup withoutunnecessaryrerun; shader_implementation_recovery continues private stage12stable/13inprogress; depth_adapter_recovery ownsdisjoint explicitdepthmodule. Precisenext:83fullreview thenpaircomposition; nativebiome/custombindings anddepth/resource/fullscreenpassintegration before requiredForge65.1.2GPUacceptance. Stage12fullscreen-fidelity-review documents existingomittedworld0passes andaliasedresources/zerouniforms, notruntimeproof.

### Assist Quilt pair finalized 2026-12-02T23:52:33.321560+00:00
Samebranch codex/recovery-checkpoint-20261010, absolute worktree /home/braydon/Useful-Tools, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed;26tracked dirtyfiles/45033untrackedpaths preserved. Full16/21/60/110scope retained. Index83all15actualvisual/native checks/hash audit passed: report5b9364cddb778ac13e33a19560241560debac8eecb9bbd5026aea47495028a83 audit3433c44ecc1f5816363c17411a23ba6aa78c93653705b3fce878f0aa8f03e0b8. Exactharness2234163/Xvfb2234281/Prism2234360/game2234673 gone; inactiveMainPID0exit0. NativecleanexitdistinctfromforcedPrismcleanup. Same5Irisoutlineoverridediagnostics retained in outline-diagnostic-comparison.json; actualwhiteoutlinepasses, noerror-freelogclaim. Scoped83overlaylinked only;38composition supported/no gaps. runtime-completion-recommendation-38-overlays-production-20261202T235216440211Z.json supports18runtimes; mainownswhole-rowpromotion. Next remainingoriginalNeoForge1202/Forge2612/Forge262stackwork; privateForgeownerstage13nativebiome/custombindings anddisjointdepthadapter ongoing, noGPUacceptanceyet.

### Owner acceptance and NeoForge hook check — December 2, 2026

Quilt 26.2 BSL and Complementary indices 82/83 each have 15 reviewed,
hash-matched current-Wraith captures, 46 accepted scene commands, native state
and shader-toggle readbacks, and verified owned client/display shutdown. The
owner inspected indoor, outline and red-damage frames, then reran the
38-overlay composition verifier with zero gaps. The scoped
`research/26.2-quilt-acceptance-integration-20261128.json` closes that exact
runtime. The authoritative matrix is **18/21 runtimes and 42/60 stack checks
complete**; 1.20.2 NeoForge, 26.1.2 Forge and 26.2 Forge retain 18 open stack
checks. The historical exact-configuration audit remains 94/110. Lost `/tmp`
files alone did not reopen any durable hash-bound pass.

The pinned NeoForge 1.20.2 source now includes the guarded native OptiFine
outline hook adapted from the verified Forge 1.20.2 implementation. Its strict
pinned build and catalog audit passed; frozen artifact SHA-256 is
`b6d21e5cd26844b0673a1bf4189fe19a6541d98b3b5f1eadb41f8f1d44ba4a5e`.
Two dedicated-server runs reached readiness but timed out saving worlds in
persistent XFS game directories; their logs and thread dumps remain failed
records. A targeted third run on bounded disposable tmpfs storage reached
readiness, saved overworld/end/nether and exited cleanly, with exact process
and port cleanup verified. See
`research/neoforge1202-outline-hook-server-smoke-disposition-20261202.json`.
No NeoForge 1.20.2 publisher shader stack has been promoted from this build or
server smoke. Exact packaged-client admission and native outline captures are
still required.


### Assist continuation — 2026-12-02 23:57 UTC

Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; 24 tracked dirty files at this inspection, existing untracked captures preserved. Full scope remains 16 artifacts / 21 runtimes / 60 stack checks / 110 original configurations. Current authoritative matrix independently reads 18/21 runtimes and 42/60 stacks after Quilt acceptance. `reconciliation-assist-20261128/acceptance-analysis/remaining-original-row-map-20261202.json` retains all 27 associated configurations for remaining NeoForge1.20.2, Forge26.1.2, Forge26.2; private evidence does not replace publisher stacks.

Stage13 parent saved-evidence review verifies 131 CPU tests with zero failures/errors/skips, 8 original shader-stage compiles/4 links plus 4 probe-stage compiles/2 links; corrected prior wording that counted probes as originals. Four exact build units currently inactive/MainPID0/empty cgroups. See `stage13-parent-evidence-review.json`. Required Forge65.1.2 GPU validation remains unrun. Native MRT descriptor source contract is recorded in `native-mrt-descriptor-contract-20261202.json`; this establishes APIs, not rendering success. Next: shader owner integrates explicit native depth convention, sibling supplies fullscreen pass discovery; main owns NeoForge1202 packaged hook runtime. No new client launched by coordinator.


### Assist depth/pass continuation — 2026-12-03T00:00:46.271460+00:00

Same branch/worktree/HEAD and full 16/21/60/110 scope as preceding entry. This turn made progress: exact native blend functions inspected and original pack blend requirements distinguished; fullscreen discovery module delivered (8 tests passed in stage14 initial build, owner reports), color-target plan and shadow-camera pure modules assigned on disjoint files. `reconciliation-assist-20261128/acceptance-analysis/stage14-parent-depth-sweep-review.json` independently records all 32 original body hashes and 32 successful compiles/16 links across four depth conventions; original final bias/jitter and fragment screen-space readback mapping inspected. This is CPU evidence, not actual shadow-program execution or GPU qualification. Stage14 final strict build is still owned by shader_implementation_recovery; no coordinator client launched and no acceptance status edited. Next action: verify final stage14 evidence/cleanup, integrate remaining color/pass/shadow modules, coordinate exact required runtime testing only after native resource paths are complete. Main continues NeoForge1.20.2 packaged hook validation; preserve accepted18/21 and42/60 rows.

### NeoForge 1.20.2 guarded outline diagnostic — December 2, 2026

The rebuilt `b6d21e5c` artifact completed an isolated packaged-client run on
Xvfb `:90` (1280×720×24), Java 17, NeoForge 20.2.93, null audio and an
8 GiB process cap with the previously saved **private** OptiFine admission
candidate and exact Complementary r5.9.3 pack. The run accepted 42/42 scene
commands, recorded active/off/restored shader states, exited cleanly and saved
28 hash-matched captures. A scoped manual review confirms the Wraith's
continuous white outline and visible body, indoor body, damage tint, and
vanilla sheep outline under active and disabled shader states. The separate
`scoped-visual-review.json` names the five inspected frames; it does not claim
the other captures were visually reviewed. Owned client, Xvfb and launcher
PIDs are absent and the transient scope is inactive; the harness forcibly
stopped the private launcher after the game exited. See
`stack-revisit/1.20.2-neoforge-optifine-guarded-outline-hook-private-candidate-complementary-scoped-v1/`.

This is diagnostic implementation evidence, not the required publisher
OptifiNeoforge/OptiFine stack: the private compatibility loader has a distinct
artifact identity. Original indices 93–95 and all other open NeoForge 1.20.2
stack rows remain incomplete. The official OptifiNeoforge 1.20.2 release
remains the version-matched publisher route to investigate, including its
documented patched OptiFine payload; a patched payload must be identified
separately from the original publisher archive. The matrix remains 18/21
runtimes and 42/60 stacks, with historical audit 94/110.


### Assist source-contract correction — 2026-12-03T00:05:34.161031+00:00

Same codex/recovery-checkpoint-20261010 worktree `/home/braydon/Useful-Tools`, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed; 24 tracked dirty files preserved. Full16/21/60/110 scope and accepted18/21,42/60 unchanged. Stage14 final139CPUtests and saved GLSL results independently verified, exact build units terminal/MainPID0/empty cgroups in `stage14-parent-final-evidence-review.json`; requiredGPU remains unrun.

Important correction: initial fullscreen planner incorrectly selected an existing empty dimension override based on an upstream comment. Actual ShaderPack149-154 admits dimensionIds only when ShaderPackSourceNames20-44 finds at least one recognized potential-start basename. Empty/unrecognized-only directory falls back to base; owner is repairing planner/tests in stage15, preserving stage14 evidence. Corrected `original-dimension-program-condition-contract.json` retains retracted statement and source-backed diagnosis. `iris-potential-starts-native-inventory.json` contains19449 exact source-derived candidates and enum/hash provenance. Profile source review confirms neither original pack contains !program overrides; actual option snapshot must control conditions. Color-target and shadow-camera modules delivered; sampler-resource identity module in progress. Next verify owner corrected dimension selection and integrated full pass preparation/build, then continue real resource routing and exact runtime qualification. No acceptance row or runtime launched/changed by this coordinator.


### Assist stage15 verification — 2026-12-03T00:08:23.020808+00:00

Same branch/worktree/HEAD and preserved24tracked dirty files; full16artifact/21runtime/60stack/110configuration scope remains. Parent independently verified157CPUtests0fail/errors/skips and exact two stage15 units inactive/MainPID0/emptycgroups (`stage15-parent-final-evidence-review.json`). Inspected corrected dimension admission in stable snapshot; recognized-source check precedes option filtering and matches19449candidate source contract. NoGPU or acceptance status promoted.

Source-backed `original-fullscreen-vertex-native-contract.json` records actual0..1quad positions/UVs, projection, identity texture matrices, and exact originalpack builtin occurrences; owner replacing old final-only adapter in stage16. Sampler identity module9tests delivered unrun; native main-color allocator in progress. Owner investigating native non-square mip allocation limitation without truncating required original behavior. Next: stage16 actual fullscreen bodies/quad/uniform interfaces, actual resource allocation/binding and required65.1.2 runtime evidence. Main currently attempts original NeoForge1202 publisher OptifiNeoforge+I7 admission; no duplicate run from assist.

The next bounded publisher-admission probes did not close those rows. With the
published OptifiNeoforge 2.0.0 bridge and **original** OptiFine I7 archive,
ModLauncher exited before world entry: the archive calls the older
`SimpleJarMetadata(String,String,Set,List)` constructor, while pinned
securejarhandler 2.1.24 provides the `Supplier<Set>` signature. That direct
archive placement was diagnostic; the publisher documents a repackaged and
patched payload. A second run kept the published bridge but substituted the
durable private payload with the corrected constructor call. It reached the
Select World screen, yet shader activation was not logged; OptiFine reported
zero transform targets and no Wraith scene was captured. The exact failure
records and logs are in the two `stack-revisit/...publisher...` directories.
The next retry must reconstruct and verify the publisher's documented
payload/patch plan for NeoForge 20.2.93 and confirm active shader readback
before scene capture. Neither attempt changes the 18/21, 42/60 or 94/110
counts.

The saved offline comparison `research/neoforge1202-publisher-bridge-resource-comparison-20261202.json` also confirms the published bridge has no embedded runtime patch-plan resources, while the private 20.2.93-adapted binary has them; that binary remains a separate diagnostic artifact.


### Assist native resource/phase work — 2026-12-03T00:11:00.954403+00:00

Same branch/worktree/HEAD and full16/21/60/110scope; accepted18/21,42/60 unchanged. Native color allocator delivered with7authored tests, actualtextures/views/budgets/cleanup/currentframeclear; no build/GPU assertion yet. Parent reviewed ownership/currentframeclear and retained unresolved non-square complete mip-chain backend defect. Owner explicitly assigned disjoint GlDevice donor repair to depth sibling; no maintainedpins changed. Free runtime sibling now independently reviews actual fullscreen compilation, read-only.

New source-hashed `native-fullscreen-phase-depth-snapshot-contract.json` maps exact65.1.2 mainpass internal lifecycle and cachedIris beginHand/deferred snapshots: depthtex2 before solidhand, depthtex1 after/beforetranslucency, deferred then, composite/final later. StandardForge appended framepass cannot insert deferred inside opaque/translucent mainlambda. This informs required native integration, not a render pass. Main original OptifiNeoforge+I7 admission failed beforeworldentry with SimpleJarMetadata constructor linkage; maindiagnosing, no rendering conclusion or targetscope change. Next verify stage16 fullscreen actualbody results, integrate allocator/native miprepair and phase hooks, then exactGPUqualification when realbindings ready.


### Assist stage16 actual-body findings — 2026-12-03T00:14:38.964557+00:00

Same branch/worktree/HEAD and full16/21/60/110scope; accepted18/21,42/60 unchanged. Stage16 first bounded strict build unit was independently observed terminalinactive/MainPID0/exit0/emptycgroup; no final stage16acceptance claim. Owner actual fullscreen candidate sweep exposed real .z shadowcomparison restrictions, localuniform shadowing and gl_Fog.start failure; originalfailed bodies retained. Parent matched exactIris CommonTransformer137-146/471-472 vec4(texture(...)) broadcast semantics in `legacy-shadow-comparison-return-contract.json`, removing unsupported x/r-only assumption. Runtime sibling investigating actual fogfailure versus original conditional/environment rather than assuming prior lexicalreview establishes inactivity.

`native-active-sampler-reflection-contract.json` records exactlinkedGLprogram reflection route and ownedcomparison sampler binding; nativeGlProgram bookkeeping alone lacks activeGLSLtype/coverage. NoGLreflection invoked. Mip donor repair delivered for actualGlDevice allocation plus GpuTexture validleveldimensions/GpuTextureViewdelegation; four newclasses/hashsameacrosspins, owner integration/CPU/GPUchecks pending. Next fix/rerun actualoriginal fullscreen failures, integrate donor with agentmanifest/runtimeguard, preserve exactresourcephase requirements and runrequiredGPUqualification only once realbindings complete.


### Assist stage16 semantic review and mip CPU checks — 2026-12-03T00:19:29.148377+00:00

Same branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`;24 tracked dirty files preserved. Full16artifact/21runtime/60stack/110configuration scope and accepted18/21runtime,42/60stack counts unchanged. Parent independently reconciled40 original fullscreen compilations/20 links with current saved source hashes (`stage16-parent-fullscreen-v3-review.json`). This world0 candidate sweep is not resolved enabled pipeline execution. Semantic review found initialized original `uniform float cloudHeight = 192.0` missing native mapping despite the GLSL pass; owner repairing before immutable snapshot. Native lava fog start/end and reciprocal scale match exact native/Iris semantics (`native-fog-world-interface-review-20261202.json`).

Parent CPU native mip accessor/view run passed466 checks. Allocation bytecode verifier initially failed due to regex newline consumption, not a donor defect; depth sibling retained original verifier/disassembly and repaired parser (`stage16-mip-verifier-diagnosis.json`). Corrected verifier confirms2 allocation sites,4 independent dimension clamps,2 retained caller mip-count loop bounds and264 CPU expression cases. Actual agent transformation and GPU allocation remain unverified; do not remove runtime guards based on these checks.

Next owner action: rerun initialized-uniform regression and affected shader evidence, finalize stage16, integrate native mip transformation, then actual resource/phase binding and exact65.1.2 isolated runtime qualification. Runtime sibling owns disjoint PackProgramSelection resolver/tests against exact dimension/options/program-condition contracts; owner keeps build/compiler/runtime integration. Main chat continues NeoForge1202 private Complementary full-scene run separately from publisher-stack obligations. No assist-owned GUI runtime left live.


### Assist stage16 finalized semantic correction — 2026-12-03T00:21:38.280973+00:00

Same branch/worktree/HEAD and24 tracked dirty files preserved; full16/21/60/110 scope remains, accepted18/21 runtimes and42/60 stacks unchanged. Stage16 immutable599file snapshot REVIEW hash `8d90b29cdb5facce7c7065222141dfe07b39f0f3f18abe51568fa6383d6b37d7`; finalresults `0f079b876af1fdc75654453187fa15b44b9112376da5521df75fe2b45bd8fc7c`. Parent verified179CPUtests zero nonpass,40original fullscreen shader compilations/20links, and initialized cloudHeight source semantics in `stage16-parent-initialized-uniform-v4-review.json`. Actual original Complementary uses native UBO value while preserving isnan fallback; PackWorldUniforms reads native CLOUD_HEIGHT attribute and packs offset36. Four exact stage16 build units independently confirmed inactive/MainPID0/empty cgroup in `stage16-parent-final-unit-state.json`. No GUI run or GPU claim.

Next: stage17 owner integrates explicit option discovery roots and actual program selection; runtime sibling authors dimension/options/conditions resolver, depth sibling authors active linked sampler reflection and identity validation. Native mip transformation and complete framebuffer/depth/shadow/phase bindings still require integration and exact65.1.2 isolated runtime evidence. Main informed of corrected snapshot; no original publisher-stack acceptance row substituted by private compiler evidence.


### Assist native color mip execution — 2026-12-03T00:25:09.156701+00:00

Same branch/worktree/HEAD/full16/21/60/110scope; accepted18/21,42/60 unchanged. Parent authored only new private `PackColorMipmaps.java` and six CPU command-contract tests. Actual GlTexture.glId/GL33 generation, owned full-level allocation checks, base/max verification, and previous-binding restoration are implemented; no GL context has executed this code yet. Exact native/Iris source hashes and original read-side scheduling/sampler obligations are recorded in `native-color-mipmap-executor-20261202.json`. Owner will include files in serialized stage17 build with program selection and active sampler reflection modules. Do not count authored tests as passed or mip generation as integrated until evidence exists.

Owner reports existing javaagent selected38 replacements and exact65.1.2input hashes match; negative donor/input mutations rejected in stage17/injection-results.json. This parent has not yet reconciled those results; next verify them and fresh combined build/tests, then continue real phase/resource bindings and exact runtime evidence. Main remains sole owner of current NeoForge1202 GUI sequence; assist has no live GUI.


### Assist stage17 combined build verification — 2026-12-03T00:27:13.694985+00:00

Same branch/worktree/HEAD,24tracked dirty files; full16/21/60/110scope and accepted18/21,42/60 remain. Parent independently compared38native class bytes between65.1.0/.2, checked saved38installed-agent result and both tamper rejection runs (`stage17-parent-injection-review.json`). Combined strict stage17build passed206CPUtests0fail/errors/skips; exact XML hashes in `stage17-parent-combined-test-review.json`. Includes parent mip6tests, selection10, active sampler8, fullscreen quad2 and native mip guard1. Unit observed live PID102443 with8GiBcap/CPUQuota2s, then inactive/MainPID0/emptycgroup; build log success12s/peak1.2G. No GPU/client initialized by assist.

Next: owner actual selection/pipeline integration and transformed mip accessor check; runtime sibling new distinct depth snapshot resource allocator/copy lifecycle. Mip generation module compiled/tested but not invoked in GPU pipeline yet. Main private NeoForge1202Complementary scopedrunpassed; mainrunningmatchingBSL, publisherobligationsremainseparate.


### Assist original program selection reconciliation — 2026-12-03T00:28:45.062472+00:00

Same branch/worktree/HEAD and24tracked dirty files; full16/21/60/110scope remains, accepted18/21,42/60 unchanged. Parent checked original-selection-audit six rows against actual archive hashes, explicit empty option overrides, dimension root mapping and zero recorded warnings/conflicts. Independently evaluated all24 original BSL program.enabled expressions against recorded source-default booleans in each dimension; exact11disabled paths match. `stage17-parent-original-selection-review.json` preserves row detail and qualifications: historical environment, matched HIGH not applied preset, Complementary branch preprocessing not independently rerun.

Owner new injection-results-v1 includes466 accessor checks through actual installed38class transformer (rather than donor-first classpath), with both mutation rejections. No GPU initialized. Runtime sibling implements distinct depth snapshot resources, depth sibling implements actual color sampler ownership and mip-state selection. Owner retains actual compiler/phase integration. Next validate stage17 immutable snapshot and affected new modules/build, then real pipeline and isolatedGPUqualification. Main BSL fullscene currently owns its client; no assist GUI live.


### Assist original image resources and stage18 first build — 2026-12-03T00:34:39.349699+00:00

Same branch/worktree/HEAD and24tracked dirty files preserved; full16/21/60/110scope and accepted18/21,42/60 unchanged. Parent authored actual PackImageTextures native PNG registration/upload resource owner, with original stage/sampler aliases, imagehashes and blur/clamp metadata; independent sibling review corrected cleanupError continuation/self-suppression and native sampler-suffix parsing. Actual source inventory records5declarations/4uniqueimages (`original-custom-image-inventory-20261202.json`). No noise/color fallback. Source/module compiled;10CPU tests pass, native decode tool authored but not yet executed, GPU unrun.

Stage18v1 full build FAILED NativePreparationTest (one of2) with no-main body through FullscreenCompiler; owner diagnosing fixture/preparation. Other new color7/depth8/image10tests passed; parent preserved raw XML copies in stage18-parent-module-xml-v1 and reconciled outcomes without claiming wholebuildpass. Unit verifiedfailedExit1/MainPID0/emptycgroup. Stage17 immutable207filemanifest independently verified (`stage17-parent-snapshot-integrity.json`). Next repair preparation failure, rerun combined strict build, run original image native decode audit, continue exact actual pipeline/resource/phase integration. Main soleowner of liveNeoForge1202BSLrun; no assistGUIlive.

### Frozen NeoForge 1.20.2 full private-stack reviews — December 2, 2026

The guarded outline build `b6d21e5c` completed full packaged-client BSL
10.1.2 and Complementary r5.9.3 runs with the private `70d057ac` OptiFine
compatibility loader on pinned NeoForge 20.2.93. Each run acknowledged
121/121 scene commands, recorded active/off/restored shader states and a
clean client exit. BSL saved 78 hash-matched captures; Complementary saved
79. For each pack, the owner inspected 42 entity scene/state and affected
surface/control images in contact sheets, including full-size low-light Wraith
and entity-outline frames. Both scoped evidence audits report zero gaps, and
exact owned harness/game/Xvfb PIDs and transient scopes were verified stopped.
See the separate `stack-revisit/1.20.2-neoforge-b6-full-private-optifine-{bsl,complementary}-v1/`
records. These two private-loader runs do **not** certify the original
published OptifiNeoforge/OptiFine integration. The guarded hook changes the
existing outline shader/output path and allows native outline rendering under
active shaders where the prior guard skipped it. Before accepting that affected
configuration, determine whether the hook adds an executed pass in the
repeatable scene; if so, compare frame time before and after that pass as the
original conditional gate requires. The unshipped facial-glow mask does not
create a separate all-target performance campaign. Required rendering and
native-outline checks remain open.
The [bounded publisher-stack search](research/neoforge1202-publisher-stack-search-20261203.json)
found three 1.20.2 OptifiNeoforge releases and no exact 1.20.2 NeoForge version
in four queried alternate loader projects. This is search scope, not proof of
incompatibility. The publisher's [installation instructions](https://github.com/Kynarain/OptifiNeoforge/blob/v2.0.0%2Bmc1.20.2/README.md#%E5%AE%89%E8%A3%85)
describe the release JAR as loader-side only and require a generated OptiFine
payload; the source documents NeoForge 20.2.88, while this target pins 20.2.93.
The private candidate embeds a different patch plan. Exact publisher admission
on the pinned target remains unresolved. The
NeoForge 1.20.2 row and its eight stack checks remain incomplete; the full
matrix remains 18/21 runtimes and 42/60 stack checks, historical audit 94/110.

The published v2.0.0 release's own `OptifinePipeline` then ran headlessly on
the retained original Minecraft 1.20.2 client and OptiFine I7 pre1 JARs. It
exited 0 and saved a 423-game-class patched split plus a 2,641,407-byte
OptiFine classpath JAR in persistent run storage, with input/output hashes and
the full log in
[`neoforge1202-publisher-v200-payload-20261203/provenance.json`](/home/braydon/.local/state/useful-tools-runs/neoforge1202-publisher-v200-payload-20261203/provenance.json).
The same published JAR's SRG remapper and member/hierarchy planners then exited
0 on pinned 20.2.93 inputs. The remapped JAR has the same 4,077 entry names and
content hashes as the earlier private-source remap, though the whole archive
hash differs. Both generated plans and all 77 donor-class contents also match.
[Publisher-tool comparison](research/neoforge1202-publisher-stack-search-20261203.json)
records those hashes and four inactive owned preparation scopes. This verifies
the offline preparation steps, not a combined runnable payload, packaged-client
loading or active shader/outline behavior.

The [release-derived packaged-client attempts](research/neoforge1202-publisher-derived-admission-20261203.json)
advanced through three distinct preconditions. The first stopped before launch
on a stale BSL path. With the hash-verified durable pack, the next run failed
before world entry because OptiFine's `OptiFineJar` used the old
`SimpleJarMetadata(..., Set, ...)` signature against pinned securejarhandler
2.1.24. Applying the publisher's own `OptifineJarFixer` removed that error and
logged actual replacement of `LevelRenderer`, `ShaderInstance` and
`BlockState`; the client then failed to find Forge's `IForgeBlockState` in the
pinned NeoForge 20.2.93 namespace. Its universal JAR provides
`IBlockStateExtension` instead. All three run scopes are inactive and their
owned Xvfb processes stopped. This is a precise dependency/game-layer mismatch
for the release-derived payload, not an active-pack pass or proof that no
compatible adaptation exists. A [publisher-version archive check](research/neoforge1202-publisher-2088-interface-check-20261203.json)
found the same absent Forge-era interfaces and texture metadata in NeoForge
20.2.88, the version of the publisher's recorded successful run. The v3 error
therefore does not demonstrate a 20.2.93-only incompatibility: it shows our
derived assembly has not reproduced every installation-time adaptation.
Investigate the version-matched interface
mapping before another targeted client attempt; no acceptance row changes.

The subsequent [publisher namespace reference audit](research/neoforge1202-publisher-namespace-reference-audit-20261203.json)
found 32 distinct Forge-era type references in the generated class constant
pools. The saved private alias table covers 31; 30 mapped targets exist in
pinned NeoForge's universal JAR and the mapped `Event` type exists in its bus
JAR. The remaining `ForgeTextureMetadata` is a field and five-argument
constructor type in patched `SpriteContents`. Forge 48.1.0 supplies that class,
but pinned NeoForge 20.2.93 does not; its native `SpriteContents` has only the
four-argument constructor. The private diagnostic candidate retains the same
unresolved class reference, so its passing captured scenes do not by themselves
establish every texture-metadata path. This static audit identifies a semantic
repair to investigate and does not promote or invalidate any exact stack row.


### Assist stage18 preparation and native image decode — 2026-12-03 UTC

Continuing codex/recovery-checkpoint-20261010 at /home/braydon/Useful-Tools, HEAD 64e24b9e01a4ac5f496a7a5feee63d03339b07ed; existing 24 tracked dirty files and 45050 untracked entries preserved. Full 16 artifact / 21 runtime / 60 stack / 110 original configuration scope retained; accepted 18 runtimes / 42 stacks unchanged.

Owner stage18 strict build now 235 CPU tests; exact enabled original fullscreen audit 36 stages / 18 links. Three independent review defects repaired: disabled gbuffer bypass, child dimension root leakage, missing-vertex texture coordinates. Parent verified all 341 immutable snapshot files. NativeImage RGBA decoding passed all 5 original texture declarations (4 unique PNGs), dimensions 853x480,512x512,256x256,128x128 and original metadata retained. See reconciliation-assist-20261128/acceptance-analysis/stage18-parent-image-and-integrity-review.json. Two standalone classpath failures retained; added exact target commons-io/STB dependencies and reran successfully. All 3 owned decode units MainPID 0 / empty cgroup; no displays/audio/GPU allocated.

Next: owner native fullscreen pipeline linking, depth sibling actual native phase hooks with explicit unresolved Iris hand-order mismatch, runtime sibling original directive-to-resource parser. Actual dimension transitions, shadow/full gbuffer execution and GPU behavior remain incomplete; gate stays closed. Private diagnostics do not certify original publisher configurations.


### Assist native hand contract and stage19 review — 2026-12-03 UTC

Full scope and accepted18runtime/42stack count unchanged. Exact Forge65.1.2 hand ordering researched in acceptance-analysis/native-hand-phase-integration-contract-20261203.json. Forge custom first-person hand events precede the private per-hand submit method, so an Iris-style cancellation only inside that method would duplicate mod callbacks across phases; future custom scheduling must filter the entire selected hand branch. Native hand depth is cleared after world rendering; phase hooks alone cannot provide the required Iris depth snapshot sequence.

Current stage19 v1 XML independently inspected:240tests/0nonpass, including4fullscreen wrapper and1no-op phase test; raw XML retained under acceptance-analysis/stage19-parent-xml-v1. Source review found missing actual UBO offset alignment and native buffer validation before draw, sent to owner for repair; see stage19-parent-binding-source-review.json. This is CPU evidence, not executed GL linking or rendering. Owner continues actual pipeline/resource integration; depth sibling derives exact hand projection mapping; runtime sibling implements original directive parser. No acceptance promotion or runtime admission.

Stage19 binding-review correction: public native RenderPass.setUniform111-113 already rejects misaligned offsets. Parent initially inspected backend only and overstated absence of native validation. Owner new checks validate all bindings before mutations, plus actual live GlBuffer; they are additional preflight checks, not repair of silently accepted public-API offsets. Corrected source-review JSON retains this distinction; next build pending.


### Assist stage20 real-pack audit caught semantic failure — 2026-12-03 UTC

New PackColorDirectiveAuditMain runs actual prepare for both original packs and all3dimensions; bounded unit completed59.107s/335.7MiB with exit0, then parent review rejected semantic result: every target was RGBA8 because block-comment format directives were stripped. Both originals intentionally declare formats inside block comments; exact cached ConstDirectiveParser reads raw lines. BSL declared targets7/8/9/16 also disappeared. Raw extraction output preserved in stage20-original-directive-audit-v1.json; authoritative diagnosis stage20-original-directive-semantic-failure-v1.json. This is a failed semantic check, not a six-row pass.

Owner holding stage20 freeze; runtime sibling fixes directive parsing, adds original-style regression, then sole owner strict rebuild and parent original audit rerun. Stage19 frozen269file integrity independently verified. Scope/accepted18runtime42stack count unchanged. Audit unit inactivePID0emptycgroup; noGUI/audio/GPU.


### Assist stage20 corrected original directive audit — 2026-12-03 UTC

Corrected parser strict stage20v3 build:257CPUtests/0nonpass including14directive tests. Intermediate v2 dangling-javadoc warning failure preserved, repaired without weakening warning gate. Actual prepared-body audit v2 completed all6original dimension rows87.987s/334MiB. Independent verifier reads pinned archives unconditional format blocks and confirms exact formats for all6rows: BSL11targets including7/8/9/16; Complementary9targets. Previous all-RGBA8 v1 remains failed semantic evidence.

Parent verified106exported actual fullscreenstage body hashes (53pairs across both originalpacks/3dimensions); owner now compiles/links these exact exports. See stage20-parent-corrected-directive-review.json and stage20-original-format-verification-v2.json in acceptance-analysis. Explicit historical environment retained, noGPUclaim. Owned auditv2 unit inactivePID0emptycgroup; noGUI/audio resources. Next owner connects original declared routes, actual allocations/read-write slots, mip generation and samplers, then remaining native phase/hand/shadow execution. Full16artifact/21runtime/60stack/110configuration scope and18runtime/42stack acceptance unchanged.


### Assist stage20 closure and shadow aggregate budget — 2026-12-03 UTC

Continuing current branch codex/recovery-checkpoint-20261010 at /home/braydon/Useful-Tools HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed;24tracked dirty and45054untracked entries preserved. Full scope unchanged. Parent independently verified all106original-stage compile commands/53links succeeded,106body hashes and332stage20snapshot hashes match; see stage20-parent-final-integrity.json. This certifies offline shader syntax/link evidence only, not requiredGPUruntime.

Root authored explicit aggregate available-byte budget on existing PackShadowResources APIs, accounting every texture/mip before allocator access, retaining per-texture native limits. Caller subtracts retained resources. Two focused tests added; existing6 retained and updated. Source review shadow-aggregate-budget-review-20261203.json currently says IMPLEMENTED/BUILD PENDING. No implicit unlimited allocation entry point.

Next: owner serialized build includes stable shadow budget alongside actual maincolor routing; runtime sibling completes native color-history copy/reset and depth sibling extracts actual shadow directives. Maincolor route source reviewed for full declared attachments/flips and actualread-side mips/samplers, no additional defect found; noGPUclaim. Original acceptance remains18runtimes42stacks; full16artifact/21runtime/60stack/110configuration target scope retained.


### Assist stage21 integration checkpoint — 2026-12-03 UTC

Continuing codex/recovery-checkpoint-20261010 at /home/braydon/Useful-Tools HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed;24 tracked dirty files and existing untracked evidence preserved. Full16artifact/21runtime/60stack/110originalconfiguration scope remains; accepted18runtimes/42stacks unchanged. Parent inspected preserved stage21v1 raw XML:271tests zero failures/errors/skips, including colorhistory7/nativecolorpass5/shadowresources8. Aggregate shadow budget review now build-verified; no GPU claim.

Root installed PackNativeFinalPass with5 focused contract tests: original final shader into freshly resolved borrowed main color target, exact output/format/no-blend checks, completed-composite readside and mips; history remains separate after success. Owner stage21v2 strict build succeeded; parent rawXML reconciliation pending. Actual original shadow six-dimension audit is running in owned1GiB/CPU100 unit ut-stage21-original-shadow-audit-v1 with no DISPLAY/WAYLAND and nullaudio; results pending, no acceptance promotion.

Next: review six original shadow rows and final-wrapper XML, verify audit cleanup. Owner integrates actual colorsequence/final/frame lifetime; runtime sibling delivered106 source-backed native category routes and fallback mapping. Existing terrain donor incorrectly routes translucent terrain as terrain instead of Water; draw-time hand/block/entity contexts and direct/procedural sky/weather/cloud paths remain implementation work. Depth sibling researches exact native world MRT pass-creation seams. Private runtime admission stays closed.

Stage21 checkpoint resolved: parent preserved and inspected v2 rawXML under acceptance-analysis/stage21-parent-xml-v2, confirmed284tests/0nonpass including final5/shadowdirective8. Actual original shadow audit completed all6rows in28.804s/341.9MiB; source crosschecks of resolution/distance/hardwarefiltering/rotation and disabled BSLNether shadow passed. See stage21-parent-shadow-review.json and raw stage21-original-shadow-audit-v1.json. Unit inactive/MainPID0/emptycgroup verified; no display/audio allocated. No GPU or acceptance promotion. Next owner integrates frame lifetime and native world category/MRT routes; depth sibling researching pass descriptors; root can independently review integrated stage21 snapshot and subsequent actual-source routing evidence.


### Assist stage22 final lifecycle and MRT integration design — 2026-12-03 UTC

Current branch/worktree/HEAD unchanged (codex/recovery-checkpoint-20261010, /home/braydon/Useful-Tools,64e24b9e01a4ac5f496a7a5feee63d03339b07ed);24tracked dirty files/45060untracked entries at turn start preserved. Full16artifact/21runtime/60stack/110originalconfiguration scope retained; accepted18runtime42stack unchanged. Parent verified all285stage21snapshot hashes.

Root added PackNativeFinalProgram to select/link actual original final, check matching directive source/domain, reject unexecuted compute obligations, and execute final before retained history. Failures return no completion; frame owner still invalidates/recreates resources as needed.6focused tests plus owner group-local flippedAtLeastOnce reset regression passed strict stage22v1; parent rawXML confirms291tests zero failures/errors/skips. See stage22-parent-xml-v1.json and native-final-program-review-20261203.json. Build unit inactive/MainPID0/emptycgroup independently checked; no rootGUI/audio/runtime resources.

Review found carried flippedAtLeastOnce incorrectly suppressed custom overrides across deferred/composite groups; corrected while preserving read sides. Stage21snapshot retained with limitation documented, no claimed prior GPU defect. MRT source design requires descriptor+mappedpipeline before public validation, per-layer terrain/particle pass splitting, and captured hand/block/entity context in both consecutive batching and PreparedRenderType equality. See native-world-mrt-seam-review-20261203.json. Next owner implements frame allocation/resize and integrates world category/MRT seams; no private runtime admission until actual resource/phase coverage exists. Remaining original configurations remain incomplete.


### Assist stage23 expanded world-source failure and resource binding — 2026-12-03 UTC

Branch/worktree/HEAD unchanged;24tracked dirty files and45061untracked entries at turn start preserved. Parent independently verified all234stage22snapshot hashes. Full16artifact/21runtime/60stack/110originalconfiguration scope retained, accepted18runtime42stack unchanged.

Root added PackNonColorBindings and9CPU regression tests: actual reflected identities resolve to readiness-enforced main-depth snapshots, producer-confirmed shadow resources, original image owners and explicit generated/draw bindings. No missing-noise fallback. Shadow variants retain base filtering/wrap/mip range/bias/native anisotropy and verify comparison/depth encoding. Review caught/repaired generatedNOISE/CUSTOM alias collision and samePNG image declarations sharingpath/hash but differing alias provenance; image map now uses fullTexture identity. ColorSequence/FinalProgram expose actual samplerPlan for callback integration. See non-color-binding-integration-review-20261203.json. First source compile passed; review repairs/newtests pending next serialized build.

Runtime sibling authored actual PackNativeColorStorage plus8tests; owner integrates. Stage23v1 combined build failed2legacy source-preparation fixtures after expanding category coverage; failures preserved. Owner replaced exactmap-size assertion with source/hash/fallback assertions and vertex-only rejection with source-backed non-executable fallback semantics; cached ProgramSource.isValid requires bothsources and ProgramFallbackResolver traverses missing programs. No original runtime acceptance tests removed.

Actual original fullworld preparation audit failed all6rows: BSLdepthtex0 and Complementarydepthtex1 require explicit native sampled-depth conversion. Rawlog and root stage23-parent-world-failure-v1.json preserved; unitfailed/MainPID0/emptycgroup verified. This is unfinished shader implementation, not external obstruction or an allowed category omission. Depth sibling implements version-native conversion; owner retains allcategories and will rerun. No GUI/audio or new runtime acceptance.


### NeoForge 1.20.2 publisher-derived v4-v7 diagnosis — 2026-12-03 UTC

The published v2.0.0-derived diagnostic payload, original OptiFine I7 pre1, pinned NeoForge 20.2.93, frozen Useful Tools artifact and BSL 10.1.2 were tested on owned Xvfb :90 with null audio. v4 cleared the earlier Forge-interface linkage via real type aliases but failed `Util$9` constructor verification. v5 kept the native `Util` class family and entered the world, then failed on the native `INFINITE_EXTENT_AABB` field owner during shadow rendering. v6 corrected exactly that reference, ran 41 accepted commands with BSL active and produced 19 fresh captures including a reviewed, legible Wraith indoor scene; OCR then missed the visible Shaders control. v7 added a layout-verified menu fallback and produced 21 captures; the click reached the visible Shaders button, but OptiFine Video Settings did not transition to Shader Settings, so the OFF toggle remained unverified. The run failed. The full sequence, hashes, screenshots, and cleanup are in [the v4-v7 diagnostic record](research/neoforge1202-publisher-derived-v4-v7-diagnostic-20261203.json).

This is a private adapted binary, not an exact publisher-stack pass. No NeoForge 1.20.2 acceptance row is promoted. The next targeted run needs a concrete GUI-transition repair and a verified Shader Settings/OFF readback; also resolve the real `ForgeTextureMetadata` path and observed GL errors. The authoritative matrix stays 18/21 runtime rows and 42/60 exact stacks complete; historical audit 94/110. `/tmp` loss alone does not reopen durable accepted rows.


### Assist stage23 depth sampling and captured contexts — 2026-12-03 UTC

Branch/worktree/HEAD remain codex/recovery-checkpoint-20261010, /home/braydon/Useful-Tools,64e24b9e01a4ac5f496a7a5feee63d03339b07ed; existing dirty work/evidence preserved. Full16artifact/21runtime/60stack/110originalconfiguration scope and18runtime/42stack acceptance unchanged. Root added identity-based frame-owned PackCapturedDrawContexts with8tests and source-backed capture/replay/batching seam review. Native hooks remain uninstalled: capture at submission, replay each node before preparation, partition both consecutive and deduplicated batches, retire only after prepared-frame completion/abort (phase.sortInto clears too early).

Stage23v2 failed strict unused-lifetime-resource warnings in tests; owner narrowly annotated the intentional scopes, preserving warning gate/assertions and failed log. Combined v3 strict build passed332tests with zero failures/errors/skips, independently preserved/read raw XML in acceptance-analysis/stage23-parent-xml-v3.json. Includes main-depth sampling11, captured contexts8, non-color binding9, color storage8. Unit inactive/MainPID0/empty ControlGroup confirmed. Main-depth sampling now separately converts native reversed depth reads while retaining original sampler identity and output-depth convention; typed proof guards output adapter. No GPU/runtime pass follows from CPU tests.

Next: owner six original world/fullscreen preparation audit v2 is running under its bounded CPU-only unit; previous six failed rows remain preserved. Root/siblings independently review emitted transformations and draw-context integration. No root-owned GUI/audio/client resources.


### Assist stage23 original shader sweep and native context integration — 2026-12-03 UTC

Original preparation v2 passed all6dimension rows and emitted306 shader stages. Independent parent record stage23-parent-original-sweep-v2.json preserves all hashes and actual459 GLSL checks:12 failed (6stage compilations plus6links), so sweep remains FAILED despite script exit0. All106fullscreen compilations/53links passed; remaining world failures concern actual line-input aliases and render-stage macros. Both bounded audit units inactive/MainPID0/emptygroups. Depth sibling independently reviewed306 bodies and found no sampled-depth conversion defect; no GPU claim. Owner is repairing aliases/macros from exact cached sources, without altering original packs.

Root native context integration source now written, not yet compiled: LevelRenderer scoped lifetime; FeatureRenderDispatcher preparation-abort/completion node retirement; RenderTypeFeatureRenderer pernode replay while retaining one native group; both draw reuse keys include tokenidentity plus actual prepared EntityDraw; execute replays origin before EntityDraw. ItemFeatureRenderer preserves its TWO list-wide base/foil passes, replaying nodes inside each. Generic model material now uses actual entity/block dispatcher identity (blockstate captured at extraction), not arbitrary model animation state. Runtime sibling implements bridge/sourceState/dispatcher/phase donors; owner installs exact transformer methods/fields/constructors. See native-captured-context-donor-integration-20261203.json; independent review pending.

Precise next action: finish bridge, independently review lifetime, integrate transformer then serialized strict build and original shader retry. Hand ordering, real MRT descriptors, renderStage perdraw binding and native GPU behavior remain unfinished. Full16artifact/21runtime/60stack/110configuration scope unchanged; accepted18runtime42stack unchanged. Root owns no clients/displays/audio resources.

Native context follow-up: bridge plus9tests and four dispatcher/phase donors are authored. Independent review found PreparedFrame cleanup skipped later renderers/staging if one finishExecute failed; corrected to attempt all cleanup and aggregate suppressed failures. It also identified a still-open item producer gap: origin replay supplies classification but no actual per-item EntityDraw/overlay for ENTITY uniform binding. Exact QuadInstance overlay/color inputs are being researched, with no fabricated defaults. Stage23v4 main Java compiled, then donor compilation failed8 native generic/rawtype warnings; owner applies narrow native suppressions/type-safe array correction. No tests executed in v4, no acceptance promotion. Whole-class exact-hash donor replacement automatically includes fields/constructors; owner extends required class set and verifies installation after build.


### Assist stage23 v6 checkpoint — 2026-12-03 UTC

Stable current branch/worktree/HEAD retained; full16artifact/21runtime/60stack/110configuration scope unchanged. Parent independently preserved/reconciled350 rawXMLtests zero failures/errors/skips under acceptance-analysis/stage23-parent-xml-v6.json. v6 strictbuild succeeded9.221s/784.5MiB; test task reused unchanged v5 inputs, native integration reran v6. Build unitinactive/MainPID0/emptygroup verified. Narrow copied-native generic/constructor warning repairs retained failedv4/v5logs. Native context/Item producers now build-verified, not GPUverified.

Item gap source implementation completed: collection spansbothoriginalpasses, realdispatchermaterial pernode, actual perquad overlay/tint aroundbuilder+emission, inheritedoutline/foilstate unchanged, SPECIALfoilwhite followsnativewrapper. Independent source review native-item-context-review-20261203.json; actualenabledGPUbehavior stillunverified. Original six-row shader auditv3 running ownerunit ut-stage23-world-audit-v3 against stablev6outputs; v2 12GLSLfailures remainpreserved.

Precise next action: root owns actualrenderStage capture/binding module, SkyRenderer scopes, GlRenderPass stagebinding and PackPipelineBindings layout asneeded. Owner reserves PreparedRenderType/ChunkSectionsToRender/QuadParticleFeatureRenderer MRT descriptors. PackRenderStageUniforms16byteUBO/24stageABI built, lifecyclewired, but no native stagevalue/default yet. Keep compiledoutputs frozen duringv3audit; later sourcechanges neednextbuild. Acceptance re-read confirms18/21runtimes42/60stacks; remaining NeoForge1.20.2,Forge26.1.2,Forge26.2. Mainchat informed. RootownsnoGUI/audio/runtime resources.


### NeoForge 1.20.2 publisher-derived two-pack diagnostic — 2026-12-03 UTC

The v7 GUI failure was caused by a native `VideoSettingsScreen.mouseClicked` default-return override restored over the published `GuiScreenOF` click dispatcher. Removing that exact donor override and one member-restore row in a distinct **private diagnostic** payload let the real OptiFine shader menu open. With pinned NeoForge 20.2.93, original OptiFine I7 pre1 and frozen Useful Tools artifact, BSL 10.1.2 v8 and Complementary Reimagined 5.9.3 v10 each completed 42 accepted commands, shader active→disabled→active readback, fresh indoor Wraith/outline captures, and clean client exit on isolated Xvfb :90/null audio. Selected visual captures were inspected; the full [two-pack diagnostic record](research/neoforge1202-publisher-derived-v8-v10-two-pack-diagnostic-20261203.json) lists report/image hashes and the retained Complementary v9 OCR failure.

The adapted JAR is not the unmodified publisher stack, and the runs cover only selected Wraith/outline/toggle scenarios. No exact NeoForge row is promoted. The missing ForgeTextureMetadata reference is narrowed to an apparently unused patched SpriteContents field/five-argument constructor in the tested path ([static scope](research/neoforge1202-forge-texture-metadata-v8-static-scope-20261203.json)); no placeholder was added. OpenGL uniform errors remain a diagnostic; the same signature occurs in accepted Forge 1.20.2 OptiFine logs ([comparison](research/neoforge1202-gl-signature-cross-stack-20261203.json)), which does not prove it harmless. Authoritative counts remain 18/21 runtime rows, 42/60 exact stacks, and 94/110 historical exact configurations.


### Assist stage23 offline closure and stage24 stage binding — 2026-12-03 UTC

Parent verified all228 pre-stage24 source checkpoint hashes, all306 actual original exports and459 compiler/link checks withzero failures across6rows (200worldstages+106fullscreen,153pairs). See stage23-parent-original-sweep-v3.json. Both auditv3/GLSLv3units inactive/MainPID0/emptygroup. Earlier failures preserved. This is offline shader success, not native/GPU acceptance. Exact49native replacements confirmed by owner; parent detailed injection review pending.

Root stage24 source: six SkyRenderer methods carry exact cached stages, outerLevel sky CUSTOM_SKY preserves EndSky/EndFlash semantics; nativeGlRenderPass binds actualdeclaredstageUBO immediately beforeeach7supportedencoder drawentries; mappedlayouts declareblock;4focused layouttests authored. Depthsibling implements explicit scopedstage capture/replay in registry/bridge; runtime sibling independentlyreviews. Source report native-render-stage-binding-integration-20261203.json. Actualsky program/MRTmapping, remainingnativeworld/hand/shadowstagehooks andGPUchecks unfinished. Mainowner progressesNeo1202diagnosticpacks withobservedGLerrors; exactstackacceptance remainsopen. Accepted18runtime42stack/fullscopeunchanged.

Official OptifiNeoforge release refresh found three 1.20.2 releases, latest v2.0.0; its shader-pack claim does not name pinned 20.2.93 or required BSL/Complementary scenarios. See [publisher refresh](research/neoforge1202-publisher-release-refresh-20261203.json).


### Assist stage24 strict build checkpoint — 2026-12-03 UTC

Parent verified634stage23snapshot hashes plus49exactnativeclassinput hashes againstboth65.1.0/65.1.2 (binaryinputparity doesnotcertifyruntimepin equivalence). Root routesource review matched58main48shadow routes and53ShaderKeymetadata variants againstcachedupstream source; native-program-routes-parent-review-20261203.json.

Stage24v1compiledsource butfailedlegacy exactUBOexpectation missingnewPackRenderStage; correctedexpectedlist withoutassertionremoval. v2strictbuild passed368tests0fail/error/skip; parent preservedrawXML stage24-parent-xml-v2.json. UnitinactivePID0emptygroupverified,10.422s1Gpeak. Newstagecapture scopes/deferredtokenstages/layoutbindings androutes nowCPUbuildverified. Wholeclassreplacement/nativebytecodechecker executionpending. Runtimeadmissionclosed; remainingnativevariant transforms/worldlinkMRT/hand/shadow/GPUrequirements stayopen.

Next: owner runs exactinjection + NativeRenderStageBytecodeCheckMain (actualinstalledreplacement hashes, sixsky+outerlambda try/finally, sevenbind-before-encoderpaths). Depthsibling researchesversionnativealpha/fog/lighting/vertex-layout variantsinclproceduralcloudinputs beforeconcreteadapter implementation. RootSky/GlRenderPass/bindingssource stable; ownerMRTfilesdisjoint. Full16artifact/21runtime/60stack/110configuration scope accepted18runtimes42stacks unchanged; no rootGUI/audioowned.


### Assist stage24 procedural cloud input work — 2026-12-03 UTC

Same branch/worktree/HEAD retained: codex/recovery-checkpoint-20261010, /home/braydon/Useful-Tools, 64e24b9e01a4ac5f496a7a5feee63d03339b07ed. Current status preserves24 tracked dirty files and45073 untracked entries; no cleanup or branch change. Full16artifact/21runtime/60stack/110configuration scope and18runtime/42stack accepted counts remain unchanged. Mainchat now runs isolated Forge26.1.2; root owns no GUI/audio/runtime.

Stage24 installed-bytecode checker v1 failed `Catch-all must close then rethrow` after successful50class injection; this is not a bytecode pass. Runtime sibling diagnoses actual compiled handler before targeted retry. Existing368-test build acceptance remains limited to CPU checks.

Root authored PackCloudVertexInterface and5tests: exact native indexed procedural cloud decoding from CloudInfo48-byte UBO and signed CloudFaces R8_SINT texel buffer, no invented vertex stream. Original pack normal/color behavior follows cached Iris, including .8 alpha distinct from vanilla1.0; native positions/inside winding retained. Record acceptance-analysis/native-cloud-vertex-interface-20261203.json. Source only, independent review and serialized build pending. Depth sibling authored separate variant adapter+9tests; owner integrates actual world MRT draw routing. Cloud fragment alpha/variant composition and actual binding are not yet claimed.

Precise next action: review cloud source, diagnose installed-stage checker, run owner serialized build once sources stable, then integrate exact native world routes with physical descriptors and bindings. Preserve prior failure logs. No native/GPU acceptance promotion.

Cloud independent review matched all24 native vertices and remaining decoder semantics; a qualified-input declaration guard defect was fixed with a sixth test. cloud-vertex-independent-review-20261203.json identifies current hashes. Root also authored exact GlobalSettingsUniform donor and PackGlobalSettingsCapture+3tests: actual successful native float glintAlpha upload, current-buffer identity, invalidation before update/close, no default. native-glint-alpha-capture-20261203.json. Sources stable and handed to owner for next serialized build/injection; not yet build/GPU verified.

## Forge 26.1.2 private two-pack diagnostic — December 2 local time

The [two-pack record](research/forge2612-irisqa6-two-pack-indoor-diagnostic-20261203.json) binds the current maintained mod artifact to rebuilt private Iris QA6/Sodium QA5 jars on pinned Forge 64.0.8. Separate isolated, GPU-routed runs with BSL 10.1.2 and Complementary Reimagined r5.9.3 each activated its pack, accepted all 21 indoor fixture commands, captured a visually reviewed and readable Wraith in the intended room, and saved/exited the game cleanly. Both owned Xvfb PIDs, display socket/lock, and systemd scopes were verified gone. These are selected indoor diagnostics, not an exact publisher-stack pass or a substitute for Ghost, weather, other light/background scenes, state transitions, disabled/toggle, other surfaces, and the original OptiFine K1 rows. Full-goal counts remain 18/21 runtime targets, 42/60 exact stack checks, and 94/110 historical configuration reports.

For future work, first compare each saved claim with its artifact/dependency/pack hashes and durable report/capture. A cleared `/tmp` path calls for re-resolving or rebuilding an input and checking identity; it does not by itself require replaying an already accepted run. Retest a row when the relevant implementation, dependency, setting, capture, or evidence claim changed or cannot be verified. New candidate runs remain separately labeled until their exact required configuration and full scenarios pass. The earlier [K1 repair record](research/forge2612-optifine-k1-block-outline-repair-and-outline-rejection-20261008.json) already holds full active BSL and Complementary captures with 119/119 accepted commands each; its measured remaining defect is missing native glowing outlines under both packs. A later [private postchain trial](research/forge2612-optifine-k1-postchain-performance-20261008.json) recovered Wraith and vanilla sheep outlines under active BSL and Complementary, but all six paired 1,800-frame trials regressed (median ordinary +0.291 ms; outline +0.537 ms). Next: reduce that candidate’s ordinary-path overhead, rerun the affected performance and visual checks on pinned Forge 26.1.2, and keep the private bridge separate from exact publisher acceptance. Continue the independent NeoForge 1.20.2 and Forge 26.2 gaps without reopening unchanged accepted rows.

### Current Forge 26.1.2 K1 plan — December 2 local time

The private same-program early-return rebind trial did not resolve the six GL uniform program mismatches. The subsequent private post-flush rebind trial passed its strict offline bytecode check and selected isolated BSL 10.1.2 and Complementary Reimagined r5.7.1 runs: both accepted 42/42 commands, retained visible Wraith and vanilla sheep outlines through active/off/active shader transitions, reported zero shader backend diagnostics, and saved/exited with verified Xvfb/scope cleanup. The [focused diagnostic record](research/forge2612-k1-postflush-rebind-focused-diagnostic-20261203.json) binds these reports and reviewed capture hashes. These bounded trials do not establish full scene/surface coverage or exact publisher-stack acceptance.

The paired Complementary six-by-1,800-frame measurement completed with verified capture hashes, zero backend diagnostics, clean game exits, and exact owned-resource cleanup. The candidate versus the same-agent/profile trial-off control increased the median of three ordinary repeat medians by 0.163 ms (1.091%) and the Glowing median by 0.394 ms (2.641%); the candidate visibly restored the white Wraith rim. This is a private diagnostic, not a no-regression performance pass. Next, isolate and reduce the post-flush operation's ordinary-path cost, then rerun the affected frame-time and visual/backend checks. After that, test the remaining affected Ghost, weather, background, indoor, state, and surface scenarios under both required packs, determine a production-compatible path, and verify the exact pinned publisher configuration. Keep the independent NeoForge 1.20.2 and Forge 26.2 rows open. For every saved row, preserve durable evidence when its artifact, dependency, pack, settings, and capture hashes verify; reconstruct a missing temporary input by identity, and rerun only when a changed input or unverifiable claim affects that row. No counts change from these private trials: 18/21 runtime targets, 42/60 exact stack checks, and 94/110 historical configurations.

The [one-shot K1 diagnostic](research/forge2612-k1-conditional-rebind-diagnostic-20261203.json) narrowed the program rebind to the first uniform flush after an active native outline pipeline. Exact Forge bytecode inspection confirmed that `_glUseProgram` makes a GL call on every invocation, so the former unconditional post-flush bind had a real ordinary-path cost to investigate. The new private bridge passed strict compilation and offline class checks. Fresh isolated BSL and Complementary runs each accepted 42/42 commands, showed Wraith and vanilla sheep outlines through active/off/active transitions, reported zero shader backend diagnostics, and exited with owned displays/scopes released. A paired Complementary six-by-1,800-frame test reduced the measured candidate-control difference to +0.086 ms ordinary (0.569%) and +0.243 ms Glowing (1.614%); the candidate still lacks a no-regression performance verdict. The next targeted step is to isolate overhead from ordinary pipeline flagging and the conditional uniform hook, then rerun the affected performance and visual/backend checks. Full original scenes/surfaces and exact publisher-stack qualification remain open; acceptance counts are unchanged.

A same-agent outline-only control then separated those costs: its ordinary median was 15.038437 ms versus 15.038208 ms trial-off (+0.000229 ms), while the one-shot candidate was 15.123794 ms (+0.085357 ms versus outline-only). The outline-only run retained six shader backend diagnostics and is not an acceptance candidate. This points the next optimization at the conditional dirty-flag marking or per-uniform hook, rather than the outline pipeline location guard. Keep the performance gate open until a corrected candidate passes its paired measurement and affected behavior checks.

Stage checker diagnosis established an audit-tool defect: JDK ClassFileAPI reuses single-byte instruction objects, so IdentityHashMap offsets conflated distinct ATHROW occurrences. Actual SkyRenderer outer finally closes then rethrows; runtime sibling repairs occurrence-indexed inspection and preserves v1 failure/javap. Rerun still required. Cloud fixture coverage now7tests including all6 original pack/dimension vertices; exactstage23v3 source/fragments and hashes retained under testresources/cloud-original-stage23. CloudVertexAuditMain authored to export6 adapted pairs for existing externalGLSL audit afterbuild. Owner notified; no test result inferred.

### Assist stage24 v3 build verification — 2026-12-03 UTC

Combined strict build passed392tests zero failures/errors/skips,14.433s1.4GiBpeak. Parent independently parsed all saved raw XML and actual success log; stage24-parent-xml-v3.json. Unitinactive/MainPID0/emptyControlGroup verified. Includes cloud7tests (sixoriginalpack/dimensionfixtures), glintcapture3, variant/interface/uniforms, worldpass/draw seams. This supersedes source-only status for those bounded CPU checks; no GPU/runtime acceptance follows. Actual replacement checker v2 and six-cloud GLSL export/compile/link are next; owner running installed-checker now. Original failed checker preserved with proven ClassFileAPI occurrence-identity diagnosis. Root owns no GUI/audio/runtime resources. Full scope remains unchanged and no private26.2 row promoted.

### Assist stage24 installed class/cloud audit and native interception — 2026-12-03 UTC

Parent independently verified53 actual native class input hashes against65.1.0 and65.1.2, exact agent hash, successful installation and both deliberate mutation rejections. Corrected checker verifies7sky scopes+7GL dispatch hooks; first failure preserved. Six original cloud pairs now pass12stage compiles+6links; all12export hashes independently checked, all4audit/build units inactive/MainPID0/emptygroup. Evidence stage24-parent-native-cloud-audit-v3.json. Counts53 include PreparedRenderType$Texture, not a GlobalSettingsUniform nested class. Binary equality of replaced inputs does not certify whole pinnedruntime.

Next actual integration authored by root: CloudRenderer exact native donor with entire render CLOUDS20scope/finally and native pass interception; PackNativeCloudDraws transports actual pipeline, target/color/depth, CloudInfo, CloudFaces, DynamicTransforms to frame-owned resolver. Successful draw callback preserves index buffer/type and6*quadCount indexed parameters without any vertex stream. Returns before native pass only after successful pack pass; finally closes stage. Sources pending strict build and independent review/checker. Frame resolver remains uninstalled; no enabled/GPU coverage claimed. Owner implements actual texel buffer linker and frame ownership, depth sibling actual variant preparation, runtime sibling cloud review/checker. Full original scope retained; no private26.2 acceptance promoted. Rootowns no runtime/display/audio.

Root concrete uniform resolver now authored: PackNativeWorldUniforms.world/cloud consumes exact native request transforms/buffers and effective alpha, fills only active reflected block/texel keys from actual frame/draw owners, rejects unknown/missing values. PackDrawUniforms.worldBinding supports sky/cloud real transforms without fabricated entity identity; existing entity guard unchanged. Fourfocused tests pending nextbuild. Source/hash record native-world-uniform-resolution-integration-20261203.json; independent review found no concrete defect. Current stage23v3/world andstage24cloud declared block inventory covered (declaration coverage is notGLreflection). Owner actualWorldFrame resolver andtexel binding inprogress; depth sourcevariantpreparation+7tests ready. Next strictcombinedbuild, installedchecker8scopes+7dispatch, actualframe integration and retainedhand/shadow/GPU requirements.


### Assist stage24 v5 and explicit hand capture — 2026-12-03 UTC

Stable branch codex/recovery-checkpoint-20261010, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed, /home/braydon/Useful-Tools; shared dirty work preserved. Parent verified v4 all276 source checkpoint hashes and56 native inputs againstboth65.1.0/65.1.2; saved installed8sky/cloud scopes+7GLdispatch checks pass; two units inactive/PID0/emptygroup. See stage24-parent-native-audit-v4.json. Parent independently summed v5 rawXML415tests0fail/error/skip and verified279checkpoint hashes; stage24-parent-xml-v5.json. Source freeze released; compiled outputs reserved for original all-route variant audit.

Root authored explicit handOrigin session/phase/source/stage capture and actual LocalPlayer material identity using existing current_player→player fallback; two replay/lifetime tests authored, not yet built. Depth owns ItemInHandRenderer branch snapshot; runtime owns terrain uniform producer research/integration after dedicated hand resources completed; owner owns terrain MRT and variant audit. Next root action: complete hand projection/executor transaction and GameRenderer integration with explicit two-phase receipt; do not claim merely captured origin renders hands. Full16artifact/21runtime/60stack/110configuration scope remains, accepted18runtime42stack unchanged. No root GUI/audio processes; required original runtime scenarios remain open.


### Assist hand transaction continuation — 2026-12-03 UTC

Root authored PackNativeHands and3lifecycle tests: actual dedicated feature execution under hand origin and caller-supplied state scope; solid/translucent once; failed execution/cleanup cannot issue suppression; consume only after retirement. Native-hand-transaction-implementation-20261203.json records exact source identities and remaining caller/phase obligations. Depth authored additive ItemInHandRenderer donor+PackHandBranches6tests, preserving exact original method source. Runtime authored scoped actual hand draw projection+5tests (worldhistory andterrain projection unchanged), and terrainuniforms3tests. These new changes await combined strictbuild; no runtime claim.

Precise root next action: integrate GameRenderer native hand input factory with frozen eligibility and exact cached Iris projection/pose behavior, then shared phase owner calls between depth snapshots and beforecomposite. Native submit receipt and executed/retired receipt must both validate before suppressing later vanilla hands. Owner retains compiledv5outputs during actual originalvariant audit. Fulloriginalscope/accepted18runtime42stack unchanged. No root runtime processes.

## Forge 26.1.2 K1 outline-path performance diagnostic — December 2 local time

The [location-guard trial](research/forge2612-k1-outline-location-perf-diagnostic-20261203.json) changes only the private K1 admission bridge: on pinned Forge 64.0.8, one pipeline-location check replaces three pipeline comparisons plus a second path check on ordinary draws. Strict Java compilation and the exact donor/native bytecode check passed. A fresh active-BSL run shows the Wraith and vanilla sheep with white native outlines and intact interiors; its game exited cleanly.

A separate Complementary 5.7.1 run captured the Wraith outline and six 1,800-frame native trials. Against a same-session run with that outline trial disabled but the same bridge, pack, mod artifact and observer, the three-repeat ordinary median was 15.048 versus 15.051 ms (−0.003 ms); the outline-state median was 15.377 versus 14.958 ms (+0.419 ms with the visible rim). The older October ordinary-path regression is not reproduced by this contemporaneous control. Six shader-backend GL uniform errors remain in the active trial, matching the earlier K1 candidate signature, so their cause and release significance still need investigation. The first performance command was malformed and failed before world entry; its report is retained separately. All owned clients, Xvfb PIDs/sockets and scopes were verified stopped.

This is a private compatibility experiment. It does not promote the original K1 BSL/Complementary exact-stack rows or change 18/21 runtime, 42/60 exact stack and 94/110 historical configuration counts. Next: verify the full required scenes and affected surfaces with a maintainable pinned K1 integration, investigate the shader uniform errors, and retain the publisher-versus-private distinction. Continue independent NeoForge 1.20.2 and Forge 26.2 gaps.


### Assist native hand factory — 2026-12-03 UTC

Root GameRenderer donor now exposes oculus$prepareIrisHandFrame returning an actual PackNativeHands transaction; eligible inputs capture visible native hand state once and exact cached Iris projection/identitypose. Global ineligibility returns explicit zero-work transaction, not a later eligibility recheck. Native submission completion and actual two-phase draw/cleanup receipts jointly gate vanilla suppression; five authored transaction tests. Independent source review found no ordering defect; actual NativeHandState supplier implementation pending runtime sibling, then owner combined strictbuild after live originalvariant audit finishes. No caller installed in top-level frame scheduler yet; no GPU run or acceptance promotion. Same stable branch/path/HEAD and fullscope/18runtime42stack accepted carried forward. Next root: review HandState restoration then integrate phase/frame owner and GameRenderer invocation with explicit resource lifetime, no duplicate events.


### Assist concrete frame-owner seams — 2026-12-03 UTC

Root authored PackNativeFrameBridge4tests and native GameRenderer/LevelRenderer invocation/lifetime seams, recorded in native-frame-owner-integration-20261203.json. One registered owner provides beginLevel inside actual captured-context/frame lifetime; outer hand suppression consumes required successful receipt after native depthclear. Normal screens/effects retained. Native modelview now pops on exceptions without changing normal pop position; nested scopes preserve primary failures via try-with-resources. Root sources stable and handed to owner for strictbuild after originalvariant audit. Runtime sibling HandState5tests/noise3tests stable; depth independently reviews new seam.

Owner /root/shader_implementation_recovery explicitly owns next concrete top-level allocation/orchestration and will implement FrameBridge.Frame. Root owns no runtime and will inspect build/evidence/seams. Current audit service272704 verifiedactive, slow continuedexports, no restart afterwrapper600stimeout. Fullscope and accepted18runtime42stack unchanged; no exactGPUacceptance.


### Assist original variant audit failure reconciliation — 2026-12-03 UTC

Original six-row v1 audit completed with three semantic failures: BSL LINES in eachdimension rejects core UV0 without proven default. Allsixrows cover48distinctvariant/layouts and290unique route/context combinations. Parent independently verified570 exported stage hashes from285successfulvariants; nohashmismatch. See stage24-parent-variant-audit-v1.json. Complementary3rows fullyprepared; BSL3rows47of48prepared. This is source preparation only, notGLSL/GPU acceptance. Wrapper600stimeout retained separately from eventual servicefailure; no relaunch. Depth diagnoses exactsource UV0 read-only while ownerfreezesv6build; successfulexports proceedtoGLSL.

Drawtexture utility+5tests source-ready, independently reviewed retained native identities/order; noise source matchedactivecachedalgorithm andsampler in native-generated-noise-parent-review-20261203.json. Authoritative matrix freshlyread18complete/3incomplete runtimes and42complete/18incomplete stacks; no promotions. Remaining runtimes NeoForge1.20.2,Forge26.1.2,Forge26.2. Next root inspect v6build+570stage/285link results, reconcilefailures, and review concreteowner aftersourcefreeze release.

## Forge 26.1.2 K1 uniform-program mismatch — December 2 local time

The [bounded uniform trace](research/forge2612-k1-uniform-program-mismatch-20261203.json) instrumented only OptiFine K1's private diagnostic bridge. The exact official K1 bytecode passed strict compilation and the offline transformation check. A fresh pinned Forge 64.0.8 BSL run accepted all 42 state/outline commands, kept the visible Wraith rim, and exited cleanly. Its bridge receipt confirms the uniform diagnostic loaded. At the first Glowing transition, `gbufferProjectionInverse` and `alphaTestRef` expected program 200 while 124 was bound; `projectionMatrix` expected 200 while 197 was bound. The same three mismatches recurred after pack reactivation (expected 193; bound 123 or 223). OptiFine logged GL invalid operations for those writes. This proves a bound-program mismatch at the failing setters; it does not yet identify which preceding call changed the binding.

The owned game, Xvfb PID, display socket/lock and scope were verified released. The private bridge still does not certify the original publisher K1 rows. Next: trace the handoff around native outline passes and the uniform setter, repair the mismatch without dropping uniform writes or changing the pinned runtime, then rerun affected BSL/Complementary visual, toggle, backend-error and performance checks. The full matrix remains 18/21 runtime targets, 42/60 exact stacks and 94/110 historical configurations.


### Assist stage24 v7 build and variant GLSL reconciliation — 2026-12-03 UTC

v6 compiledmain/tests/donors and ran452 test-task tests0nonpass but packagingfailed because additive ItemInHandRenderer$OculusHandFrame lacks nativeoriginal. Raw81XML preserved understage24/parent-test-results-v6; stage24-parent-xml-v6.json explicitlyexcludes stale nativeintegration. Owner added explicit SHA-verified helper allowlist with no nativeoriginal; replacementinputhash checks remainstrict. v7 strictbuild succeeds,452 unchangedtest results carriedfromv6 +7 freshlyexecutednativeintegration=459zero failures/errors/skips. Parentverified all300checkpoint hashes and82XML; stage24-parent-xml-v7.json. Newhelper installed classloader/nest validation remains pending ownerinjection.

Parent independently checked original v1 shader results:570stagecompiles285links855zeroexitchecks, everycompile/pair covered once, all570sourcehashesmatchmanifest (stage24-parent-variant-glsl-v1.json). ThreeBSL LINES preparationfailures remain outsideexports. Source diagnosis identifies dead UV0varying declaration infallbackBasic, notproven activeattribute; depth implements preserve-declaration plus actualGLactiveinput validation, no inventeddefault. Four priorunits freshlyverifiedterminal/PID0/emptygroup, failedv6/audit evidence retained. Sourcefreeze released; next ownerinjection/bytecode thenfixedlinevariants/nativeframeintegration. Fullscope/18runtime42stack accepted unchanged; noGPUclaim.

### Assist v8 reconciliation and direct sky routing — 2026-12-03 UTC

Branch codex/recovery-checkpoint-20261010, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed, worktree /home/braydon/Useful-Tools retained; current status has26 tracked dirty files and45086 untracked entries, preserved. Full16artifact/21runtime/60stack/110configuration scope retained; freshly read authoritative acceptance remains18complete runtimes42complete stacks. Parent verified v8 all310 checkpoint hashes and83 XML files totaling465 tests with zero failures/errors/skips (stage24-parent-xml-v8.json). v8 includes new sky bridge and resolver, but excludes subsequent donor hooks. Corrected frame checker passed its BCI regression and earlier frame checks, then failed a later normal-close assertion; owner/runtime sibling diagnose actual CFG before retry. No native lifecycle or GPU completion claim.

Root authored eight SkyRenderer direct pass hooks after sourcefreeze release: exact original geometry operations retained in callbacks and native fallback, actual dynamic transforms and texture bindings supplied, six modelview/five pose pairs restored with finally. Source audit native-direct-sky-source-integration-20261203.json verifies21 original geometry operations become42 across callback/fallback and records current source hash. These hooks await next strict build/installed-bytecode validation. Depth owns actual sky texture extraction; runtime owns checker correction/extensions; shader owner owns concrete full-frame resource orchestration and targeted BSL LINES audit using frozen v8 outputs. Root owns no client/display/audio/service. Next root action: review targeted audit and new checker evidence, then integrated sky build; original required runtime rows remain open.

### Assist v9 sky/particle build and BSL line reconciliation — 2026-12-03 UTC

Parent verified v9 strict snapshot313files and84XML totaling467tests0fail/error/skip (stage24-parent-xml-v9.json). Sky8hooks and particleperlayer bridge/donor, exact texture extraction, frame scopes and new checker logic now build-verified. Installed bytecode audits remain owner-running; no GPU claim. Original native particle class is unchanged except explicit ownerbranch, preserving absentowner groupedpass; source identity report native-direct-particle-source-integration-20261203.json. Independent source review records no concrete geometry/API defect and explicitly leaves auxiliary particleTarget pack rendering unresolved; main-only eligibility currently takes native fallback. Native sunPathRotation/visibility directives are being researched separately, not implied by preserved native draw routing.

Targeted original BSL LINES now prepares allthree dimensions; parent verified six exported stage hashes/sourcearchive hashes and nine GLSL checks (6compile/3link), allzero and exact-once coverage. See stage24-parent-lines-audit-v2.json and stage24-parent-lines-glsl-v2.json. Original failed audit retained; actual GL activeattribute and GPU validation remain required. Prior285variants/855GLSL checks retain scoped evidence; no unrelated full rerun. Same branch/path/HEAD/fullscope and18runtime42stack acceptance retained. Root owns no runtime resources. Precise next actions: owner installed-donor/lifecycle/routing audit then concrete frame orchestration/allocation; root independent evidence review; depth source research on remaining native target/sky semantics.

### Assist actual frame-session continuation — 2026-12-03 UTC

Parent v9 installed audit confirms62 exact native-input identities againstboth65.1.0/required65.1.2, positive0/twocorruptionnegative1, eight directsky/nine stage/sevenGL hooks and frame/hand TWR checks pass (stage24-parent-native-audit-v9.json). Previouscheckerfailures remain preserved. v10 strict build integrates real FrameSession phase calls and scoped auxiliarytarget suppression; parent verifies315checkpoint hashes/85XML/473tests0nonpass (stage24-parent-xml-v10.json). Owner fresh installedv6/framehandv4 checks pass and cleanup-v10 records bothunits inactivePID0emptygroups. All are CPU evidence, notpackagedclient/GPU acceptance.

FrameSession reviewed ordering: depth2→solidhand→depth1→deferred beforetranslucency; translucenthand→retirehands→composite→final/history→worldscopeclose atEND_LEVEL. Failed/partial frames invalidate storage; hand suppression requirescompletedretiredreceipt. Allocator and actualowner registration still outstanding. Scoped getTransparencyChain null onlyduringactualownedlevel matches cachedIris disable-improvedtransparency intent without changing saved options. Sky policy followingv10 is source-only: explicitactual Frame policy, noowner-only vanilla defaults, sharedcelestial Zrotation and separate sun/moon visibility; depthtyped parser/source provenance pendingintegration. Root next: concrete shadow render/culling research and new evidence review; owner persistentresourcebundle/noise/customtextures and actualregistration; runtime noise-resolution extraction. Stablebranch/path/HEAD/fullscope andaccepted18runtime42stack unchanged. No root client/display/audio/process resources.

### Assistant continuation — shadow projection and v12 reconciliation

Continued `codex/recovery-checkpoint-20261010` at `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty work preserved (status snapshot `/tmp/ut-assist-status-current.txt`). Full scope remains 16 artifacts / 21 runtimes / 60 stacks / 110 original configurations. Current matrix retains 18 complete runtimes; NeoForge 1.20.2 and Forge 26.1.2/26.2 remain incomplete. Independently verified v12 frozen 324 source hashes and 90 XML suites / 490 tests with no failures/errors/skips (`acceptance-analysis/stage24-parent-xml-v12.json`). This is CPU evidence only.

Private v13 initially failed compilation on deprecated shadow feature light API; failure retained by build owner. New explicit forward shadow projection scope and two focused tests are authored, not yet build-verified (`acceptance-analysis/native-shadow-projection-scope-20261203.json`). Next: sole owner serializes repaired combined build; depth lane installs extraction-time candidate scheduling, owner moves beginLevel after chunk reposition, runtime lane reviews shadow draw routing, parent integrates concrete shadow executor. No root GUI/audio/runtime resources acquired; no GPU acceptance rows promoted.

### Assistant continuation — v16 verified, native shadow execution authored

Same branch/worktree/HEAD and full acceptance scope retained. Parent independently verified v16 frozen338 hashes,95 XML files,507 tests with zero failures/errors/skips (`acceptance-analysis/stage24-parent-xml-v16.json`). v15 hand/terrain projection isolation failure is retained and repaired by explicit shadow-only terrain override; original assertion remains. Native v8 installed checks are owner-reported passed and awaiting parent evidence review.

New `PackNativeShadowState` and `PackNativeShadowRender` execute actual forward native state, independent terrain/features, opaque copy and mip production before readiness; authored, not yet compiled or GPU executed (`acceptance-analysis/native-shadow-executor-implementation-20261203.json`). Root owns executor/wrapper, depth owns exact culling, runtime owns mip helper/review, build owner owns actual shadow-camera uniforms and serialized builds. Next: integrate concrete registered shadow producer/provider/resource lifecycle, compile combined sources, then required runtime validation. Root owns no GUI/audio/client resources.

### Assistant continuation — v18 verified, registered shadow producer authored

Parent verified v18 frozen357 hashes,99 XML suites,521 tests zero nonpasses, plus63 actual native input byte identities in both diagnostic65.1.0 and required65.1.2 jars (`stage24-parent-xml-v18.json`, `stage24-parent-native-inputs-v18.json`). This is CPU/injection evidence, not packaged runtime coverage. New concrete `PackNativeShadowProducer`/`PackNativeShadowInputs` sources are stable pending next combined build; resource aggregate and actual native Provider supplied by sibling lanes. Root still owns activation/configuration lifecycle. Static original shader reflection341 pairs identified remaining actual active uniform bindings; owner handles camera/frame, runtime handles draw/material/atlas, depth handles world/effects. These remain implementation work; no acceptance rows promoted. Current checkout/HEAD/full scope unchanged; root owns no runtime/display/audio resources.


### Assistant continuation — explicit shadow settings and activation factory

Same branch/worktree/HEAD and original scope retained. Root authored PackNativeShadowActivation and persisted backward-compatible shadowDistanceChunks default32/range0..32, plus six focused tests; NOT yet build or runtime verified (`native-shadow-activation-20261203.json`). Actual required color bindings and image use must come from owner prelink planning; no guessed target count. Root factory handles native provider policy, resolved pack participation, distance override and projection sentinels. Shader owner now owns overall activation/lifecycle; runtime sibling owns actual item/block captured provenance and atlas; depth owns effect bindings. Next: combined strict build after all lanes stabilize, inspect failures and exact native injection, then isolated required runtime validation. No acceptance rows promoted; root owns no client/display/audio processes.


### Assistant continuation — v19 strict failure retained

Parent observed `ut-community-fullscreen-stage24-build-v19.service` terminal failed, MainPID0 and empty ControlGroup, 8GiB/200% CPU bounds retained. Main compilation completed; test compilation completion is not established by its task header and no fresh tests ran (retained521 XML belong to v18). Donor compilation failed on one unchecked SpecialModelRenderer cast and three deprecated API uses in newly added item/block donors. No tests/runtime pass claimed (`stage24-parent-v19-failure.json`). Runtime lane owns exact-native repair; build owner controls freeze and retry. Root review corrected separate hardware samplers to actual pack required/optional flags before v19; seven root tests authored. Matrix reread remains18/21 runtimes and42/60 stacks. Next root: after freeze release add owner-agreed explicit persisted logical texture budget (default1024MiB/range64..4096; not VRAM/process assurance), then inspect corrected combined build. Same branch/HEAD/scope retained; root owns no runtime resources.


### Assistant continuation — logical texture budget authored after v19 release

After build owner released source freeze, root added persisted nativeTextureBudgetMiB default1024/range64..4096 with long-byte conversion and preservation through existing settings updates. This is an explicit private renderer aggregate logical texture policy, not VRAM detection or whole-process protection. Activation must subtract live shadows and retain old resize allocations until replacement commits. Two tests added; nine root tests pending fresh execution. Latest config source is unbuilt; v19 main compile does not certify this addition. Evidence `native-shadow-activation-20261203.json` updated with hashes and rationale. Next: owner combined repaired build after donor fixes; root inspect fresh XML/frozen source hashes, then lifecycle/prelink integration.


### Assistant continuation — v20 fresh test failure reconciliation

Parent independently parsed112 frozen XML files for v20:562tests,5failures,0errors/skips (`stage24-parent-xml-v20.json`). Main/donor strict compilation passed. Two camera serialization tests expose actual std140 previous-position write overflow124>112; owner repairs layout, preserving shader offsets. Two new lifecycle fixtures supplied no prepared program; runtime lane repairs one native overlay fixture missing captured origin. No GPU or overall pass claimed. Unit verified failed/PID0/emptyControlGroup. Root config tests have no failed rows in this fresh run; global build still failed. Parent reviewed native warning fixes (`native-donor-warning-repair-parent-review-20261203.json`). Depth owns dimension-aware service preparation/reload after freeze release; shader owner retains prelink/resource activation, runtime owns fixture/native hooks. Full scope/accepted rows/branch/HEAD unchanged; next root inspect repaired combined build, frozen source identity and installed hooks. Root owns no runtime resources.


### Assistant continuation — v21 CPU checkpoint verified

Parent verified all382 frozen source hashes and112 fresh XML suites:562tests0failures/errors/skips (`stage24-parent-xml-v21.json`). Strict build successful; unit inactive/PID0/emptyControlGroup. Camera ABI repaired at intended byte96 alignment; original production guards and assertions retained. v19/v20 failures remain saved. New actual shadow producer/provider/resources/settings and effect/material/atlas bindings now compile/test verified, not GPU validated. Next: shader owner serial installed native audit; runtime lane fresh original341pair export/GLSL/reflection on frozenv21 after audit; depth lane implements actual dimension-aware service lifecycle; shader owner continues prelink/resource activation factory. Full16artifact/21runtime/60stack/110configuration scope and accepted18runtime42stack unchanged. Same branch/worktree/HEAD; root owns no runtime/display/audio resources.


### Assistant continuation — linked shadow requirements and native v21 reconciliation

Parent independently rehashed69 actual native class inputs against diagnostic65.1.0 and required65.1.2: no mismatches; current geometry-agent hash matches recorded installed audit. Positive installed run exit0 and two intentional corruption runs exit1 retained (`stage24-parent-native-inputs-v21.json`). This does not certify packaged runtime/GPU behavior. Root authored pure PackShadowRequirements planner plus7 tests from actual linked sampler GLenum maps, actual stage override aliases and hardware modes; no fabricated allocated resource count (`native-shadow-requirements-planner-20261203.json`). Not yet built. Owner prelink factory consumes it and unions actual attachments. Runtime owns refreshed original341pair audit on frozenv21; depth owns actual pre-extraction dimension lifecycle (RenderTick.Pre proved too late, exact GameRenderer.extract entry hook authorized). Full scope/accepted rows unchanged, same branch/worktree/HEAD, root no runtime resources. Next root verify planner integration/build and fresh shader evidence.


### Assistant continuation — client dimension source review and live static audit

Root reviewed new client dimension/context/request bridge: no concrete stale-result/fallback defect found; actual GameRenderer.extract entry precedes native camera/level extraction (`native-client-dimension-parent-review-20261203.json`). Still authored/unbuilt; installed hook dominance and live transition checks remain. Fresh original audit verified running as ut-stage24-original-abi-v21.service PID428466,1GiB/CPU100%, memory~658MiB; no restart. Compiled v21 outputs held stable while CPU audit continues. Root planner source stable pending next owner build; owner prelink/activation integration continues. Full scope/accepted rows unchanged, root no client/display/audio resources.


### Assistant continuation — prelink activation review

Root reviewed owner-authored PackNativePrelink/PackNativeActivation source and sent two concrete items: translate checked shadow directive I/O at activation; retire device-precompiled native cache once before replacement linking, avoiding invalidating replacement during later superseded close (`native-prelink-activation-parent-review-20261203.json`). Actual reflected sampler requirements and disabled-shadow rejection are wired in source; still unbuilt/gate unchanged. Depth repairs loading-overlay suspension after source review identified resource reload listener apply may precede whole reload completion. Original CPU audit remains owned/running; compiled outputs unchanged. No GPU acceptance/row promotion. Next root inspect owner fixes, fresh audit results and next combined build.


### Assistant continuation — truthful cleanup retry

Root reviewed repaired prelink cache/I/O and reload overlay guards. Found resource-close retries could report success after a prior cleanup exception; owner repairs main resources, root repairs shadow aggregate/producer and adds retry/idempotence coverage (`native-shadow-cleanup-retry-20261203.json`). Changes authored, next strict build pending; frozen v21 compiled outputs untouched during original341pair CPU audit. Removed duplicate shadow logicalTextureBytes getter before build. Main chat informed69 exact native input verification, CPU-only status and unchanged acceptance. Same branch/worktree/HEAD/full scope retained; root owns no runtime/display/audio resources. Next inspect fresh original audit and sole-owner combined build, then installed extraction dominance/runtime validation.


### Assistant continuation — resize retirement review

Prior turn made source/test progress; current continuation verifies original-v21 audit service428466 remains live and source outputs frozen. Root confirmed main sticky cleanup repair, then identified resize-specific lost previous resource failure after candidate commit; sole build owner notified (`native-activation-cleanup-followup-20261203.json`). Depth independently reviews root shadow requirement/cleanup changes. Authoritative matrix reread18/21 runtimes42/60 stacks, no promoted rows. Same branch/worktree/HEAD/full target scope; root no runtime resources. Next: owner repair and integrated strict build after audit release, parent verify fresh evidence and installed extraction hook.

Owner repaired committed resize retirement retention; root verified source and flagged failed precommit candidate cleanup for equivalent retention. Depth found/fixes resolver custom-shadowcolor override ordering (zero allocated native targets and high overridden index), targeted parity tests pending. All source-only; original audit service remains live at240mainpairs, no reset or output rebuild.


### Assistant continuation — source fixes ready, exact hook checker pending

Root source-reviewed custom shadowcolor override allocation-order fix; depth added two boundary tests and found no further shadow cleanup defect. Owner retains both committed-old and failed-precommit resize cleanup obligations. These remain unbuilt changes, not acceptance passes. Depth now owns installed GameRenderer.extract pre-entry dominance checker source, coordinating with sole build owner. Runtime confirms240/288main exports is five completed48variant rows; last original Complementary dimension underway in live audit428466, then53fullscreen/selection/GLSL serially. No restart or compiled-output modification. Same branch/path/HEAD/fullscope and18runtime42stack accepted rows; root no runtime resources. Next verify complete current audit and integrated owner build.


### Assistant continuation — parent audit verifier prepared

Prior continuation progressed source review/checker ownership. Root authored syntax-checked `acceptance-analysis/verify-original-v21.py` to independently verify original archives,652compiled class identities,6pack/dimension rows,682stage hashes and341pair/1023GLSL coverage after completion. Not executed against incomplete audit; live service428466 remains active. Runtime/build owners agreed frozen outputs stay reserved through parent hash review before v22. Owner added safe dependent-lifetime retirement with3tests; root reviewed source. Depth installed extraction checker withpositive/5negative controls source-reviewed, unbuilt. No acceptance promotion, fullscope/branch/path/HEAD unchanged; root no runtime resources. Next execute verifier when audit finishes, release build freeze, inspect fresh combined build and installed hook results.


### Assistant continuation — fresh original ABI audit passed

Parent independently verified original-v21:341pairs (288main+53fullscreen),682export hashes,1023GLSLstage/link checks,652compiled-class hashes and allinput hashes; issues[] (`stage24-parent-original-v21.json`). Exact original BSL10.1.1/Complementary5.7.1 defaults each3dimensions; all6 selected shadowcomp.csh explicitlydisabled, not silently omitted. Service inactive/dead PID0 emptyControlGroup status0. CPU evidence only; noGPUacceptance. Parent explicitly released output freeze to sole build owner, now freezing current sources for v22 strict build; allsourcewriters stop until terminal checkpoint. Main chat informed. Fullscope/accepted18runtime42stack unchanged, samebranch/path/HEAD; root no runtime resources. Next verifyv22 freshXML/sourcecheckpoint and installed extract-entry dominance checks, then config-aware native activation/runtime work.

V22 strict compileJava failed before tests: wrong native render-target accessor and serial warning for process-owned exception lifetime. Parent inspected log and rehashed failed snapshot (`stage24-parent-v22-failure.json`); no fresh tests claimed. Owner repairs exact native accessor/transient field and retries v23 under existing source freeze. Original-v21 CPU audit remains separately valid.


### Assistant continuation — v23 integrated CPU verification

Parent independently verified393frozen source hashes and118XML/589tests0failures/errors/skips, successful strict build log, cleanup inactive/dead PID0 emptycgroup (`stage24-parent-xml-v23.json`). Source v22 compile failure retained. New dimension/reload/prelink/resource-requirement and cleanup fixes now CPU build/test verified. Owner starts69input installed audit including exact extraction dominance/negative controls before actual config-aware service candidate wiring. Root informed main chat; no GPU or matrix promotion. Same branch/path/HEAD/fullscope; root no runtime resources. Next parent inspect installed native audit then source wiring and affected build/runtime validation.


### Assistant continuation — installed entry verified and native service connected

Parent verified nativev11:69 exactinput hashes in both65.1.0/65.1.2, matchingagenthash,positive0/twomutationnegative1; stage/framecheckers0 with uniqueextracthook@0 dominatingwindow46/camera89/level106 and5negativecontrols (`stage24-parent-native-inputs-v23.json`). V24 actualconfig service→nativecandidate connection strictpass parentverified393hashes/118XML/589tests0nonpass (`stage24-parent-xml-v24.json`). CPUonly. Soleowner packagesordinarymod/agent artifacts next; runtime lane read-onlyprepares exactrequired65.1.2 packagedclientprofile/isolation, no launchyet. Fullscope/acceptedrows unchanged; rootno runtime resources. Next verify packageidentities/carry-forward then coordinate isolatedGPU attempt onrequired runtime.


### Assistant continuation — verified distribution and queued required runtime

Parent verified productionmod612120d30f9cd74acabe8fdb1b44f3eb7c37d5d0029ce0c145f825e521b51ab6 andgeometryagente3fdc5efc87289cc72c56d66b90b94421aa6aff98e8ffd31382f4cbc6fe9f957, noZIPerrors/duplicateentries,relocatedJCPPpresent,544implementationclasses and65.1.2-compatiblemetadata (`stage24-parent-distribution-v24.json`). ProductionshadowJar+3artifactchecks successful log inspected; slimjar notused. Runtime lane owns initialBSL65.1.2 diagnostic Wraithindoor run queued asut-forge262-native-v24-bsl-initial-v1.service PID490892,6GiB/CPU200%; normaladmissionwaitbeforeprofile/displaycreation, mainK1resourcesuntouched. Root explicitlyauthorizedruntime attempt after normallockavailability; notacceptance narrowed. Depth read-onlyresearches truthfulnewframe/shadowproof vs legacytargets=5protocol; no fabricatedlegacyproof. Fullscope/acceptedrows unchanged. Next inspect actualruntime admission/activation/screens/errors andcleanup, repairtargetedfailures; root no directGUI/audioresources.


### Current Forge 26.1.2 K1 diagnostic and evidence reuse

The private branch-marked K1 one-shot rebind v6 passed strict offline bytecode
verification. On pinned Forge 64.0.8 with official OptiFine K1 pre2, isolated
BSL 10.1.2 and Complementary 5.7.1 focused runs each accepted 42/42 commands,
recorded shader active/off/restored, produced hash-checked captures with visible
Wraith outlines, and exited with owned display and scope cleanup. The
[diagnostic record](research/forge2612-k1-branch-marked-diagnostic-20261203.json)
links the reports and bridge hash. These private bridge results do not close the
exact publisher stack or remaining Ghost, weather, background, indoor, state and
surface scenarios.

The same-agent Complementary six-by-1,800-frame trial-off control measured
14.971 ms ordinary and 15.087 ms Glowing median frame time. A fresh v6-on run
measured 15.034 ms and 15.328 ms, or +0.063 ms ordinary and +0.242 ms
Glowing. Concurrent CPU loads differed, so the performance gate remains open.
Next reduce or isolate the conditional uniform-hook cost, compare in a stable
paired window, and complete exact publisher qualification. The shared EGL lock
and owned K1 runtime resources were released for required Forge 26.2 validation.

Retest is triggered by a changed affected input, an unverifiable artifact or
capture identity, or an uncovered acceptance scenario. Reboot-cleared `/tmp`
files are recreated as inputs when needed; their absence alone does not
invalidate a retained, hash-bound accepted row. Carry forward unaffected checks
with their old artifact identities and keep private diagnostics separate from
publisher acceptance.


### Assistant continuation — required packaged runtime failed, input audit reopened

Same branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; dirty state preserved in `/tmp/ut-assist-status-current.txt`. Full16artifact/21runtime/60stack/110configuration scope and accepted18runtime/42stack rows unchanged. Required65.1.2 native v24 BSL diagnostic v2 reached world entry and failed; report is `reconciliation-assist-20261128/native-runtime-v24-bsl-initial-v2/report.json`. Actual properties show seven transformed classes, including GameRenderer but not LevelRenderer, plus BlockModelRenderState input mismatch. The later `Hand receipt requires retired level` crash is consistent with partially installed donor classes, not proof of a shader-pack defect. Preserve the receipt invariant. Earlier reload also failed before actual render-context environment capture; no recovery/activation logged.

Actual packaged client contains all69 targets,53 hashes differ from recompiled inputs. Owner saved `acceptance-analysis/packaged-native-input-comparison-20261203.json`; depth independently audits ABI and semantic/provenance differences. Prior recompiled .0/.2 equality does not certify packaged bytes. CPU589tests/original341pair GLSL evidence remains separately valid. No guard bypass or acceptance promotion. Next: establish exact packaged incoming bytes, audit replacement compatibility, repair coherent donor admission and environment readiness, finish truthful submission proof integration, then owner strict build/negative controls before a targeted runtime retry.

Runtime owner reports v2 unit terminal failed/status1/PID0, all five recorded PIDs absent, no run-marker processes/cgroup/:90 socket or lock, and client/render/EGL0 locks released. Harness escalated SIGTERM to SIGKILL493938; saved-world log lines are not a clean client exit. Root owns no GUI/audio resources. Full cleanup evidence remains in v2 output.


### Assistant continuation — proof review and zero-donor diagnostic preparation

Previous turn made progress: packaged failure classification and cleanup evidence changed the next action. Parent source review found an uncaught checked IOException in the new proof logger; depth repaired its invalidation path, source only. Parent cautioned standalone parser owner that frame_completed requires at least one known positive submission and ordered receipts but is not whole-scene coverage; unknown programs are omitted. Review recorded in `acceptance-analysis/native-proof-parent-source-review-20261203.json`. Depth continues independent69class semantic/metadata/donor audit; signature equality alone is not runtime approval. Owner added source-only diagnostic capture mode with zero donor replacements, explicit no-admission registered0, preflight donor hashes and retained first/per-target failures. Runtime owner will prioritize actual incoming-byte collection after checked diagnostic artifact through normal resource locks; no unmodified retry or hash bypass. Branch/worktree/HEAD/fullscope/accepted rows unchanged; no live assist-owned runtime resources. Next verify diagnostic build and capture actual loader inputs, then finish exact admission repair and integrated strict checks.

Parent independently verified diagnostic agent SHA `cc45f09a8d4d5d472ceb446cbab7fcbef43ddc6a4a54edb3702a5a08f62dda73`: identical ZIP entries and only GeometryBridgeAgent.class differs from v24; positive/negative CPU evidence inspected (`stage24-parent-capture-agent-v1.json`). Runtime owner authorized normal-lock zero-donor incoming-byte capture; no acceptance expected. Standalone parser owner repaired accidental per-frame category gate to scenario/capture union, records legitimate empty frames;10 tests reported pass, producer linked-source contract still pending. Owner preparing explicit deferred environment state with stale-request protection.


### Assistant continuation — independent semantics review and parser regression

Parent inspected complete independent69class/805code-section audit:771sections match with CFG targets preserved,34reviewed differing methods no concrete semantic regression found; metadata limitations explicit. No runtime compatibility inferred. Capture-only unit `ut-forge262-native-v24-capture-only-v1.service` confirmed live MainPID507202, normal admission waiting; runtime lane remains sole owner. Parent reviewed deferred environment source and request ordering, still unbuilt. Added meaningful parser regression: category submissions across separate frames may satisfy scenario union but cannot certify a narrower capture lacking one category. All11standalone tests pass with source hashes recorded in `native-proof-parent-parser-tests-20261203.json`; actual producer hash binding pending. Same branch/path/HEAD/fullscope/acceptedrows. Next capture actual incoming bytes, correlate packaged identity, complete strict packaged-admission and evidence producer integration/build before next shader attempt.


### Assistant continuation — JVM mismatch refusal independently reviewed

Previous turn progressed deferred-source review, semantics audit and parser regression. Parent inspected actual-JVM negative control `stage24/agent-fail-closed-v1`: wrong expected native hash with valid donor produced ClassFormatError and no VANILLA_LOADED sentinel. Frozen source hash, packaged test agent entries and result independently checked in `stage24-parent-fail-closed-v1.json`. This verifies synthetic rejection behavior, not packaged admission. Capture-only unit507202 remains confirmed active awaiting normal lock admission while main K1 v7 controls finish. Depth now independently reviews actual linked/submitted GL hooks, read-only; implementation owner completes proof integration. No acceptance promotion; same fullscope/branch/worktree/HEAD. Next actual incoming-byte capture and exact packaged preflight, integrated strict build and original required runtime scenarios.


### Assistant continuation — actual artifact proof provenance corrected

Previous turn progressed actual JVM mismatch-refusal evidence. Parent reviewed new proof lifecycle placement and flagged code-source URI resolution under Forge secure loading. Owner replaced it with pinned-API owning mod file path (`ModList.getModFileById(...).getFile().getFilePath()`), hashing actual archive bytes rather than caller labels; source only. Linked records now merge selected artifact/pack identity and reject conflicting fields. Parser owner adapting to explicit selection-before-linked-before-activated producer schema, with independently known source hashes still needed for binding claims. Depth read-only encoder review in progress. Capture-only unit507202 confirmed active with harness alone/no game/display, awaiting normal locks. Same branch/worktree/HEAD/fullscope and no acceptance promotion. Next finish encoder review/build while waiting actual incoming-byte capture; no repeated shader run yet.


### K1 v7 private inline flush guard trial

A separate opt-in private K1 trial now skips the one-shot rebind helper call
when the outline dirty flag is clear. Strict Java 17 compilation and exact-input
bytecode verification passed. The isolated Complementary 5.7.1 focused run
accepted 42/42 commands, recorded active/off/restored shader states, produced
31 hash-checked captures, and showed white Wraith and sheep outlines with
readable interiors. No shader backend or compile errors were recorded. The game
and original Xvfb PIDs exited; a later `:90` display is owned by the separate
Forge 26.2 run. The [v7 record](research/forge2612-k1-inline-flush-guard-diagnostic-20261203.json)
retains the failed pre-launch wrapper attempt and successful corrected run.
V7 has no frame-time verdict yet and remains private diagnostic evidence.
Wait for shared GPU access, then compare v7-on/off under matched load before
any exact publisher qualification; the accepted matrix counts are unchanged.


### Assistant continuation — actual incoming bytes differ after packaged loading

Capture-only unit507202 admitted; parent partial snapshot found39captured classes,36same as packaged jar and3different: LevelRenderer, EntityRenderDispatcher, EntityRenderer (`parent-incoming-partial-v1.json`). These are actual incoming transformer bytes, so packaged archive identity alone cannot certify accepted inputs. Depth assigned read-only semantic/metadata/donor consequence audit, with bounded CPU and no edits during owner v25 strict source freeze. Owner begins integrated v25 build after core stale-GLID mapping fix and8authored proof tests; runtime retains immutable v24/capture-only artifacts. No shader acceptance. Next inspect complete runtimecapture/cleanup and modified input semantics before exact admission; parent verify v25tests/source checkpoint. Same branch/worktree/HEAD/fullscope/acceptedrows.


### Assistant continuation — v26 strict CPU verification completed

Parent independently verified396frozen source hashes,119XML/598tests with0failures/errors/skips, successful strict build log and inactive/deadPID0empty cleanup (`stage24-parent-xml-v26.json`). Failedv25 donorcast warning remains preserved; only redundantcast removed forv26, warninggate retained. Startup deferred preparation and evidence hooks now CPU build/test verified. Capture-only run reached copiedworld withzero replacements and63/69incoming targets; runtime owner saving/quitting then verifyingcleanup. Six unloadednested/annotation classes remain uncaptured, not silently counted aspassed. Actualincoming-vs-packaged differences require depthreview before exactadmission. Fullscope/acceptedrows/branch/worktree/HEAD unchanged. Next inspect completedcapture hashes/cleanup and preserved Forge changes, then finish packagedidentity implementation and affected checks.


### Assistant continuation — incoming mixin must survive donor integration

Terminalcapture parentcorrelation63classes:60samepackaged,3different (`parent-incoming-terminal-v1.json`). Depth identified actual EntityRenderer UsefulTools EntityLightMixin wrapping getPackedLightCoords via ClientLighting.FIELD.packed(original,x,y+eyeHeight,z). Wholesale donor replacement would erase required lighting behavior; exacthash admission alone is insufficient. Owner informed to preserve/compose incoming hook; other2metadata audits pending. Capturecleanup independentlyinspected:5ownedPIDsabsent,cgroupabsent,:90gone,locksfree; harness expectednoactivation thenSIGTERM/SIGKILL, no cleanexit. Nativeinjectionv12 checker negative expectation stale after failclosed change; owner v13 now expects actual ClassFormatError and preserves priorfailure. No acceptance promotion/fullscope unchanged. Next preserve actual mixin semantics, verify installed composition and strictchecks before shader runtime retry.


### Assistant continuation — 70-input CPU controls and incoming preservation contract

Parent rehashed70native inputs across both recompiled jars and v26agent, inspected positiveexit0/donorpreflightnegative1/changedinputClassFormatError1 (`stage24-parent-native-inputs-v26.json`). CPU identity evidence only. Completedincoming audit shows noidentifiedsemantic changes in LevelRenderer/EntityRenderDispatcher; EntityRenderer alone has actuallightingmixin. Parent confirmed canonical26.2lightingmixin source and donor extractstillcalls mixedgetPackedLightCoords. Owner implements sole rememberEntity injection into actualincoming method, preserving lightingcallback/helper/metadata. MixinMerged sessionId requires narrowly scoped normalization; parent requested exactresolvedMixin UUID provenance plus negative mutationcontrols for allothercode/metadata. No acceptedhash expansion yet. Samefullscope/branch/worktree/HEAD/acceptedrows, runtimecleanupverified. Next review composed output and negativecontrols, then exactpackaged admission build and isolated shaderretry.


### Assistant continuation — parser lifecycle aligned with producer

Parent reran12parser tests, then fixed two actual reader-state gaps: selection now clears oldlinked identities matchingproducer, and duplicate activation withoutretirement rejects. Added2negativecontrols;14tests pass withsourcehashes in `native-proof-parent-parser-lifecycle-review.json`. Standalone reader only; no realruntimeproof or acceptance claim. Owner continues exactincoming EntityRenderer composition and normalized sessionmetadata contract; no additionalruntime launched. Fullscope/acceptedrows/branch/worktree/HEAD unchanged. Next independentlyreview composedclass artifacts/controls and exactpackaged admission, then isolatedruntime validation.


### Assistant continuation — composition normalization edge case repaired

Parent source-reviewed standalone EntityRendererComposition sole remembered-entity injection and requested rejection ofduplicate annotationelement names before UUIDnormalization. Owner addedguard and controls; parent inspected frozenv3source/tests/results: strictjavac+compositionexit0, session-onlyvariantaccepted, handler/owner/access/priority/unexpectedannotation andduplicate sessionId/mixin rejected (`parent-entity-composition-v3.json`). Depth independently compares composed methods/metadata toactualincoming. Notyetintegrated into agent; no runtimepass. Next exactpackagedpreflight/admission integration and composedoutputidentity controls, then requiredruntime. Samefullscope/acceptedrows/branch/worktree/HEAD; ownedruntimeclean.


### Assistant continuation — composed lighting preservation independently confirmed

Parent inspected depthrawbyte comparison:25othermethods,fields,classattributes unchanged; only3instruction rememberEntity addition in extract. Parent rehashedv1/v3composedoutputs identical0753376f… and exactruntimeMixinjar87aaa7ee…; carry-forwardreport `parent-composition-carry-forward-v3.json`. ExactMixinbytecode establishes randomUUIDsession generation, so narrow sessionmetadata normalization has evidence. Owner wires explicitprofile jarSHA+70archiveentries plusactualincomingguards/composedidentity; unknownprofile rejects. Runtimeowner found26.2harnesslibraries symlink tocanonicalPrismclientjar, so upfront nativeInputJar requiresnosharedlauncherchange. No additionalruntime launched; fullscope/acceptedrows unchanged. Next integratedagent checks and concreteisolatedruntimeplan.


### Assist continuation: v27 admission and private capture review

Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed` retained; existing tracked changes and untracked evidence preserved. Status inventory is retained at `/tmp/ut-assist-status-current.txt`. Original scope remains 16 artifacts / 21 runtimes / 60 stacks / 110 configurations; accepted coverage remains 18 runtimes / 42 stacks. No new runtime row is accepted here.

Parent independently verified frozen v27: 400 source hashes, 119 XML files, 598 tests with zero failures/errors/skips, successful build, saved inactive/dead unit with PID 0 and empty cgroup. Evidence: `reconciliation-assist-20261128/acceptance-analysis/stage24-parent-xml-v27.json`. This snapshot precedes the narrow LinkageError/helper-preflight repair; its affected agent checks remain pending.

Parent packaged-manifest review verified all 70 raw entries against the exact Forge 26.2-65.1.2 client JAR and correlated the 63 incoming captures, retaining three explicit input overrides including composed EntityRenderer preservation. Evidence: `reconciliation-assist-20261128/acceptance-analysis/parent-packaged-manifest-v27.json`. These are admission checks, not gameplay evidence.

Private timing harness reviewed and six CPU tests independently passed. Separate durable native-F2/framebuffer spans retain fresh capture checks and unchanged activation gate. Evidence: `reconciliation-assist-20261128/acceptance-analysis/parent-private-timing-harness-v1.json`. Cross-process proof/harness tokens and clocks require explicit correlation, not presumed equality. No client launched by this review.

Next action: implementation owner completes affected strict agent build and actual JVM helper-failure/composition checks, then packages checked ordinary mod and agent. Runtime owner verifies private harness identity linkage and launches required Forge 65.1.2 with original BSL 10.1.1 only after that candidate is checked; preserve full remaining matrix and cleanup obligations.


### Assist continuation: repaired packaged agent JVM checks

`stage24/agent-v28.log` records the affected strict geometry-agent build passing. Parent inspected the `packaged-agent-v2` harness and saved result: 70 target loads against exact Forge 65.1.2 packaged client/universal jars, using three captured transformed incoming classes as overlays. Existing entity lighting composes successfully; randomized Mixin session-only variation is accepted; altered lighting symbolic owner, missing explicit profile, wrong input archive, and missing composition helper are rejected. Parent verified agent SHA `41a2c13f0b0160487ecd94e34ad1cbca67702ed5c91b03aa8268af7a8ad1abc8` and that the missing-helper negative removes only that class. Evidence: `reconciliation-assist-20261128/acceptance-analysis/parent-packaged-agent-v2.json`.

The v1 missing `IForgeGpuTexture` failure is preserved as an audit classpath failure, repaired with exact65.1.2 universal JAR in v2. These CPU class loads are not a live Minecraft rendering pass. Original full scope and accepted 18 runtimes/42 stacks are unchanged. Next: owner finishes affected recompiled audit and immutable ordinary shadowJar package; runtime launch must respect the main chat's newly active trial-off performance run and normal shared GPU locks.


### Assist continuation: v28 candidate released for isolated diagnostic

Parent verified immutable ordinary shadowJar `edcbbe8b7e2959163f4da97f3242d950026b1e5d670371bf4db1f6ded0312713` and agent `41a2c13f0b0160487ecd94e34ad1cbca67702ed5c91b03aa8268af7a8ad1abc8` match current built outputs. Proof/agent bytecode checked; shaded preprocessor is correctly relocated under `dev/oculusforge/bundle/jcpp` (initial parent unrelocated-path assertion corrected after archive inspection). Only GeometryBridgeAgent source differs from frozen strict v27, covered by strict v28 agent build and packaged/recompiled JVM audits. All five build/audit units freshly checked PID0/empty cgroups. Evidence: `reconciliation-assist-20261128/acceptance-analysis/parent-candidate-v28-release.json`; independent source review `geometry-agent-v28-independent-source-review.json`.

Runtime owner authorized to fill reviewed command template and perform initial required65.1.2/originalBSL diagnostic through private harness with normal shared lock admission, fresh identity/capture correlation and owned cleanup. Main chat's active trial-off performance client takes its normal existing lock ownership; no bypass or termination. This authorizes diagnostic execution only; original 16 artifacts/21 runtimes/60 stacks/110 configurations and accepted18/42 remain unchanged. Next action is runtime admission and evidence inspection, then targeted diagnosis or remaining scenarios from actual results.


### Assist continuation: v28 actual GPU shader failure and cleanup

Required Forge26.2-65.1.2/originalBSL10.1.1 diagnostic `reconciliation-assist-20261128/native-runtime-repaired-bsl-proof-v1` reached world entry and actual native pipeline selection using releasedv28 ordinary artifact. Actual GPU compiler rejected Entities fragment at line8: `#extension directive is not allowed in the middle of a shader`. Nativeproof has header+selection only; no linked/activated/submitted/frame event. Parent verified selected artifact/pack hashes and inspected fresh failure framebuffer showing indoor Wraith/player hand under logged vanilla fallback. This is failed shader compilation, not a lightingpass. Evidence: `acceptance-analysis/parent-v28-runtime-failure.json` and runtime `diagnostic-summary.json`.

Runtime owner verified all5PIDs absent, cgroupgone, :90 socket/lock absent, all3sharedlocks available, markerprocesses empty; parent rechecked all exact recorded PIDs absent. The later parent display-path assertion did not pass because :90 had been reused by new PID549193; this is not the prior owned Xvfb544061 and was left untouched. Runtime-owner cleanup snapshot records the earlier release. Harness needed SIGKILL after SIGTERM for544463; no clean exit claimed. Resources no longer retained. Source/evidence/fixtures remain available.

Next: implementation owner diagnoses final runtime shader assembly and preserves extension/preamble ordering; independent review compares CPU-export coverage to actual compiler input. No unchanged retry authorized. Full original16artifact/21runtime/60stack/110configuration scope and accepted18/42 unchanged. Current branch/worktree/HEAD remain as recorded above.


Root cause refinement: both implementation and independent review found the invalid extension ordering already in retainedv21 exports: generated UBO declarations follow #version and precede original extension. glslang accepted this exact text, so this is a compiler-coverage gap rather than evidence runtime added hidden declarations. `acceptance-analysis/native-extension-audit-coverage-diagnosis.json` inventories93 affected historical fragments (not93 demonstrated driverfailures, and not a new acceptance gate). Owner will preserve authored directives with shared insertion logic and regress originalBSL/finalnative define assembly; actual required runtime remains necessary. No scope or accepted-row changes.


### K1 v7 frame-time result and v8 visual failure

The same-agent v7-on and trial-off Complementary 5.7.1 runs each completed
three ordinary and three Glowing 1,800-frame batches with verified raw hashes,
25/25 accepted commands, zero shader diagnostics, clean client exits and owned
resource cleanup. Median-of-repeat-median frame times were 15.154/15.311 ms
(v7 on, ordinary/Glowing) versus 15.069/15.052 ms (off): +0.085/+0.259 ms.
The reviewed v7 outline remains readable; the inline helper-call guard did not
clear the performance gate. See the [v7 record](research/forge2612-k1-inline-flush-guard-diagnostic-20261203.json).

A separate v8 private trial replaced the outline substring check with four
pinned-native `RenderPipelines` object identity checks. Strict offline checks
passed, and the focused runtime accepted 42/42 commands with active/off/restored
shader state and zero logged backend errors. Manual inspection found a material
visual failure: outlined Wraith and sheep became solid white silhouettes while
the ordinary Wraith remained readable. The hash-bound [failure review](stack-revisit/26.1.2-forge-optifine-k1-pipeline-identity-complementary-focused-v1/visual-review.json)
and [diagnostic](research/forge2612-k1-pipeline-identity-diagnostic-20261203.json)
retain this as failed evidence. No v8 performance run or publisher pass is
claimed. Next capture the actual runtime outline pipeline's location and
identity-match result before choosing an equivalent lower-cost lookup.

The fresh [110-configuration recheck](research/matrix-recheck-20261203.json)
reproduced the authoritative audit row for row: 94 complete, 16 incomplete.
It neither reopens hash-bound accepted rows because `/tmp` was cleared nor
promotes private K1 diagnostics into exact publisher acceptance.


### K1 v9 location fallback result and trace limit

A private v9 diagnostic retained the v8 identity checks but fell back to the
v7 outline-location check when no native pipeline object matched. The isolated
Complementary run accepted 42/42 commands, recorded active/off/restored shader
state, produced hash-verified captures with a readable purple Wraith and white
rim, and exited cleanly with owned game/Xvfb cleanup. This contrasts with the
v8 solid-white outlined bodies. The intended identity-miss message was not
retained in the verified client, debug, journal or launcher text, so the exact
missed runtime pipeline remains unmeasured. The [v9 record](research/forge2612-k1-pipeline-identity-trace-diagnostic-20261203.json)
keeps the visual result and this logging gap separate. No performance or exact
publisher row is promoted. A further trace must write through a verified
durable evidence path before using its readback to change matching logic.


### K1 dynamic outline pipeline confirmed

The private v10 diagnostic wrote its first identity-missed outline location to
a durable, hash-checked run file at Java shutdown: `minecraft:entity_outline/0`.
This runtime pipeline is outside v8's four pinned-native object constants. The
location fallback restored the readable Wraith and sheep outlines in 30 fresh
hash-checked captures; 42/42 commands, active/off/restored shader readbacks,
zero shader diagnostics, clean client exit and owned resource cleanup passed.
The [v10 diagnostic](research/forge2612-k1-durable-identity-miss-diagnostic-20261203.json)
links the exact bridge, report, capture and trace hashes. It establishes why
v8's identity-only classifier missed the outline; v8 remains a visual failure.
V10 is private diagnostic evidence only. Preserve location-equivalent matching
for dynamic OptiFine pipelines, and prioritize exact publisher/runtime and
full-scene qualification rather than treating this bridge as an accepted stack.

### K1 full-scene private Complementary diagnostic

On pinned Forge 64.0.8, the v10 private K1 bridge completed a packaged
Complementary 5.7.1 run across Ghost/Wraith day, night, rain, dark and bright
backgrounds, indoor scenes, states, shader toggle, and other render surfaces.
The [hash-bound review](stack-revisit/26.1.2-forge-optifine-k1-full-private-complementary-v1/visual-review.json)
records 127/127 acknowledged commands, 57/57 intact captures, active/off/active
shader readback, no logged shader backend errors, a clean exit, and verified
owned Xvfb/client cleanup. Reviewed scene and outline images show readable
Ghost, Wraith, and sheep interiors. Native damage probes observed `hurt_ticks=10`
for both entities, but the saved damage frames do not clearly show a red hurt
tint. Damage appearance remains unverified; inspect capture timing and obtain
a fresh visible control before claiming that state. This run is private
diagnostic evidence, not an exact publisher-stack pass. Acceptance remains
18/21 runtimes, 42/60 stacks and 94/110 original configurations. Lost `/tmp`
files alone still do not trigger retesting of unrelated hash-bound passes.

### K1 damage tint remains a rendering gap

A targeted private Complementary 5.7.1 Wraith run recorded an isolated 15 fps
Xvfb video around a native `hurt_ticks=10` acknowledgement. Neither the fresh
damage PNG nor sampled video frames showed the red tint visible in retained
shader-disabled and private Iris comparison captures. An opt-in v11 bridge
trial flushed buffered models before OptiFine reset `entityColor`; its strict
offline check and 42/42-command packaged run passed, but the fresh damage PNG
and video still showed no red tint. The [damage diagnostic](research/forge2612-k1-damage-tint-diagnostic-20261203.json)
binds both reports, videos, screenshots, bytecode trial and comparison captures
by hash. V11 is a failed visual diagnostic, not an accepted repair. Next trace
the exact runtime render state's red-overlay flag, OptiFine shader-mode flag,
and `entityColor` update/program at the affected draw. Keep this check open in
the full K1 row and continue publisher-stack qualification. All owned client,
display and recording processes were stopped; the shared GPU lock is free.
The acceptance counts remain 18/21 runtimes, 42/60 stacks and 94/110 original
configurations.

The subsequent [K1 damage trace](research/forge2612-k1-damage-tint-diagnostic-20261203.json)
narrowed the rendering gap. The unfiltered v13 trace saw OptiFine's extra
`ModelSubmit.renderState` as null while shaders were active. In the private v14
trial, substituting the submitted model `state` exposed
`LivingEntityRenderState.hasRedOverlay=true` and produced a fresh, visibly red
Wraith damage capture; its ordinary body remained purple and its white outline
legible. The v14 report records 35/35 acknowledged commands, 16 hash-intact
captures, native `hurt_ticks=10`, zero shader compile/backend diagnostics and
a clean isolated client exit. The trial substitutes every model's accessor and
has not passed performance or all-scene/two-pack checks. It is diagnostic
rather than a production or exact publisher-stack pass. A narrower guarded
fallback is under test; full-goal counts remain 18/21 runtimes, 42/60 exact
stacks and 94/110 historical configurations.



The guarded v15 private trial preserved the extra OptiFine state when present and
used the submitted model state only when that slot was null. Its strict Java 17
compile and exact-input offline checker passed. In a fresh pinned Forge 64.0.8 /
OptiFine K1 pre2 / Complementary 5.7.1 packaged run, the Wraith damage frame
was visibly red with native `hurt_ticks=9`; 35/35 commands and 15/15 capture
hashes verified, with no shader compile/backend diagnostics and a clean exit.
The owned client, launcher, Xvfb and GPU lock were verified released. See the
[hash-bound diagnostic](research/forge2612-k1-damage-tint-diagnostic-20261203.json).
This targeted private result does not close the two-pack full-scene, performance,
or publisher-stack acceptance requirements. Counts remain 18/21 runtime rows,
42/60 exact stacks and 94/110 historical configurations.

The same private v15 bridge completed full pinned K1 runs with both
Complementary 5.7.1 and BSL 10.1.2. Each run acknowledged 127/127 commands,
verified 56/56 capture hashes, observed native Ghost and Wraith `hurt_ticks=10`,
showed active/off/active shader states, reported zero shader compile/backend
errors, and exited cleanly from its isolated Xvfb/null-audio session. The
[Complementary visual review](stack-revisit/26.1.2-forge-optifine-k1-full-guarded-complementary-v15/visual-review.json)
and [BSL visual review](stack-revisit/26.1.2-forge-optifine-k1-full-guarded-bsl-v15/visual-review.json)
identify inspected day/night/rain, indoor, damage, outlines, sheep and surfaces;
both packs show red Ghost/Wraith damage frames and legible ordinary bodies.
These are private bridge runs. Paired performance and a maintainable exact
publisher-compatible integration remain open, so no acceptance row or count
changes. Loss of a temporary input remains an identity check, not an automatic
retest trigger for unrelated accepted rows.

The [guarded v15 paired frame-time record](research/forge2612-k1-damage-guarded-performance-v15.json)
retains three 1,800-frame ordinary and three Glowing batches on each side,
with matching K1/Complementary/outline switches except the guarded damage-state
switch. All raw hashes verified, both clients exited cleanly, and owned displays
and the GPU lock were released. Median-of-repeat-median times were 15.138/15.367
ms (guarded on, ordinary/Glowing) versus 15.030/15.261 ms (off): +0.108/+0.107
ms, about +0.7% each. One on-then-off pair cannot rule out host-load or order
effects, and the measured increase is not a no-regression pass. The first off-v1
run is retained but excluded because it omitted two outline-path switches.
Performance and exact publisher-stack acceptance remain open. The matrix remains
18/21 runtimes, 42/60 exact stacks and 94/110 historical configurations.

The [inline K1 damage-state trial](research/forge2612-k1-damage-inline-performance-v16.json)
replaced the v15 per-model helper call with a guarded branch in the private
OptiFine-patched renderer. Strict Java/bytecode checks passed, and an isolated
Complementary Wraith run accepted 35/35 commands, verified 19/19 captures,
recorded native `hurt_ticks=10`, and showed a red damage frame and legible white
outline. The same v16 bridge then completed matched on/off six-by-1,800-frame
trials with intact raw hashes and clean shutdown. Ordinary median-of-repeat-
medians increased 0.092 ms (+0.61%); Glowing decreased 0.025 ms (-0.16%).
This small mixed single-pair result does not establish a no-regression gain over
v15. V16 remains a targeted private diagnostic; its full two-pack scenes and
publisher integration were not run. The official [OptiFine downloads](https://www.optifine.net/downloads)
still label K1 pre2/pre1 for 26.1.2 as Forge N/A at the December 3 check, which
is publisher metadata rather than proof of impossibility. Acceptance counts
remain 18/21 runtimes, 42/60 exact stacks and 94/110 historical configurations.

The private Forge 26.2 stage24 v31 candidate passed its strict build and 602
unit tests, but its pinned 65.1.2 / BSL 10.1.1 packaged runtime did not activate
the pack. The first isolated attempt stopped at world entry before Oculus finished
linking programs. A targeted harness retry waited for the final activation
acknowledgement and observed 46 linked programs followed by an explicit
`entity_shadow` routing failure: the native blob-shadow pipeline has no captured
model identity. No scene commands ran, so this is a failed private diagnostic,
not an acceptance pass. The [run record](research/forge262-v31-native-entity-shadow-activation-20261203.json)
retains the exact artifact hashes, client log, native proof, failure image and
verified Xvfb/client cleanup. The private harness now waits for activation and
reports a pack-specific activation error directly. Real 26.2 shadow routing and
full pinned BSL/Complementary scene checks remain open; counts stay 18/21
runtimes, 42/60 exact stacks and 94/110 historical configurations. Clearing
`/tmp` does not invalidate unrelated accepted captures whose durable identities
and unchanged inputs still match their scoped claims.

A native Forge 26.2 repair now carries the captured entity render state through
the blob-shadow draw and supplies an explicit zero UV for 26.2 line vertices,
which have no UV0 field. Both v32 and v33 private candidates passed the strict
Java 25 build and all 602 tests. On pinned Forge 65.1.2 with original BSL
10.1.1, v32 progressed to 80 linked programs before a missing line UV0 failed
activation; v33 progressed to 109 before the original Water program required
`at_tangent` from a translucent-terrain vertex format that does not carry it.
These are [failed diagnostics](research/forge262-v32-v33-shadow-line-tangent-diagnostic-20261203.json),
not shader or scene passes. Both isolated runs retained logs, native proof and
failure frames and released their clients, Xvfb displays and GPU lock. The next
implementation needs a UV-oriented tangent and handedness derived from actual
quad geometry, then full BSL/Complementary runtime and visual checks. Exact
publisher-stack acceptance remains open; counts stay 18/21 runtimes, 42/60
stacks and 94/110 historical configurations.

The next private Forge 26.2 v35 candidate added a UV-oriented tangent and
handedness attribute derived from actual terrain/entity quad geometry. It
preserves strict rejection of degenerate UVs and passed a strict Java 25 build
with 603 tests. On pinned Forge 65.1.2 / original BSL 10.1.1 it linked 124
native programs, passing the Water `at_tangent` gate, then failed activation on
`PackMidUV` in a nontextured shadow fallback. Link order initially suggested
`DRAGON_RAYS`, but the later contextual v37 diagnostic identified
`END_GATEWAY:SHADOW_BLOCK` with the native `Position`-only format. The [v35 evidence](research/forge262-v35-tangent-shadow-fallback-diagnostic-20261203.json)
records the exact source/pack/artifact identities, logs, proof, failure frame and
verified cleanup. No scene commands ran and no acceptance row changed. The
shadow fallback needs a source/format adaptation that preserves real block
waving and material behavior for textured draws; the full BSL/Complementary
checks and exact publisher qualification remain open.

The private v36/v37/v38 Forge 26.2 work addressed absent material and midpoint
inputs only when a native shadow format lacks them; extended formats keep their
real vertex data. Strict Java 25 builds passed, with 604 tests at v38. The v37
packaged run identified `END_GATEWAY:SHADOW_BLOCK` as the precise former
`PackMidUV` failure. The v38 run on pinned Forge 65.1.2 and original BSL 10.1.1
then activated BSL with nine Forge frame-graph stages, but the first rendered
frame crashed when `PackColorTargetResources` requested `RGB8_UNORM` through
Minecraft 26.2's `GpuDevice.createTexture`; `GlConst.toGlInternalId` returns
zero for that format. Its [diagnostic record](research/forge262-v36-v38-shadow-color-storage-diagnostic-20261203.json)
retains the artifact identities, exact run reports, client/crash logs and
cleanup check. No required scene ran, so this is not a stack or runtime pass.
At that checkpoint the next repair needed to preserve the pack's three-channel
color semantics in a 26.2-compatible native allocation. Counts remained 18/21 runtimes, 42/60 exact
stacks and 94/110 historical configurations. Clearing `/tmp` alone does not
require replaying unchanged, durably evidenced accepted rows.

The subsequent private Forge 26.2 v39–v45 work added exact native GL storage
IDs for the pack's three-channel color formats, moved the hand-frame helper
into the mod's loadable namespace, resolved the translated base-texture
sampler, supplied an explicit no-entity uniform for terrain, opened pack
geometry collection around feature groups, and routed native blob shadows.
The v45 strict Java 25 build passed 604 tests. Its pinned Forge 65.1.2 /
original BSL 10.1.1 packaged run activated the shader, accepted all 21
commands, produced a fresh Wraith indoor capture with an active shader-state
readback, completed 64 native frames, and saved and exited cleanly on an
isolated `:90` Xvfb display with null audio. The [diagnostic record](research/forge262-v39-v45-first-frame-and-indoor-20261203.json)
and [visual review](reconciliation-assist-20261128/native-runtime-v45-bsl-v1/visual-review.json)
preserve exact artifact, pack, command, image and native-frame identities.
This establishes one **private candidate** indoor scene only. Remaining BSL
scenes, Ghost, Complementary, exact publisher artifact qualification and all
other incomplete matrix rows stay open. Acceptance counts remain 18/21
runtimes, 42/60 exact stacks and 94/110 historical configurations. Continue
only uncovered or affected checks; loss of temporary `/tmp` files alone does
not trigger retesting of durable accepted evidence.

The private v45 Forge 26.2 / original BSL 10.1.1 suite subsequently covered
Ghost and Wraith in all six required scenes: day, night, rain, dark background,
bright background and indoor. All 12 fresh captures had nearby live active
shader readbacks, all 44 commands have native send receipts, and the native proof records
369 completed frames and 193 links. The visual review found both entities and
the intended scenes visible, including the low-light originals. The game
saved and exited. See the [full BSL review](reconciliation-assist-20261128/native-runtime-v45-bsl-full-v1/visual-review.json)
and [run report](reconciliation-assist-20261128/native-runtime-v45-bsl-full-v1/report.json).
This remains private candidate evidence, pending publisher qualification and
the remaining controls; it does not promote the Forge 26.2 row.

The first private Complementary Reimagined r5.9.3 full-suite attempt on v45
did not activate its shader. Its preserved Java thread dump identified a
large-source line-scanning regex in `PackColorDirectivePlan`. The bounded v46
repair passed the strict Java 25 build, but the next run exposed a second
large-source regex in the atlas shader mapper; that owned run was stopped
after its thread dump identified the new failing layer. The v47 source now
uses line-bounded directive scans throughout the relevant program adapters;
its strict build and 606 tests passed, and a fresh Complementary run is in
progress. The [diagnostic record](research/forge262-v45-bsl-full-v46-v47-complementary-20261203.json)
retains the exact artifact and run identities. Until that run completes and
the publisher controls pass, counts remain 18/21 runtimes, 42/60 exact stacks
and 94/110 historical configurations. Temporary `/tmp` loss alone does not
reopen durable accepted rows; rerun only affected or still uncovered checks.

The Forge 26.2 acceptance matrix names **Complementary Reimagined 5.7.1** for
the exact Oculus community stack. The v45–v48 Complementary 5.9.3 runs above
are alternate-pack diagnostics and cannot close that row. The v47 run reached
native linking, then rejected the active `isElytraFlying` uniform. The v48
candidate binds that uniform to the actual local player's flight state and
passed the strict build; its focused 5.9.3 run passed that link and then
failed at the native Clouds program with no active color output reflected.
The next required pack run is the unmodified 5.7.1 input, followed by its missing
native gbuffer and control coverage. Existing publisher 5.7.1 scoped passes
retain their original artifact and capture identities.


### Independent assist resumed against current v47/v48 owner state

The assist resumed after main-owner continuation through v47 and does not restart stale v29/v30 work. Main chat retains current source/build/runtime ownership. Branch/worktree/HEAD remain `codex/recovery-checkpoint-20261010`, `/home/braydon/Useful-Tools`, `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty work/evidence preserved. Original fullscope and accepted18/21 runtimes,42/60 stacks remain unchanged.

Parent independently verified all24 saved v45BSL scene image/framebuffer hashes, reviewed fullcontactsheet and originalresolution Ghost/Wraith night captures. These saved views show intended entities/scenes, with bounded visibility findings only; no acceptance promotion or implied other-surface/control/performance pass. Evidence `reconciliation-assist-20261128/acceptance-analysis/parent-v45-bsl-saved-visual-review.json`. Independent nativeproof/capturecorrelation and Complementary exactversion-provenance audits are in progress read-only. Next assist action is report concrete evidence gaps or verified scoped carry-forward to main; no client/source mutation while main handles currentuniform repair.


Independent v45BSL correlation verified193linkedidentities,369completedframes,935contiguous proofevents and12scene captures with2–5 completedactivegeneration frames within eachcaptureinterval. Saved `acceptance-analysis/native-v45-bsl-independent-proof-correlation.json`; image review above remains bounded. Report44 acceptedcommand entries are sendCommand/SENT transport receipts; serverCHATfeedback is being audited separately rather than assumed from thoseflags. No acceptance promotion.

Independent exactpack review confirms currentForge26.2 community matrixrow17/stack1 and historicalindex74 still require Complementary5.7.1. Current5.9.3 private diagnostics do notreplace that requirement; boundedreview found no authorizing scopechange. Evidence `acceptance-analysis/complementary-required-version-independent-review-20261203.json`. Mainowner notified while retaining currentimplementation/runtime ownership. v45BSL recordedPIDs gone/unitinactive; no resources touched by audit.


The follow-up serverfeedback audit completed: all44 v45BSL command sends match ordered serverCHATsuccess lines, with no missing/error responses. Parent rechecked rawlog/report/journal hashes and each citedfeedbackline. Two repeatedweatherclear commands explicitly reaffirmstate. Rainpredicate markers occur inside their captureintervals before completion, after weather-rain success approximately10seconds earlier. Evidence `reconciliation-assist-20261128/acceptance-analysis/native-v45-bsl-independent-command-feedback.json`. This supports commandexecution beyond transportflags; exactNBT/rotation and pixelbehavior remain separate. Mainowner notified; acceptance unchanged.


Independent v48 reviews are complete and reported to the main owner. The original
Complementary 5.7.1 default cloud shader deliberately discards every fragment;
three retained dimension adaptations preserve `main(){ discard; }`. This explains
zero active color outputs, but the runtime policy must be tied to the actual
prepared source/settings and retain ordinary output checks. No shader activation
or scene pass is claimed for the failed v48 required-pack run. See
`reconciliation-assist-20261128/acceptance-analysis/comp571-clouds-discard-only-review.json`.

The flight uniform review found local-player semantics matching cached Iris,
with the bool at offset 156 in the unchanged 160-byte block. This change alone
does not invalidate v45 BSL scoped evidence; other intervening changes are
being reviewed separately. No new tests or flight runtime scenario were run
by this reviewer. See `acceptance-analysis/is-elytra-flying-independent-review-v48.json`
under the same assist directory.

The NeoForge 1.20.2 gap map preserves earlier scoped passes and supersedes the
early private Complementary absent-outline diagnosis with later b6 evidence.
Newest publisher-derived v8/v10 evidence covers Wraith indoor only; Ghost,
five other scenes, affected surfaces and full disabled/package qualification
remain incomplete for that payload. Six exact unchanged-publisher checks remain
unqualified. See `acceptance-analysis/neoforge1202-current-gapmap-20261203.json`.
Main retains source/build/runtime ownership; assistants continue read-only
Forge 26.1.2 gap reconciliation and remaining BSL carry-forward review. Full
16-artifact/21-runtime/60-stack/110-configuration scope and accepted counts
18/21, 42/60, 94/110 are unchanged.


Further independent review compared immutable v45/v48 jars: non-flight
changes were line-start regex adjustments, with unchanged atlas binding/native
execution and identical agent jars. No concrete BSL regression was found; retain
v45 scoped evidence with its original identity. See assist
`acceptance-analysis/v45-v48-bsl-carry-forward-review/review.json`.
The discard-only policy review found the actual original cloud case appropriate,
but documented a predicate false-positive for a discarded `#if 0` main preceding
a live depth-only main. This is not demonstrated in the current preprocessed
pack. Main owner received the reproducer and narrow repair recommendation. See
`acceptance-analysis/comp571-discard-policy-independent-review.json`.

Forge 26.1.2 independent gap reconciliation is saved in
`acceptance-analysis/forge2612-current-gapmap-20261203.json`. Existing baseline
and private Iris disabled evidence is preserved; the separate K1 low-light
retraction remains. Helpers are inspecting remaining saved v15 BSL/Complementary
images before any rerun. Final damage-state candidate, performance gate and
exact publisher configurations remain incomplete. No acceptance counts changed.


Independent saved-image review has now covered the remaining Forge 26.1.2 v15
images without new launches. BSL review added 26 images and four comparisons,
verified all 56 capture hashes, and found no concrete visual failure; combined
reviews cover all 35 saved entity/surface images. Complementary review added
38 images, completing all 56 report captures with matching image/input hashes.
That run uses original Complementary 5.7.1 with the private guarded K1 bridge,
not the separate historical Iris 5.9.3 configuration. Dark spectator silhouettes
remain visually inconclusive, and static Wraith movement endpoints do not prove
continuous motion. Reports are assist `acceptance-analysis/forge2612-v15-bsl-remaining-visual-review-20261203.json`
and `acceptance-analysis/forge2612-v15-complementary-remaining-visual-review.json`.
These reviews do not qualify publisher binaries, performance or v16 behavior.

Required Forge 26.2 v49 Complementary 5.7.1 passed the earlier Clouds link
stop but failed before activation at shadowtex0 sampler-mode validation after
172 links. Independent diagnosis confirms original composite1 intentionally
uses raw depth sampling while other programs use comparison samplers. The
global filtering directive cannot determine every program's sampler type.
`acceptance-analysis/comp571-v49-shadow-sampler-mode-diagnosis.json` separates
immutable failed-run evidence from sampled current repair source; no repaired
runtime result is claimed. Main owner has the findings and retains all code,
build and runtime ownership. Next assist action is audit fresh required-pack
evidence after the owner's sampler repair, then reconcile only uncovered or
invalidated requirements. Counts remain 18/21 runtimes, 42/60 stacks, 94/110
historical configurations across the unchanged full target scope.


Independent v50 source review (`acceptance-analysis/v50-sampler-discard-independent-review.json`)
found candidate hashes consistent and correct raw/comparison resource selection,
but the subsequent actual v50 required-pack run failed again at Clouds after
23 links and never activated. Source review is not a runtime pass. The tightened
discard guard is under targeted diagnosis; sampler behavior remains unverified
in this run. Read-only cleanup check found game 935129, launcher 934792 and
Xvfb 934746 gone, service failed with MainPID 0 and empty ControlGroup. No
clean game exit is claimed and no resources were modified by the assistant.

`acceptance-analysis/forge2612-requirements-evidence-remaining-20261203.json`
reconciles visual limits against the original conditional state-check requirement.
Dark spectator contrast alone is not an established failure; white-background
controls and command feedback remain relevant. Motion has narrow missing
trajectory/readback evidence, not a new smoothness gate or full-rerun trigger.
V15 damage images and native acknowledgement support the saved scoped finding.
Production integration and original performance qualification remain open.

`acceptance-analysis/neoforge1202-v8-v10-remaining-visual-review.json` adds
38 actual image reviews, completing all 57 captures together with the prior
19. All captured-image/artifact hashes match the original private payload.
Toggle selection and return-to-title are visible; saved GL1282/glUniformMatrix
errors remain unresolved by image review. Ghost, non-indoor scenes, surfaces,
standalone disabled and exact publisher qualifications remain incomplete.
Main owner has all findings; full scope and acceptance counts are unchanged.


The main owner's subsequent diagnosis identifies v50's actual Clouds rejection:
the guard expected a variant beginning `CLOUDS:` while the recorded variant
is exactly `CLOUDS`. V51 corrects that key and adds a direct test; the owner
reports a strict build pass and has launched the exact-pack focused retry.
The helper's separate observation that literal `discard;` rejects legal token
whitespace remains a latent predicate limitation, not the established v50 cause.
Do not infer pack incompatibility or a successful scene from either diagnosis.


The independent original performance requirement audit verified 24 raw timing
files and 43,200 samples (`acceptance-analysis/forge2612-original-performance-gate-reconciliation-20261203.json`).
The original requirement is a repeatable before/after frame-time comparison;
it specifies neither zero regression nor an arbitrary repeat count. V15/v16
provide matched incremental damage-fallback comparisons. Both arms retain the
outline trial, so whole outline-path cost is distinct and needs appropriate
existing carry-forward or a final matched comparison. Do not repeat measurements
merely to obtain a zero delta or introduce a stronger acceptance gate.

NeoForge error reconciliation (`acceptance-analysis/neoforge1202-gl1282-evidence-gapmap.json`)
locates the first named uniform errors in the outline flush. Publisher-control
runs also include UsefulTools and cannot isolate publisher-only responsibility.
Saved pixels retain their limited visual meaning, not proof of correct uniform
uploads or harmless errors. A targeted current-program/cached-program/uniform
location-and-type readback is the next identified diagnostic, preserving calls.
No new runtime was launched by the assistant and acceptance remains unchanged.


Independent v51 failure analysis is saved in assist
`acceptance-analysis/v51-comp571-sky-entity-binding-diagnosis.json`: the
SKY_BASIC program reflected PackEntity, and the sky-disc binding incorrectly
required an entity identity. The frame-close hand receipt error was secondary;
there were no completed frames. `acceptance-analysis/v52-nonentity-uniform-stage-review.json`
reviews the owner's explicit non-entity stage repair, finding no concrete
accidental neutralization of entity/block-entity/hand checks. This is source
inspection only, not a v52 runtime pass. Main retains the current v52 client
and implementation ownership; next assist action is audit its actual outcome.


V52 reached the deferred phase after activation but completed no frame. The
independent diagnosis (`acceptance-analysis/v52-comp571-fullscreen-block-diagnosis.json`)
identifies only PackEntity and PackAtlas as unsupported fullscreen blocks in
actual deferred1, not all nine reflected blocks. Atlas has an existing producer
whose input must be actual current resource state. Fullscreen entity defaults
need a separate explicit producer: cached upstream uses -1 for absent block/item
IDs, unlike the existing all-zero terrain tuple; stale hand identity is not
valid. Main owner received the version-specific references and owns the repair.
No runtime or acceptance success is claimed from this source diagnosis.


BSL carry-forward review through immutable v52 is saved in
`acceptance-analysis/v48-v52-bsl-carry-forward-review/review.json`. Actual v45
linked-program/submission evidence shows no empty output programs, only
comparison shadow samplers, and no PackEntity on main non-entity stages. No
changed submitted BSL behavior was identified. Retain the original scoped
captures, not fresh v52 evidence; the subsequent fullscreen producer repair
is explicitly outside this review. Unexecuted paths are technical limits,
not invented new acceptance gates. A direct matrix/audit recount confirms
18/21 runtimes, 42/60 stacks and 94/110 configurations, with no missing or
unexpected runtime targets.


The fullscreen producer review (`acceptance-analysis/v53-current-fullscreen-producer-review.json`)
found a concrete atlas semantic mismatch: cached upstream retains the tracked
albedo identity until a real binding changes it; absence of a fullscreen
albedo does not itself imply atlasSize zero. Main owner has the exact source
references. V53 remains an immutable diagnostic with earlier zero entity IDs,
separate from corrected current source. Its actual first frame reached composite
then failed in native GlStateManager texture tracking at index 12/length 12;
no scene passed. Exact native cache/sampler diagnosis is in progress.

`acceptance-analysis/post-v52-bsl-fullscreen-producer-review/review.json`
shows all recorded v45 BSL fullscreen programs lack PackEntity and PackAtlas,
so those newly added producers are not invoked on the saved BSL paths. No
concrete invalidation of the original scoped observations was found; no fresh
runtime or broader unexecuted-path pass is implied.


The native texture-unit diagnosis is complete in
`acceptance-analysis/v53-native-texture-unit-cache-diagnosis.json`. Actual
composite1 programs reflect 13 samplers; native program setup excludes inactive
locations, so unused declarations do not explain the overflow. The pinned
GlStateManager cache has 12 entries. Actual device limits were not present in
the saved log and no device-exhaustion claim is established. The remedy must
preserve all active samplers and coherent native texture state. Main owner
has the source/proof identities and retains implementation/runtime ownership.


Version-matched upstream research located Iris's exact cache extension:
`MixinGlStateManager` changes the unique static-initializer capacity 12 to 128.
The source explicitly avoids querying GL during early static initialization;
hardware sampler limits are handled separately. The independent consumer audit
found native binding and full-array deletion invalidation remain coherent with
this expansion. See `acceptance-analysis/native-texture-cache-upstream-extension-review.json`
for source hashes and the narrowly guarded initializer recommendation. This
is a proposed implementation path, not an executed runtime pass.


The immutable v54 cache review (`acceptance-analysis/v54-cache-independent/review.json`)
verified all four agent manifest sets contain the same 81 targets and all donor
hashes match. The initializer expands 12 to 128; nested methods are unchanged
under normalized comparison, with no concrete unintended semantic change found.
The main JAR predates the later required-target admission addition, so its run
does not certify that newer check.

V54 actually completed two native frames, then failed while flushing a previous
feature builder in PackTangentGeometry with `Quad bitangent has no handedness`. No
required scene capture passed. Main owns the next repair; independent source
diagnosis is investigating the exact shadow geometry and upstream semantics.

The independent tangent diagnosis (`acceptance-analysis/v54-tangent-handedness-diagnosis.json`)
clarifies that the shadow-feature call flushes the previous builder, so the
stack alone does not identify the offending geometry. No vertex capture
establishes its exact degeneracy. Cached upstream permits zero handedness and
uses the opposite cross-product order from the current helper; these provide
a source-based repair direction, not proof of a particular mesh failure.


The original-pack tangent ABI review is complete in assist
`acceptance-analysis/tangent-abi-original-consumer-review/review.json`.
Both exact original packs reconstruct their binormal with `cross(T, N) * w`;
the inspected producer uses `dot(cross(N, T), B)` for w, giving the opposite
binormal for valid comparable geometry. Buffer packing and attribute renaming
supply no compensating sign. This is a concrete source-contract discrepancy,
separate from the zero-handedness crash. Conditional shader branches and actual
submitted programs determine affected visual evidence; no blanket invalidation
of prior captures or runtime pass is claimed. Main has the report and retains
implementation/build/runtime ownership. Next assist action is review the saved
v55 vertex diagnostic and v56 zero-handedness repair, and establish which saved
BSL programs consume the changed tangent values before reconciling carry-forward.

The saved v55 vertex diagnostic has now been independently reconciled with
v56 in `acceptance-analysis/v55-v56-tangent-input-repair-review.json`.
The captured vertical quad has nondegenerate positions and UVs; its supplied
UP normal lies in the quad plane and parallels its derived bitangent, producing
negative zero handedness. V56's positive-zero convention matches upstream for
that actual input, and inspected source matches its immutable artifact manifest.
This narrow repair does not correct the separate nonzero handedness sign issue.
The test was inspected, not rerun by the assisting agent; runtime outcome remains
with the main owner's active v56 run.

The owner subsequently corrected nonzero handedness in current source to
`dot(cross(T, N), B)`. Assist review
`acceptance-analysis/current-tangent-sign-correction-review.json` records exact
source/test hashes and confirms the planar/mirrored test expectations against
the original consumer contract. It is newer than immutable v56, whose runtime
cannot certify it; no assistant test/build execution is claimed.

`acceptance-analysis/v45-bsl-tangent-consumption-review/review.json` found
28 of 43 exact runtime vertex-hash matches. Matched submitted entity, terrain,
particle and sky bodies have no tangent/binormal consumption; attribute
descriptors alone do not prove active use. Hand/shadow final-hash matches are
missing and their supporting source evidence is explicitly weaker. No concrete
tangent-dependent saved BSL observation was identified, so this sign correction
alone does not justify discarding the full saved campaign. Geometry admission
or fallback changes require separate assessment. Main has both reports and
retains runtime ownership; next assist action is inspect the actual focused
run outcome and any newly rebuilt artifact before reconciling affected claims.

V56's exact Complementary 5.7.1 private indoor diagnostic is now reconciled in
`acceptance-analysis/v56-comp571-indoor-independent-correlation.json` and
`acceptance-analysis/v56-comp571-indoor-visual-review.json`: 192 linked programs,
104 completed frames, contiguous proof and retirement without failure. Fresh
native/framebuffer capture hashes and intervals correlate with the active pack,
run token and game PID. Wraith face/body/arms are visibly readable in the dark
room. Twenty commands have success feedback; one air-fill returned the recorded
idempotent no-change response. Actual room, open-wall, lantern and summon commands
succeeded. Cleanup verifies service inactive/dead, all four owned process IDs gone,
X90 socket/lock released and no listener owned by those PIDs.

This supports only the private static indoor Wraith case on immutable v56; it
predates the nonzero tangent-sign correction and does not close full scenes,
publisher qualification or the remaining runtime matrix. The main owner has the
reports and owns the next corrected-artifact validation. Assist owns no runtime.
The bounded v45 hand/shadow recovery search additionally saved
`acceptance-analysis/v45-bsl-tangent-consumption-review/exact-hand-shadow-search.json`:
352 known candidate files yielded no exact historical body hash, so its stated
carry-forward uncertainty is retained without inventing a new acceptance gate.

The immutable v57 review is saved in
`acceptance-analysis/v57-artifact-independent/review.json`: both JAR hashes
match the manifest, the sole main-class delta from v56 is PackTangentGeometry,
and the unchanged agent retains the reviewed 81-target/cache behavior. The
main admission check includes GlStateManager. This is artifact review only;
main owns the active full exact-Complementary suite and its runtime verdict.

`acceptance-analysis/forge262-post-private-suite-current-gapmap-20261203.json`
records remaining original scope after that suite: uncovered states/surfaces,
toggles, affected disabled lifecycle and final package/agent qualification.
Original publisher and OptiFine configurations remain separately identified;
private components with matching filenames do not replace them. Historical
baseline/disabled passes retain their original identities. A lack-of-pack-driven
coverage statement must distinguish the old publisher artifact from the new
private implementation. No extra upstream-publication gate is introduced.
Next assist action is correlate v57 terminal evidence, visually inspect all
12 fresh scenes, and retain any unexecuted rows rather than promote the suite
into full-stack completion.

Root visually inspected all twelve fresh v57 exact-Complementary native scene
captures and saved individual hashes/observations in
`acceptance-analysis/v57-comp571-full-visual-review.json`. Ghost and Wraith
remain readable in day, night, rain, dark/bright backdrop and indoor images;
static pixels alone do not certify precipitation state or wider state/surface
coverage. Final command/rain and cleanup correlation is still pending the run's
preserved final log/report at this snapshot. No acceptance row is promoted here.

`acceptance-analysis/v57-comp571-tangent-consumption-review/review.json`
records actual submissions and immutable corrected producer identity, but no
exact retained final vertex-body hash matches or active-attribute reflection.
Original pack defaults disable relevant generated-normal/puddle branches;
that source evidence does not establish actual active consumption. The limits
do not create a new acceptance gate or invalidate the observed scene images.

V57 full-suite final reconciliation is complete in
`acceptance-analysis/v57-comp571-full-independent-correlation.json`:
193 links, 557 completed frames and retirement without failure; all 24 scene
image/framebuffer hashes correlate with the correct run token, game PID,
activation lifetime and completed frames. All 44 commands have ordered actual
CHAT feedback, including recorded idempotent repeated clears. Ghost's rain
predicate feedback is 75 ms inside its native interval; Wraith's is 5 ms before
its start, both before completion with rain previously set and clear afterward.
The paired root visual report covers all twelve readable images.

Cleanup independently verifies the old unit dead with MainPID 0, all four owned
PIDs absent, and clean game exit. Forced cleanup PID 1000187 was the Prism
launcher, distinct from game PID 1000528. Display :90 has since been reused by
the next owned run; its current socket is not a leak from v57 full-suite. The
harness removes private saves, so no retained modified-world claim is made.
Main owns the next `ut-forge262-native-v57-comp571-states-v1.service` with
entity states, shader toggles and interior controls; inspect current ownership
before any action. Assist remains read-only for runtime and will reconcile that
run's exact coverage. This private two-pack scene progress does not close the
remaining state/surface/package/publisher or other-target requirements.

The next-run coverage map is
`acceptance-analysis/forge262-current-harness-remaining-coverage-map-20261203.json`.
Root independently checked the saved full v57 states invocation: native damage
probing, entity states, shader toggles and interior controls are enabled; other
render surfaces are not. Repository/private relevant harness blocks match.
Community toggle restoration uses a shorter wait than initial activation, so a
timeout needs actual proof/log diagnosis before a shader verdict. Separate
surface, installed-disabled and performance evidence remains outside these flags.

The first v57 states run failed restoration with `Actual renderer shader state
did not match requested control`. Ghost OFF is separately supported by the live
false probe, retired pipeline, UI and readable capture; no completed off/on or
later entity-state pass is claimed. Initial activation took about 33.39 seconds;
restoration still emitted linked-program records when the short post-Save state
check expired. No shader rejection was recorded before cleanup interrupted it.
The actual game was forcibly terminated, so this run has no clean-exit pass.
Root updated `acceptance-analysis/v57-comp571-states-visual-review.json` to retain
its failed-run boundary. Main owns the bounded readback-wait repair and targeted
controls retry; full-suite accepted evidence remains separate and unchanged.

The targeted wait repair is independently reviewed in
`acceptance-analysis/forge262-community-toggle-wait-repair-review-20261203.json`.
Private harness v1 remains immutable; v2 and repository community enable use a
180-second bounded state wait, disable retains five seconds. Fresh exact state,
floor and failure-on-expiry assertions remain. Compiler errors arising during
polling are not checked until a later operation (preexisting behavior); no
runtime success is inferred from this source review.

`acceptance-analysis/exact-config-test-stale-status-review.json` diagnoses the
separate matrix-test failure: all sixteen expected configurations remain,
but the historical blanket incomplete-status assertion conflicts with two
recorded production supersessions (Forge 1.20.2 I7 pre1 Complementary and Forge
1.21.1 J1 Complementary). Fourteen remain incomplete. Required configuration
presence/scenarios must stay asserted; accepted supersessions need explicit
evidence-based handling, not deletion or blanket relaxation. Main has both
reports and owns any test/harness changes and the controls retry.

V57 states-v2 root visual reconciliation is saved in
`acceptance-analysis/v57-comp571-states-v2-visual-review.json` with 22 original
PNG hashes. Both restored entities are readable; damage flashes, invisible
absence, translucent spectator forms against white, and white outlines with
colored interiors are visible. Dark spectator images alone are indiscernible.
Movement pairs show changed projected vertical positions/poses, not a continuous
trajectory measurement. The Wraith OFF appearance matches accepted no-shader
controls and the authored inactive texture, documented separately in
`acceptance-analysis/v57-toggle-off-wraith-baseline-comparison.json`.

Main has terminal states-v2 evidence and owns a new surfaces-v1 run; assist is
finishing independent command/probe/lifecycle correlation and auditing surface
preconditions. Inspect current-owner-state before acting: :90 has been reused,
so a present display socket is not evidence of a previous run leak. Branch
`codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD
`64e24b9e01a4ac5f496a7a5feee63d03339b07ed` remain unchanged; existing dirty code
and evidence are preserved. Full 16-artifact/21-runtime/60-stack/110-configuration
scope remains, with accepted rows retained and no acceptance promotion by this
visual review. Next assist action is complete states-v2 correlation, then review
fresh surfaces evidence from the main-owned run. No assist runtime is retained.

States-v2 independent runtime correlation is complete in
`acceptance-analysis/v57-comp571-states-v2-independent-correlation.json`:
577 links, 796 completed frames, three activations/retirements, no proof failure,
56 ordered command acknowledgements and 22 native capture hashes/lifetimes.
Both reactivations took approximately 32.5 seconds. Hurt10 probes precede the
capture intervals; the separate visual review establishes red damage pixels.
Forced PID1031501 was Prism, while game1031844 exited cleanly; all original PIDs
are absent. The next surfaces run reused :90 under distinct ownership.

`acceptance-analysis/forge262-v57-surfaces-invocation-probe-preconditions-20261203.json`
verifies the frozen surface harness and exact inputs. Menu-slot probing belongs
to runtime-probe11c3e02f, not the main mod; the existing capability map now records
that correction with source and timestamp. No missing prerequisite was found.
The live surfaces run has now emitted activation and completed frames after its
world-entry UI sequence; surface acceptance still requires fresh fixtures and
terminal correlation. Assist retains no runtime ownership and no matrix row is
promoted by these supporting reports.

Surfaces-v1 is failed, not passed: the game crashed in GUI item-atlas rendering
with `Model material requires captured entity or block entity origin`.
`acceptance-analysis/v57-comp571-surfaces-v1-visual-review.json` preserves six
reviewed native images: readable indoor entities, seven block fixtures in
night-unlit/night-lit/day states, and visible worn armor/held sword. Inventory,
projectile and infuser GUI captures did not complete. Native proof's lack of a
failure record does not override the actual crash. Unit is terminal failed with
MainPID0; independent lifecycle correlation is being finalized.

Read-only diagnosis identifies legitimate originless GUI item rendering entering
world geometry collection. Nested ItemFeatureRenderer and ModelFeatureRenderer
collection, plus globally enabled PackVertexFormats mapping, require attention
so GUI exclusion is not undone. Main owns the scoped repair, strict build and
affected surface retry; retain prior evidence without claiming unperformed GUI
coverage or restarting unrelated accepted rows.

Final surfaces-v1 correlation is saved in
`acceptance-analysis/v57-comp571-surfaces-v1-independent-correlation.json`:
63 commands have ordered server feedback; six native captures match identities
and active frames. Server infuser contents/lit state are not client GUI-slot
proof. Recorded harness/display/game PIDs are absent after failure; no clean
exit is claimed. Exact source diagnosis with hashes is in
`acceptance-analysis/v57-gui-item-origin-crash-review/review.json`. Next action
is review the main-owned GUI scoping repair and its affected retry; original
full matrix and unaffected accepted evidence remain intact.

The v58 GUI material-only retry also failed. Immutable artifact review
`acceptance-analysis/v58-gui-neutral-material-review/review.json` accepts the
neutral material value but identifies remaining world-frame/owner dependencies
and missing originless-GUI coverage in the existing native integration test.
The fresh crash `native-runtime-v58-comp571-surfaces-v1/crash-reports/crash-2026-12-03_04.24.19-client.txt`
confirms the first dependency: `Missing native pack render frame` through
PackDrawContext.entity and ItemFeatureRenderer.packQuadDraw in GuiItemAtlas.
The later world-owner issue remains code-predicted, not reached by this crash.

Root separately inspected six fresh v58 scene/block/armor PNGs and saved hashes
in `acceptance-analysis/v58-comp571-surfaces-v1-visual-review.json`; the report
is explicitly failed/partial. No inventory, projectile or infuser GUI completion
is claimed. Main owns the end-to-end GUI scope repair and targeted validation;
assist finalizes failure/lifecycle correlation and reviews the next actual diff.
Full acceptance scope is unchanged and no unrelated accepted row is reopened.

V58 final failure correlation is complete in
`acceptance-analysis/v58-comp571-surfaces-v1-independent-correlation.json`:
63 ordered server responses, six captures within active rendering, exact input
hashes, and absent recorded harness/Xvfb/game PIDs after failed termination.
No client menu-slot or clean-exit claim is made. The configuration audit remains
94/110 complete; private failure evidence does not promote original rows.
Main has built a broader frame-gated GUI repair; assist is reviewing its actual
diff and meaningful offline test seams before assessing the next runtime.

Immutable v59 review is complete in
`acceptance-analysis/v59-gui-frame-boundary-review/review.json` with verified
manifest hashes and retained bytecode inspection. New feature collection,
staged-buffer and PreparedRenderType gates preserve frame-owned world/hand/shadow
and explicit worker collection paths. A remaining coherent downstream boundary
issue is identified: global pipeline mapping still extends native GUI stride
and injects world bindings; GlRenderPass world snapshots, EntityDraw uniforms and
render-stage binding then expect absent GUI world context. These are source/
bytecode findings pending runtime verdict, not claimed observed failures.
Main owns active `ut-forge262-native-v59-comp571-surfaces-v1.service` (PID1095359
at snapshot); assist handles fresh visuals and independent final correlation.
Main has the complete downstream callsite list. No running artifact is edited.

V59 runtime now confirms a downstream GUI binding failure. The fresh crash
`native-runtime-v59-comp571-surfaces-v1/crash-reports/crash-2026-12-03_04.30.40-client.txt`
throws `Missing native pack render frame` via PackCustomUniforms.binding,
GlRenderPass.setPipeline and PreparedRenderType.drawFromBuffer during
PictureInPictureRenderer.prepare (GUI player preview). This is a different
reached site from v58 item-atlas geometry and corroborates the downstream review.
Six fresh native captures were separately inspected and hashed in
`acceptance-analysis/v59-comp571-surfaces-v1-visual-review.json`, now explicitly
failed/partial. Unit is failed with MainPID0; final owned-resource correlation
is pending. Inventory, projectiles and infuser GUI remain unverified.

Offline-test guidance tailored to the actual frame gates is saved in
`acceptance-analysis/forge262-gui-scope-minimal-offline-test-review-20261203.json`.
Native staged bytes, nested scope restoration and preserved world guards can be
checked without a client; those tests do not certify GlRenderPass GPU bindings.
Main has the reports and owns the next complete GUI boundary repair/retry.

V59 final correlation is complete in
`acceptance-analysis/v59-comp571-surfaces-v1-independent-correlation.json`:
exact hashes, 63 command responses, six active-render captures and absent owned
PIDs after failure; no clean-exit or later-surface claim.

Immutable v60 end-to-end review is saved in
`acceptance-analysis/v60-gui-frame-boundary-review/review.json`. Verified source
and bytecode now align native GUI buffers, descriptors and frame-only bindings;
no additional concrete defect was identified in the inspected path. Frame-owned
world/hand/shadow and explicit worker collection remain preserved. This source
review is not a runtime pass. Root verified the newly changed descriptor test
actually executed (seven lifecycle tests, zero skips/failures/errors) and saved
`acceptance-analysis/v60-descriptor-test-evidence-review.json`; GPU/GUI behavior
is outside that test's coverage. Main owns active v60 surfaces retry, PID1107807
at snapshot; assist will review fresh images and correlate final slot/lifecycle
evidence. Full matrix scope and prior accepted rows remain unchanged.

V60 terminal evidence supersedes any assumption of a successful current
activation: `acceptance-analysis/v60-comp571-surfaces-v1-independent-correlation.json`
records a prelink failure before activation, with 25 links, zero completed frames,
zero scene commands and no surface/menu evidence. CUTOUT_BLOCK:TERRAIN_CUTOUT
physical layout lacks the reflected active PackMidUV attribute. Exact inputs
verify and owned processes are gone; no clean-exit claim. Main and assist are
investigating the newly frame-gated descriptor mapper's prelink caller.

`acceptance-analysis/v57-v60-gui-scoped-carry-forward/review.json` preserves old
world observations with their original identities; it cannot certify current
v60 activation. Its frame-owned path analysis does not cover this prelink
failure. The source review is being amended for the new evidence; no old capture
is relabeled as a v60 pass. Durable descriptor test XML/source snapshots are in
`acceptance-analysis/v60-descriptor-test-evidence/` with verified original hashes.

The v60 omitted prelink consumer is now documented in
`acceptance-analysis/v60-gui-frame-boundary-review/prelink-correction.json`;
prior v60 review and carry-forward guidance explicitly record the activation
regression. No historical v57 observation is relabeled as current success.

Actual immutable v61 review is saved in
`acceptance-analysis/v61-prelink-gui-boundary-review/review.json`. Prelink again
gets selected extended physical layouts without a world frame, while actual
GlRenderPass mapping and bindings remain frame-gated for native GUI rendering.
All manifest hashes match and no further concrete inspected inconsistency was
found. The current descriptor test covers the planner layout, not GUI GPU calls;
the preserved v60 test source/XML remains historical only. Main owns active v61
surfaces retry (PID1112357 at snapshot); activation and GUI/menu/return-to-world
behavior require its actual evidence. Assist owns no runtime.

Assist v61 final reconciliation (2026-12-03): the preceding live PID snapshot is
superseded. `acceptance-analysis/v61-comp571-surfaces-v1-independent-correlation.json`
verifies 73 ordered command/feedback pairs and eight native captures within
activation (204 links, 401 completed frames). Root visually inspected all eight
originals in `v61-comp571-surfaces-v1-visual-review.json`: indoor entities, block
states, armor, inventory/player preview and stationary projectile sprites are
readable. Infuser client menu-slot proof/capture remains missing. The later world
translucent pass failed on missing actual entity identity/overlay; the frame-close
hand receipt error is secondary. Unit is failed/dead MainPID0 and recorded
harness/Xvfb/game PIDs are absent; no clean-exit claim. No aggregate row promotion.
Main owns the origin-aware repair and next run; assist owns no runtime and is
reviewing that repair read-only. Branch/worktree/HEAD remain
codex/recovery-checkpoint-20261010, /home/braydon/Useful-Tools,
64e24b9e01a4ac5f496a7a5feee63d03339b07ed. Dirty inventory is retained in
/tmp/ut-assist-status-current.txt. Full 16-artifact/21-runtime/60-stack/110-config
scope and accepted evidence remain; this partial run does not close that scope.

### Current continuation after the Forge 26.2 private surface repair (2026-12-03)

The exact pinned Forge 65.1.2 / Complementary Reimagined 5.7.1 **private
v62 candidate** completed the affected surface run. Its report is
[`native-runtime-v62-comp571-surfaces-v1/report.json`](reconciliation-assist-20261128/native-runtime-v62-comp571-surfaces-v1/report.json),
with immutable artifact hashes in
[`artifacts-v62/manifest.json`](reconciliation-assist-20261128/prepared-audit/pack-body-repair/stage24/artifacts-v62/manifest.json)
and nine original-image observations in
[`v62-comp571-surfaces-v1-visual-review.json`](reconciliation-assist-20261128/acceptance-analysis/v62-comp571-surfaces-v1-visual-review.json).
All 73 native commands were acknowledged, the client Infuser slot probe matches
the saved sword/ectoplasm hash, all 30 capture and framebuffer hashes match the
report, and the native proof has 468 completed of 468 begun frames, 204 links,
one activation/retirement and no failure record. The shader was active; no
shader compiler/backend errors or fully black entity verdict was recorded.
The game saved and exited, and the owned harness, game and Xvfb PIDs and :90
socket/lock are gone. This passes the **private candidate surface check**;
it does not relabel the original publisher binary or close Forge 26.2's five
exact stack rows. Failed v57–v61 attempts retain their actual causes and
partial captures. The v62 title-menu OCR miss was repaired by one verified
click on its owned Xvfb window; its original OCR evidence remains saved.

The next required work is to reconcile the v57 full-scene and state-controls
captures with v62's changed GUI/line paths by their original artifact hashes,
then qualify the final Forge 26.2 package and the separately required publisher,
OptiFine installed-disabled/BSL/Complementary, and conditional performance
checks. Forge 26.1.2 and NeoForge 1.20.2 retain their separate incomplete
runtime/stack work. The authoritative matrix remains **18/21 runtime targets,
42/60 exact stacks, and 94/110 historical configurations complete** until
specific exact rows are verified and deliberately integrated.

A reboot-cleared `/tmp` path is an **input/evidence identity check**, not an
automatic retest trigger. Re-resolve or rebuild a missing temporary input and
compare its identity with durable hashes; carry forward accepted evidence
whose relevant code, dependency, pack, settings, capture and scenario claims
still verify. Retest only a changed affected input, an unverifiable claim, or
an uncovered required scenario. Do not replay unrelated accepted rows merely
because a temporary file disappeared; do not treat a reconstructed input as a
new passing run. This rule applies across the full 16-artifact scope.

Assist v62 final reconciliation (2026-12-03):
`acceptance-analysis/v62-lines-origin-review/review.json` verifies the immutable
repair keeps entity-owned draws strict and neutralizes only LINES with null/WORLD
origin. Initial title-button OCR omission and same-run recovery are preserved in
`v62-world-entry-ocr-diagnostic.json`. Final independent correlation plus root
visual review are `v62-comp571-surfaces-v1-independent-correlation.json` and
`v62-comp571-surfaces-v1-visual-review.json`. They establish this bounded private
Complementary5.7.1 surface diagnostic: 73 ordered command responses, nine fresh
visually inspected captures, populated native SpectralInfuserMenu slots36/37,
204 links and 468 begun/completed frames with no proof failure. The slot probe
is 9683ms after the GUI capture, not simultaneous; both input icons were visually
confirmed. Clean save/title/exit evidence, dead unit MainPID0, absent recorded
harness1124303/Xvfb1124329/game1124617 and display socket, no SIGKILL. Assist owns
no runtime. This closes this diagnostic only; publisher/runtime-disabled,
other required packs, performance/package and remaining target obligations
remain under the full original matrix. Main owns reconciliation and next run.

Assist BSL v62 surfaces-v1 failure reconciliation: five original indoor/block
captures were visually inspected in `v62-bsl1011-surfaces-v1-visual-review.json`
and correlated in `v62-bsl1011-surfaces-v1-independent-correlation.json`.
58 recorded commands and a 59th boots replacement server response verify;
197 links/662 completed frames do not establish the missing later surfaces.
Failure was acknowledgement-file observation, not a demonstrated shader error.
`v62-bsl-command-ack-diagnosis.json` binds actual probe bytecode and selected
Java25 source: non-ATOMIC_MOVE replacement unlinks then renames, permitting a
missing-path interval. Repository/private-v3 reader now uses one snapshot and
handles FileNotFoundError as pending under unchanged token/feedback/deadline
checks. Old unit/PIDs/display are gone; no clean exit claimed. Main owns the
fresh same-artifact BSL surfaces-v2 retry (verified PID1153392); assist owns no
runtime. Full remaining matrix and original failed evidence remain intact.

Assist BSL v62 surfaces-v2 final reconciliation: exact BSL10.1.1 private
candidate surface retry verified by
`acceptance-analysis/v62-bsl1011-surfaces-v2-independent-correlation.json` and
`v62-bsl1011-surfaces-v2-visual-review.json`. All nine original images reviewed;
73 ordered command responses, populated native infuser slots36/37,205 links and
1342 begun/completed frames, activation/retirement and no failure. Slot probe is
11606ms after GUI capture; visible input icons independently confirmed. Clean
save/title/exit and absent old harness1153392/Xvfb1153418/game1153642,noSIGKILL.
X90 was released at independent audit and subsequently reused by states-v1
Xvfb1158974 in its own unit; reuse is not an old-run leak. The original v1
receipt failure remains preserved. Main owns new BSL states-v1; assist owns no
runtime. Package documentation correction separately verified in
`v62-package-documentation-followup.json`; source/build and full original matrix
reconciliation remain incomplete.

Assist BSL v62 states-v1 final reconciliation: all22 native scene/control
originals reviewed in `acceptance-analysis/v62-bsl1011-states-v1-visual-review.json`;
`v62-bsl1011-states-v1-independent-correlation.json` verifies56 actual command
responses,577 links,3095 begun/completed frames,3 activations/retirements and no
failure. Two OFF captures are outside activation; restored/state captures inside.
Both restored entities readable, hurt red, normal invisible absent, spectator
faintly visible on dark and white backgrounds, bright outline retains colored
interior. Movement pairs show small pose/projected change only. Hurt probes10
precede captures22/31ms, but interval ends571/625ms later; overlay verdict comes
from pixels, not timer alone. Clean save/title/exit, noSIGKILL, absent owned
harness1158948/Xvfb1158974/game1159209 and X90 socket at root verification.
This closes the bounded private BSL controls diagnostic, not original publisher,
other stacks, package/performance or full-matrix acceptance. Assist owns no run;
main continues remaining requirements. Earlier source provenance/carry-forward
reports preserve original identities and explicit limits.

Owner continuation after BSL v62 controls and source checkpoint (2026-12-03):
The private BSL10.1.1 surfaces-v2 and states-v1 are independently correlated
and visually reviewed under their original v62 artifact identity. The states
run has 56 actual command responses, 54 original/framebuffer pairs with both
sets of report hashes verified, 22 reviewed scene/control originals, 3095
completed native frames, 577 links, three activation/retirement pairs and no
native proof failure. Its red damage, invisible/spectator and outline/interior
observations are bounded by the saved review; static movement pairs do not prove
a continuous trajectory. Owned unit is inactive/dead with MainPID 0; recorded
harness/game/Xvfb PIDs and X90 socket/lock are absent.

[`source-v62-checkpoint/manifest.json`](reconciliation-assist-20261128/prepared-audit/pack-body-repair/stage24/source-v62-checkpoint/manifest.json)
now binds 431 private source/donor/build inputs to a durable source archive. Its
strict offline `--rerun-tasks` build log records all 11 relevant tasks executed
successfully; rebuilt main and geometry-agent JAR SHA-256 values exactly match
the immutable v62 package manifest. This establishes private candidate source
and artifact provenance. It does not turn that candidate into the original
publisher binary or certify another stack. The earlier README's prospective
v57-v62 correlation action is complete for the unchanged world paths; retain
v57/v45 captures under their own artifact IDs with their recorded limits.

Next: determine which Forge26.2 installed-disabled, no-loader, package and
conditional performance claims are already covered by exact hash-bound evidence;
run only remaining affected checks. The publisher Oculus and OptiFine K2 exact
stacks, Forge26.1.2, and NeoForge1.20.2 remain open. The authoritative matrix
still records 18/21 runtime rows, 42/60 stack checks and 94/110 historical
configurations complete. `/tmp` loss alone does not invalidate accepted evidence.

Assist continuation after disabled/performance scope audit (2026-12-03):
Branch remains `codex/recovery-checkpoint-20261010`, checkout
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
Existing dirty work is preserved; current status snapshot is
`/tmp/ut-assist-status-current.txt`. Assist owns no runtime or source changes.
Full requested scope remains 16 artifacts / 21 runtimes / 60 stacks / 110
original configurations; no accepted rows were reopened by this audit.
`acceptance-analysis/v62-disabled-scope-review.json` retains the unchanged a7c6
no-loader baseline and distinguishes prior publisher/Iris/OptiFine disabled
records from the private v62 cold-start gap. Main owns disabled-v1 on its
isolated display; launcher metadata/checksum errors before game entry are not
mod compatibility evidence. Independent correlation and visual review remain
pending actual game execution.
`acceptance-analysis/v62-performance-evidence-gapmap.json` now explicitly
supersedes renderer-only applicability reasoning: v62 proof records additional
fullscreen and shadow work, while the exact companion has no identified outline
fallback. No paired Forge26.2 raw timings were located. Any OFF/ON comparison
must be labeled total integration cost, not isolated glow cost or a zero-regression
requirement. Next assist actions: verify newly saved v62 source/build binding,
correlate main's disabled run when evidence exists, and relay read-only launcher
diagnosis. Original publisher stacks and other unfinished runtime families stay
open; this is not whole-matrix completion.

Assist follow-up: `acceptance-analysis/v62-source-provenance-followup.json`
independently verifies all 431 declared archive members and matching later
rebuilt immutable v62 JARs. The UP-TO-DATE and executed rerun logs are later
verification, not recovered original invocation logs; retained source provenance
is established without relabeling them. Disabled-v1 instead ended before game
entry: `v62-disabled-v1-independent-correlation.json` records malformed JVM
agent argument, zero commands/scene captures/proof, cancellation and absent
owned PIDs/unit/display. No disabled-renderer result follows from missing
activation before the game starts. Main was informed of the argument defect and
separate refreshed-metadata checksum findings; main owns the corrected attempt.

Owner Forge26.2 v62 installed-disabled continuation (2026-12-03):
The first private disabled attempt failed before Minecraft loaded because its
generated JVM argument lost the `-javaagent:<v62 jar>=` prefix. The launcher
error, three isolated Xvfb screenshots and exact cleanup are retained in
[`native-runtime-v62-disabled-v1/attempt-diagnosis.json`](reconciliation-assist-20261128/native-runtime-v62-disabled-v1/attempt-diagnosis.json).
Missing temporary Prism metadata/libraries were re-resolved; the retry retained
the same pinned runtime, mod, private v62 main+agent and companion hashes.
This is an example of reconstructing a temporary input rather than replaying
accepted unrelated rows.

The corrected cold installed-disabled run
[`native-runtime-v62-disabled-v2/report.json`](reconciliation-assist-20261128/native-runtime-v62-disabled-v2/report.json)
completed all 121 native commands and 42 original/framebuffer capture pairs.
All 84 report-linked capture hashes match; 12 explicit report samples and
446 raw shader-state probes were false, with no shader compile/backend error
or black-entity verdict. Reviewed originals
include Ghost/Wraith scenes, damage/invisible/spectator/outline controls, block
states, armor, inventory, stationary projectiles and populated Infuser inputs.
The Wraith's transparent torso in the shader-off native path remains the known
baseline appearance; static movement pairs do not prove continuous motion.
The game saved and exited cleanly. The exact owned harness1199535, Xvfb1199602,
Prism1199649 and game1200013 PIDs are absent; the unit is inactive/dead with
MainPID0 and X90 socket/lock gone. The private launcher alone required SIGKILL
after game exit, which remains recorded. This passes the **private v62 cold
disabled check**, not the original publisher configuration. The existing
no-loader baseline keeps its original hash-bound identity.

The remaining Forge26.2 plan is scoped: retain earlier unchanged world captures
under their own v45/v57 artifact IDs; compare frame time in a repeatable scene
before/after the actual added adapter passes as required by
`SHADER_SUPPORT_2.3.2.md`, without inventing a numerical zero-regression limit;
qualify package integration and each exact publisher Oculus/OptiFine K2 stack.
Forge26.1.2 and NeoForge1.20.2 remain separate open runtime rows. Full counts
stay 18/21 runtime rows, 42/60 exact stacks, 94/110 historical configurations.

Assist v62 cold-disabled-v2 final reconciliation (2026-12-03):
`acceptance-analysis/v62-disabled-v2-independent-correlation.json` verifies
persisted OFF before launch,446 actual inactive shader probes,121 ordered server
command responses and35 scene captures bound to tokens/PIDs/hashes.
`v62-disabled-v2-visual-review.json` records individual review of all35 originals:
both entities readable in six scenes, native transparent-torso Wraith retained,
red damage, normal invisible absent, faint dark/white spectator, outlined colored
facial interiors, and seven block/armor/inventory/projectile/infuser surfaces.
Static pairs and surfaces retain their motion/glint/recipe limits. Five intervals
have bracketing rather than in-interval state probes. Native infuser slots36/37
are correct; probe is8682ms after GUI capture end, while pixels independently
confirm populated inputs. Save/title/clean game exit verified; forced PID1199649
was Prism, not game1200013. Unit inactive/dead0success, all recorded harness,
Xvfb, Prism and game PIDs absent, X90 socket/lock gone at root verification.
`v62-disabled-v2-runtime-identity-review.json` verifies all109 actual classpath
JAR hashes match retained accepted Comp/BSL profiles; refreshed metadata alone
is not dependency drift. `v62-native-timing-observer-composition-review.json`
finds no overlap between the observer target and immutable v62's81 geometry
targets; combined runtime still requires actual execution if used. Measurements
are whole-frame wall intervals, not isolated GPU/pass cost. Assist owns no runtime.
Main has final reports and owns remaining performance/package/exact-publisher
and other-runtime work. Full scope and prior accepted evidence remain intact.

Assist private v62 timing baseline (2026-12-03): disabled-frame-v1 now has
`acceptance-analysis/v62-disabled-frame-v1-independent-timing.json`, independent
correlation and visual-review reports. Three unique raw trials each contain1800
positive native frame intervals; medians0.833401/0.849546/0.832146ms and
p95s1.208661/1.272892/1.165542ms. Final COMPLETE response matches third raw trial;
older responses were overwritten, not retrospectively recovered. Native65.1.2
bytecode confirms maxFps260 skips the native limiter; VSync false retained.
Whole-frame wall intervals are not GPU-only or per-pass costs.185 shader probes
remain inactive,21 actual command feedback responses, exact source/artifact and
scene hash verified. Raw files precede logged kill/pause but lack embedded wall
timestamps; no exact capture/sample-overlap claim. Game save/exit clean; forced
Prism1213054 distinct from game1213356. Old harness1212976/Xvfb1213004/Prism/game
absent and unitinactive/dead0success. X90 was reused subsequently by Neo1202 and
then Comp timing runs, not an old-run leak. Main owns Comp571-frame-v1; assist
helpers are auditing raw timings and state correlation, root will review pixels.
No active-pack comparison or full-matrix closure follows from disabled baseline.

Assist Comp571-frame-v1 failure reconciliation (2026-12-03): independent timing,
correlation and visual-review reports are final in acceptance-analysis. The
indoor Wraith image is readable and hash-bound;20 actual command feedback
responses match. Timing request279d055437dd456f989175857218ae49 failed with
Native frame sample timeout after180.0395s;1101 completed proof frames occurred
within those metadata bounds.194 links/1220 begun/1219 completed overall, no
recorded shader failure, zero complete1800 arrays, no valid active median/ratio.
At approximately6fps the observer180s and reader185s bounds are insufficient;
main owns duration-only repair preserving count/token/positive checks and a
suitable enclosing budget. Existing disabled data may carry forward only under
verified unchanged sampling semantics. Forced PID1224153 was the game, not
Prism; no clean exit claimed. All original harness/Xvfb/Prism/game PIDs absent,
unitfailedPID0; X90 later reuse by another owned scope is not an old-run leak.
`v62-performance-instrumentation-scope-review.json` identifies synchronized
active-frame aggregation, serialization and append writes versus disabled
header-only output. Cost remains unmeasured; do not attribute slow rendering
solely to logging or call an instrumented comparison no-proof production cost.
Omitting proofPath before startup is an existing no-proof option. Main has these
findings; assist reviewing private timing harness-v4 and observer changes without
source/build/runtime actions. Full original matrix remains open.

Assist timing repair verification: `v62-timing-duration-repair-review.json`
verifies reader185→605s and observer180→600s only. Reversing the single class
constant restores original bytes; other107 ZIP entries identical.1800-count,
token and positive-sample checks remain unchanged. Main selected paired no-proof
commands and a fresh disabled control; old instrumented baseline is historical,
not relabeled. Both new commands omit proofPath. RuntimeMaxSec2100 includes
admission waiting (up to1800); main was notified to account for actual remaining
budget. --timeout1600 controls startup/world entry, not total sampling duration.
Main owns queued v2 no-proof runs and resource admission; assist owns no runtime.

Assist no-proof disabled timing reconciliation (2026-12-03): final reports
`v62-disabled-frame-v2-noproof-independent-timing.json`,
`v62-disabled-frame-v2-noproof-independent-correlation.json` and
`v62-disabled-frame-v2-noproof-visual-review.json` in acceptance-analysis verify
three 1800-positive-sample trials, unique tokens, OFF configuration, 228 inactive
readbacks, 21 command responses and exact capture/sample identities. Medians:
0.890691 / 0.831796 / 0.833871 ms; p95: 1.354222 / 1.191022 / 1.194862 ms.
Game exited cleanly; forced cleanup affected Prism only. Original harness,
Xvfb, Prism and game PIDs are absent; subsequent X90 belonged to another owned
NeoForge run. No proof file was expected or continuous proof claimed. This is
the fresh baseline for the matched active no-proof run, not a matrix completion.
Branch/worktree/HEAD remain codex/recovery-checkpoint-20261010,
/home/braydon/Useful-Tools, 64e24b9e01a4ac5f496a7a5feee63d03339b07ed;
existing dirty work preserved (status snapshot /tmp/ut-assist-status-current.txt).
Main now owns active Comp v2 no-proof timing; assist next audits raw timings,
scene/configuration correlation and cleanup. Full 16-artifact/21-runtime/
60-stack/110-configuration scope and prior accepted rows remain unchanged.

Assist current-matrix audit (2026-12-03):
`acceptance-analysis/current-matrix-reconciliation-20261203.json` independently
confirms 16 source roots, 18/21 complete runtimes, 42/60 stack checks and 94/110
historical configurations. No new private diagnostic promoted an original row.
Open runtime families remain NeoForge1.20.2, Forge26.1.2 and Forge26.2. Accepted
scoped supersessions remain accepted; obsolete v57/state/surface waiting notes
are superseded by v62 reviews. The report's precision correction distinguishes
K1 full-guarded v15 exact Complementary5.7.1 from separate private Iris5.9.3;
K1 evidence is preserved under its tested identity (report SHA cc5e8d16c0eb1397f39135bc22fdcf7ebb3a797b8d3d54aea13d913db2e62e71).
Active Comp v2 no-proof first trial has 1800 positive samples, median155.189321ms,
p95172.450083ms, summed283.551s. It is partial1/3; final timing comparison and
cleanup remain pending. Slow frames persist without proof file logging, but
this observation does not isolate cause. Main owns unit
ut-forge262-native-v62-comp571-frame-v2-noproof.service; assist is read-only
with respect to runtime and source. Next action: verify remaining raw arrays,
final state/capture correlation and owned cleanup before reporting comparison.

### NeoForge 1.20.2 publisher-shim and persistence diagnosis — 2026-12-03

The NeoForge 1.20.2 row and all eight exact stack checks remain incomplete.
The earlier dynamic-lighting-only completion claim missed this shader matrix
and is retracted. The published OptifiNeoforge shim generator produced 36
Forge-named classes for the retained remapped payload; a privately assembled
diagnostic crossed the prior missing-interface failure but reached a native
`Util` VerifyError. Retaining the documented native `Util` family progressed
to world loading, where the integrated server failed on a Forge-typed
`BlockEntity.getCapabilities` descriptor. These were failed runs, not shader
compatibility passes.

A one-class private diagnostic corrected the descriptor to the pinned
NeoForge provider and reached world scenes, but its OFF transition failed.
Inspection also found that both that candidate and the prior real-alias v8/v10
candidate used `ForgeData` where pinned NeoForge uses `NeoForgeData` for
block-entity custom persistent data. The independently prepared data-key
correction is not yet qualified. In the shim candidate, an in-game probe
wrote and read `NeoForgeData.ut_probe = 73417`, but `save-all flush` was
rejected in singleplayer; this did not prove disk persistence. A follow-up
normal-save probe timed out waiting for another live client admission and
created no profile. Its source, exact candidate hashes, command, and failed
run records are preserved in
`/home/braydon/.local/state/useful-tools-runs/neoforge1202-publisher-shim-audit-20261203/provenance.json`.
The earlier v8/v10 captures retain their bounded pixel observations; they do
not establish unaffected persistence.

The publisher-generated `ModelDataManager.getAt` stub returns null and discards
native model data; the patched chunk compile path stores its result and can
dereference it. This is a concrete unresolved semantic gap, not a reason to
substitute an empty result. Next: when admission is available, run the saved
normal-save NBT probe and inspect the retained chunk; then validate the real
alias candidate, preserve actual NeoForge capability/model-data and render
bounds semantics, resolve the exact publisher stack and all original visual,
lifecycle and performance rows. No shader-stack acceptance is promoted.

Owner v62 private frame comparison (2026-12-03): The first active
Complementary5.7.1 timing attempt ended as an observer-duration failure:
1,800 frames could not complete within the observer's fixed 180 seconds while
native rendering progressed. Its failed report and partial evidence remain
saved; it is not a shader failure or a timing result. The bounded replacement
[`native-frame-observer-extended-v2/manifest.json`](reconciliation-assist-20261128/acceptance-analysis/native-frame-observer-extended-v2/manifest.json)
changes only the observer's Java deadline from 180 to 600 seconds, with all
other 107 JAR entries byte-identical. Frozen harness v4 changes only its reader
wait from 185 to 605 seconds. The request count, tokens, positivity and exact
sample checks remain 1,800 per trial.

The matched no-proof disabled and active runs used the same pinned Forge65.1.2,
Java25, v62 main+geometry agent, mod/companion, copied world, indoor Wraith,
VirtualGL egl0, 1280×720 Xvfb, null audio, CPUQuota200%, and native observer.
Both saved three unique, hash-checked 1,800-frame raw trials, verified shader
state, visually checked indoor Wraith and exited the game cleanly. The
[comparison](reconciliation-assist-20261128/acceptance-analysis/v62-comp571-noproof-frame-comparison.json)
records median-of-repeat-medians **0.833871 ms disabled** and **154.2151155 ms
Complementary active** (difference 153.3812445 ms, ratio 184.94). These are
whole-frame wall intervals under a constrained client; they include pack and
adapter processing and cannot isolate an optional emissive mask, a shadow pass
or GPU duration. The active unit showed cumulative CPU-quota throttling, whose
trial-specific share is unknown. There is no original numerical zero-regression
threshold. This records the comparison, not a production performance pass or
an exact publisher-stack pass. Diagnose the large active cost with scoped
CPU/GPU/adapter evidence before any release verdict; BSL timing remains
separate if required. The prior proof-enabled disabled run remains historical,
not mixed into the new pair. Our final timing units and recorded client/Xvfb
processes ended; an independently owned NeoForge test later reused X90.

The authoritative matrix remains 18/21 runtime rows, 42/60 exact stack checks
and 94/110 historical configurations. Lost `/tmp` inputs alone do not trigger
retesting of accepted hash-bound rows.

Assist completed Comp v2 no-proof timing review: all three raw trials contain
1800 positive samples with unique request tokens; final COMPLETE matches the third raw trial.
`v62-comp571-frame-v2-noproof-independent-timing.json` records medians
155.189321 / 154.2151155 / 152.8652265 ms and p95
172.450083 / 167.369783 / 165.288584 ms. Matched disabled medians remain
0.890691 / 0.831796 / 0.833871 ms. 1749 sampled state observations were active
from scene image through final raw save, maximum gap513ms; this is sampled
readback, not continuous pipeline proof. First window includes sampler warning/
link activity. These are whole-integration timings, not isolated GPU or pass
costs; no invented numerical pass threshold applied. Slow frames persist with
proofPath absent. Runtime CPU cap remains200%, memory cap6GiB; cumulative
throttling counters include startup/all threads and do not isolate causality.
Root final visual review matches the final report capture hash. Report says
captures_complete and clean_client_exit; recorded harness1264615, Xvfb1264641,
Prism1264686 and game1265006 are absent; unit inactive/dead, MainPID0, success.
Current X90 PID1280261 belongs to Neo v8scope, not a leaked run. Independent
command/state/forced-PID correlation is completing separately. Main received
all statistics; next preserve this exact private scope while completing distinct
BSL/performance/package and remaining original target/configuration requirements.
No aggregate matrix row was promoted by this assist record.

Final Comp no-proof correlation now saved as
`v62-comp571-frame-v2-noproof-independent-correlation.json`: exact inputs,
configON Comp5.7.1, actual no-proof argv,21 command feedbacks and scene hash
verified. State sequence58false→1803true→85false at shutdown; all three raw
save times lie within sampled active interval, without exact per-frame boundary
claim. Forced PID1264686 was journal-verified Prism; game exited cleanly.
All four original PIDs and owned unit released. The comparison evidence is
fully reconciled for this private configuration; original matrix scope remains.

Assist distribution audit from existing no-proof arrays:
`acceptance-analysis/v62-noproof-timing-distribution-review.json` verifies all
5400 active samples exceed100ms and all18 sequential300-sample block medians
span151.29–157.25ms; all5400 disabled samples are below6ms. Slow intervals are
widespread, not just a handful of link/warmup outliers. No samples were discarded
and no threshold acceptance gate or cause attribution was introduced.
`v62-active-cost-source-audit.json` identifies recurring GL resource validation,
fullscreen, shadow and depth-copy work from exact v62 sources. Its operation
counts come from older proof-on frame-v1, not current no-proof measurements.
Current no-proof mode performs no proof Engine aggregation/JSON/APPEND; lightweight
hook paths remain. Cached links contradict universal per-draw recompilation in
the inspected historical segment. Source frequency is not measured cost.
Main is researching current published Forge26.2 loaders; assist avoids duplicate
research and source/runtime changes. Accepted matrix counts remain unchanged.

Assist published OptiForge1.4.0/K2pre1 diagnostic reconciliation:
v1 failed before client setup because filename-based disabled validation did
not recognize OptiForge; journal retained in independent correlation. Private
admission harness adds only optiforge to recognized names, preserving disabled
and baseline checks. v2 on pinnedForge65.1.2 reached native indoor Wraith scene,
whose new capture root reviewed and hash-matched finalreport. This does NOT
prove installedOptiFine: actual payload directory retained only exact inputJAR,
no diagnose/cache and no OptiForge/OptiFine records in inspected launcher/latest
logs. See `optiforge140-k2pre1-v2-actual-payload-cache-identity.json` and
`forge262-optiforge140-k2pre1-disabled-admission-v2-visual-review.json`.
The publisher bytecode audit records cache v12-<payloadSHA16>-<baseSHA8> and
mods/OptiForge-1.4.0-classes.jar staging; replacement second-launch warning is
conditional, not an arbitrary repeat requirement. Final mods cleanup prevents
absence alone from proving a stagedJAR never existed. Main owns v3 targeted
retry with explicit optiforge.mc/forge/optifine selectors; helpers inspect
actual load/skip conditions read-only. No publisher acceptance promoted.
Branch/worktree/HEAD unchanged, dirty work preserved; full21-runtime/60-stack/
110-config scope remains. Next review v3 actualstage/load and scene/cleanup,
then continue remaining exact rows without replacing them with private results.

### NeoForge 1.20.2 private lifecycle continuation — 2026-12-03

The custom-data key correction was checked against the pinned native class:
normalized `load` and `saveAdditional` disassembly matches the native methods,
while the earlier alias candidate fails that comparison. In a separate
private shim diagnostic, acknowledged in-game data commands wrote/read
`NeoForgeData.ut_probe = 73417`; after clean save, the copied Anvil region
contained that value. A reconstructed fixture using that region then reopened
under the corrected real-alias candidate and read the marker before modifying
the scene; its subsequent clean save retained the marker. These are scoped
custom-data observations, not attached-capability or original-publisher passes.

A bounded class-hierarchy audit found two old-name `PartEntity.m_19879_()I`
references in the real-alias candidate, while pinned NeoForge inherits
`getId()`. A private two-call correction plus two native multipart reflection
lookups produced a client part-map sequence 0 → 8 → 0 for a native dragon
spawn/removal with acknowledged commands and clean exit. Follow-up disassembly
showed the candidate also omitted native join/removal lifecycle calls and
`EntityLeaveLevelEvent`. A separate private composition restored pinned native
tracking and join bodies while retaining OptiFine's extra removal notification.
The resulting [isolated lifecycle run](stack-revisit/1.20.2-neoforge-publisher-alias-lifecycle-v11/report.json)
observed 0 → 8 → 0 parts, added-state true → false and one client-side native
leave event, with clean exit. This does not verify join cancellation or the
OptiFine notification itself. The static auditor's initial four alleged
game-method misses were false positives from donor indexing; the corrected
scan and its scope are retained in the provenance below.

A log inventory recorded 58 distinct missing Forge-named Reflector targets
in the private run. Some have corresponding NeoForge class names, but existence
alone does not establish matching method signatures or semantics. In
particular, Forge's reflected event-bus path expects a boolean result whereas
the pinned NeoForge `IEventBus.post` returns the event; do not blanket-map the
names. The tested candidate remains private; public compatibility, other
reflection and lifecycle paths, attached capabilities, exact publishers, the
full scenes and conditional performance remain open. Exact artifacts, commands,
source hashes, failed attempts, raw tests, isolation and limitations are in
`/home/braydon/.local/state/useful-tools-runs/neoforge1202-publisher-shim-audit-20261203/provenance.json`.
No original matrix row is promoted.

### Assist reconciliation: OptiForge exact-payload admission (2026-12-03)

Continued branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
Existing dirty state is preserved (27 tracked dirty files; current path inventory
in `/tmp/ut-assist-status-current.txt`). Full scope remains 16 artifacts,
21 runtimes, 60 stacks and 110 original configurations; accepted aggregate
18/21, 42/60 and 94/110 is unchanged by these admission diagnostics.

Published OptiForge1.4.0 with exact K2pre1 and pinned Forge65.1.2 did execute
OptiFine in v5 after explicitly selecting the exact vanilla base. Its sole
background worker waited in CustomItems.registerIcons while model-sprite
collection also required the preparation executor. v5 was cancelled before
scene commands; the game required SIGKILL and all owned PIDs were verified gone.
The source/dump audit supports worker starvation, without claiming a monitor
deadlock or broad payload incompatibility. v6 bypassed this wait with
ofCustomItems:false: 21 acknowledged commands, 130 inactive shader probes,
hash-matched indoor Wraith capture visually reviewed, clean game exit; forced
cleanup applied only to Prism. This is conditional-profile evidence.

v7 instead retains ofCustomItems:true and uses exactly one effective
ActiveProcessorCount=3 option. Actual logs now show Worker-Main-1 collecting
model sprites, Worker-Main-2 registering sprites and all 13 atlases created.
All 1,323 v6/v7 cache-file hashes match. The actual live generated classes JAR
was hashed as 5055b0b395d53a0552f586088d632ba7d82efd17f07868e5b7fb62e18ec2b0d7
and preserved by the main owner. Startup wait resolution does not establish
full scene or lifecycle acceptance. Next action: independently review v7 final
scene/state/cleanup, then owner proceeds with uncovered original requirements.

Evidence: `reconciliation-assist-20261128/acceptance-analysis/` files
`optiforge140-v5-model-sprite-wait-review.json`,
`optiforge140-k2pre1-v6-actual-payload-cache-identity.json`,
`optiforge140-k2pre1-v7-actual-payload-cache-identity.json`,
`forge262-optiforge140-k2pre1-disabled-admission-v6-independent-correlation.json`
and `forge262-optiforge140-k2pre1-disabled-admission-v6-visual-review.json`.
Main task owns v7 runtime; assist owns no clients, displays or audio resources.

V7 final follow-up: 21 command confirmations (including idempotent #15),
165 inactive probes and the fresh indoor image were independently correlated.
Root visual review matched the saved capture hash. Clean game exit was verified;
forced cleanup concerned Prism PID1336474, not game PID1336784. All four owned
PIDs are absent and the service is inactive/dead with status0. X90 has since
been allocated by the main owner to the BSL10.1.1 active diagnostic. V7 closes
this default-CustomItems disabled indoor admission only. Reports are
`forge262-optiforge140-k2pre1-disabled-admission-v7-independent-correlation.json`
and `forge262-optiforge140-k2pre1-disabled-admission-v7-visual-review.json` in
the acceptance-analysis directory above. Active BSL10.1.1 is a distinct exact
pack from the original K2pre1 BSL10.1.2 row; no original row is promoted here.

### Published-bridge active admission: exact K2 pre1 loading guard

The BSL10.1.1 admission reached original OptiFine code but logged no loaded
shader pack. Its cached Shaders.class is byte-identical to the official K2pre1
payload entry (SHA256 5cbcf4fa414780a8e15a02a6f54433b5e1013097ebc59ee33b5b0fde06eeca0f).
Independent full-method inspection confirms loadShaderPack sets its local
disable flag unconditionally at bytecodes154–155, then skips getShaderPack
and installs ShaderPackNone. Both ordinary configuration loading and
setShaderPack call this method. This corroborates the retained November28
assessment on the newly tested published OptiForge bridge; it is not a new
BSL compilation defect or a bridge-injected change. Ordinary repeated pack
selection cannot bypass this exact code. Arbitrary external patching was not
assessed by this finding. The current active-row attempt remains unverified;
no original requirement is relabeled passed or not applicable.

See `reconciliation-assist-20261128/acceptance-analysis/optiforge140-k2pre1-bsl1011-active-admission-review.json`
(SHA541710a635e220233cbb91e79a34b3d948c0fd243262a1a1a4acdb11924c27ef)
for exact disassemblies, class identities, alternate-entry checks and prior
evidence. Main owner was notified and controls runtime cleanup/next launch.
The retained later pre5 payload removes this guard, but a later-preview
diagnostic cannot satisfy the original exact-pre1 row.

Pre1 BSL10.1.1 admission final: cancelled by SIGTERM, zero harness scene
commands and no required indoor capture or shader-active readback. The report
retains clean_client_exit=false despite no SIGKILL being needed. Independent
cleanup inspection found all four owned PIDs1342499/1342524/1342571/1342890
absent and the unit terminal with MainPID0. Input/capture hashes match. See
`forge262-optiforge140-k2pre1-bsl1011-active-v1-independent-correlation.json`
in acceptance-analysis. The main owner has started a separate official-pre5
plus published-OptiForge1.4.0 diagnostic with exact BSL10.1.2 on Forge65.1.2;
that preview cannot replace the original exact-pre1 acceptance row.

### Later-preview BSL10.1.2 admission: verified scoped result

Official K2pre5, published OptiForge1.4.0 and exact BSL10.1.2 on pinned
Forge65.1.2 completed the indoor Wraith diagnostic. All input/capture hashes
matched, 21 ordered server command confirmations were present, and all118
probes were shader-active. The native capture interval was bracketed by active
probes208ms before and2ms after (none inside); its framebuffer interval contains
one active probe. Root inspected the new image and found readable face, arms,
torso and lower body in the correct chamber, with a nonblack frame. Twenty-seven
shader programs loaded and no shader compile errors were recorded. This is a
single-scene alternate-preview result, not original pre1 or full-stack acceptance.

All three predicted reflection arity mismatches reproduced and deactivated
the affected hooks: atlas8vs7, framepass3vs4 and nameplate2vs3. The published
bridge's separate name-tag-event bypass does not repair these observed calls.
The successful image does not establish that all affected integration behavior
works or that these warnings explain any earlier black frame.

Clean game exit was verified. Forced cleanup affected Prism1349330 only. All
four owned PIDs were absent, service inactive/dead status0, and X90 socket/lock
absent. Assist owns no runtime. Evidence in acceptance-analysis:
`forge262-optiforge140-k2pre5-bsl1012-active-v1-visual-review.json`,
`forge262-optiforge140-k2pre5-bsl1012-active-v1-independent-correlation.json`,
`optiforge140-pre5-bsl1012-log-review.json`,
`optiforge140-k2pre5-bsl1012-active-v1-actual-payload-cache-identity.json`,
`optiforge140-pre1-pre5-forge6512-reflector-review.json`, and
`optiforge140-published-reflector-adapter-advisory.json`. Next action belongs
to the main owner: use this distinct diagnostic result to address uncovered
original requirements without promoting or replacing exact-pre1 rows.

Later-preview Complementary5.7.1 admission also completed: exact pack
24a20634a7832d422d3cd5023be16829f26840e25c69404dd418306ea79f63f0,
21 ordered confirmed commands and all121 probes active. Native scene capture
was hash-matched and bracketed by active readbacks84ms before/132ms after
(no point inside); framebuffer interval contains one active probe. Root
visually inspected readable intended active full-body Wraith in the chamber,
nonblack;28 shader programs loaded with no compile-error patterns recorded.
The same three Forge reflection mismatches remain documented. Clean game exit
verified; forced cleanup affected Prism1356752 only, all four PIDs absent,
unit inactive/dead0 and X90 lock/socket absent.

Evidence: acceptance-analysis files
`forge262-optiforge140-k2pre5-comp571-active-v1-visual-review.json`,
`forge262-optiforge140-k2pre5-comp571-active-v1-independent-correlation.json`,
`optiforge140-k2pre5-comp571-active-v1-actual-payload-cache-identity.json`, and
`optiforge140-pre5-comp571-log-review.json`. Both later-preview admissions
remain single-scene diagnostics. Original exact-pre1 requirements, other
scenes/states/surfaces/toggles/performance and broader matrix remain open;
no original row or aggregate count is promoted by this assist record.

Owner continuation, pinned Forge 26.2 publisher bridge (2026-12-03): The [scoped run ledger](research/forge262-optiforge-v140-publisher-diagnostics-20261203.json) records the published OptiForge 1.4.0 bridge, exact official OptiFine K2 pre1 payload, and pinned Forge 65.1.2. Initial launches reached the client without preparing OptiFine; passing the exact vanilla client JAR to OptiForge produced generated classes and actual `net.optifine` runtime logs. The two-processor test profile then stalled in `CustomItems.registerIcons` during resource reload. An isolated `ofCustomItems:false` diagnostic bypassed that wait, and a later default-setting run with three active processors completed the reload, acknowledged 21/21 native commands, captured the indoor Wraith, verified shader-off state, and exited cleanly. This is a narrow publisher-path disabled control, not full stack closure. The generated classes and cache identities were retained before cleanup.

The exact K2 pre1 `Shaders.loadShaderPack` class contains an unconditional disable branch, identical in the official JAR and OptiForge's generated classes. Selecting BSL 10.1.1 in a separate diagnostic still produced `No shaderpack loaded` and inactive probes; the run was stopped after preserving the failure and cleaning owned processes. The original exact BSL 10.1.2 active row therefore remains open. Official K2 pre5 is a separate later-preview diagnostic: with the same published bridge and pinned Forge, both exact BSL 10.1.2 and Complementary 5.7.1 loaded, reached active indoor Wraith captures with their intended full-body shader texture, acknowledged 21/21 commands, had no recorded shader compile/backend errors, and exited cleanly. Each is a single-scene alternate-preview result. Known reflected Forge API arity mismatches persist; neither run verifies the required outline, weather, states, surfaces, toggle, performance, or original K2 pre1 configuration. No matrix row was promoted.

The plan continues with the original 16 artifact targets, 21 runtime rows, 60 exact stacks and 110 historical configurations. The authoritative counts remain **18/21 runtimes, 42/60 exact stacks and 94/110 historical configurations**. Continue the open Forge 26.2, Forge 26.1.2 and NeoForge 1.20.2 requirements and any remaining historical rows. Retain hash-bound accepted evidence; a cleared `/tmp` input is reconstructed and checked by identity, and only changed relevant inputs, unverifiable claims, or uncovered scenarios require a fresh test. All owned OptiForge diagnostic clients, virtual displays and services above were stopped; no shared client or display was touched.

Assist cross-target reconciliation follow-up (2026-12-03): the new Forge26.2
publisher ledger's eight report hashes, command counts, statuses and isolation
fields match retained evidence; see acceptance-analysis/forge262-optiforge-v140-ledger-independent-review.json.
Forge26.1.2 newer v15 image reviews supersede older unreviewed-image next steps;
performance evidence covers the tested incremental damage fallback, without
asserting total final-outline cost or a zero-regression gate. See
acceptance-analysis/forge2612-current-gapmap-delta-20261203.json. The new
published26.1.2 OptiForge JAR differs from its26.2 counterpart only in
optiforge/target-mc.txt (57 entries each); static bridge implementation analysis
may carry forward, target-native behavior may not. Exact comparison:
acceptance-analysis/optiforge140-2612-262-publisher-byte-comparison.json.

NeoForge1.20.2 v8–v11 report/artifact hashes verify scoped custom-data save/reload
and multipart lifecycle observations. A nested offline/awaiting provenance
status is stale relative to v11 runtime_diagnostics; do not restart those
completed scoped checks because of that older note. Join cancellation, executed
OptiFine notification, attached capabilities and specific remaining reflector
signatures still require evidence. See
acceptance-analysis/neoforge1202-shim-lifecycle-gapmap-delta-20261203.json
under reconciliation-assist-20261128. No acceptance row or aggregate changed.
Main owner now runs exact K1pre2/pinned Forge64.0.8 published-bridge disabled
admission; assist owns no runtime and audits its evidence read-only.

Forge26.1.2 published-bridge exact K1pre2 disabled admission completed on
pinned Forge64.0.8 with CPU3/default CustomItems. Actual payload/cache and
generated classes identities were retained;566 patched/759 own classes.
All input/capture hashes matched,21 ordered command confirmations and114
inactive probes; native and framebuffer capture intervals each contain one
inactive readback. Root inspected the intended transparent-torso, readable
face/arms indoor Wraith. Clean game exit verified; forced cleanup concerned
Prism1366133 only; all four old PIDs gone, unit inactive/dead0. X90 subsequently
belongs to the main owner's separate BSL10.1.2 active admission.

The initial filtered log summary missed one atlas reflection mismatch due to
truncation; corrected full review retains8 supplied versus7 expected and hook
deactivation. No framepass/nameplate mismatch was observed in this run.
Exact K1pre2 loadShaderPack has AA/Fabulous guards but no K2pre1-style
unconditional disable. Evidence under reconciliation-assist-20261128/acceptance-analysis:
`forge2612-optiforge140-k1pre2-disabled-v1-actual-payload-cache-identity.json`,
`forge2612-optiforge140-k1pre2-disabled-admission-v1-independent-correlation.json`,
`forge2612-optiforge140-k1pre2-disabled-admission-v1-visual-review.json`, and
`forge2612-optiforge140-k1pre2-disabled-log-review.json`. This single indoor
installed-disabled result does not close the original full stack or replace
private v15/v16 evidence. No acceptance counts changed.

Exact K1pre2/published OptiForge1.4.0/pinned Forge64.0.8 BSL10.1.2
active indoor admission completed: all inputs and captures hash-matched,21
ordered confirmations,87 active probes; native and framebuffer intervals each
contain two active points. Root reviewed readable intended full-body Wraith
in a nonblack chamber.26 world0 programs loaded; pack warnings and atlas
reflection mismatch remain documented. Clean game exit verified; forced
cleanup applied to Prism1372053 only, all four old PIDs absent, unit inactive
status0. X90 transferred by normal subsequent allocation to main's Comp run.
See acceptance-analysis files with prefix
`forge2612-optiforge140-k1pre2-bsl1012-active-v1-` (identity, visual and
independent-correlation), plus `forge2612-optiforge140-k1pre2-bsl1012-active-log-review.json`.

Read-only atlas mapping advisory: extra eighth OptiFine argument is mip level,
which Forge64.0.8 already derives from SpriteContents. Removing only that
argument matches the native signature; returned-sprite atlas binding and
initialization still need preservation because the nonnull return bypasses
OptiFine's later setup path. Existing private bridge has an explicit atlas
binding precedent. No repair or test was performed by assist. Exact source
evidence: `forge2612-k1pre2-atlas-native-mapping-review.json` in
reconciliation-assist-20261128/acceptance-analysis. No full stack promotion.

Exact K1pre2/published bridge Complementary5.7.1 indoor admission also
completed on Forge64.0.8:21 ordered command confirmations,115 active probes,
hash-matched native/framebuffer captures each containing one active point.
Root reviewed the intended readable full-body Wraith and nonblack scene.
Clean game exit verified; forced cleanup applied only to Prism1377681.
Harness1377608/Xvfb1377634/Prism1377681/game1378041 are absent; service
inactive/dead0 and X90 lock/socket absent. See acceptance-analysis files
`forge2612-optiforge140-k1pre2-comp571-active-v1-actual-payload-cache-identity.json`,
`forge2612-optiforge140-k1pre2-comp571-active-v1-independent-correlation.json`,
and `forge2612-optiforge140-k1pre2-comp571-active-v1-visual-review.json` under
reconciliation-assist-20261128. Single-scene evidence only; no full-stack or
aggregate acceptance promotion. Assist owns no runtime.

Broader exact K1pre2/BSL10.1.2 published-bridge full-v2 reached30 behavioral
captures and79 ordered command confirmations, then failed to locate a visible
Shaders menu button. This is an automation recognition failure. Root reviewed
and hash-matched all30 originals:12 core scenes,16 entity state/control views
and2 active sheep-outline views. Entities remain readable, damage tint is
visible, ordinary invisibility removes the entity, spectator views are faint
and translucent, and outline edges preserve colored interiors. Movement
stills do not prove continuous animation. All338 probes were active; capture
correlation explicitly distinguishes27 within-interval samples from3 bracketed
captures. Rain predicates and native hurt timing are retained separately.

Sheep-disabled control, completed shader toggle and all five surface views
were not reached; no performance trial requested. These requirements remain
open. All owned PIDs and X90 resources are gone with no SIGKILL; clean exit
is unrecorded, not asserted. Preserve scoped completed observations rather
than replaying solely because the later menu step failed. Exact reports in
reconciliation-assist-20261128/acceptance-analysis:
`forge2612-optiforge140-k1pre2-bsl1012-full-v2-visual-review.json`,
`forge2612-optiforge140-k1pre2-bsl1012-full-v2-independent-correlation.json`,
`forge2612-optiforge140-k1pre2-bsl1012-full-v2-surface-pixel-review.json`, and
`forge2612-optiforge140-k1pre2-bsl1012-full-v2-actual-payload-cache-identity.json`.
No original full-stack row or aggregate count is promoted.

### Assist reconciliation: Forge 26.1.2 BSL remainder-v3 completed (2026-12-03)

Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty/untracked work preserved (status snapshot `/tmp/ut-assist-status-current.txt`). Scope remains 16 artifacts / 21 runtimes / 60 stacks / 110 original configurations; no original row promoted by this supplement.

Exact published OptiForge 1.4.0 / K1 pre2 / Forge 64.0.8 / BSL 10.1.2 targeted remainder has 74 ordered command acknowledgments and 11 hash-verified behavioral originals. Four controls and seven surface captures visually reviewed; no obvious captured rendering defects. Native probes confirm true → false → true; disabled sheep has an in-interval false probe and restored surfaces have true evidence (armor/GUI bracketed). Infuser sword and ectoplasm slot readback occurs 9.320 seconds after the GUI capture, not simultaneously. Known atlas 8-versus-7 reflection warning remains. Clean client exit, no SIGKILL, all four run PIDs gone, unit inactive/success and X90 absent verified by independent correlation.

Reports under `reconciliation-assist-20261128/acceptance-analysis/`: `forge2612-optiforge140-k1pre2-bsl1012-remainder-v3-control-visual-review.json`, matching `-surface-pixel-review.json`, `-independent-correlation.json`, `-actual-payload-cache-identity.json`, plus `forge2612-bsl-remainder-v3-terminal-log-review.json`. Prior full-v2 30 observations remain separately identified; its menu failure and absence of confirmed clean exit are retained. Static captures do not certify continuous animation or performance.

Next action: assist read-only audits of owner-run `26.1.2-forge-optiforge140-k1pre2-pinned-comp571-full-v1` (unit same stem prefixed `ut-`, MainPID 1413438 at last read). Main owns all runtime input and cleanup. Remaining performance and original matrix requirements remain open; assistant owns no runtime resources.

### Assist reconciliation: Complementary full-v1 partial failure (2026-12-03)

Exact Forge 26.1.2 published OptiForge 1.4.0 / K1 pre2 / Complementary 5.7.1 full-v1 completed 79 command acknowledgments and 30 hash-verified behavior captures before Shaders menu recognition failed. Repaired BSL-v3 harness was present, but OCR read `Quiek Info...`, defeating the strict `Quick Info` anchor. Main owns the targeted repair/retry.

All 30 captures reviewed in `reconciliation-assist-20261128/acceptance-analysis/forge2612-optiforge140-k1pre2-comp571-full-v1-visual-review.json`; readable core scenes, damage tint and ordinary invisibility observed. Spectator forms have very low dark-background contrast. No distinct white outline observed for Ghost, Wraith or vanilla sheep active control; retain unresolved visibility finding, no mod-only attribution. Disabled control, completed toggles and all surfaces were not reached. No timing result.

Independent correlation reports 330 active probes, no clean exit, actual game PID1413910 requiring SIGKILL, all four PIDs gone and X90 absent. Identity/cache bytes match prior Comp admission. Supporting reports share the `forge2612-optiforge140-k1pre2-comp571-full-v1-` prefix (`independent-correlation`, `actual-payload-cache-identity`, `surface-pixel-review`). No original acceptance row promoted; broader scope and branch unchanged. Next: owner targeted menu retry and read-only outline investigation; preserve the 30 original captures.

### Assist: exact outline route and Complementary OFF control (2026-12-03)

`reconciliation-assist-20261128/acceptance-analysis/forge2612-k1pre2-comp-outline-route-review.json` preserves hashed K1pre2 disassembly and exact pack sources. `LevelRenderer.shouldShowEntityOutlines` returns false with active shaders, gating native outline target blit. `Shaders.nextEntity` selects the glowing program for glowing entities. BSL 10.1.2 writes a glow mask and supplies a deferred outline pass; a bounded Complementary 5.7.1 source search did not establish an equivalent path. This is a source mechanism consistent with the visual difference, not proof of individual draw execution or grounds to waive the required outline.

Directly inspected remainder-v2 active and shader-off sheep originals: active has no distinct white outline; OFF has clear continuous white edge and retains colored interior. Four-control hashes/findings saved in `forge2612-optiforge140-k1pre2-comp571-remainder-v2-control-visual-review.json` under the same analysis directory. Native state correlation and terminal cleanup remain pending at this entry. Main owns live remainder-v2 runtime; assistant owns none. The menu repair changes only `Quick` to `Qui[ce]k` while retaining other guards. Next action is reconcile final state/surface/cleanup evidence, retaining the missing active outline as incomplete.

### Owner continuation: exact Forge 26.1.2 publisher stacks (2026-12-03)

On branch `codex/recovery-checkpoint-20261010`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`, the BSL 10.1.2 targeted remainder-v3 completed after the 79-command full-v2 scene/state run's menu-recognition failure. It accepted 74/74 native commands, saved 31 native/framebuffer pairs with matching hashes, recorded active → inactive → active shader probes, and exited cleanly. The sheep outline and its colored interior are visible with BSL active and disabled. Seven saved surface views show the specified blocks, armor/glint, inventory, projectiles and infuser GUI. The two BSL reports share the exact pinned loader, official OptiFine K1 pre2, published OptiForge 1.4.0, mod artifact, pack and probe identities; v2 remains a failed run whose pre-menu observations are carried forward only in scope.

Complementary 5.7.1 full-v1 likewise saved 79 acknowledged scene/state commands and 30 behavioral captures before an OCR variant (`Quiek Info`) stopped its menu step. The bounded menu matcher now accepts that spelling only with the same surrounding-control geometry; 66 Python tests pass. Targeted remainder-v2 then accepted 74/74 commands, saved 32 hash-matched native/framebuffer pairs, recorded active → inactive → active probes, and exited cleanly. Both Complementary reports have matching exact configuration identities. Ghost/Wraith scenes and surface views are readable, but the glowing Ghost, Wraith and vanilla sheep have no distinct active outline. The same sheep has a clear white outline with shaders off. Exact K1 pre2 disassembly and pack-source review show native outline compositing is suppressed while shaders are active; BSL has an alternate glowing-mask pass, while an equivalent Complementary pass was not established. The active Complementary outline requirement remains incomplete. The published bridge's Forge atlas reflection mismatch also remains unresolved. Neither pack is promoted to a completed original stack, and no performance/package acceptance is inferred.

The durable per-run identity, scoped observations and next actions are in `research/forge2612-optiforge-v140-publisher-diagnostics-20261203.json`. All owned run PIDs, Xvfb display/socket and services were verified stopped after these runs. The full counts remain **18/21 runtime rows, 42/60 exact stacks, 94/110 historical configurations**. Continue the unresolved Forge 26.1.2 behavior and the other open Forge 26.2 and NeoForge 1.20.2 rows. A reboot-cleared `/tmp` path alone does not invalidate a retained accepted row: reconstruct any needed input and check its identity, then retest only a changed relevant input, unverifiable claim, or uncovered scenario.

### Assist: Complementary remainder-v2 terminal reconciliation (2026-12-03)

Published OptiForge/K1 pre2 exact Forge 26.1.2 Complementary 5.7.1 remainder-v2 completed 74 acknowledged commands and 11 hash-verified behavioral originals. Native probes show 129 true → 121 false → 293 true; disabled sheep has false probes 99 ms before and 93 ms after its capture, none inside. Restored surfaces have active evidence (day bracketed). All seven surface originals visually inspected without obvious captured defects. Infuser slot readback matches sword/ectoplasm inputs 9.243 seconds after GUI capture, not simultaneously. Clean exit, no SIGKILL, all four PIDs gone, unit inactive/dead success and X90 absent independently verified.

Reports under the analysis directory use `forge2612-optiforge140-k1pre2-comp571-remainder-v2-` prefix: `control-visual-review`, `surface-pixel-review`, `independent-correlation`, `actual-payload-cache-identity`; terminal log review is `forge2612-comp571-remainder-v2-terminal-log-review.json`. Retain earlier full-v1 30 originals and its game SIGKILL separately. Known atlas reflection warning remains. Active-pack outline remains missing in both mod and vanilla control; OFF control has a visible edge. No full acceptance or performance claim; counts unchanged.

`forge2612-k1pre2-outline-repair-feasibility-review.json` preserves exact early-generation gates and late-blit ordering. Re-enabling only final blit cannot restore lost outline metadata/current-frame target. Original native blit follows OptiFine endRender, whereas Forge frame-pass events execute earlier. Shared predicate changes could restore gates but need affected target-routing validation and could double BSL own outline. Main owns implementation/retry decisions. Next action: resolve unmet outline behavior and remaining performance/original matrix rows; assistants own no runtime resources.

### Assist ledger and lifecycle next-action audit (2026-12-03)

`reconciliation-assist-20261128/acceptance-analysis/forge2612-optiforge-v140-ledger-independent-review.json` independently matched all four publisher-ledger report hashes/fields and per-pack input composition. Original counts remain 18/21 runtimes, 42/60 stacks and 94/110 historical configurations. Ledger capture totals include menus: 42/31/39/32 total versus 30/11/30/11 behavioral originals. Underlying reports retain Comp full-v1 game SIGKILL and remainder-v2 OFF probe bracketing, not in-interval sampling. No ledger edits or acceptance promotion by this audit.

`neoforge1202-shim-lifecycle-existing-entrypoints-advisory-20261203.json` in that directory identifies prepared v12 exact eight-method Reflector readback tooling; runtime result still must be inspected. Join cancellation has no observer flag yet; existing client-thread token seam is a narrow extension point. Callback composition inserts onEntityRemoved but current observer does not count execution. Nonempty attached-capability provider fixture remains absent; accepted NeoForgeData marker persistence is not its substitute. Preserve accepted v8-v11 persistence/multipart rows and reuse reload mechanics for uncovered checks only. Main owns code/runtime work; assist owns no runtime.

### Assist publisher performance-scope clarification (2026-12-03)

`reconciliation-assist-20261128/acceptance-analysis/forge2612-publisher-v15-performance-scope-review.json` checks exact current d04b22 mod, publisher bridge and cached bytecode: no second spectral entity pass and no private v15 damage/outline hooks or trial flags. The original before/after requirement concerns added passes; do not invent a benchmark for a removed private guard. v15 timing remains historical incremental damage-guard evidence with outline enabled in both arms, not current publisher timing or full-outline cost. If the unresolved Complementary outline repair adds passes, compare that affected implementation before/after under the original repeatable-scene requirement. This scoped clarification neither resolves the missing outline nor promotes any original matrix row.

### Assist: isolated outline predicate trial source audit (2026-12-03)

Main prepares private `research/forge2612-outline-predicate-trial-v1`, not a changed publisher acceptance row. Independent reviews under analysis directory: `forge2612-outline-predicate-trial-independent-review.json` and `forge2612-outline-predicate-trial-v1-source-identity-review.json`. All manifest source/agent/offline input/output hashes match; normalized 130 method code sections show only intended `shouldShowEntityOutlines` call replacement with ICONST_0. Other gates and stack-map types preserved; offsets shift correctly. Missing-class ASM verifier diagnostics are not established bytecode defects.

Live transformer currently checks structural class/method/call shape, not expected SHA or loader/domain; exceptions do not guarantee JVM startup failure. Require actual successful run-specific target before/after hash record before attributing visuals to the patch. This trial reopens native outline eligibility, not proof of correct target routing or rendering. Main owns launch/input/cleanup; assistant owns no runtime. Next: verify actual transformed identity and affected control captures when owner runs it, retaining original publisher missing-outline evidence separately.

### Assist: predicate trial-v1 world-entry automation failure (2026-12-03)

Private output `stack-revisit/26.1.2-forge-optiforge140-k1pre2-comp571-predicate-trial-v1` failed before scene entry: Play Selected World OCR matcher found zero controls. Root inspected actual menu image; selected world and enabled button are visible, entire OCR label omitted. Four menu captures, zero commands, no behavioral scene or live shader probe; no outline verdict. JVM render thread was parked in FPS limiter, not evidence of an outline crash.

Agent successful-transform log records live hashes before `9e96b3a3...d85d` and after `42bbfccf...f7368`, distinct from offline class hashes. Do not label live bytes as the offline reviewed artifact. Game PID1455259 required SIGKILL; all run PIDs1454685/1454711/1454758/1455259 verified gone. X90 has since been reused by another owned NeoForge task; that is not a leak or permission to stop it. Main owns retry and resource coordination.

Independent reports in analysis: `forge2612-outline-predicate-trial-v1-actual-identity-failure-review.json`, `forge2612-comp571-predicate-trial-v1-failure-review.json`, plus trial independent correlation. Next action: repair observed world-entry OCR omission and obtain actual transformed scene evidence; preserve failed attempt and existing publisher outline defect. No acceptance changes.

### Assist: trial-v2 first actual rendering finding and NeoForge delta (2026-12-03)

Private predicate trial-v2 reached the scene. Directly inspected Wraith indoor and vanilla sheep before/active originals. Before appearance is readable; active outlined sheep becomes nearly solid white with orange lower feet and lost face/body texture. This is an unsuccessful full-body washout, not accepted edge-only outline restoration. Partial original hashes in analysis `forge2612-comp571-predicate-trial-v2-visual-review.json`; OFF/state correlation and terminal cleanup pending. Live transform matches trial-v1 hashes, still distinct from offline cached class.

Parallel `neoforge1202-v12-v14-reflector-lifecycle-delta.json` establishes eight exact method resolutions, v13 canUpdate(false) propagation/restoration, and a token-matched v14 water-fluid identity sample. v14 then fails liquid tessellation with index2/length2; partial identity success does not establish fluid rendering. Join cancellation, attached capability persistence, and separate OptiFine removal notification remain unproven. Preserve successful scoped evidence and failure separately; no original matrix promotion.

### Assist: predicate-v2 OFF control and program-routing advisory (2026-12-03)

Root inspected fresh shader-OFF sheep original: normal white edge with readable colored interior, unlike washed-out active private-trial silhouette. Four original findings/hashes now saved in `forge2612-comp571-predicate-trial-v2-visual-review.json` under analysis; terminal correlation/cleanup pending at this entry.

`forge2612-predicate-white-body-source-review.json` preserves exact K1 GlCommandEncoder disassembly: trySetup overrides declared pipeline program with activeProgramID under shaders, without native-outline exception. Nonmain outline target can still bind, so do not conflate wrong program with all draws being routed to the pack framebuffer. Private v15 had separate native-outline pipeline identity and dirty-program restoration work, absent this predicate-only trial. This supports a routing-conflict hypothesis, not proof of which mask/postprocess/blend stage corrupted pixels. Next useful diagnostic is actual program/pipeline/color-depth target at those boundaries; preserve ordinary pack restoration and BSL own-outline interaction if repaired. No code changes by assist, no acceptance promotion.

### Owner continuation: private predicate trial terminal result (2026-12-03)

On branch `codex/recovery-checkpoint-20261010`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`, private `forge2612-comp571-predicate-trial-v2` completed 27 accepted commands, active → inactive → active native shader probes, four hash-verified behavior originals, and clean game exit. Its trial agent transformed the actual loaded K1 `LevelRenderer` once (logged before SHA `9e96b3a3...d85d`, after `42bbfccf...f7368`); the private trial is distinct from the published stack. The active glowing sheep is nearly a solid bright-white silhouette with its face and body texture obscured. Shader-off sheep retains a white edge and colored interior. Visually reviewed originals and full hashes are in `reconciliation-assist-20261128/acceptance-analysis/forge2612-comp571-predicate-trial-v2-visual-review.json`; run report and logs are in `stack-revisit/26.1.2-forge-optiforge140-k1pre2-comp571-predicate-trial-v2/`. Predicate-only restoration therefore fails the requested active outline behavior.

The private unit is inactive/success and its client, launcher, and owned Xvfb PIDs are gone. A separate NeoForge task later reused display `:90`; its current socket is not this run's leak. The private report records SIGKILL for its Prism launcher after clean game exit. A narrowly guarded world-selection OCR fallback was added in `scripts/spectral_validation.py` to address trial-v1's omitted button label; its saved-OCR test and 67 relevant Python tests pass. The retry recognized the label directly, so the fallback itself has only fixture verification.

Next: trace the native outline pipeline program ID and color/depth target at mask generation, postprocess and final blend, then test a guarded program/target routing repair with both Complementary and BSL on the exact pinned stack. Preserve ordinary pack-program restoration and the published bridge's atlas mismatch as separate open work. No original runtime, stack or historical configuration row is promoted; counts remain **18/21**, **42/60**, **94/110**. Other Forge 26.2 and NeoForge 1.20.2 open rows remain in scope. Loss of `/tmp` files alone still does not invalidate retained hash-bound evidence.

### Assist: predicate trial-v2 terminal reconciliation (2026-12-03)

Independent audit confirms 27 ordered CHAT acknowledgments and four hash-matched behavior originals. Native probes 128 true → 157 false → 230 true; disabled sheep has one false point inside capture, three active controls bracketed rather than discrete in-interval samples. Clean game exit; forced PID1462006 confirmed Prism. All four run PIDs gone; unit inactive/dead success. X90 now reused by Neo fluid-v15, not a leak.

Final `forge2612-comp571-predicate-trial-v2-visual-review.json` records active whitewashed sheep versus normal OFF edge and colored interior. Captures completed does not mean repair passed. Independent correlation and live identity reports retain actual transformation hashes; private trial does not replace published stack. Next: diagnose/repair native-outline shader routing and validate only affected behavior, with required comparison for added passes. Main owns runtime/source; assist owns none.

### Owner continuation: Forge 26.1.2 native-outline routing trials (2026-12-03)

The retained exact K1 trace identifies dynamic outline pipeline `minecraft:entity_outline/0`; a four-static-constant identity check missed it. Private `research/forge2612-outline-location-trial-v3/OutlineLocationTrial.java` preserves the predicate change and skips OptiFine's pack-program override for outline-named native pipelines. Offline tests matched one exact call site in each cached class; the live run logged actual `LevelRenderer` and `GlCommandEncoder` before/after hashes. Exact pinned Forge 64.0.8, official OptiFine K1 pre2, published OptiForge 1.4.0, mod artifact d04b22, and Complementary 5.7.1 inputs were unchanged. `stack-revisit/26.1.2-forge-optiforge140-k1pre2-comp571-outline-location-v3/report.json` has 27/27 accepted commands, active → off → active probes and clean game exit. Fresh active sheep shows a thin white outline with readable face, wool and legs; shader-off sheep retains its normal edge and interior. The four visually reviewed capture hashes and cleanup are in `research/forge2612-outline-location-v3-result-20261203.json`.

Affected-mod-entity private v4 (`stack-revisit/26.1.2-forge-optiforge140-k1pre2-comp571-mod-outline-v4/`) accepted 56/56 commands and exited cleanly. Fresh Ghost and Wraith before/after controls show distinct white edges with their interiors retained; hashes and limits are in `research/forge2612-mod-outline-v4-result-20261203.json`. However, v3 and v4 report 39 and 15 shader backend diagnostic lines respectively, including `GL_INVALID_OPERATION` for OptiFine uniform writes. The visual gain does **not** qualify the private patch or the published stack. The prepared BSL v5 run was not launched because this error needs repair first. A separate private v6 trial adds one-shot pack-program restoration at `ShaderUniformBase.flushRenderBuffers`; its terminal result and subsequent packaged checks are recorded below. No original matrix row is promoted; full counts remain 18/21 runtimes, 42/60 stacks and 94/110 historical configurations.

### Assist: fluid-v15 scoped recovery and next outline trace (2026-12-03)

Analysis reports `neoforge1202-fluid-v15-independent-delta-review.json`, `neoforge1202-fluid-v15-visual-review.json`, and independent correlation preserve the candidate delta: only LiquidBlockRenderer.class changed; harness unchanged. Scoped water identity sequence false → true → false with direct/reflected identity true completes after v14 tessellation crash. 27 commands acknowledged, 66 active probes and nine capture hashes verified. Root inspected underwater chamber, cropped dragon fixture and readable indoor Wraith originals; these do not prove every fluid surface. No exact capture-interval journal exists, so no simultaneous-probe assertion.

Journal identifies forced1476001 as /usr/bin/prismlauncher, distinct from game1476324; clean game exit is not contradicted. All owned PIDs gone, unit inactive/dead success, cgroup released and X90 absent. An initial helper cleanup qualification is being corrected to this actual identity. No original matrix promotion; pending join cancellation, attached capability and distinct OptiFine removal callback checks remain.

`forge2612-outline-minimal-trace-advisory.json` points to existing dynamic minecraft:entity_outline/0 identity-miss evidence and current draw signatures. Minimal passive observation should correlate pass color/depth views with actual pipeline location/native program/pack active program/GL current program/draw FBO. Old trace agent changes routing and is not a passive control; avoid getFbo or helpers that mutate GL state. Main owns next diagnostic. Assist owns no live runtime.

### NeoForge 1.20.2 private OptiFine fluid diagnostics (2026-12-03)

The private publisher-derived diagnostic candidate hit a renderer crash during the v14 BSL underwater scene: a NeoForge overlay path indexed a third sprite while the missing Forge hook supplied a two-sprite fallback. A private composition retaining OptiFine tessellation and restoring the pinned NeoForge sprite-cache reload, three-sprite lookup, and tint path was then tested. With BSL active, [v15](stack-revisit/1.20.2-neoforge-publisher-alias-fluid-v15/report.json) completed the air–water–air readback and [v16](stack-revisit/1.20.2-neoforge-publisher-alias-lava-v16/report.json) completed air–lava–air; each had 27 accepted commands, matching native and reflected eye-fluid values, verified capture hashes, a visually inspected immersion capture, and a clean game exit. Both ran on an isolated 1280×720 Xvfb display with null audio; their owned displays and scopes stopped. The v16 launcher required the harness's final SIGKILL after SIGTERM.

These are scoped tests of private modified inputs, not passes for the public publisher configurations or the shader-support matrix. Custom-fluid behavior, remaining reflective hooks, all required scenes, toggles, lifecycle and conditional performance still require the applicable tests. Exact input hashes, repair details, and runtime limitations are recorded in `/home/braydon/.local/state/useful-tools-runs/neoforge1202-publisher-shim-audit-20261203/provenance.json`.

### Assist: outline-location-v3 first successful control image (2026-12-03)

Private routing trial `26.1.2-forge-optiforge140-k1pre2-comp571-outline-location-v3` has fresh active sheep image with clear white edge and retained colored face/wool/legs, unlike predicate-only whitewash. Root directly inspected three originals; hashes/findings in analysis `forge2612-comp571-outline-location-v3-visual-review.json`. OFF/terminal correlation still pending at this entry; no mod-outline/state/other-pack or performance acceptance inferred.

`forge2612-outline-location-trial-v3-live-identity-review.json` confirms successful live LevelRenderer and GlCommandEncoder transformations with unchanged on-disk publisher cache/entry bytes. `forge2612-outline-location-v3-source-review.json` confirms predicate restoration plus skipping final pack-program override for any path containing outline (all namespaces), not exact native identity. Existing encoder native program cache correction remains; no dirty-state restoration or passive draw trace added. Uniform-update ordering risk remains a hypothesis needing runtime evidence, not grounds to invalidate the captured scoped improvement. Main owns ongoing unit1485822 and game1486226; assist owns no runtime.

### Assist: outline-location-v3 terminal uniform failures (2026-12-03)

Four original control images reviewed: active and OFF sheep edges retain colored interiors. However `forge2612-outline-location-v3-terminal-log-review.json` records seven API GL_INVALID_OPERATION errors and seven SMC1282 summaries. Projection stack goes through LevelRenderer.lambda$addMainPass$0 → RenderSystem.setProjectionMatrix → Shaders.setGbufferProjection → ShaderUniformM4.setValue; entityColor failure goes through ModelFeatureRenderer.renderModel → Shaders.setEntityColor → ShaderUniform4f.setValue. These are actual intervening uniform writes outside encoder setup. Logs name gbuffers_textured and gbuffers_entities_glowing; actual bound GL program remains unrecorded.

Capture completion/ON-OFF-ON/clean-client-exit report do not establish error-free rendering. Preserve successful edge-only control observation and uniform failures together. Known atlas warning is distinct. Physical cleanup correlation pending at this entry. Next action: correct program restoration across those callsites and rerun affected outline/state evidence, keeping full original scope. Target-local companion integration advice in `forge2612-companion-outline-integration-advisory.json`; Mixin ordering must be verified against actual transformed instructions, not assumed from javaagent success.

### Assist: outline-location-v3 cleanup reconciliation (2026-12-03)

Independent correlation verifies 27 ordered command acknowledgments, all retained input/capture hashes, active–OFF–active states, and physical cleanup. Forced PID1485898 is journal-confirmed Prism; game1486226 and all owned PIDs are gone, unit inactive/dead/0/success. X90 was reused by v4, not a v3 leak. Four control observations and seven actual API GL1282 errors remain together; 39 diagnostic matching log lines are not 39 separate API events. Main owns subsequent rebind-v6 repair; assist owns no runtime. Full original scope and aggregate counts remain unchanged.

### Assist: rebind-v6 visual and applied-byte review (2026-12-03)

On codex/recovery-checkpoint-20261010 at /home/braydon/Useful-Tools, HEAD64e24b9e01a4ac5f496a7a5feee63d03339b07ed, existing dirty work preserved. Root directly reviewed 21 original v6 behavior images: readable indoor bodies, movement endpoints, red damage tint, ordinary invisibility, white Ghost/Wraith/sheep edges retaining colored interiors, and OFF sheep edge/interior. White-background spectator controls reveal faint translucent silhouettes; dark controls are not clearly discernible at original size. Stills do not prove continuous animation.

AN forge2612-comp571-rebind-v6-root-visual-review.json records image hashes; live-identity and outline-rebind-v6-source reports record successful three-class transformations, including actual ShaderUniformBase bytes equal reviewed offline bytes. Restoration occurs after original flush before affected uniform writes. Terminal error and cleanup audits pending. Main owns main1509982/X1510853/Prism1510906/game1511310 in ut-forge2612-comp571-rebind-v6.service; assist owns none and sends no input. Next: reconcile terminal errors, commands, states and physical shutdown. All 16 artifacts/21 runtimes/60 stacks/110 original configurations retained; no promotion or unrelated acceptance reopening.

### NeoForge 1.20.2 private screen-overlay event diagnosis (2026-12-03)

The OptiFine-derived private candidate's screen-effect dispatch refers to absent Forge hooks; the pinned NeoForge renderer instead calls native block, water and fire overlay hooks. In a matched BSL immersion control, [v20](stack-revisit/1.20.2-neoforge-publisher-alias-overlay-control-v20/report.json) recorded zero native water events. A private candidate retaining OptiFine drawing methods and restoring the native screen-effect dispatch [v21](stack-revisit/1.20.2-neoforge-publisher-alias-overlay-cancel-v21/report.json) recorded 40 water events before cancellation and 61 cancellation acknowledgements at the cancellation sample. Both accepted 27/27 commands, matched capture hashes, and exited the game cleanly under isolated Xvfb and null audio. The immersion captures were inspected; they do not demonstrate visible overlay suppression. Both launchers needed final SIGKILL after SIGTERM, and their owned PIDs/scopes were verified stopped.

A frozen-harness metadata error in these reports gives the multipart observer hash of an older agent; the actual agent paths are in the saved commands and their independent hashes are in `/home/braydon/.local/state/useful-tools-runs/neoforge1202-publisher-shim-audit-20261203/provenance.json`. These tests establish only private water-event delivery and cancellation readback. They do not establish block/fire events, custom fluids, the public publisher configuration, or the required shader matrix.

### Assist: rebind-v6 terminal reconciliation and production review (2026-12-03)

Independent report verifies 62 ordered CHAT responses, input/capture hashes and in-interval native state probes for all 21 behavior originals. State sequence 282 true →156 false →247 true. Standard/debug logs contain zero API errors or SMC1282 events; original checkGLError bytecode remains unchanged, with no new suppression. Known publisher atlas8/7 mismatch and separate X11 cursor warning remain. Root visual report finalized with scoped findings.

Game exited cleanly; forced1510906 is journal-confirmed Prism. Main1509982/X1510853/Prism1510906/game1511310 are gone, service inactive/dead/0/success. X90 now belongs Neo overlay-cancel-v21, not this run. Assist owns no runtime.

Production source snapshot review (forge2612-production-outline-plugin-source-review.json) flags absent MixinConfigs manifest registration for installed Mixin0.8.7 and independent zero-anchor skips permitting partial coupled transformation. Main notified; source is evolving and actual packaged loading must verify final implementation. Next action: resolve these concrete integration issues, test affected packaged behavior and required comparative performance/other stacks. Full original scope retained; no private trial promotes original matrix rows.

### NeoForge 1.20.2 private living-render event diagnosis (2026-12-03)

A private OptiFine-derived renderer looked up absent Forge `RenderLivingEvent` classes. With BSL active and the Wraith visibly present, the [v22 control](stack-revisit/1.20.2-neoforge-publisher-alias-living-control-v22/report.json) recorded zero native pre/post events. A private candidate that replaced only the reflective event-dispatch spans with the pinned NeoForge calls recorded 474 pre-events and 474 post-events in the [matched v23 run](stack-revisit/1.20.2-neoforge-publisher-alias-living-candidate-v23/report.json). Both accepted 27/27 commands, had matching capture hashes, had their Wraith captures visually inspected, and exited the game cleanly on isolated Xvfb with null audio; owned client/display processes and scopes stopped. The v22 launcher required final SIGKILL after SIGTERM. This establishes scoped Wraith event delivery only. Cancellation and other entity cases need further validation; the exact publisher configuration and original matrix remain incomplete.

### Owner continuation: Forge 26.1.2 packaged native-outline repair (2026-12-03)

The private one-shot restoration v6 completed exact Complementary 5.7.1 with 62/62 accepted commands, active → off → active shader-state readbacks, 21 visually reviewed behavioral originals, zero shader backend/GL errors, clean game exit and owned-resource cleanup. Private BSL 10.1.2 v7 independently completed 62/62 commands, the same state sequence, zero backend/GL errors, visually checked Ghost/Wraith/sheep outline and interior controls, clean exit and cleanup. These private agents were diagnostic only. Their retained results are `research/forge2612-rebind-v6-result-20261203.json` and `research/forge2612-bsl-rebind-v7-result-20261203.json`.

The version-native 26.1.2 Forge source now registers `OptifineOutlinePipelinePlugin` and three client Mixin markers through the Mixin configuration, TOML and JAR manifest. It patches the K1 outline predicate, keeps native `minecraft:entity_outline/0` on its own program and restores the active pack program before subsequent OptiFine uniform writes. The exact pinned build passed twice with strict warnings and catalog audit. Final frozen mod JAR SHA-256 is `2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484`; the build log and source-hash provenance are retained under `implementation/build/forge2612-outline-mixin-rebuild-20261203.log` and `implementation/candidate-dependencies/2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484/`.

Agent-free packaged Complementary v8 used that JAR with pinned Forge 64.0.8, official OptiFine K1 pre2, published OptiForge 1.4.0 and Complementary 5.7.1. Its report has 62/62 command acknowledgements, active → off → active readbacks, no shader backend/GL errors, clean game exit and exact owned Xvfb/client/launcher cleanup. Root directly inspected fresh Ghost, Wraith and sheep before/active outline captures plus the shader-off sheep control: white active contours are distinct and interiors remain readable. Hashes and limits are in `research/forge2612-comp571-packaged-v8-result-20261203.json` and the `stack-revisit/26.1.2-forge-optiforge140-k1pre2-comp571-packaged-outline-v8/` report. A matched agent-free packaged BSL v9 is still running in `ut-forge2612-bsl1012-packaged-outline-v9.service`; no BSL production result is claimed at this entry.

The changed-source 26.1.2 Forge dedicated-server smoke is complete: ready in 36.543 seconds, world dimensions saved, clean shutdown, no remaining owned PIDs and port 25579 free. Evidence is `stack-revisit/26.1.2-forge-outline-server-v1/26.1.2-forge.json`; this is a source development-runtime side-separation check, not a packaged-server release audit. The original matrices remain 18/21 runtimes, 42/60 active stacks and 94/110 historical configurations until complete scoped composition, package/performance and remaining target rows are reconciled. Loss of `/tmp` alone does not invalidate retained hash-bound captures.

A separate [v26 cancellation run](stack-revisit/1.20.2-neoforge-publisher-alias-living-cancel-v26/report.json) with that private candidate and BSL recorded 224 cancelled native Wraith pre-events at the sample. The reviewed captures show the Wraith visible before cancellation, absent during cancellation while its particles remain, and visible after cancellation was cleared. All 27 commands were accepted, capture hashes matched, and the client exited cleanly; the isolated display and owned processes stopped, with the launcher requiring SIGKILL after SIGTERM. This extends only the scoped Wraith result and does not certify the publisher stack or other scenarios.

### Owner continuation: packaged BSL and no-loader regression (2026-12-03)

The agent-free packaged BSL 10.1.2 v9 on final 26.1.2 Forge JAR `2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484` completed 62/62 acknowledged commands and active → off → active shader readbacks. Fresh Ghost, Wraith and sheep before/active originals show visible white active edges with readable interiors; the shader-off sheep control retains an edge and readable body. There were no shader backend/compile or GL invalid-operation diagnostics, and the client exited cleanly. The exact service is inactive/dead/success and its owned Xvfb, game and launcher PIDs are absent. Seven directly reviewed original hashes and the 40 separate JVM MethodHandle/VarHandle exception-log lines are retained in `research/forge2612-bsl-packaged-v9-result-20261203.json`; the complete report is in `stack-revisit/26.1.2-forge-optiforge140-k1pre2-bsl1012-packaged-outline-v9/`. This is a scoped packaged outline/state check, not a claim of full scene/surface/performance acceptance or exact pixel equivalence to the earlier artifact.

The older no-shader-loader full baseline used JAR `c0e94e10373ff3a4f2b70afb0ba5c1e9a2f7267a5c62e8de4c0f4bc0684ba6ba`. A direct old/new source-provenance comparison found eight changed inputs, including `WraithRenderer.java` and `wraith_shader.png` as well as the new OptiFine compatibility integration. Its full Wraith visuals therefore cannot be carried forward as current-artifact passes. A fresh agent-free packaged no-loader baseline v10 is running under `ut-forge2612-baseline-packaged-outline-v10.service` with its own Xvfb, null audio and EGL0 route. Its saved command is `reconciliation-assist-20261128/acceptance-analysis/forge2612-baseline-packaged-v10-command.json`. No baseline result or original matrix promotion is claimed at this entry.

### Assist: BSL rebind-v7 scoped results and unresolved hurt capture (2026-12-03)

Root reviewed all21 original behavior images. Ghost/Wraith/sheep outline edges retain colored interiors, indoor bodies readable, ordinary invisibility preserved, faint spectator entities visible and clearer on white. Ghost hurt tint is red; Wraith damage image remains purple. Wraith movement onward scene is hazier than Ghost/sheep scenes, cause unproven. AN visual and hurt-correlation reports retain hashes. Invocation omitted native damage probe; Wraith accepted damage preceded capture by54ms, but interval ended1143ms afterdamage. No measured hurt-time overlap; Wraith tint remains unresolved. Next: focused probe-backed hurt capture, not repeat unaffected accepted rows.

Independent correlation confirms62 ordered CHAT responses/all hashes;20 behavior captures have native probes inside, active sheep bracketed. Active247→OFF154→active175. Both logs have zero API/SMC1282 errors with same three transformations as v6 and no added suppression; atlas mismatch remains. Game exited cleanly; forced1529894 journalPrism. All1529119/1529848/1529894/1530269 gone,unitinactive/dead0success. X90 reused by Neo living-control-v22, not leak. Main notified; no original matrix promotion, assist owns no runtime.

### Owner continuation: rebuilt no-loader result and atlas diagnostic (2026-12-03)

The agent-free no-shader-loader baseline v10 on final JAR `2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484` completed 56/56 acknowledged commands, two inactive shader-state readbacks, no shader/backend diagnostics and clean client exit. The owned Xvfb, launcher and game PIDs are absent; unit inactive/dead/success. Root inspected fresh Ghost/Wraith indoor and before/outline originals. The Ghost has a clear edge and readable face; the Wraith head and arms are readable, while its translucent torso is dark against the black backing. The six original hashes and this visual limit are in `research/forge2612-baseline-packaged-v10-result-20261203.json`. It is a scoped current-artifact regression, not all six baseline scenes/surfaces.

The published exact K1/OptiForge 1.4.0 log still contains `wrong number of arguments: 8 expected: 7` for `ForgeHooksClient.loadTextureAtlasSprite`. Matching Forge 64.0.8 bytecode has a seven-parameter hook; the cached exact K1 `SpriteLoader.lambda$getStitchedSprites$0` constructs an eight-element array whose final entry is a separately computed mip level. A private trial agent under `research/forge2612-atlas-call-trial-v1/` trims only that one reflective call to seven entries; its offline transformation matched one exact method/call on the retained K1 class. The isolated exact-stack installed-disabled trial v11 is running under `ut-forge2612-atlas-call-private-v11.service`; its command and agent hash are saved in `reconciliation-assist-20261128/acceptance-analysis/forge2612-atlas-call-private-v11-command.json`. This is diagnostic only. No publisher or original matrix pass is claimed until the actual warning, scene, side effects and cleanup are checked.

### Owner continuation: atlas hook arity-only failure and targeted access retry (2026-12-03)

Private exact K1 atlas v11 transformed the live `SpriteLoader` once and removed the original eight-versus-seven argument exception. The now-reached Forge hook failed with `IllegalAccessError`: OptiFine's loaded `TextureAtlasSprite(Identifier, SpriteContents, int, int, int, int, int)` constructor is protected while Forge 64.0.8 invokes it from another package. The v11 log contains 4,318 repeated constructor-access failures, despite 26/26 accepted scene commands, two inactive shader probes and clean client/owned-resource shutdown. The trial is failed; `research/forge2612-atlas-call-private-v11-result-20261203.json` preserves exact hashes, errors and cleanup.

A second private trial `research/forge2612-atlas-access-trial-v2/` retains the one-call arity correction and changes only that exact constructor from protected to public. Its offline transformations matched one K1 call and one K1 constructor, with hashes retained. The isolated exact-stack installed-disabled run v12 is active in `ut-forge2612-atlas-access-private-v12.service`, with its command and agent hash in `reconciliation-assist-20261128/acceptance-analysis/forge2612-atlas-access-private-v12-command.json`. The changed precondition is constructor accessibility. Require zero arity/access errors, fresh scene evidence and exact cleanup before considering any production integration. No matrix row is promoted by either private trial.

### Assist: production guards and atlas semantics review (2026-12-03)

Source followup verifies MixinConfigs manifest registration and rejection of missing anchors in classes with direct OptiFine references. This improves the prior snapshot; detection remains per-class and actual packaged three-class application/affected behavior is still required. See forge2612-production-outline-plugin-source-followup.json.

Atlas-call-trial-v1 correctly trims redundant eighth mip argument, retaining seven-argument native signature and result type. Native success nevertheless bypasses registered-sprite reuse and update(ResourceManager). Later stitch still binds atlas, so permanent-null-atlas is not claimed. Missing update includes resource manager/index and terrain/shader normal/specular initialization. Preserve native custom-subclass behavior while resolving these side effects; warning disappearance alone is insufficient. Exact bytecode report forge2612-atlas-call-trial-v1-independent-review.json saved and main notified. Assist owns no runtime; no accepted rows reopened beyond affected claims.

### Owner continuation: atlas access result and lifecycle follow-up (2026-12-03)

Private atlas v12 transformed the live K1 `SpriteLoader` and `TextureAtlasSprite` once each. Its installed-disabled scene accepted 26/26 commands, captured readable Ghost/Wraith indoor originals, showed two inactive shader readbacks, zero original arity errors, zero constructor-access errors, zero reflected invocation failures, no shader backend/compile diagnostics, and clean client/owned-resource shutdown. `research/forge2612-atlas-access-private-v12-result-20261203.json` records the original hashes and exact limits. This is **not** a production repair: the Forge hook normally returns a sprite, causing K1 `SpriteLoader` to skip registered-sprite reuse and `TextureAtlasSprite.update(ResourceManager)`; the simple Forge constructor also leaves OptiFine's `atlasTexture` null. The private test did not establish shader normal/specular or custom sprite-loader behavior.

A third private source-only trial under `research/forge2612-atlas-lifecycle-trial-v3/` addresses that semantic gap: exact Forge hook returns null for its ordinary fallback so K1 registered-sprite/new/update logic executes; the custom factory return receives the atlas reference and update before K1 stores it; the seven-argument call is retained. Offline transformation verified one exact call, one atlas field and one Forge fallback, and disassembly confirms the intended branch structure. It has **not** run in a client yet. The current-artifact full no-loader baseline v13 is running first under `ut-forge2612-baseline-full-packaged-v13.service`, exercising all six Ghost/Wraith scenes, states and surfaces on the unchanged frozen JAR; this independent run owns the EGL0 admission. Next: collect its terminal evidence, then run a bounded exact-stack v3 lifecycle trial. No original matrix promotion is inferred from private atlas diagnostics.

### NeoForge 1.20.2 private render-stage comparison (2026-12-03)

The [v24 control](stack-revisit/1.20.2-neoforge-publisher-alias-stage-control-v24/report.json) recorded no NeoForge render-stage callbacks; the [v25 private candidate](stack-revisit/1.20.2-neoforge-publisher-alias-stage-candidate-v25/report.json) restored stage delivery. The [v27 pass-state test](stack-revisit/1.20.2-neoforge-publisher-alias-stage-shadow-v27/report.json) found that solid, cutout, cutout-mipped and translucent stages occurred in both OptiFine shadow and main passes. A shaded diagnostic observer captured 332 identical 15-event sequences using the native end-of-frame logger in [v29](stack-revisit/1.20.2-neoforge-publisher-alias-stage-frame-shaded-v29/report.json); its [bounded analysis](stack-revisit/1.20.2-neoforge-publisher-alias-stage-frame-shaded-v29/stage-frame-analysis.json) preserves the input hash. The unshaded observer v28 failed before world entry because it preloaded ASM into the wrong module; it is not runtime evidence.

The version-matched [Forge 48.1.0 reference](stack-revisit/1.20.2-neoforge-publisher-alias-forge-stage-reference-v31/report.json), with the original OptiFine I7 pre1 and BSL, likewise counted the same four block stages in shadow and main. It recorded only RenderType stages in this snapshot; the Forge log reports a missing `dispatchRenderStage` method, and the pinned Forge class exposes only the RenderType overload. NeoForge's pinned `ClientHooks` exposes both overloads. The Forge v30 observer failed registration and was corrected to wait for the naturally loaded event class in v31; it is not a shader failure. Successful runs accepted their scene commands, matched capture hashes, exited the game cleanly, and stopped their isolated Xvfb/null-audio resources. The comparison does not establish all event paths, cross-run timing, public NeoForge publisher compatibility, or the full matrix.

### Owner continuation: full rebuilt no-loader baseline and atlas lifecycle run (2026-12-03)

The final-JAR 26.1.2 Forge no-loader baseline v13 completed all six Ghost/Wraith scene conditions, entity-state controls and seven affected surface captures: 121/121 acknowledged commands, 43/43 fresh original and framebuffer hash pairs, twelve explicit inactive shader readbacks, no compile/backend or black-entity diagnostics, clean client exit, and exact owned Xvfb/game/launcher cleanup. Root visually reviewed all 35 behavioral originals; hashes and findings are in `research/forge2612-baseline-full-v13-result-20261203.json`. Ghost remains readable in all scenes; Wraith head/arms remain readable, while its original-alpha torso is faint/transparent against dark and sky backgrounds. Both damage originals have red tint, ordinary invisibility hides both, spectator forms are faint and clearer on white, baseline glowing edges track visible geometry, and block/item/armor/projectile/Infuser views are readable. Still endpoints do not prove continuous movement, and the GUI capture does not prove recipe behavior. This is current-artifact baseline coverage, not closure of the OptiForge stacks or the full runtime row.

The offline-verified private atlas lifecycle v3 has now launched as exact installed-disabled v14 under `ut-forge2612-atlas-lifecycle-private-v14.service`, with command and agent hash in `reconciliation-assist-20261128/acceptance-analysis/forge2612-atlas-lifecycle-private-v14-command.json`. It is separate from the frozen production JAR and remains diagnostic until actual three-class transformations, atlas log behavior, scene, state and cleanup are checked. Full matrix counts are still 18/21 runtimes, 42/60 stacks and 94/110 historical configurations.

### Assist: no-loader baseline-v13 independent visual review (2026-12-03)

Root inspected28 original core/state images; six scenes per entity include visibly rainy captures. Ghost face readable; Wraith face/arms readable with authored shader-off transparent torso. Night/rain contrast limitations recorded, without imposing shader-active opaque torso expectation. Both damage originals visibly red despite absent native hurt-time probe; no exact timer claim. Ordinary invisibility, faint spectator controls and white outlines retaining colored interiors observed. Static movement endpoints do not prove continuous motion. Hashes in forge2612-baseline-full-packaged-v13-root-visual-review.json; surfaces/identity reviewed separately.

Independent correlation verifies121 actual command responses,35capture hashes and434inactive probes (30in-interval/5bracketed). Infuser readback10.402s afterGUI is not simultaneous. Clean game exit; forced1625125 journalPrism; all owned processes gone/unitinactive0success/X90absent. Main notified. No inference about other configurations or newly edited production plugin; assist owns no runtime.

Baseline-v13 identity addendum: frozen and retained artifact2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484 matches run, includes production plugin/three markers/config/MixinConfigs. Seven surface originals hash-verified and visually reviewed independently (identity-surface report SHA94971a1a229656c110480fb718c21cebe5282e216aa1cab06509784d8d3f9f15): readable blocks/lamp light states, armor/inventory/projectile forms/Infuser inputs. Empty output is not crafting proof; no continuous glint/projectile motion or separate night armor claim. This is no-OptiFine evidence for the packaged artifact; active transforms remain separate.

### Assist: atlas lifecycle-v14 terminal verification (2026-12-03)

Root directly reviewed Ghost/Wraith indoor originals: readable face/arms and intended shader-off transparency; room textures present.26 actual ordered CHAT responses, input/capture hashes and100 inactive probes verified, including each capture interval. Standard/debug logs have zero atlas arity/deactivation, checked linkage, API or SMC1282 errors; separate X11 cursor warning retained. Three live transformation receipts reviewed; Forge hook bytes match offline exactly, other classes had intervening native transformations and are not claimed byte-identical to offline.

Clean game exit; forced1658017 journalPrism; main1651621/X1657949/Prism1658017/game1658433gone,unitinactive0success. X90 reused by Neo outline-uniform-bsl-v33. Root visual/terminal/identity/correlation reports saved. This closes the scoped disabled indoor trial only. Active shader normal/specular paths and actual customfactory execution remain unproven; main owns next validation and production work. Assist owns no runtime, original acceptance scope unchanged.

### Owner continuation: exact outline frame-time comparison prepared (2026-12-03)

The original `SHADER_SUPPORT_2.3.2.md` asks for a repeatable frame-time comparison before and after extra passes; it specifies no zero-regression threshold. Two frozen-input Complementary 5.7.1 Wraith-indoor commands are prepared under `reconciliation-assist-20261128/acceptance-analysis/forge2612-comp571-outline-perf-{before,after}-v1-command.json`: old JAR `d04b22...` versus current outline-repair JAR `2656dc...`, same pinned Forge/OptiForge/OptiFine/pack, display/audio/GPU route, ordinary and native-acknowledged Glowing state, three 1,800-frame raw batches each. Preflight caught that `--native-frame-trials` is only the reader; both commands now explicitly include the exact retained `NativeFrameProbe` javaagent SHA-256 `cf2e660aeca4ab17c7beed0d966ff36a86fd26f29d352bb68dcdefef6da18fb7`. Neither comparison side has launched. Prior exact Forge26.1.2 samples were about 15 ms/frame; if the reader times out, inspect the actual observer and game process before any retry.

### NeoForge 1.20.2 combined private BSL run and outline diagnostics (2026-12-03)

The combined publisher-derived private candidate [v32](stack-revisit/1.20.2-neoforge-publisher-integrated-bsl-full-v32/report.json) reached the Ghost/Wraith scenes and both shader off/on sequences, with 79 accepted commands and 61 captures, but failed while navigating the vanilla-sheep shader control. The retained video-settings screenshot shows a Shaders button; OCR did not recognize its label. The run did not complete surfaces or record a clean client exit and is not a full pass. Active Ghost, Wraith and sheep outline screenshots were inspected; each showed an outline, but the log also recorded five `glUniformMatrix(non-matrix uniform)` errors and OptiFine GL 1282 summaries in the glowing pass. The earlier b6 full private BSL run also logged ten such errors; its reviewed visual observations do not establish error-free graphics.

A private uniform guard [v33](stack-revisit/1.20.2-neoforge-publisher-outline-uniform-bsl-v33/report.json) reached the same control and recorded no matching matrix errors, but logged a different GL 1282 error at `alphaTestRef` during the later program switch. It failed the same OCR menu check and did not record a clean exit. Offline inspection identified misrecognized video-settings titles; a revised OCR fallback finds the actual Shaders glyph in both retained failure screenshots with the original confidence and menu anchors. The current private follow-up separately tests restoration of OptiFine's active program after the native outline draw. Neither candidate is a public publisher-stack pass; the underlying full BSL, Complementary and original matrix remain incomplete.

### Assist: packaged outline-v8/v9 independent reconciliation (2026-12-03)

Actual2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484 JAR verified in both runs, no private trialagent (runtime-probe only). Each debuglog has three exact marker Mixing entries; separate plugin INFO string/final transformed-byte dumps are not retained and not invented. Both logs have zero API/SMC1282/checked linkage errors; known atlas/X11 warnings remain. AN identity-application report records inputs/source hashes and limits.

All21 Complementary originals root-reviewed and all21 BSL originals helper-reviewed with hashes. Both entities show visible red damage tint in both runs. This establishes captured tint for packaged BSLv9 despite historical privatev7 purple image; no native hurtTime timing asserted and no replay needed solely for that superseded capture gap. White outlines preserve colored interiors for mod entities/sheep and OFFsheep; spectator visibility qualified, continuousmotion unproven. Each62CHAT responses and allhashes verified; state ON/OFF/ON with in-interval/bracket distinctions retained. Clean game exits, forced1550299/1566604 journalPrism, ownedprocesses gone/unitsinactive0success.

Performance preflight advisory identifies missing NativeFrameProbe observer in prepared command/template (runtime-probe lacks it),180/185s timing bounds and six-batch1800s service budget. Main notified to supply observer and align timeouts/budget before measurement; no new numerical acceptance threshold. Before/after existingclass entries identical aside from added plugin/markers/config and registration metadata. Original fullscope maintained; no fullstack promotion, assist owns no runtime.

### Owner continuation: private atlas lifecycle with active BSL (2026-12-03)

The private v3 lifecycle agent on exact pinned OptiForge 1.4.0/OptiFine K1 pre2/BSL 10.1.2 v15 completed 73/73 commands, two active shader readbacks, nine visually reviewed indoor/surface originals, no atlas arity/access/reflection or shader/GL errors, clean game exit and exact owned Xvfb/game/launcher cleanup. Three expected live transformations and hashes are retained in `research/forge2612-atlas-lifecycle-bsl-v15-result-20261203.json`. The images show readable Ghost/Wraith bodies and all seven affected surface categories; they do not isolate normal/specular PBR channels or a custom Forge sprite loader. This is still a private diagnostic, not a rebuilt production JAR or a promoted stack row.

The matching private Complementary 5.7.1 active/surface v16 finished with 73/73 acknowledged commands, two active shader readbacks, nine root-inspected readable Ghost/Wraith/surface originals and 16/16 verified capture hashes. Its atlas-agent log records all three expected live class transforms. There were no atlas arity/access/reflection, shader backend/compile or GL invalid-operation diagnostics. The game exited cleanly; its exact unit was inactive/dead/success and its owned launcher, Xvfb and game PIDs were absent. See `research/forge2612-atlas-lifecycle-comp-v16-result-20261203.json` and the full `stack-revisit/26.1.2-forge-optiforge140-k1pre2-atlas-lifecycle-comp-v16/report.json`. This remains a private trial. The global Forge-hook null fallback would violate the no-OptiFine call path's non-null contract, and no custom Forge sprite-loader semantics were tested, so this agent is not integrated into the production artifact and no matrix row is promoted from it. Continue the original published-stack full disabled check and the matched before/after current-artifact frame-time comparison; retain the published atlas warning as a separate upstream bridge limitation unless a safely scoped repair is qualified.

The exact published OptiForge 1.4.0/K1 pre2 installed-disabled full packaged v17 on final JAR `2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484` completed 121/121 acknowledged scene/state/surface commands, 12 inactive shader readbacks and 43/43 verified capture hashes. Root inspected all 35 behavior originals: Ghost faces remained legible in six scenes and state controls; Wraith face and arms were visible, while its torso retained the faint/transparent authored shader-off look. Damage controls were red, invisibility hid both entities, spectator views were faint, and visible outlined geometry kept readable interiors. Movement endpoints are stills and do not prove continuous animation. All seven affected surface views were readable; the Infuser image has an empty output and is not crafting-output proof. No shader backend/compile/black-scene failure was recorded. The published atlas `8 expected: 7` reflection warning persisted without an observed required surface failure. Game exit was clean; exact unit and owned PIDs were verified stopped. Full report and per-image hashes are in `research/forge2612-optiforge-disabled-full-v17-result-20261203.json` and `stack-revisit/26.1.2-forge-optiforge140-k1pre2-disabled-full-packaged-v17/report.json`. The paired before/after frame-time comparison and scoped full-stack composition remain open; acceptance counts are unchanged.

The current outline pass has now been compared with the earlier packaged artifact in the same exact Forge 64.0.8/OptiForge 1.4.0/K1 pre2/Complementary 5.7.1 indoor Wraith scene. Each arm saved three 1,800-frame ordinary and three 1,800-frame Glowing native interval samples (10,800 positive intervals per artifact), with matching scene/options/JVM/observer configuration, active shader readbacks, acknowledged Glowing state, raw hashes and clean owned-resource shutdown. The median of repeat medians changed from 27.391 to 27.793 ms ordinary (+0.402 ms, +1.47%) and from 27.152 to 27.762 ms Glowing (+0.610 ms, +2.25%); the median repeat p95 also rose 1.67% ordinary and 1.75% Glowing. Before Glowing had no distinct white active edge; after Glowing had a clear white edge and retained purple interior. These are whole native frame intervals with normal pacing, not isolated GPU-pass duration or a no-regression claim. The original requirement specified a before/after comparison but no numerical threshold. Both clients exited cleanly, their exact PIDs/units stopped, and no shader backend error was recorded. See `research/forge2612-comp571-outline-perf-paired-v1-result-20261203.json` and the two raw `stack-revisit/26.1.2-forge-optiforge140-k1pre2-comp571-outline-perf-{before,after}-v1/` reports. Scoped original-row composition remains open; full acceptance counts have not changed.

The corresponding exact BSL 10.1.2 before/after pair is also complete on the same pinned Forge/OptiForge/K1 stack, with three 1,800-frame ordinary and three Glowing raw samples per artifact, acknowledged native Glowing, active shader readbacks, hash-verified captures and clean exact owned-resource shutdown. Median-of-repeat-medians changed from 11.970 to 11.902 ms ordinary (−0.068 ms, −0.57%) and 12.408 to 12.452 ms Glowing (+0.044 ms, +0.36%). The BSL before image already showed a thin pale Glowing edge; the after image showed a stronger white edge with a dark outer border while keeping the purple interior. The mixed timing changes are descriptive whole native frame intervals, not proof of a universal speedup or zero pass cost. See `research/forge2612-bsl1012-outline-perf-paired-v1-result-20261203.json` and the raw `stack-revisit/26.1.2-forge-optiforge140-k1pre2-bsl1012-outline-perf-{before,after}-v1/` reports. The original comparison requirement has evidence for both published active packs; scoped acceptance composition and separate shader-integration rows remain open.

### Assist: active atlas-v15 and timing setup correction (2026-12-03)

Root directly inspected9 BSL10.1.2 originals: readable indoor entities, block day/night/lamp state, armor/sword, inventory, projectile forms and Infuser inputs. Empty output not craftingproof; no motion inference.73commands/allhashes verified,243activeprobes(6captureintervals/3bracketed),Infuserreadback10.634slater. Exact3transformation identities matchv14; bothlogs zeroatlas/API/SMC/linkageerrors, separateX11warning. Active default normal/specular codepath supported by source/defaults, not child/sampler or customfactory runtime proof. Private trialscope preserved.

Clean game exit;forced1676328journalPrism;1666051/1676283/1676328/1676692gone,unitinactive0success;X90reusedNeo v34. No assist runtime. Timing preflight followup confirms bothcommands now attach exact cf2e660 observer with run-specificprefix, verified180sagent/185sreader. Sceneinputs match; existingclassbytes unchanged across before/after. Sixbatches allow1170ssampling/warmup within1800sservice,leaving630sforqueue/setup/cleanup; longadmission still consumesbudget. No measuredperformanceclaim or automatictimeoutincrease; main notified.

The [v34 targeted private retry](stack-revisit/1.20.2-neoforge-publisher-outline-restored-bsl-v34/report.json) used the repaired OCR and a candidate that also restored OptiFine's recorded program after native outline drawing. It completed 62/62 commands, 61 hash-verified captures, Ghost/Wraith and vanilla-sheep active outlines and sheep shader-off control, and a clean game exit. These outline captures were visually reviewed. The previous matrix-uniform errors did not appear, but two `alphaTestRef` GL 1282 errors remained, so the candidate is not an error-free fix. Exact bound-program and uniform identities still need diagnosis; full BSL/Complementary coverage and public publisher stacks remain incomplete. The owned Xvfb, game, launcher and scope stopped; the launcher required SIGKILL after SIGTERM.

### Assist: atlas native-caller guard and Neo renderer reconciliation (2026-12-03)

Exact nativeForge64 SpriteLoader stores public factory result directly then dereferences sprite contents during stitch; it has no nullable fallback. Therefore private OF-only trial default-null change must not become an unguarded public-hook production patch. Scoped advisory retains public nonnull contract and recommends nullable custom-only adapter at exact OF callsite; custom loader may itself return a plain sprite, so class equality cannot identify default result. No current production atlas bug claimed; current source had no atlas integration at review. Main notified.

Neo v22–v33 report independently verifies native living render cancellation (v26visible→absent→visible,224pre cancellations) and v29raw4980events across332frames with identical15eventsequence. Later v32/v33 failures retained: fourmatrixAPI events plus chat echo distinct in v32, zero matrixAPI but one alphaAPI in v33, bothmenu failures. Forge reference fourshadowcallbacks is not allstageequivalence. No new entityjoin cancellation, attachedcapability, removalnotification or allReflector execution claim. v34 live run untouched; prior accepted evidence preserved.

### Assist: Complementary atlas-v16 terminal review (2026-12-03)

All9 original behavior images root-reviewed: readable indoor Ghost/Wraith, day/night block textures and lamp states, armor/sword/inventory/projectile forms, Infuser inputs. Output empty; no crafting/motion inference.73orderedCHAT/allhashes verified;193activeprobes,7captureintervals/2bracketed,Infuserreadback9.590saftercapture. Exactthree transformations matchv14/v15; bothlogs zeroatlas/API/SMC/linkageerrors, separateX11warning.

Game exitedcleanly;forced1697794 journalPrism;1688263/1697739/1697794/1698096gone,unitinactive0success;X90reusedNeo v35. Rootvisual/identity-log/correlation reports saved,mainnotified. Active ordinary scene evidence does not demonstrate actualcustomfactory/samplerexecution or productionatlasintegration. Next main work remains scoped productionintegration and pairedperformance; originalfullscope retained,assistownsno runtime.

### Assist reconciliation: disabled packaged v17 (2026-12-03)

Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty source/evidence preserved, assist changes supporting reports and this append only. Full 16-artifact / 21-runtime / 60-stack / 110-configuration scope remains.

V17 installed OptiForge K1pre2 disabled: root directly reviewed 28 core/state originals; helper reviewed seven surfaces. Both damage captures visibly red, ordinary invisibility absent, faint spectator controls and white outlines with colored interiors present. Static captures do not prove continuous animation or crafting completion. See `reconciliation-assist-20261128/acceptance-analysis/forge2612-disabled-full-packaged-v17-root-visual-review.json` and its three linked audit reports. All 121 command responses and capture hashes correlate; 429 shader probes false. Exact packaged 2656dc mod and publisher 153116 bridge verified, runtime observer only, three marker applications; known atlas 8/7 warning remains. Clean game exit and Prism-only forced termination verified; all four owned PIDs gone, service inactive/dead/success. Display reuse by another named task is not a leak. Assist owns no runtime.

Next: main owner reconcile this disabled evidence and packaged v8/v9 affected outline evidence with explicit unchanged-scene carry-forward using `forge2612-packaged-v8-v16-original-row-coverage-map.json`; retain private atlas v14-v16 identity separation and outstanding performance comparison. No aggregate acceptance promotion made here.

### Assist reconciliation: v34 interior caveat and performance sampler (2026-12-03)

Read-only correlation saved in `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-v34-independent-command-correlation.json`: 62 ordered command responses, all 61 PNG hashes and preserved inputs match, 594 probes show ON/OFF/restores. Native hurt checks are positive; precise capture overlap is not asserted. Alpha-uniform errors remain. Root directly inspected three sheep originals and confirmed active-outline interior differs visibly from before and disabled controls; see `neoforge1202-v34-sheep-root-visual-caveat.json`. Do not accept interior preservation solely from visible edges. Main owner notified; source/pixel helper reports follow.

Forge2612 performance before-v1 observer advisory verifies actual live agent paths and deadlines, with two completed 1800-positive-frame ordinary batches. No sampling-path failure found; full before/after comparison remains incomplete. Continue the main owner's active comparison and NeoForge v37 diagnosis without duplicate runtime actions. Assist owns no runtime and leaves the full target matrix unchanged.

### Assist follow-up: alpha probe and raw timing statistics (2026-12-03)

`neoforge1202-v34-v36-alpha-uniform-delta-review.json` confirms only ShaderUniform1f changes in v35/v36, both observational, and no fix: v36 samples one bound-program mismatch at the error millisecond during block-entity alpha restoration. Sampling is not synchronous causal proof; v37 is already owner-controlled.

`forge2612-comp571-outline-perf-before-v1-independent-statistics.json` snapshots five completed batches (9000 positive samples, unique tokens); sixth batch/final report were pending. `forge2612-frame-observer-measurement-scope.json` records observer/source semantics: native frame intervals, not isolated GPU pass timings. No after result or aggregate promotion claimed. Full scope and ownership unchanged.

### Assist: complete before-performance samples (2026-12-03)

Before-v1 now has six completed native-frame batches / 10800 positive samples. Updated `forge2612-comp571-outline-perf-before-v1-independent-statistics.json` crosschecks all six final-report raw hashes, counts, states, repeats, medians and p95 values; all match. Independent means and p99 are supplemental. Root directly reviewed both scene originals in `forge2612-comp571-outline-perf-before-v1-root-visual-review.json`: Wraith readable, no distinct active Glowing outline, second floor darker. This is the earlier defect artifact; performance comparison must retain the visible behavior difference.

Service `ut-forge2612-comp571-outline-perf-before-v1.service` independently observed inactive/dead with MainPID0 and harness PID1725312 gone. Detailed owned-process cleanup audit follows separately. After run/comparison remain pending; full scope unchanged, no acceptance promotion, assist owns no runtime.

Before-v1 detailed terminal follow-up: `forge2612-comp571-outline-perf-before-v1-terminal-correlation.json` verifies 25 command responses, 908 active probes, six batch hashes and all input/capture hashes. Native Glowing1b readback confirmed; restored false merge and absent-tag readback retained. All owned harness/X/Prism/game PIDs gone; forced PID1725413 journal-confirmed Prism, service successful. X90 reuse belongs to Neo v37. Exact raw-batch time overlap not claimed because raw files omit wall bounds.

### Assist: v37 terminal diagnostic limitation (2026-12-03)

`neoforge1202-v37-alpha-program-identity-delta-review.json` verifies all three artifact hashes and final 446 tuple changes. Same alpha-uniform API error and paired SMC remain; zero sampled mismatches means the probe missed the failing transient, not that it was fixed. Shader name is written at ShaderInstance.apply entry, not successful binding; v36 bound-program12 remains unidentified. Root four-original visual observations are in `neoforge1202-v37-four-state-root-visual-review.json`; visible damage tints and outlines do not resolve v34 sheep interior caveat. Report says clean exit/no forced PIDs; this entry does not independently certify every cleanup resource.

Saved authoritative audit still reads 94/110 configurations complete and overall false. Broader scope retained. Assist is checking current Forge26.2 reconciliation and older Comp5.9.3 outline review gaps for precise next actions, while main owner handles performance after-run and NeoForge diagnosis. No matrix/source/runtime mutations by assist.

### Assist: historical audit supersession and Forge26.2 remaining work (2026-12-03)

Clarification to the earlier saved-audit count: 94/110 is the historical configuration audit, not an exhaustive current unresolved queue. `historical-outline-31-52-92-reconciliation.json` independently verifies existing acceptance-matrix supersession records for Forge1.20.1, 1.21.1 and 1.20.2 Comp5.9.3 outlines: six images/four reports match saved passing reviews and exact pack fed6c879 bytes (including C59.zip alias). Retain these accepted scopes; no replay or historical result rewrite needed. Overall completion is still unproven, but do not reopen these three rows from stale audit gaps.

`forge262-original-configurations-next-uncovered-map-20261203.json` records current remaining exact configurations. K2pre1 disabled v7 supplies a working CPU3/defaultCustomItems admission recipe for uncovered disabled scenes. Active pre1 needs response to its confirmed unconditional shader-disable guard; repeated selection is not a changed precondition. Pre5 indoor diagnostics and private v62 remain distinct; retained Oculus accepted scenes and source/performance evidence must not be discarded. Main owner notified. Assist owns no runtime; no matrix/source mutation made.

### Assist: actual performance configuration equivalence (2026-12-03)

`forge2612-outline-performance-paired-configuration-audit.json` compares retained before and actual live after options.txt/optionsof.txt/optionsshaders.txt: all parsed values identical. Relevant JVM flags match after normalizing run paths. Exact Forge64.0.8 injected sources establish maxFps260 as unlimited, not a260FPS ceiling. Both use minimized-only inactivity throttling; no AFK inference. Root reviewed ordinary after image (`forge2612-comp571-outline-perf-after-v1-root-visual-review.json`); Glowing image/final correlation/cleanup pending. First after raw batch has1800positiveinteger samples, but no full comparison is claimed. Live after owner remains main task; assist performs no runtime input.

### Assist: paired outline performance raw result (2026-12-03)

`forge2612-outline-performance-paired-independent-statistics.json` verifies all12rawbatches (21600positive samples, six distinct tokens each arm). Median-of-repeat-medians ordinary27.3910965→27.7927305ms (+0.401634ms,1.4663%); Glowing27.152345→27.7621535ms (+0.6098085ms,2.24588%). These are observed native whole-frame intervals for the matched pair, not isolated GPU cost or an invented pass/fail threshold. Root after visual report now includes both originals: missing-before Glowing white edge restored, purple interiors retained. Actual paired settings were previously verified. Final after report/cleanup were pending at statistics snapshot; do not claim terminal completion from these raws. Main owner notified; broader matrix remains incomplete.

Paired-run terminal follow-up: `forge2612-comp571-outline-perf-after-v1-terminal-correlation.json` verifies25command responses,804activeprobes, all inputs/captures/sixbatchhashes. Game clean; forced1743997 confirmedPrism; allfourownedPIDs gone and service inactive/dead/success. X90 now belongs to Neo v38, not leak. Root visual hashes match final report; linked paired-statistics finalsummary crosscheck follows in same report. This closes scoped run lifecycle, not broader matrix.

### Assist: finalized performance crosscheck and v38 mismatch (2026-12-03)

Paired statistics final report crosscheck complete: `forge2612-outline-performance-paired-independent-statistics.json` SHA8e2c136f3f413246a0c0a031568f4a0dcffc27a3ee5eff3eb1c8491ab2851660 verifies every after-summary field and links terminal audit; no pending summary verification remains.

`neoforge1202-v38-sticky-alpha-identity-review.json` verifies three artifact hashes and synchronous pre-upload values uniform23/bound12/active23/location10, retained after the same alpha1282 error. Last attempted native shader outline#135 has a different ID, so cannot identify bound12. Only ShaderUniform1f differs v37→38: improved observation, no rendering fix. Remaining question concerns who bound12 and ordering around endBlockEntities. Terminal report says clean/noSIGKILL; broader resource-cleanup not independently certified by this entry. Main notified; no duplicate runtime probe.

Live acceptance-matrix still has18/21 runtime rows and42/60 stackchecks complete; remaining rows NeoForge1.20.2,Forge26.1.2,Forge26.2. Historical94/110 audit remains separate and superseded rows are retained. Assist owns no runtime and does not edit matrix/source.

### Assist: Forge2612 coverage and package evidence addendum (2026-12-03)

`forge2612-packaged-v8-v17-performance-coverage-addendum.json` supplies scoped updates for full disabled v17, baseline v13, packaged outlines v8/v9, completed Complementary timing pair, and explicit unchanged ordinary-scene carry-forward from d04b. It independently rechecks all3965sourcehashes in2656dc provenance (zero missing/changed), matching successful pinned-build log hash, ZIP integrity and no duplicates. Generic missing-source/build claims are unsupported. Remaining private-atlas versus production/install-contract distinctions stay open; neither private trial nor whole-JAR timing alone resolves them. BSL timing is live, not complete.

`forge2612-bsl1012-outline-perf-before-v1-launch-snapshot.json` records actual Java25 game1761765 with ownedmain1761359/X1761383/Prism1761430, exact d04b/BSL10.1.2/bridge/observer identities and isolated display/audio. Launch verification is not activation or sampling acceptance. Main owner notified; assist owns no runtime, no matrix/source changes.

### Assist: exact native-Iris Wraith delta (2026-12-03)

`forge2612-native-iris-c0-d04-2656-artifact-delta.json` compares actual JAR entries: c0e94e→d04 changes only WraithRenderer.class and adds wraith_shader.png. New texture selects only while shaders active;890 formerly transparent pixels become alpha255/221 and3402RGB values differ. All other preexisting entries, including Ghost/model/entity/lighting policy, are identical. d04→2656 leaves these entries unchanged and adds optionalOptiFine hooks/config/registration.

Preserve unchanged Ghost/surface/mechanical/disabled scopes. Existing same-stack d04 indoor Wraith evidence covers newtexture in bothpacks and can carry to2656. Reconcile only uncovered affected activeWraith otherfive scenes, texture-sensitive states and restoredON behavior; separate final package admission for new registration. No new full campaign or acceptance promotion. Main owner notified; BSLbefore performance remains running under its ownership.

### Assist: BSL before-performance evidence (2026-12-03)

`forge2612-bsl1012-outline-perf-before-v1-independent-statistics.json` verifies six1800positive-sample batches, unique tokens; ordinary median-of-repeat-medians11.9698885ms, Glowing12.4079755ms. After comparison remains pending. Root two-original review confirms BSL already shows a thin pale edge before the repair, with purple interior and warm haze; do not reuse Complementary missing-edge wording. Both capture hashes match finalreport.

`forge2612-bsl1012-outline-perf-before-v1-terminal-correlation.json` verifies25command responses,527activeprobes, all input/capture/sixrawhashes. Game clean; forced1761430 journal-confirmedPrism; all fourownedPIDs gone and service inactive/dead/success. X90 reuse belongs Neo v39, not leak. Finalstatistics summary crosscheck follows in same report. Main notified; no fullmatrix claim.

### Assist: Neo v39 flush-order evidence (2026-12-03)

`neoforge1202-v39-alpha-flush-order-review.json` verifies diagnostic-only Shaders/ShaderUniform1f deltas and retained alpha1282. Sticky uniform23/bound12/active23/location10; recorded flush before/after both12/23. This supports mismatch preceding the observed flush, but latest-value properties lack call IDs/nesting and are not a complete timeline. Last native outline#135 still differs from bound12. Exact source orders flush, alpha restoration, then new program binding. Binder12 remains unidentified; observation is not a repair. Main notified, and separate cleanup audit checks forced1772996 rather than assuming it is game or Prism. No runtime/source changes by assist.

V39 cleanup follow-up: `neo1202-alpha-flush-probe-bsl-v39-cleanup-audit.json` confirms forced1772996 is Prism by journal executable, all threeowned X/Prism/game PIDs absent, exactscope inactive/dead/success and oldcgroup gone with noownedlisteners. No explicit port was recorded, so no fabricated exactportrelease claim. X90 is now owned by BSLafter Forge service.

### Assist: BSL after actual configuration (2026-12-03)

`forge2612-bsl1012-outline-performance-paired-configuration-live-snapshot.json` verifies actualgame1778519 Java25 in ownedservice, staged2656dc mod/BSL934a1f/bridge153116 hashes, observercf2e660 exact after/native-frame prefix. All three actual options files match before parsed values; selected JVM flags match after normalizing run paths. Launch/configuration evidence only: no timing comparison or terminal claim. Main owner retains runtime control; assist owns none.

### Assist: BSL matched timing result (2026-12-03)

`forge2612-bsl1012-outline-performance-paired-independent-statistics.json` verifies12batches/21600positive samples and all final summaries. Ordinary median-of-repeat-medians11.9698885→11.901845ms(-0.0680435ms,-0.56846%); Glowing12.4079755→12.4524055ms(+0.04443ms,+0.35808%). Observed whole-frame differences, no invented threshold or isolatedGPU cost. Root after visual report hashes match finalreport: brighter/thicker whiteoutline with darkouteredge, purpleinterior preserved; before already had thinwhiteedge. Warmhaze occurs both arms. Detailed aftercleanup audit pending separately, unitinactive/MainPID0 observed. Main notified; fullscope remains incomplete.

BSLafter lifecycle follow-up: `forge2612-bsl1012-outline-perf-after-v1-terminal-correlation.json` verifies25actualCHAT/476activeprobes and all input/capture/sixbatchhashes. Clean game; forced1778101 journal-confirmedPrism; all fourownedPIDs gone, unitinactive/dead/success, oldcgroup gone, noownedlisteners. X90 reuse belongs Neo v40. Scoped matchedpair evidence complete; broader matrix untouched.

Assisting audit continuation (2026-12-03): NeoForge 1.20.2 BSL diagnostic v40 identifies the retained program-12 bind request through native EffectInstance/PostChain; the pre-call probe lacks call IDs/timestamps and the alpha-uniform GL error persists. Supporting identity, terminal-correlation and four-state visual reports are in `reconciliation-assist-20261128/acceptance-analysis/` with v40 in their filenames. All 56 command responses and saved input/capture hashes match, 143 probes are active, and exact owned processes/scope are released. Both hurt originals show pink/red and outline face/torso colors remain visible; bright Wraith arms and the earlier untested sheep-interior caveat are not erased. This does not promote the diagnostic to a repair or close a matrix row. Continuity remains `/home/braydon/Useful-Tools`, `codex/recovery-checkpoint-20261010`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty work is preserved (status snapshot `/tmp/ut-assist-status-current.txt`). Full 16-artifact/21-runtime/60-stack scope remains. Main owns the running packaged BSL surfaces-v18 client; assistant owns no runtime. Next assisting action: correlate fresh final-JAR surfaces evidence after main finishes, while retaining accepted scoped rows.

Assisting BSL packaged-surfaces-v18 terminal reconciliation (2026-12-03): `reconciliation-assist-20261128/acceptance-analysis/forge2612-bsl1012-packaged-surfaces-v18-terminal-correlation.json` verifies 73 actual command responses, all preserved inputs/native capture hashes, and 213 active probes. Six of nine behavioral captures contain probes; inventory/projectile/Infuser captures are bracketed. Infuser slot readback is 8,319 ms after GUI capture, not simultaneous. The finalized `forge2612-bsl1012-packaged-surfaces-v18-identity-pixel-review.json` directly reviews all nine originals on production artifact 2656dc with BSL 934a1f and no private atlas agent. Ghost/Wraith and seven surfaces are readable; known atlas 8-versus-7 hook deactivation and X11 warning remain recorded. Game1792548, X1792148 and Prism1792195 are gone; forced termination was journal-confirmed Prism, service inactive/dead with success, cgroup gone and no owned listeners. Complementary final packaged surface evidence remains outstanding. This scoped result does not certify custom atlas-factory parity or unseen animation/crafting behavior.

Assisting NeoForge 1.20.2 v41 live visual audit (2026-12-03): `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-v41-available-originals-pixel-review.json` directly reviews 25 new originals and compares the three matching v34 sheep controls. The earlier caveat persists: the active outlined sheep loses broad pale wool to a brown center, while before and shaders-disabled controls retain broad pale wool. A visible white edge does not establish preserved interior. No causal attribution to the alpha binding error is made. Entity damage, invisibility, spectator and restored shader-state observations remain scoped in that report; the live run has no terminal/cleanup verdict yet. The companion v41 source review records the guarded postprocess restore and remaining ShaderInstance diagnostic probe. Next action is terminal correlation and further owner diagnosis of the preserved sheep-interior issue, not acceptance promotion.

Assisting v41 terminal addendum (2026-12-03): `reconciliation-assist-20261128/acceptance-analysis/neo1202-entity-post-restore-bsl-v41-terminal-correlation.json` verifies all 62 actual command responses and input/capture hashes, 602 probes (395 active), and three OFF/restoration cycles ending active. No GL error lines occur; narrator libflite diagnostics remain. There is no capture-interval journal, so exact exposure overlap is not claimed. Game1799971/X1799577/Prism1799628 are gone, scope inactive/dead success, cgroup gone/no owned listeners; forced PID is journal-confirmed Prism. All 25 reviewed originals now match the final report. The sheep interior caveat persists, independently confirmed by root on the three originals; the command sequence changes Glowing without a Sheared/Color command, which narrows script explanations but is not a full NBT assertion or proof of renderer cause. The binding-error result is distinct from the unresolved visual result. Complementary v18 is owned by main (harness1816670/game1817033); assistant owns no runtime.

Assisting Complementary packaged-surfaces-v18 terminal reconciliation (2026-12-03): `reconciliation-assist-20261128/acceptance-analysis/forge2612-comp571-packaged-surfaces-v18-terminal-correlation.json` verifies 73 actual command responses, all preserved input/native capture hashes, and 224 active probes; all nine behavioral capture intervals contain active readbacks. The Infuser slot readback matches its hash but is 11,076 ms after GUI capture. The finalized pixel review (same prefix, `-pixel-review.json`) directly inspected nine originals and confirms final production 2656dc, published bridge 153116 and Complementary 24a20634 identities; no private atlas agent. Known atlas 8-versus-7/deactivation warnings remain explicit. Game1817033/X1816696/Prism1816743 are gone, service inactive/dead success, cgroup gone/no owned listeners; forced PID was journal-confirmed Prism. Both BSL and Complementary final packaged surface runs are independently audited; no atlas-factory parity, animation/crafting or entire-row promotion is implied. Matrix still read 18/21 runtimes and 42/60 stacks at this audit. Main owns subsequent Neo full-v42; assistant owns no runtime.

Assisting consolidated evidence pointer (2026-12-03): `reconciliation-assist-20261128/acceptance-analysis/forge2612-final-bsl-performance-agent-free-v18-evidence-addendum.json` joins final paired frame statistics/configuration/lifecycle for both published packs and final v18 surface pixel/terminal audits. Referenced 24 raw frame-batch hashes and 18 reviewed image hashes were rechecked. It supersedes the previous supporting addendum's pending BSL performance and pending fresh agent-free surface checks, while retaining known atlas-factory limits, separate native Iris rows 0/1 and full original scope. Main retains acceptance authority. Separately, `neoforge1202-v42-configuration-source-snapshot.json` verifies v42 uses all three unchanged v41 artifacts and retains the shader-name probe; only requested full-scene/surface coverage expands. Terminal evidence and the sheep-interior issue remain unresolved at this snapshot.

### 2026-12-03 final packaged Forge 26.1.2 published-stack reconciliation

The exact published OptiForge 1.4.0 / official OptiFine K1 pre2 / pinned Forge 64.0.8 installed-disabled, BSL 10.1.2, and Complementary Reimagined 5.7.1 checks are now **complete as scoped stack checks** on packaged artifact SHA `2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484`. The [integration record](research/forge2612-publisher-stack-scoped-integration-20261203.json) maps the original requirements to hash-bound evidence: full no-loader and installed-disabled runs, retained ordinary scenes whose rendering classes/textures did not change, fresh final-artifact outline/state/toggle checks, fresh BSL and Complementary seven-surface captures without a private atlas agent, paired before/after frame-time measurements, strict pinned build/server smoke, and verified owned-process cleanup. The old full-run menu OCR failures and old missing-outline result remain in their original reports; their captures were not relabeled as fresh. The measured Glowing frame-time changes are +0.36% for BSL and +2.25% for Complementary in matched whole-frame samples, with no zero-cost claim.

The published bridge still logs `ForgeHooksClient.loadTextureAtlasSprite` hook deactivation (`8 expected: 7`). Required default mod surfaces were readable in the saved runs; custom sprite-loader callback parity is unverified. This limitation is recorded without presenting the private atlas agent as a packaged fix. The separate shader-integration checks 0/1 on Forge 26.1.2 remain incomplete and the Forge runtime row stays incomplete. The authoritative counts are **18/21 runtime targets, 45/60 exact stack checks, and 94/110 historical exact configurations**. The original 16-artifact goal remains open, including NeoForge 1.20.2 and Forge 26.2. Missing `/tmp` files alone do not invalidate accepted, hash-bound checks; reconstruct inputs by identity and retest only changed relevant inputs, unverifiable claims, or uncovered scenarios.

The [historical manifest re-audit](research/historical-matrix-audit-after-publisher-20261203.json) still reports **94/110** complete across 110 exact original configurations, with all 21 target names present. Its nonzero exit is the expected incomplete-result signal, not a new regression. A bounded [separate integration publisher/API search](research/forge2612-separate-shader-integration-release-search-20261203.json) found no Forge 26.1.2 Iris, ForgeOculus, or Oculus version in the inspected official project metadata; it does not prove incompatibility or close checks 0/1.

Assisting NeoForge BSL full-v42 terminal reconciliation (2026-12-03): all 42 behavioral originals are directly inspected and match final report `da606cb765efdc96ec59f0a36b61335673e91a8be5ba692cbfaa8707000d522f`: ten environment views in `neoforge1202-v42-environment-root-visual-review.json` and 32 indoor/state/sheep/surface views in `neoforge1202-v42-indoor-states-surfaces-pixel-review.json`, under `reconciliation-assist-20261128/acceptance-analysis/`. The terminal-correlation report verifies 121 actual command responses, all preserved input/capture hashes, 797 probes (590 active), three OFF/restoration cycles ending active, and no GL error lines. Narrator libflite diagnostics remain. Ghost/Wraith native hurt readbacks are 9/10 ticks; absent interval journal prevents exact-exposure claims. All seven surfaces are readable; Infuser output remains empty, with no crafting/motion inference. Sheep interior defect persists in fresh before/active/disabled comparison. Clean exit has no SIGKILL; game1824707/X1824358/Prism1824409 are gone, scope inactive/dead success, cgroup gone/no owned listeners/X90 lock absent. V42 retains v41 candidate artifacts and shader-name diagnostic probe; this evidence does not establish production package closure or resolve the visual defect. Main retains implementation/matrix ownership; assistant owns no runtime.

Assisting acceptance reconciliation (2026-12-03): `reconciliation-assist-20261128/acceptance-analysis/forge2612-publisher-stack-promotion-independent-reconciliation.json` independently verifies all 20 final integration evidence hashes and matrix observation hashes for Forge26.1.2 publisher checks 2/3/4. Required/scenario lists remain unchanged. Actual current totals are 18/21 runtimes and 45/60 stacks; separate Iris checks 0/1 and the Forge26.1.2 runtime remain incomplete. Fresh v18 final-JAR surfaces, paired pack-specific frame results, state/outline/toggle evidence and scoped old ordinary-scene carries are explicitly composed. Known atlas-factory limitations and historical failures remain; no generic parity claim. Earlier 42/60 snapshots are historical. Neo v43 configuration is separately recorded: exact v42 candidate artifacts and retained name probe, Complementary5.9.3 fed6c879, live results pending.

Assisting Iris history distinction (2026-12-03): `reconciliation-assist-20261128/acceptance-analysis/forge2612-native-iris-7a840-source-provenance-addendum.json` distinguishes earlier 7a840 pipeline full runs from c0 native-menu-final runs. Across 3,959 shared source entries, three menu inputs changed (SpectralInfuserMenu, ModMenuTypes, SpectralInfuserBlock); later c0 menu-final evidence covers that repaired path. Exact 7a840 JAR bytes were not located in the bounded search, so this is a source-provenance comparison, not a complete ZIP byte comparison. Existing c0→d04→2656 byte-delta evidence remains separate and valid. Compose the later menu coverage with affected Wraith evidence rather than blanket-carrying the old GUI or restarting unaffected checks. Root also inspected ten v43 environment originals; their hash records and remaining weather/state correlation are in `neoforge1202-v43-environment-root-visual-review.json`.

Assisting NeoForge Complementary full-v43 terminal reconciliation (2026-12-03): 42 originals directly inspected and final-hash matched (10 root environment +32 helper indoor/state/sheep/surfaces); the sheep pale-wool-to-brown-interior issue independently persists with this exact Complementary5.9.3 pack. All 121 commands match ordered actual CHAT feedback, and input/capture/fixture hashes match. Terminal-correlation report verifies the actual `minecraft:weather_check` raining=true predicate and conditional rain markers 134/101 ms before Ghost/Wraith screenshot saves; clear follows each by 637 ms. This establishes nearby server rain state, not visible streaks or exposure-wide proof. No GL error lines, but eight OptiFine BOOL/FLOAT expression warnings across four reload times and narrator warnings remain. Game1844797/X1844407/Prism1844457 are gone; forced PID is journal-confirmed Prism; scope inactive/dead success, cgroup gone/no owned listeners. New main-owned Iris QA6 BSL run reuses X90; assistant owns no runtime. Supporting reports are under `reconciliation-assist-20261128/acceptance-analysis/` with v43 in their filenames; no matrix promotion or candidate package closure is claimed.

Assisting final-artifact Iris QA6 BSL live audit (2026-12-03): exact production2656dc/Iris92db/Sodium80c, pinned Forge64.0.8/Java25 and Xvfb/null-audio isolation verified in `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa6-final-bsl-live-identity-review.json`. Debug logs admit the optional OptiFine config with two empty native markers and skip the absent virtual OptiFine class; this is observed no-OptiFine package-registration evidence, not full-stack acceptance. Root reviewed ten fresh environment originals; faces and full Wraith body are readable including low light, with rain streaks/splashes visible. Helper reviewed 14 additional available originals and matched capture records. Its Ghost damage still is green without clear hurt tint; actual hurt-state/capture timing must be correlated before attributing cause. Both visual reports retain pending terminal/state coverage. Main owns the client; assistant owns no runtime.

Assisting Iris QA6 BSL final-v1 terminal audit (2026-12-03): 41 actual behavioral originals are directly reviewed and final-hash matched (10 environment +31 indoor/state/supplemental-spectator/surfaces). All 119 actual CHAT command responses and retained input/native/framebuffer hashes match; 865 shader probes include four OFF/restoration cycles. **Actual log discrepancy:** the report has empty shader backend diagnostics, but five Iris/FATAL ERROR lines at 11:37:11 name missing `outline_no_cull` and `entity_outline/0..3` override programs. These are preserved in `forge2612-irisqa6-bsl-final-full-v1-terminal-correlation.json`; do not report this run error-free. X11 cursor and other recorded warnings remain. Cleanup is verified; forced1864775 was journal-confirmed Prism, all owned processes gone and service inactive/dead success. Ghost damage stays green with no native hurt probe enabled: F2 occurred 495 ms after accepted damage, so no hurt-at-exposure result follows. `forge2612-irisqa6-bsl-native-damage-capability-review.json` verifies both supported flags `--native-spectral-commands --native-damage-probe` for a targeted Ghost indoor/state retry; acknowledgement is pre-exposure, with fresh pixels still required. All supporting reports reside in `reconciliation-assist-20261128/acceptance-analysis/`. Main owns subsequent runs; no acceptance promotion is claimed.

Assisting source diagnosis (2026-12-03): exact Iris92db source/class review in `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa6-outline-override-source-review.json` locates five missing-program errors in an overbroad override lookup. Native outline geometry and four outline postprocess pipelines lack override mappings; lookup logs FATAL and already falls through to native compilation. A proposed precise native-auxiliary-pass exemption must preserve unknown world-program diagnostics; do not map native postprocessing to entity ShaderKeys. This is a source-supported classification repair hypothesis, not an implemented or visually proven fix. Separately, Neo v44 terminal audit verifies 56 command responses/all hashes and 145 active probes. Its sprite observer records only absent/absent then water32/lava20, not animation correctness. Exact owned cleanup is verified, with forced PID1879629 journal-confirmed Prism; main's subsequent Iris Complementary run owns the reused display.

### 2026-12-03 separate Forge 26.1.2 Iris QA diagnostic

The final packaged Forge artifact `2656dc...` was run against private Iris QA6/Sodium QA5 with BSL 10.1.2 and Complementary 5.9.3; the [BSL result](research/forge2612-iris-qa6-final-packaged-bsl-full-diagnostic-v1-result.json) and [Complementary result](research/forge2612-iris-qa6-final-packaged-comp593-full-diagnostic-v1-result.json) retain 119/119 accepted commands each, 48/49 verified capture hashes, active/off shader readbacks, sampled visual findings and clean owned-process cleanup. Both raw client logs contain **five `Iris/FATAL` missing native outline override-program errors** that the harness summary omitted; the exact source path and classification are in the [source audit](research/forge2612-irisqa6-outline-override-source-audit-20261203.json). Native fallback produced visible outlines, but neither private stack is qualified or substituted for a published release. Ghost damage stills are green without synchronized hurt-state proof, so a [targeted native hurt run](research/forge2612-iris-qa6-bsl-final-ghost-native-hurt-diagnostic-v1-command.json) is queued under the shared GPU lock. It will check actual client hurt time before capture. The Forge 26.1.2 separate stack checks 0/1 and runtime row stay incomplete; matrix counts remain **18/21 runtimes, 45/60 stacks, 94/110 historical configurations**. The prior full-run harness path under `/tmp` is missing; its saved hash-bound report remains historical evidence, while these new runs used a durable, separately hashed harness.


### Assist Iris QA6 Complementary pixel reconciliation — 2026-12-03T18:53:35.957918+00:00

Branch `codex/recovery-checkpoint-20261010`; worktree `/home/braydon/Useful-Tools`; HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`. Existing work preserved. Current tracked dirty files:

```text
 M 1.20.1/forge/build.gradle
 M 1.20.2/forge/build.gradle
 M 1.20.2/neoforge/build.gradle
 M 1.21.1/forge/build.gradle
 M 26.1.2/forge/build.gradle
 M 26.1.2/forge/src/main/resources/META-INF/mods.toml
 M AGENTS.md
 M CONTRIBUTING.md
 M scripts/audit-spectral-evidence.py
 M scripts/audit-spectral-matrix.py
 M scripts/capture-dynamic-lighting.py
 M scripts/spectral_validation.py
 M scripts/validate-packaged-spectral.py
 M tests/spectral-qa/probe/Forge262GuiCheck.java
 M tests/spectral-qa/probe/Optifine2612K1AdmissionBridge.java
 M tests/spectral-qa/probe/Optifine2612K1AdmissionCheck.java
 M tests/spectral-qa/probe/OptifineGuiBridge.java
 M tests/spectral-qa/probe/OptifineOutlineBridge.java
 M tests/test_spectral_evidence.py
 M tests/test_spectral_validation.py
 M validation/dynamic-lighting-2.3.2/neoforge1202-private-stack-recovery-continuation.json
 M validation/shader-support-2.3.2/recovery/acceptance-matrix.json
 M validation/shader-support-2.3.2/recovery/implementation/README.md
 M validation/shader-support-2.3.2/recovery/implementation/current-matrix-audit.json
 M validation/shader-support-2.3.2/recovery/implementation/durable-non262-lane/forge1202-optifine-complementary593-active-a4e535-fresh-20261007/report.json
 M validation/shader-support-2.3.2/recovery/implementation/durable-non262-lane/forge1202-optifine-complementary593-active-a4e535-fresh-20261007/visual-review.json
 M validation/shader-support-2.3.2/recovery/implementation/durable-non262-lane/forge1211-optifine-complementary593-active-7c18a31-fresh-20261007/report.json
 M validation/shader-support-2.3.2/recovery/implementation/durable-non262-lane/forge1211-optifine-complementary593-active-7c18a31-fresh-20261007/visual-review.json
 M validation/shader-support-2.3.2/recovery/implementation/precipitation-control-runs/1.20.1-forge-active-optifine1-ComplementaryReimagined_r5.9.3-egl0-precipitation-controls-native-menu-hover-retry-short-pack-label-disk-backed-retry-single-copied-world/report.json
```

Full scope retained: 16 artifacts / 21 runtimes / 60 stacks and 110 historical configurations; last independently audited completion remains 18/21 runtimes and 45/60 stacks. Accepted publisher Forge 26.1.2 checks 2/3/4 are carried forward; this private Iris QA6 diagnostic does not promote separate checks 0/1.

Complementary 5.9.3 final private QA6 run now has all 41 originals directly reviewed, split between `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa6-comp593-final-environment10-visual-review.json` and `forge2612-iris-qa6-comp593-final-full-diagnostic-v1-helper-pixel-review.json` (final helper SHA256 `d6404aeab2117c8dcacf16b8054b7bb1c4f110e93fded53edff055a2de9d889e`). Full Wraith and Ghost faces remain readable; Wraith damage red, Ghost no clear hurt tint with exposure-time hurt still unverified. Rain images have haze without distinct streaks; weather correlation remains separate. Seven surfaces readable, Infuser output empty; no motion/crafting proof inferred.

Exact executed private v4 harness line1623 omits five raw Iris missing-override errors because its filter only matches OpenGL errors / Invalid argument type. Saved exact source/log hash diagnosis in `reconciliation-assist-20261128/acceptance-analysis/irisqa6-harness-backend-diagnostic-filter-gap.json` (SHA256 `56c7ea07fea0445d90d1be5db2b7e34cce7ac89b6189de149547a85b5e9fe916`). Main informed; no harness/source edits by assist.

Next action: finish independent Comp terminal/raw-error/cleanup correlation; audit main-owned queued native Ghost hurt retry when it produces current evidence. Main owns all runtime operations, source changes and matrix updates. Assist owns no clients/displays/audio/services and performed only saved-evidence reads and supporting document writes. Active unit snapshot: `ut-forge2612-irisqa6-bsl-ghost-hurt-v1.service` mainPID1892485 and `ut-neo1202-publisher-native-sprite-tick-bsl-v45.scope` both active; this snapshot authorizes no process/display action.

The repository harness now includes `[Iris/FATAL]` in backend diagnostics (`scripts/spectral_validation.py` and `scripts/validate-packaged-spectral.py`); 68 focused validation/evidence tests pass. This fixes future report classification only. The frozen v4 run reports were not rewritten; their raw-log error corrections remain in the two diagnostic result records.


### Assist terminal reconciliation — 2026-12-03T18:55:29.013861+00:00

Same branch/worktree/HEAD and full target scope as preceding assist handoff. Current matrix independently recounted: 18/21 runtimes, 45/60 stacks complete; NeoForge 1.20.2, Forge 26.1.2 and Forge 26.2 remain incomplete.

- `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa6-comp-final-full-v1-terminal-correlation.json`, SHA256 `ab43281b3654005ec632d06821542238d5f23d5398ae6e134cc6dda1cbe04ce1`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-native-sprite-tick-bsl-v45-terminal-correlation.json`, SHA256 `06584e148813773c5cd8732b9485d810d1474db058e42309b7cd2f1f8528315a`.
- `reconciliation-assist-20261128/acceptance-analysis/irisqa6-harness-backend-diagnostic-filter-gap.json`, SHA256 `922e870a571601be2edc90f6acb498fe2a890b06fc13a88062c9ce534da24da2`.

Comp QA6 terminal audit: 119 commands/readbacks, retained hashes and weather predicates verified; five raw missing-override errors retained, hurtTime at exposure unproven. Exact owned runtime cleanup verified; forced PID was Prism. Neo v45: 56 commands/readbacks, 144 active probes and retained hashes verified; 955 sprite records show changing numeric tick fields only, not visible animation/upload proof. Exact cleanup verified; forced PID was Prism. Main notified of both.

Repository classifier fix independently exercised against both actual saved Iris logs: captures five Iris FATAL lines from each. Historical frozen v4 reports remain unchanged. Filter-gap report hash above supersedes initial report hash by adding this follow-up verification. No runtime renderer fix inferred. Next: audit main-owned native Ghost hurt retry when capture/report evidence becomes available; main owns runtime/code/matrix. Assist owns no runtime.


Targeted native BSL Ghost hurt retry now resolves the prior green damage-capture uncertainty for this exact private QA6 stack: root directly viewed green control and pink/red damage originals, both terminal hashes match. Pixel report `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa6-bsl-native-ghost-hurt-v1-root-pixel-review.json` SHA256 `515e90fc39386919702e6c37b8872347811f49c5f0a467092fcc414751e838c6`. Terminal report `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa6-bsl-ghost-native-hurt-v1-terminal-correlation.json` SHA256 `7ab69cb05c242c53fe92060391220ccea3d4d87e643d7948372d8bc31e88f1f1`: recorded matching9ticks, retained final8tick ack3ms before F2 inside capture interval; no exact simultaneous exposure instrumentation claim. All35commands/hashes and99activeprobes verified, five Iris override diagnostics persist. Exact owned game/display/Prism cleanup verified; forced PID was Prism. No Complementary carryover. Main informed; remaining targeted ancillary pixels under review.

A targeted [native Ghost hurt result](research/forge2612-iris-qa6-bsl-final-ghost-native-hurt-diagnostic-v1-result.json) on private Iris QA6/BSL accepted 35/35 commands and verified 16/16 capture hashes. The client acknowledged a matching Ghost hurt token at 9 ticks immediately before the fresh capture; the directly reviewed original is pink/red. This resolves the earlier BSL green-still timing uncertainty for that private configuration, while Complementary Ghost damage still needs its own synchronized check if pursued. The private Iris outline override-list FATAL errors persist, and no matrix row changes. The run exited cleanly and its exact client, Prism, Xvfb and service resources were verified released.

Targeted BSL native Ghost retry visual review is now complete for all eight originals: root indoor/damage review plus `reconciliation-assist-20261128/acceptance-analysis/forge2612-iris-qa6-bsl1012-native-ghost-hurt-helper-pixel-review.json` SHA256 `3a2f1d74d9cb59d5d2b7e3c0a2cbfe0de7ca4f70f29b57110e472f185444ce98`. Six ancillary images terminal-hash matched: modest movement-pair position change only, invisible absence, faint spectator silhouette, white outline with readable face. Static frames do not prove continuous motion. Full scope unchanged; next assist work is read-only precise native entity-outline PostChain identity/hook research for owner implementation. No assist-owned runtime.

Read-only private Iris outline follow-up delivered to main: `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa6-outline-chain-identity-hook-advisory.json`, SHA256 `4dd5754ba0542c95159d48ade8dcb6be71d985dbba3deb915143bbefe9fb6cf7`. Exact PostChain.load successful RETURN can mark returned pipeline object identities only for native entity_outline root, before later compilation/draw. Existing RenderPipeline mixin metadata avoids broad name-prefix exemptions and retained global sets. This is a source-backed proposal, not implementation/build/runtime evidence; owner performs any changes and affected validation. No matrix status change.

Read-only first QA7 implementation snapshot reviewed: `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa7-outline-actual-source-review-v1.json` SHA256 `2235236ce0c3a715ea7ebd4555373940b26a04492d5ea84a50e6bdeefaf838a8`. That snapshot uses identifier matching, not actual chain/pipeline marking; same-name unrelated pipelines also bypass diagnostics and cull-outline is not classified. Main notified and inspected precise identity-hook advisory. No build/JAR/runtime success inferred from this source review, and no new acceptance gate imposed. Next assist action: inspect owner revised candidate source/package when available, preserving old snapshot as historical. Full matrix scope/accepted rows unchanged; assist owns no runtime.


Assist candidate sequence: initial QA7 JAR `f9cf6fd9e9dc7c02fe87802cda529ec878bcfec13f071f36fe995084b8342092` frozen in `reconciliation-assist-20261128/acceptance-analysis/qa7-package-snapshot-f9cf6fd9e9dc7c02/`; `forge2612-irisqa7-initial-package-delta-audit.json` records exactly metadata+override-mixin payload changes and compiled name guard. It is not the newer marker candidate.

Separate QA8 actual source review `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-outline-actual-source-review-v1.json`, SHA256 `25ad3d0d8650ad162a44ad689b9f15ad08202f48dc5423cfcca47c68c433648d`, found narrow native chain/object marking, exact static outline identities, required mixin registration, original vertex-format hook unchanged and unknown-unmarked diagnostics retained. No concrete source defect found. Main informed. New `build/forge2612-private-iris-qa8-outline-chain-diagnostic-build-20261203.log` says BUILD SUCCESSFUL with 11 Unsafe removal warnings; this is diagnostic compilation, not a zero-warning gate or runtime result. New JAR bytecode/package audit is in progress. Next: finish exact QA8 package linkage, then inspect owner isolated runtime evidence. Full16artifact/21runtime/60stack scope and accepted rows unchanged; assist owns no runtime.

QA8 exact package audit complete: `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-package-delta-audit.json`, SHA256 `2f7cb6b2188fb721b2530b83e8d3ea59ca3e99f283a7d176947787171e638f96`. Candidate `7f70521746dee49ec0d76bd16a72e60fab714c1088e848a59115a03810a6811e` has eight payload deltas vs QA6; bytecode carries object marking/admission and required registrations, all other entries identical. Matching diagnostic build succeeds with 11 warnings. Main informed. First runtime attempt unit `ut-forge2612-irisqa8-bsl-outline-v1.service` failed before game launch at vanilla-outline-control argparse guard; it does not test QA8. Actual sheep control also calls optifine_toggle, so guard-only relaxation would be incorrect for Iris. Main owns correction/retry. Next assist action: inspect corrected attempt runtime evidence and preserve this prelaunch failure separately. No matrix promotion; full scope retained.


Assist QA8 BSL v2 closure: all26 originals directly inspected and terminal-hash matched. Both damage captures pink/red; white outlines preserve readable green Ghost and purple Wraith interiors. Indoor/toggle and spectator controls reviewed. Exact QA8/main inputs,56command/readback pairs,314probes verified; raw Iris missingoverride/FATAL count0 versus QA6five. Nativehurt timing close toF2 is retained, not exact exposure instrumentation. Exact owned unit/PIDs/cgroup/listeners cleanup verified; forced PID1927826 was Prism. X90 subsequently belongs main Comp attempt; no assist runtime ownership.

- `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-bsl-v2-root-damage-outline-pixel-review.json`, SHA256 `19325b2d8212c9d6dd3e87dbe02b240b67f2875e92ff08c0052f5296733dcc64`.
- `reconciliation-assist-20261128/acceptance-analysis/forge2612-iris-qa8-bsl-native-v2-indoor-toggle-pixel-review.json`, SHA256 `2f622cd8aebca2d597141ab406fbf89f5b8bb7a64fc7bb2111aeb7e85bee7b6d`.
- `reconciliation-assist-20261128/acceptance-analysis/forge2612-iris-qa8-bsl-native-v2-movement-invisibility-pixel-review.json`, SHA256 `5c9bb0a579e2972fdf913c3c2294ed35c6b94300d239bb688dfa52f225a60173`.
- `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-bsl-outline-native-v2-terminal-correlation.json`, SHA256 `22e00f1c070b9b039a6fa83d39ae071f3eb790f4f4ae09915c4c0085e7e048a8`.

Main informed. This closes bounded private QA8 BSL diagnostic review only; no transfer to Complementary, publisher classification or whole-matrix completion. Full16artifact/21runtime/60stack scope retained, accepted rows unchanged. Next assist action: inspect Comp QA8 attempt current configuration/captures and terminal result when available.

### 2026-12-03 owner continuation: private QA8 outline-chain diagnostic

The first private Iris QA8 BSL command stopped before launch because it combined Iris with the harness's OptiFine-only `--vanilla-outline-control`. The corrected [BSL command](research/forge2612-iris-qa8-bsl-outline-native-v2-command.json) and [Complementary command](research/forge2612-iris-qa8-comp-outline-native-v1-command.json) retained native outline-interior controls. Both ran the current Forge 26.1.2 mod artifact `2656dc...` with pinned Forge 64.0.8, private Sodium QA5, private Iris QA8 `7f705...`, isolated Xvfb `1280x720x24`, EGL1 serial lock, and null audio. The [BSL result](research/forge2612-iris-qa8-bsl-outline-native-v2-result.json) verifies 56/56 accepted commands and 33/33 capture hashes. The [Complementary result](research/forge2612-iris-qa8-comp-outline-native-v1-result.json) verifies 56/56 and 34/34. Both logged active/off shader states, accepted native Ghost/Wraith hurt commands, showed pink/red damage and readable entity interiors within native outline edges in original screenshots, and had zero raw Iris/FATAL or missing-entity-outline-program lines. Both saved worlds and exited; exact owned game, Prism and Xvfb PIDs and units are gone. These are bounded private-port diagnostics, not a published compatible shader integration, and neither promotes a required matrix check.

The authoritative acceptance matrix remains **18/21 runtime rows and 45/60 stack checks complete**, with **94/110** original exact configurations complete. Forge 26.1.2 still lacks the two exact published separate-shader-integration checks. NeoForge 1.20.2 and Forge 26.2 runtime rows also remain open. The next Forge 26.1.2 action is to establish a release-qualified compatible integration or explicitly retain the publisher-availability gap, then test the still-uncovered original scenarios for that exact configuration. Preserve the original 16-artifact/21-runtime/60-stack scope. Lost historical `/tmp` inputs are identity/provenance checks, not automatic retest triggers for accepted hash-bound rows; rerun only evidence affected by changed inputs or a concrete defect and still-uncovered scenarios.


Assist QA8 Complementary v1 closure: all26 originals directly inspected and terminal-hash matched. Ghost pink and Wraith red in native hurt captures; native white outlines retain readable colored interiors. Indoor/toggle/spectator controls reviewed.56command/readback pairs,298probes and exact retained inputs verified. Raw missingoverride/IrisFATAL0. Close nativehurt acknowledgments retained, not exact exposure instrumentation. Exact owned runtime cleanup verified (X1932974,Prism1933023,game1933356 absent; unit/cgroup/listeners released); forced PID was Prism. Main informed.

- `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-comp-v1-root-damage-outline-pixel-review.json`, SHA256 `ae34259e0df9fe9ead6b58d9f4d60281ad917bc2238dc2235deaaf981ce584c7`.
- `reconciliation-assist-20261128/acceptance-analysis/forge2612-iris-qa8-comp-native-v1-toggle-movement-invisibility-pixel-review.json`, SHA256 `6a2ba54f62ff7a310265fed7d2eca7b8deeb9e28f8dbf731b2b4a5775d6d9607`.
- `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-comp-outline-native-v1-terminal-correlation.json`, SHA256 `48b4224c8c32ad66813fc98e47ce3c341a31ef05a5217d2712e15b8a565920e7`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-publisher-scanner-modeldata-v8-configuration-snapshot.json`, SHA256 `0f0ca26d32b6e455561c6ca6533215572bfa5d5526f6f8f5e71bcb4f8f7375c5`.

Separate Neo Zenkai v8 configuration snapshot records publisher Oculus/Embeddium with private ModelData bridge; initial scope had harness/timeout only, so snapshot proves no client admission. Next assist action: follow owner remaining reconciliation/Neo runtime evidence. Full16artifact/21runtime/60stack scope retained; no matrix promotion or publisher claim. Assist owns no runtime.

The private QA8 source is retained in [a 1.8 MB source archive](candidate-dependencies/7f70521746dee49ec0d76bd16a72e60fab714c1088e848a59115a03810a6811e/iris-qa8-source.tar.gz) with [SHA-bound runtime closure](candidate-dependencies/7f70521746dee49ec0d76bd16a72e60fab714c1088e848a59115a03810a6811e/runtime-closure.json). The original build provenance file remains immutable because the completed run reports bind its hash.

Additional bounded publisher-file search saved in `reconciliation-assist-20261128/acceptance-analysis/forge2612-shader-publisher-file-lists-search-addendum.json` (SHA256 `76d53a60e3b3409ead77e61066b7ff9e822c0f7ba9d866c6bb12c222d93b28d4`): inspected actual all-file listings of Oculus Community Port/ForgeOculus and GitHub release surface; no26.1.2 file identified. Volmit Iris result is worldgen, not shader loader. No global unavailability verdict or matrix promotion.

Neo Zenkai v8 terminal admission diagnostic `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-publisher-scanner-modeldata-v8-terminal-diagnostic.json` SHA256 `a05763e4eb130ecb71e8704b67ebc509862d3b57d9878d74e692ea80aa25879c`: NoSuchMethodError getModEventBus return signature in Oculus constructor beforeworld,0commands/no shaderprobes; no rendering verdict. Known owned processes/cgroup released, no cleanexit claim. Main informed; newer access-v11 now owns reused X90. Next assist action: inspect owner newer exact diagnostic evidence while release-qualified checks remain open. Full scope and accepted rows preserved.

Forge 26.2 offline follow-up (2026-12-03): [exact source/bytecode comparison](research/forge262-pre5-program-cache-transition-hypothesis-20261203.json) found two program-object caches that can skip a needed OpenGL bind across native/OptiFine transitions. The v8 `entityColor` expected-208/actual-156 mismatch is compatible with that mechanism but does not prove it. A targeted private pre5 trace must check the actual skipped transition before any conditional reentry experiment; v9 per-uniform rebind already failed and must not be repeated unchanged. This is alternate-preview diagnosis, with original K2 pre1 and all full-scope rows still open.


Assist Neo Zenkai v11 diagnostic reconciliation: constructor/eventbus failure no longer observed; run logs BSL selection then fails loading ForgeRegistries at BlockMaterialMapping.addBlockStates:75.0commands/emptyprobes, no rendering verdict. Exact inputs/captures checked and known processes/cgroup released; noSIGKILL, no invented gamePID/cleanexit claim.

- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-publisher-access-v11-terminal-diagnostic.json`, SHA256 `43a652b49ad18da37a1b3daeb6c0e881121bc2a8e12297626d49a946dd1c8050`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-oculus-v11-forgeregistries-adaptation-review.json`, SHA256 `030b32768c2e2daeecf7393a6bc8bbee6605f64fa7a3cc599b323a9eb9ba09b0`.

Source advisory identifies only ForgeRegistries.BLOCKS and two delegate methods across five exactOculus calls. Pinned NeoForgeRegistries has noBLOCKS; use native BuiltInRegistries.BLOCK holder lookup preserving absentOptional and unregistered-value exception, not defaultAIR or DirectHolder. Main notified, no assist source/build/runtime action. Registry-v12 now owns reusedX90; next assist action inspect its actual terminal evidence. Full scope/accepted rows unchanged.


Assist Neo v12/v13 reconciliation: v12 advanced past registry loading but crashed on lambda SAM name mismatch before accepted scenes; preserved terminal diagnostic. Exact bytecode review confirms v12 missed invokedynamic-name remapping; existing v13 adds it. No assist source changes.

V13 produced scoped BSL rendering evidence: all16 originals reviewed and terminal-hash matched; Ghostpink/Wraithred, readable outline interiors, indoor/spectator controls retained.54actualCHAT/commands,140activeprobes, actualBSL pipeline creation logged. NoGL/shaderfatal found, other errors retained. Nativehurt10ticks both; no intervaljournal/exactexposureclaim. Exact owned cleanup verified, forcedPrism notgame. Configuration is publisherOculus/Embeddium plus privateAgent/helper/mappings/access, not unchanged publisheralone.

- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-native-registry-v12-terminal-diagnostic.json`, SHA256 `e9b31a8569cd149239f9caa07b75620dd61f698419d38a348f12327da06e2ac2`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-oculus-v12-v13-lambda-sam-review.json`, SHA256 `8bf0d22499e87bcac07bcc8b95d06b0cdfb1ac32941e8cbd837967efa7d165fc`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-v13-root-damage-outline-pixel-review.json`, SHA256 `4f1ad90f7aa7ae053ef9217d0bf03855a964461dcf04657ee92849411287bc5b`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-oculus-lambda-v13-indoor-movement-invisibility-pixel-review.json`, SHA256 `3aa42d44966685db2b051b014a1bf843af76bbaffb4ab4cd71c199bd49a4f92f`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-publisher-lambda-v13-terminal-correlation.json`, SHA256 `b76ad5263adf5be5539f87993fc20e9df7fbfcbebdeffd4534bf9a37c4e3a4ce`.

Main informed; newer BSLfullv14 now owns reusedX90. Nextassistaction audit uncovered full environment/surface rows in that run when available. Full16artifact/21runtime/60stack scope/acceptedrows retained, no matrixpromotion. Assist owns no runtime.


Assist 2026-12-03 scoped reconciliation: branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty source/build/harness files retained (status snapshot `/tmp/ut-assist-status-current.txt`). Full 16-artifact/21-runtime/60-stack scope and accepted rows remain unchanged.

Exact pre5 donor review found the initial trace bridge removed conditional Fabulous rejection, not pre1 unconditional disable. Main rejected that package before launch; independent corrected 017bd238 package review confirms explicit pre5 mode returns donor bytes unchanged before tracing. Actual v12 command retains that flag. Trace has GL-query overhead and remains diagnostic.

Neo publisher bridge BSL full v14: ten environment originals reviewed/hash matched; readable faces, transparent Ghost torso, full Wraith, actual rain streaks/splashes. Terminal correlation verifies 113 CHAT/commands, all saved input/capture hashes, 412 probes/388 active. No GL/Iris fatal found; unrelated errors retained. Clean game exit and exact owned cleanup verified; forced PID was Prism. No exposure-timing/native Infuser-slot claim. Remaining 27 original behavior images are under separate review. This private-bridge configuration does not certify publisher-only compatibility.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-pack-guard-cache-trace-review.json`, SHA256 `4c63537dbb37c8b379044de48d5003ef54308dc69a0315acdae2827531422d74`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-pack-guard-cache-trace-v11-addendum.json`, SHA256 `afa32154f3f4c022da26b805d13a8792ea8b6890a15bcd32a2494ca2507580c1`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-bsl-full-v14-root-environment-pixel-review.json`, SHA256 `38cac64c01073b4a47fa369f33833a88891a5794ab8ec5045c6469632733abf7`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-bsl-full-v14-terminal-correlation.json`, SHA256 `add063819d24695689ed8388adb7dfa5f545f474e6dd57d51a335b6f8bd16334`.

Next assist action: finish v14 state/surface pixel reconciliation, then inspect new owner-produced evidence without replaying accepted rows. Assist owns no runtime; reused display belongs to the continuing main campaign.

V14 remaining visual review completed: all27 non-environment originals directly inspected and terminal-hash matched; together with root10, all37 behavior originals reviewed. Ghost pink/Wraith red hurt, readable outlined faces/torso with edge-dominated narrow Wraith arms; invisible bodies absent with particles retained. Light-wall spectator silhouettes visible; dark Ghost inconclusive and Wraith extremely faint. Seven surfaces readable, lamp dark-to-cyan; empty Infuser output does not establish crafting. Static captures do not establish continuous animation/glint/projectile flight. Report `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-oculus-bridge-bsl-v14-nonenvironment-pixel-review.json`, SHA256 `d2dfca4255c47a87ddd1c52a08e092ebbe2a29cdda53805ec95eeb03c898eaa7`. Next assist action: audit new owner-produced Comp v15 and Forge262 trace evidence when terminal; no matrix promotion or runtime ownership.


Assist continuation 2026-12-03: same branch/worktree/HEAD and full scope. Forge262 v12 had a concrete missing `-javaagent:` prefix, forwarded unchanged by harness; main notified and cancelled that launch. This is launcher failure, not shader incompatibility. New owner v13 retries corrected invocation.

Neo Comp5.9.3 full v15 environment10 original pixels reviewed/hash matched. Faces readable/full Wraith with lower contrast at night/dark wall; rain haze without distinct streaks. Separate native weather acknowledgements confirm raining=true for both entities. Terminal audit:113CHAT/commands,407probes380active,all retained hashes match; v14 bridge inputs unchanged, noGL/Irisfatal, unrelated errors retained. Owned PID/cgroup/listener cleanup verified; forcedPID was Prism. Remaining27 pixel review pending. V16 disabled live snapshot independently verifies OFF settings/probes and isolated runtime; no terminal verdict.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-cachetrace-v12-agent-argument-review.json`, SHA256 `49f8aba9e1a6a9ee8ef42a6519f18d62d9b1d9c2104db60749edcaed94121529`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-complementary-full-v15-root-environment-pixel-review.json`, SHA256 `76af43416d9195d506a83fc94267a67a344399ada122b6c82b5b57a7395bb111`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-complementary-full-v15-terminal-correlation.json`, SHA256 `79a41cbeefd63cd31f28c160607f649d3ae48f72ce5966751b73d98fa44cb4d8`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-disabled-full-v16-live-configuration-snapshot.json`, SHA256 `fd13d8e16e6b557d94cdc48e2c9e804976b5b99ef6add566947ddbf7a188687a`.

Next assist action: complete Compv15 state/surface review and reconcile newly terminal owner runs. Accepted rows retained; no matrix changes or assist-owned runtime.


Assist V16 disabled reconciliation complete for all33 original behavior images: root10 environment plus helper23 indoor/state/surface originals, all hashes matched terminal report.113CHAT/commands,328/328OFFprobes, persisted OFF settings, raw-error audit and exact owned cleanup verified. Damage pink/red, white outlines retain facial interiors; dark spectator/body visibility limitations retained, light controls faintly visible. Wraith transparent torso is authored OFF behavior; no solid active silhouette claim. Static surfaces do not prove continuous animation, crafting or projectile flight.

- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-disabled-full-v16-root-environment-pixel-review.json`, SHA256 `4a68bf3e610614075744ae7860c97c1a210d2c745bd6899109e3ca6b5fceb1ec`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-publisher-bridge-disabled-v16-nonenvironment23-visual-review.json`, SHA256 `e95480b2b5801a4b7f369992b293aa911c295e108af7c6a588e22e33a3094711`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-disabled-full-v16-terminal-correlation.json`, SHA256 `6444a0c6ca4b5af53bb2086632552d5d5021fb5fe75c3f643045b9e5371bf7aa`.

Main notified; no acceptance matrix edits. Next action finish Compv15 pixel report and reconcile owner Forge262 trace when terminal. Full scope and accepted rows retained, assist owns no runtime.


Assist Comp v15 visual reconciliation finished: all37 behavior originals directly reviewed and terminal-hash matched (root10environment + helper27). Ghost pink/red and Wraith red/magenta damage, white outlines preserve faces/interiors; narrow Wraith arms edge-dominated. Invisible bodies absent with particles retained; light-wall spectator silhouettes visible, dark bodies inconclusive. Seven surface fixtures readable including nightlamp dark-to-cyan; Infuser output empty. No continuous motion/glint/flight/crafting claim. Exact private-bridge configuration and terminal cleanup were already independently correlated.

- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-complementary-full-v15-root-environment-pixel-review.json`, SHA256 `76af43416d9195d506a83fc94267a67a344399ada122b6c82b5b57a7395bb111`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-oculus-bridge-complementary-v15-nonenvironment-pixel-review.json`, SHA256 `61a16aeb703552eb1e3ce20723481e5a2cde7c8a24f6cd06ce1aee6ae86b06ae`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-complementary-full-v15-terminal-correlation.json`, SHA256 `79a41cbeefd63cd31f28c160607f649d3ae48f72ce5966751b73d98fa44cb4d8`.

Full original scope/accepted rows retained, no matrix edits. Main informed. Next action: audit terminal Forge262 v13/v14 trace and private conditional reentry source; both originals directly viewed entirely black, no rendering pass. Same branch/worktree/HEAD; assist owns no runtime.


Assist Forge262 v13/v14 terminal reconciliation: both actual reports fail visually with black Wraith captures, originals independently viewed. All retained input/capture hashes match. Each has21ordered command responses including one no-blocks-filled response; unrelated OpenGL chat errors retained. V13 trace class was not admitted; V14 records72cachedreturns with64actualGL mismatches and8matches. Divergence is observed, not proven sole cause. Separate native screenshot-save timestamps support distinct capture origins despite identical black-image hashes. Exact old process units/cgroups/PIDs released; clean game exits, forced processes proven Prism.

Conditional-resync source review confirms jump enters publisher transition, but nested GlStateManager cached-ID check can still skip the actual bind when its cache is stale. Source risk only, not a demonstrated condition in current retry. Main informed before interpreting v15.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-programcache-v13-terminal-v14-snapshot.json`, SHA256 `0447884d8ff36510aae05b113469d52a6ad423155e3ae18cd34107619ca2c3df`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-program-cache-resync-source-review.json`, SHA256 `bc72692aeb781a968a73d1785ada1714725e5cc608d9aa59a735512fde3cbb77`.

Next action: inspect owner v15 conditional-resync terminal evidence; preserve required original K2pre1 rows and all remaining scope. No acceptance changes or assist-owned runtime.


Assist v15 conditional-reentry reconciliation: original Wraith capture independently viewed entirely black; terminal visual_failed,21orderedresponses including one no-change fill, all23retained hash checks match. Same main/pack/donor as v14, changed cfde4112 agent with explicit resync flag. Trace72returns/64mismatches;1507versus265 GL1282 are raw counts, not normalized rates. Exact unit, harness/X/Prism/game PIDs/cgroup/listeners released; clean game exit with noSIGKILL.

Exact donor/native ownership review qualifies the trace: v15 has46positive-ID mismatches and18zero-ID mismatches; ProgramNone intentionally invokes native fallback, so zero-ID differences need not be erroneous. GlStateManager cached-ID and encoder lastProgram caches can suppress binds; actualGL, requestedID and cachedID must be sampled together before/after binding and at failing upload to separate these cases. First logged errors precede first mismatch log. Native65.1.2 wrapper unconditionally binds, donor adds cache. Main notified; no new root-cause claim or acceptance promotion.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-programcache-resync-v15-terminal-correlation.json`, SHA256 `e594ca6ac54122a486a1501c159ca3f9d635409ab086f6b8a24e0dbecc97a667`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-v15-program-binding-ownership-review.json`, SHA256 `2ba1528750ce0d521c46f616754d57587981d2b3d8c810a62274f3e4ac8750cd`.

Current acceptance matrix independently rechecked:18/21runtime,45/60stack. Full original scope and accepted rows retained. Same branch/worktree/HEAD. Next assist action: inspect owner revised trace and finish Neo exact remaining-configuration map. Assist owns no runtime.


Assist v16 two-layer package review: exact09c89385 agent/source inspected. New GlStateManager cache-equal guard preserves render-thread assertion and original cache-different path; actual mismatch reaches original bind/cache-write block. No concrete branch defect found; ProgramNone fallback unchanged. SPECTRAL_GLSTATE_CACHE_RESYNC records pre-bind state only and is capped64; it cannot prove post-bind success or later uniform ownership. Query continues beyond logging cap, diagnostic overhead retained. No runtime pass claimed.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-v16-two-layer-cache-package-review.json`, SHA256 `f9b837e8bbc3a5373bb5bb147abb3fbdb1bcef75273c190b9ccb6521147c298d`.

Next assist action: correlate owner v16 fresh frame/rawerrors when terminal and finish Neo exact remaining-scope map. Full scope/accepted rows unchanged; assist owns no runtime.


Assist continuation: Forge two-layer v16 remains visual_failed with independently viewed black original, despite service exit0.21actualresponses/allretainedhashesmatch;46positive-ID and18zero-ID mismatches/8matches. Raw1463GL1282 versus1507/265 are not normalized rates; zero-IDfallback/prebind-readback caveats retained. Exact ownedcleanup verified, forcedprocess wasPrism, no client remaining.

Neo remaining map preserves all8open rows and new v14-v16 observations. Generic old reasons need owner reconciliation; unchangedpublisherOculus plusprivatebridge is neither rebuiltOculus norpublisheralone. Existing repository packaging/buildcheck exists but its agent/helper hashes differ from tested ones, requiring scoped delta/carry-forward review. Old2b07 no-loaderbaseline versusb6dmain linkage and original conditionalextra-pass performance applicability remain explicit; OFrows stay separate. No new gates/fullresweep imposed.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-programcache-two-layer-v16-terminal-correlation.json`, SHA256 `2e51365edcf12c07cdb154e69f7170cb7ab0b3163616781a181350e1dfee16ba`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-oculus-v14-v16-next-uncovered-map.json`, SHA256 `41180399c4fae6288980f536a3ce708da8560f34bdcc14a125e54789be146f5a`.

Samebranch/worktree/HEAD; acceptedrows and fullscope retained. Nextassistaction compare exactNeo tested/buildcheck bridgepayloads and audit owner revisedForgetrace. Assist ownsno runtime.


Assist package and instrumentation follow-up: Neo tested versus repository bridge differs functionally in exactly two classes per JAR; manifests, entry sets and other payload entries match. New agent rewrites ForgeGui/ExtendedGui reference-map returns; helper changes registry lookup from wrapAsHolder/cast to registered resource-key/holder-or-throw semantics. Preserve v14-v16 under tested identities; inspect already-existing v17-v19 evidence for changed branches before any new runs.

Forge v17 requested/actual/cache observations are in one render-thread helper invocation without intervening bind, strictly before transition/binding. Command enables trace flags and no resync flags. Capped first8actualmatches/64actualmismatches cannot estimate rates or total incidence; zero-IDfallback qualification retained.

- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-tested-vs-repository-bridge-carryforward-advisory.json`, SHA256 `d1ea1f5a2cfd8bd5549bdaf03b9bc3ac633cecb9cc652e7dbbca102e221aa9d6`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-v17-same-point-cache-instrumentation-review.json`, SHA256 `96ff94143fbbbd42de32bc0316d82b8f53d6ed959e766b813435c451c9d630ff`.

Next assist action: inspect owner v17 terminal result, existing Neo changed-branch evidence, and baseline artifact delta. Full scope/accepted rows unchanged; samebranch/worktree/HEAD, assist owns no runtime.


Assist Neo scoped carry-forward resolved: old2b07→b6d exactZIP comparison preserves4572payloads; existing change onlymanifest, plus7guardedOFintegration entries. No baseline rendering/gameplay delta identified. Preserve old scene evidence explicitly; narrow current-artifact no-loader admission remains unverified, not entire suite.

Existing Neo v19 agent/helper payload entries exactly match repository-built outputs despite ZIPcontainerhash differences. V17 missingowner and v18 injectionfailure retained; v19 applies repairedHUDmixin to ExtendedGui and reaches readableBSLindoor scenes/cleanexit. This supplies targeted finalpayload evidence, without claiming unobserved registryedgecases/specialHUDcallbacks or imposing them asnewgates.

- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-no-loader-baseline-2b07-to-b6d21e-carryforward-advisory.json`, SHA256 `5ea60b85e3e2bc9be1de1b52fc7f168093adeec29797f2517be8db898f57ebe0`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-v17-v19-changed-branch-carryforward-supplement.json`, SHA256 `c379a09148f13427f4012a7612bce1a8244d247fab2e2f43488870c80cba84c3`.

Main informed; acceptedrows/fullscope retained, no matrix changes. Next action: finish v17Forgeterminal audit and reconcile owner response to narrower remainingNeo admission/performance/config rows. Assist ownsno runtime.


Assist v17 terminal trace: all72samples actualGL==cachedID;54positive requested-ID mismatches +10ProgramNone cases,8matches. No secondary integer-cache divergence observed within capped samples. Firsterrors precedefirstmismatchlog. Original image directlyviewed black; visual_failed retained.

Lifecycle correction supersedes prior wording that v16/v17 services succeeded: journal confirms v14/v15/v16/v17 actual harness exits1 with exit-code failure. After transientunits collected, systemctl show LoadState=not-found returns defaultinactive/Resultsuccess; that is not historicalsuccessfultermination. V17forced2026562 is journal-provenPrism. Prior recordedPIDabsence and visualfailure evidence unchanged.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-v17-same-point-terminal-trace-review.json`, SHA256 `25fc3dd6ca5c4c67e4c6f24ef0ec8bd1c715872c5b5631852bc8555f4dd654cb`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-v17-unit-journal-cleanup-addendum.json`, SHA256 `1434f73e212f67baf0cedd4b3ebc807326f562d5dba14aa74c8f6568631a0866`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-v14-v16-historical-unit-outcome-correction.json`, SHA256 `ad1a1e171a7c14db299f458fa9542cecdc413dfb271b090a48a9fdfdda0d9984`.

Nextaction inspect owner next diagnostic informed by coherentlowercache observations, and retain narrowedNeo carryforward/admission scope. Full original acceptance unchanged; no runtime owned byassist.


Assist v18 positive-bind diagnostic: guard/package reviewed with no concrete branch defect; wrapperbind occurs onlypositiveID mismatch, preservingzero fallback. Fresh original black, reportvisual_failed and actualjournalexit1.1512SMC1282/4529APIerror lines are overlapping counts, not rates.72pre-repair samples allactual==cached,64mismatch(46positive18zero); logs before repair cannot establish bindsuccess. Exact recordedPIDs absent, forcedprocess journalPrism, clean gameexit retained.

Neo v20 builtHUD snapshot exposes actualscreen gap: completedrun butF6didnotopenshadersettings. V21samepackage changeskeyto o and wasliveatsnapshot. Performanceapplicabilityaudit finds noaddedGhost/Wraith orOculusbridgedrawpass; original extrapasscomparison obligation applies to restoredOFnativeoutlinework for actualaffectedNeo config/packs ifshipped. ExistingForge48.1.0/privateC59 timingdoesnotcoverNeo. No arbitrarythreshold/fullresweep/newgate.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-v18-positive-program-bind-package-review.json`, SHA256 `2cdf0997ee67840f634b9986b68f23d75e012184302c907664cb4c6872261e8c`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-v18-positive-bind-terminal-review.json`, SHA256 `1f7448b6cca45634933f7ed75949625cce7c446f08ba2fcead167d5f23d44a44`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-v20-v21-built-hud-single-snapshot.json`, SHA256 `b71b90cdadd232d3bafbdbde14c3894aee02b43e508b48c98b41788b9f00db8a`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-conditional-extra-pass-performance-advisory.json`, SHA256 `2d0cf278bd37f8011bcedfaadc02af38573cfde51566e8e64a2329bb35963d79`.

Nextassistaction auditowner nextForgetrace andv21actualHUDscreenresultwhenavailable. Acceptedrows/fullscope retained, samebranch/worktree/HEAD; assist ownsno runtime.


Assist Neo v21 HUD terminal review: threeactual originals/hashmatch showOculusShaderPacks withBSLenabled, hotbar/chat hidden whileopen and restoredafterEscape. V20F6didnotopen failure retained. Exactbuiltpackage linkage already audited. Unitinactive/reportedclientdisplayPIDsabsent perboundedreview; no blanket all-scene sweep claim.

Forge nextdiagnostic advisory identifies exactShaderUniform4f PREsite afterflush andPOSTsite afterrawglUniform4f beforeoriginalerrorcheck. Logresolvedlocal7,owner/actual/cachedIDs; do notcallmutatinggetLocationagain or consumeglGetError. Originalerrorcheck disablescachedlocationonoutstandingGLerror, valuescachedbeforeupload. Validateprogram/linkstatus beforefreshlocation/typeintrospection; equalnumericlocationsacrossprograms do notproveownership. POSTmeanscallreturned,notuploadsuccess.

- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-built-hud-v21-terminal-screen-review.json`, SHA256 `dfabcfd39fd8f441745558ffa5c2c721cbd88d09ad81704d88675b60f9bbfd2a`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-entitycolor-prepost-location-advisory.json`, SHA256 `77c5ccef12494189a5b38c03b74efd476fe79e232967c6a034055ea601729871`.

Main informed. Nextassistaction auditnewuniformprobe and remainingNeo admission/evidence reconciliation. Samebranch/worktree/HEAD; fullscope/acceptedrows unchanged; assist ownsno runtime.


Assist actual entityColor probe source review: implementation is PRE-only, one hook afterflush beforeoriginal ILOAD7, no POSThook. Stack/local7 preserved, exactentityColor name and cap64 checked beforequeries; glIsProgram/linkstatus guardfreshlocationqueries. No addederrorconsumption/bind/cachemutation; originalupload/cache/errorcheck preserved. No concrete safetydefectfound. Evidence can describepre-upload state only, not uploadsuccess/paired outcome.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-entitycolor-probe-actual-source-review.json`, SHA256 `e4865e153c3bee248e408d7e15abc9446886708e6fa8c6e5a1acfd8326c54eaf`.

Nextassistaction auditownerprobe runtime whenavailable andNeoHUD terminalmetadata/cleanup supplement. Fullscope/acceptedrows retained, samebranch/worktree/HEAD, assistownsno runtime.


Assist NeoHUDv21 terminal supplement:54actualfeedback/commands,158/158activeprobes,allcheckedinputhashesmatch. No selectedGL/Irisfailurepatterns; unrelatederrorsretained. ForcedPIDjournalPrism;game/Xabsent,cgroupgone/noownedlisteners. Numericgameexit unavailable; do not infer fromcollectedunitdefaults. Complements actual3HUDscreenreview.

- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-built-hud-v21-terminal-lifecycle-input-correlation.json`, SHA256 `500914d022e5830717b18853b89a6b22fef1f87ecbdd8c7c177f24e35cd809a1`.

Main informed; no acceptancepromotion. Nextaction owner entityColorprobe evidence and remainingNeo admission/configreconciliation.


Assist v19 entityColor diagnosis: onePRE record owner208/storedlocation18/freshowner18 butactualGL/cache92 andactuallocation-1, followedimmediatelyby uniformINVALID_OPERATION. This establisheswrongbindingatthatobservedupload, notstaleownerlocation orintegercachedivergence. Originalcapture directlyviewedblack; visual_failed. OnlyonePRErecord; error-disabling hypothesisnotseparatelyobserved. All25input/imagehashes and21commandresponses verified. Actualjournalexit1FAILURE supersedesunloadeddefaultsuccess; clean gameexit andforcedPrism2050918cleanup distinct. Exactownedprocessesgone, X90reusedbyNeo v22.

Neo v22 deltaadvisory: agentnowreturnsinvalidclassbytesontransformationfailure to preventsilentfallback; helper/mapsunchanged, prior successfulpathscopedpixelsremainuseful. Existingnegativefixturescovertworejections; v22terminal/HUDpendingatsnapshot.

- `reconciliation-assist-20261128/acceptance-analysis/forge262-v19-entitycolor-terminal-location-review.json`, SHA256 `27abb5890451cccbed12a421fbea870f9e2361cffb106b4296ea72d138f0c12d`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre5-entitycolor-readonly-v19-terminal-correlation.json`, SHA256 `5a63c1b487c9e35011c58358ad57998a6b8043e2da435845c86581ed92042e2c`.
- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-v22-failclosed-agent-config-delta-advisory.json`, SHA256 `68fb7394793246582ed106ce0f0d8978dfc1929ccb042a19928e901178e1f61d`.

Main informed. Nextassistaction v22actualscreen/terminal review and ownernextrequiredpinnedForge evidence. Fullscope/acceptedrows unchanged; samebranch/worktree/HEAD, assistownsno runtime.


Assist Neo failclosedv22 targetedreview: fiveactualoriginals/hashmatch showHUDhiddenonShaderPacks/restoredafterEscape, bothindoorentitiesreadable.54actualCHAT/commands,58hashchecks,155probes; noOpenGLerrorlines, unrelatederrorsretained. Failclosedagent/helper/mapidentities recorded. ExactX/Prism/game/cgroup/listenersreleased, forcedPIDjournalPrism. Scopejournal doesnotrecordnumericchildexit; no notfounddefaultsuccessinference.

PinnedForgepre1fullv2 prelaunchfailure diagnosed: frozenharness40d799 lacksimportedcapture_timing becauseentryfreezelist has4files while latercopylist expects5. Existingcapture_timingstd-libonly closeslocalimports; addtofreezehash/copylist andretainfailedsnapshot. Mainnotifiedprecisefix, no mod/shader verdict. No assist source/runtime action.

- `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-failclosed-hud-v22-five-original-pixel-review.json`, SHA256 `ec5427e3588636be0d0c205512fb9946ace9d5e1d27920255a6f11c5398d917e`.
- `reconciliation-assist-20261128/acceptance-analysis/neo1202-failclosed-agent-hud-screen-v22-terminal-correlation.json`, SHA256 `f30c69f814cf3e06dce8b13d5ed77ee5044fe884086ef4725f2785b3aa35d2fb`.
- `reconciliation-assist-20261128/acceptance-analysis/forge262-pre1-v2-frozen-harness-import-closure-review.json`, SHA256 `fd472505a3b60e05acd38492e319af340f35bd9c9c7266986dba0b070a508d06`.

Nextassistaction auditowner repairedpinnedfullrun andnewNeo sourceprobe. Fullscope/acceptedrows retained; samebranch/worktree/HEAD, assistownsno runtime.

### Assist independent pre1 disabled full-v3 reconciliation (2026-12-03)

Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty source/build/harness work remains owner-managed. Full 16-artifact/21-runtime/60-stack scope remains active; this note does not change acceptance.

For `26.2-forge-optiforge140-k2pre1-pinned-disabled-full-v3`, assist reviewed all 35 behavior originals: ten environment images in `reconciliation-assist-20261128/acceptance-analysis/forge262-pre1-disabled-full-v3-root-environment-pixel-review.json`, plus 25 indoor/state/surface images in `forge262-pre1-disabled-full-v3-nonenvironment25-visual-review.json` in the same directory. All reviewed image hashes match the report. Faces remain readable; disabled-path transparent Wraith torso is retained; damage, invisibility and outline observations are bounded to sampled frames. Static images do not certify animation, projectile flight or crafting.

`forge262-pre1-disabled-full-v3-terminal-correlation.json` records 121 actual command-feedback matches, 88 image/interval hash matches and 417 inactive shader probes. Exact owned harness/Xvfb/Prism/game PIDs 2064990/2068105/2068171/2068601 are absent, old cgroup gone, no owned listeners, no forced kills reported. Save/Stopping lines corroborate shutdown. The collected unit has no recovered historical numeric exit code; default success is not used as exit proof. Missing Reflector messages and shutdown X11 cursor error remain preserved.

Next action: owner reconcile this exact disabled stack against its original row; assist review new NeoForge class-scope evidence once available. Active shader and alternate pre5 requirements are not covered by this run. Assist owns no runtime and has not changed matrix rows.

### Assist NeoForge class-scope v24 evidence (2026-12-03)

Same branch/worktree/HEAD as the preceding assist entry; full target scope and owner-managed dirty state remain unchanged. `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-class-scope-v24-five-image-visual-review.json` records five directly viewed, hash-matched originals: readable indoor entities, actual Shader Packs UI, and HUD hidden/restored around that screen. `neoforge1202-class-scope-v24-terminal-correlation.json` records 54 feedback matches, capture/input hash correlation, 154 shader probes, actual ExtendedGui HUD mixin application, and cleanup. The forced PID2079113 was Prism, separately from game2079463; game/display are absent, old cgroup gone and no owned listeners. Profile-key/narrator/Realms errors remain retained; no numeric historical game exit is invented.

`neoforge1202-v22-v24-payload-delta-review.json` independently finds all106 agent payloads unchanged despite archive hash differences; helper changes are limited to ZenkaiMixinBridge and its $1 class, with104 other payloads unchanged. Mapping/access/refmap files are byte-identical. The839-name publisher allowlist is a functional scope guard, not authentication of runtime class origins. Earlier v23 source-probe absence remains documented; v24 did not request that probe. This targeted admission evidence does not replace other packs, full scenes or separate OptiFine requirements. No matrix rows changed by assist. Next action: owner reconcile exact bridge identities and existing pack evidence, carrying forward unchanged inputs only; assist inspect the next named uncovered row.

### Assist scoped promotion and NeoForge origin evidence (2026-12-03)

Same recovery branch, absolute worktree and HEAD as preceding assist records; existing dirty implementation remains owner-managed. `reconciliation-assist-20261128/acceptance-analysis/forge262-pre1-disabled-promotion-independent-reconciliation.json` verifies owner promotion of Forge26.2 check2 only: preserved original report, four changed visual-review fields, unchanged captures/commands, same-artifact baseline and retained original scenarios. Current counts are18/21 runtime rows and46/60 stack checks complete; full scope remains open.

Neo v25 source-file probe captured3 sampled class records; incoming Iris.class hash matches the publisher JAR before later bridge transformation. See `neoforge1202-v25-source-observation-v26-origin-guard-snapshot.json`. `neo1202-source-scope-v1-vs-class-scope-v1-advisory.json` records the new JVM-path module/backing-JAR guard and its provider-path limitation: remap(name,bytes) remains name-allowlisted rather than source-authenticated. This is a provenance scope distinction, not a demonstrated collision or new rendering acceptance gate.

V26 five originals are reviewed in `neo1202-zenkai-source-scope-v26-five-image-visual-review.json`; readable indoor entities, actual shader UI and HUD hide/restore are retained. `neoforge1202-source-scope-v26-terminal-correlation.json` records54 feedback matches,52 capture hashes, checked inputs and156 probes. ForcedPID2090642 is Prism; numeric exit is not inferred from collected defaults. Next action: owner reconcile exact source-guard claims and carry-forward of unchanged evidence while completing remaining original stack requirements. Assist owns no runtime and changed no matrix rows.

### Assist latest community recovery and Neo provider probe (2026-12-03)

Same recovery branch/worktree/HEAD and full scope as preceding entries. `reconciliation-assist-20261128/acceptance-analysis/forge262-community-latest-v62-recovery-advisory.json` verifies latest private stage24v62 artifacts (main de68ad4a, geometry agent f34342b1),431-input checkpoint and strict reproducibility evidence. Existing v45/v57 carry-forward plus v62 surfaces/states/disabled evidence supersedes the old hash-only private adapter state. Original publisher limitations remain distinct from the private implementation. Owner next action is exact package/acceptance reconciliation against these records, not an obsolete full campaign. Existing no-proof Comp5.7.1 timing remains approximately154ms with widespread slow frames; cause unproven. Proof writes and universal per-frame recompilation are not supported explanations by the saved evidence.

`neoforge1202-v27-provider-input-byte-probe-snapshot.json` records the final observed844 inputs:298 provider inputs match publisher ZIP entries;14 of546 direct inputs differ. Probe records incoming bytes only; route labels derive from a stack-trace heuristic. Do not apply these observations as universal final-byte identity or direct-route byte-equality requirements. Terminal report appeared during inspection; this probe report does not establish lifecycle cleanup. No source/runtime/matrix changes by assist; no runtime owned.

### Assist provider-hash v28 and current v62 package obligations (2026-12-03)

Same branch/worktree/HEAD and full target scope as preceding assist entries; no source/runtime/matrix mutation. V27 lifecycle is now independently correlated in `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-v27-byte-probe-lifecycle-addendum.json`: exact game/Xvfb/Prism gone, released cgroup, no owned listeners; forced2098038 was Prism.

`neoforge1202-v28-provider-hash-source-config-advisory.json` records839 matching publisher hash entries and exact input enforcement at the provider seam, with direct transformations exempt from raw-byte equality. V28 five originals are reviewed in `neo1202-zenkai-provider-hash-v28-five-image-visual-review.json`; `neoforge1202-provider-hash-v28-terminal-correlation.json` records54 feedback matches,52capturehashes/checkedinputs,154activeprobes, cleanup and forcedPrism2103547 identity. This supports targeted guard admission/readability/HUD behavior, not all-pack acceptance or final transformed-byte identity.

`v62-package-obligations-current-reconciliation.json` resolves obsolete documentation, source/reproduction and installed-disabled gaps using later evidence. Remaining narrow action: associate11added GlConst/GlStateManager admission targets with existing evidence, preserving the old70-target result as70 rather than81, then owner reconcile qualified private-package acceptance. Original70inputhashes and agent rejection implementation remain unchanged; all81donorhashes matchv62manifest. Private qualification does not certify the unchanged publisher. Assist owns no runtime.

### Assist added-target reconciliation and JFR admission diagnosis (2026-12-03)

Same branch/worktree/HEAD and owner-managed dirty state; all original target requirements remain in scope. `reconciliation-assist-20261128/acceptance-analysis/v62-added-eleven-target-evidence-map.json` associates11added targets with exact native/donor hashes, immutable initialization bytecode and successful v62 runtime. Composite1 uses13active samplers in saved completed frames, covering the former index12 failure path. No new functional gap was found; this is not a freshall81 CPU fixture or per-class transformation dump. Owner can reconcile this scope with preserved70-target fixtures without adding a broad rerun gate.

JFRv1 failed requested-argument admission after world entry; zero-byte active-profile.jfr supplies no performance attribution. Saved failure image is inspected in `forge262-v62-jfr-v1-failure-pixel-review.json`. `forge262-v62-jfr-v1-argument-admission-diagnosis.json` corrects the initial option-merging suspicion: full invocation includes agents/profileflags and harness appends them; retained instance.cfg serializes comma-containing JFR arguments as a Qt list. This strongly supports a QSettings serialization failure but is not fixture-proven. Next owner action: serialize full JvmArgs as one scalar and verify exact effective argument readback, or start JFR on a verified owned game after normal launch. Assist performed no attach or runtime mutation. Existing valid v62 rendering/performance evidence remains retained.

### Assist v62 CPU attribution lead (2026-12-03)

Same branch/worktree/HEAD and full scope; no assist code/runtime mutation. JFRv2 actual admission verified geometry/profile/nativeInputJar flags, Java25, owned display/null audio and no proofPath. Native log confirms Complementary activation; generic inactive probe is separately preserved. `reconciliation-assist-20261128/acceptance-analysis/forge262-v62-jfr-v2-render-sample-analysis.json` analyzes the nonempty `startup-to-active.jfr`, not the earlier empty active-profile.jfr. After13:47:30.849 activation,1417Render-thread samples include739 PackColorDirectivePlan.extract stacks; these are sampling counts, not GPU durations or complete154ms attribution. Truncatedcaller stacks and short postactivation interval are explicit.

`v62-color-directive-perframe-source-advisory.json` ties this to archive-backed source: ShadowProducer.render re-extracts fullsource directives eachshadowframe; FrameOwner.ensureResources already caches while targetviews unchanged. Suggested owner fix shares its committed immutable directives with shadows, preserving per-frame fog/colorPlan/camera/flip/readiness and resize/reload/toggle lifetimes. No implementation or speedup claimed by assist. Next action: owner implement/validate this scoped change against actual profiles and affected behavior, retaining existing unaffected acceptance.

Separate `neo1202-scanner-v29-to-reflect-v30-config-advisory.json` classifiesv29 scanner helper-load failure beforeworld andv30bootstrapreflection repair; snapshot showedqueuedlauncher only, not runtimepass.

### Assist final JFR interval reconciliation (2026-12-03)

`reconciliation-assist-20261128/acceptance-analysis/forge262-v62-jfr-v2-final-deduplicated-analysis.json` supersedes broad postactivation counting for active-window interpretation: final active-profile.jfr contains5chunks with27023sampleevents/13663unique fullJSONevents (13360exactduplicates). Actual activation toshutdowncapture is17.113seconds:1105unique Render-thread samples,589inclusive directiveextract stacks. Another150extract samples occur during shutdownUI, accounting for earlier739inclusive total. Filename and summedchunkduration do not establish active-only elapsed time. This supports the source-backed hotspot, not GPUtime/speedup/full154ms attribution. Original indoorcapture directly viewed/readablefullWraith.

`forge262-v62-jfr-v2-terminal-correlation.json` verifies21feedbackmatches,16capturehashes/9inputs, exactownedPIDcleanup and forcedPrism identity; nativeactivation and genericfalseprobe distinction plus shutdownX11error retained. `neo1202-zenkai-scanner-reflect-v30-terminal-five-image-review.json` supports targetedworldadmission/HUD/readability afterbootstrapreflection repair, preserving unrelatederrors. No matrix/source/runtime changes byassist. Same recovery branch/worktree/HEAD; fullscope remains active. Next owneraction remains scopeddirective-cache implementation and affected verification.

### Assist v63 implementation/control review (2026-12-03)

Same recovery branch/worktree/HEAD/fullscope. `reconciliation-assist-20261128/acceptance-analysis/v63-directive-reuse-source-payload-review.json` finds threechangedJava sources/fourmainclasspayloads and identicalgeometryagent. Committed immutable directives are shared afterensureResources; per-framefog and resource lifecycle remain intact; no concrete regression found. Saved15directive+9nativeintegration tests pass, without a new direct reuse-count assertion. `forge262-v63-native-frame-v1-prepared-control-delta.json` confirms prepared v62-comparable harness/observer/three1800frame trials/deadlines/uncapped/no-proof/no-JFR controls. Actual v63 run is live under ut-community-v63-comp571-frame-v1.service; speedup not yet established.

`neoforge1202-v31-refmap-scope-static-review.json` checks narrowed HUDmixin classargument scope and package delta. Specific RefmapScopeCheck source exists, but inspected packagefixturelog does not independently establish that fixture execution; no testpass invented. V31 terminalreport exists, targetedruntime review remains next. Assist owns no runtime and changed no source/matrix.

### Assist v31 terminal and v63 actual controls (2026-12-03)

Same recovery branch/worktree/HEAD, fullscope and owner-managed implementation. `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-refmap-scope-v31-five-image-visual-review.json` records fivehashmatched originals with readableentities/actualBSLUI/HUDhide-restore. `neoforge1202-refmap-scope-v31-terminal-correlation.json` retains54accepted commands and54actualfeedbacklines,52capturehashes/6preservedinputhashes,154activeprobes, save/stop and exact game/Xvfb/Prism absence/cgrouprelease/noownedlisteners. Profile/narrator/Realms errors remain; no numericexit inferred and no fullstackpromotion.

`forge262-v63-native-frame-v1-live-control-snapshot.json` confirms actual2139045game under ut-community-v63-comp571-frame-v1.service with expectedv63artifact/unchangedagent/observer/FPSsettings, owneddisplay/nullaudio, no proof/JFR flags. This is a live control snapshot before activation/frame samples; no speedup claim. Next owner/assist action: correlate completed native samples and visual/lifecycle evidence with exactv62comparison. Assist has no runtime ownership and changed no matrix rows.


### Assistance: v63 raw timing comparison (2026-12-03)

Independent evidence: `reconciliation-assist-20261128/acceptance-analysis/forge262-v63-v62-independent-frame-comparison.json`. All three 1,800-sample arrays match report hashes and medians: 23.9807385, 33.333397, 33.333337 ms. The median of repeat medians is 78.385% below v62 under the recorded controls. Original indoor capture shows readable full Wraith and illuminated surfaces. Repeats 1/2 cluster at 30 fps; retained settings include `inactivityFpsLimit:"afk"`, so these are pacing-inclusive observations, not isolated parser or GPU costs. No matrix promotion. Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing dirty/untracked evidence preserved (status snapshot `/tmp/ut-assist-status-current.txt`). Full 16-artifact/21-runtime/60-stack scope remains; accepted rows are unchanged. Next action: correlate terminal lifecycle and send the owner the scoped result for reconciliation. No runtime owned by this assistant.

Terminal addendum: `reconciliation-assist-20261128/acceptance-analysis/forge262-v63-native-frame-v1-terminal-correlation.json` verifies 21 ordered scene feedback entries, 18 capture hashes, artifact and timing hashes, native activation, save/Stopping, and absence of the four exact owned PIDs, old cgroup, and owned listeners. Forced PID 2138605 was Prism; retain documented narrator/Realms and shutdown X11 cursor errors. No historical numeric exit inferred from a collected unit. Owner received both audits; next action is owner reconciliation of private candidate carry-forward and remaining required stack rows.

AFK pacing source addendum: `reconciliation-assist-20261128/acceptance-analysis/forge262-v63-native-afk-limiter-diagnosis.json` and frozen javap output establish pinned 65.1.2 native AFK >60-second 30 fps behavior. Both serialized settings (`afk`, `minimized`) are verified; minimized bypasses elapsed-time throttling but still limits iconified windows. This strongly supports the later-repeat pacing interpretation without a sampled live throttle reason. Owner notified; no runtime/configuration or acceptance mutations, no additional broad rerun gate.

### Assist v32 source and visual reconciliation (2026-12-03)

Same recovery branch, absolute worktree, HEAD, full requested scope and preserved dirty state as preceding entries. `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-version-source-v32-five-image-visual-review.json` directly reviews five matching originals: indoor readability and shader UI/HUD transitions. `neoforge1202-v32-version-source-archive-comparison.json` records the observational transformer (returns null) and shared pinned archive comparison: NeoForge/NeoForgeVersion/NeoFormVersion incoming hashes match; Minecraft incoming hash differs. Removed private source paths prevent a retroactive private-archive check; final transformed outputs and all-state acceptance are not certified. Owner notified. Next action: correlate the live owner-run name-event control terminal evidence; no assist runtime ownership or matrix changes.

Name-event control terminal audit: `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-name-event-control-v1-terminal-observer-correlation.json` preserves registered=true/total=0/wraith=0, verified capture/input hashes and exact process/cgroup cleanup (forced launcher PID2152930). Callback execution is unproven in this control; this alone is not a whole-stack incompatibility claim. A separate owner native-event candidate is progressing and must be read from its eventual terminal evidence. Assist made no run changes.

### Assist native name-event candidate verification (2026-12-03)

Same recovery branch/worktree/HEAD and full original scope; status snapshot refreshed and existing work preserved. `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-name-event-native-event-v1-terminal-correlation.json` verifies final 4,174 callbacks including 1,450 Wraith, versus zero control, 30 capture hashes, 35 feedback entries and exact owned runtime cleanup; forced PID2157556 was Prism. `neoforge1202-name-event-native-v1-two-image-review.json` directly reviews hash-matched indoor Wraith and white-outline originals. These support notification plus the two visual claims; they do not certify listener cancellation/content alteration or all entity states. Source review separately compares the exact native render method. Owner notified; next action is reconcile this scoped fix with existing remaining evidence. No assist runtime/source/matrix mutation.

Frozen v63 harness diagnosis now includes line868 of the saved harness: minimized inactivity mode was gated only to uncapped 26.1.2, explaining why 26.2 inherited afk. Owner received this exact precondition; old captures are unchanged.

### Assist v63 minimized timing controls (2026-12-03)

Same recovery branch/worktree/HEAD and full scope; accepted rows remain unchanged. `reconciliation-assist-20261128/acceptance-analysis/forge262-v63-minimized-v3-live-config-comparison.json` independently confirms actual v63 artifacts, both agents, isolated display/null audio and minimized-only inactivity settings. Sampling remains three 1,800-frame repeats. Frozen v1-to-v3 harness delta adds the native setting to 26.2; v2/v3 frozen harnesses are identical, with output-path launcher difference and v2 cancellation preserved. Exact live v3 unit `ut-forge262-v63-minimized-v3.service`, harness2165085/game2165892, remains active at last read with no array or terminal report. Next action: correlate its completed arrays, native activation, visual result and exact cleanup; no timing claim yet. Owner notified; assist owns no runtime.

### Assist minimized v63 completed evidence (2026-12-03)

Same recovery branch/worktree/HEAD and full requested scope; no matrix changes. `reconciliation-assist-20261128/acceptance-analysis/forge262-v63-minimized-v3-independent-timing-visual-review.json` verifies three 1,800-sample arrays against the final report: medians 24.219613/23.543556/23.748458 ms (repeat-median 23.748458), all positive and no samples within 0.01 ms of 30 fps. Original indoor Wraith image directly inspected and hash matched: readable body/face and illuminated room. Changed inactivity controls prevent labeling this an identical-control v62 speedup. `forge262-v63-minimized-v3-terminal-correlation.json` verifies 16 capture hashes, artifacts, 21 command feedback entries and owned runtime cleanup with no forced kills. Owner notified; next action is original remaining scope reconciliation, not a broad rerun. Assist owns no runtime.

### Assist matched v62 controls and native baseline reconciliation (2026-12-03)

Same recovery branch/worktree/HEAD/full scope and preserved dirty state. `reconciliation-assist-20261128/acceptance-analysis/forge262-v62-matched-minimized-v1-control-advisory.json` verifies complete output substitutions, same frozen harness/sampling and actual v62 minimized-only controls; results still pending. `neoforge1202-name-semantics-native-v1-terminal-correlation.json` verifies 26 capture hashes/26 command feedback, six mode-specific observer snapshots and exact owned cleanup. `neo1202-name-semantics-observer-review.json` separates acknowledged listener mutation from actual rendered outcome and distinguishes the next distance-corrected candidate identity.

`neoforge1202-b6d21e-no-loader-admission-reconciliation.json` combines later baseline world admission/lifecycle with the earlier exact unchanged-payload advisory to resolve its narrow new-manifest/Mixin admission gap. Original behavioral captures remain under their old artifact identity; no full new sweep, agent-free claim, or shader stack promotion. Owner notified. Next actions: finish six-image native semantics review, follow matched timing results, and reconcile remaining original stack rows. Assist owns no runtime.

### Assist native name semantics visual limits (2026-12-03)

Same recovery branch/worktree/HEAD/full scope; existing dirty evidence preserved. `reconciliation-assist-20261128/acceptance-analysis/neo1202-publisher-name-semantics-native-v1-six-image-visual-review.json` directly reviews all six hash-matched originals: only ALLOW shows UT_ALLOW; DEFAULT, DENY, hidden and both distance captures show no label. Root independently corroborated ALLOW and DENY. Accepted command feedback and observer mutation snapshots do not make those absent-label images prove suppression or a distance threshold when the DEFAULT control is also absent. Owner notified; no all-semantics pass or candidate parity claimed. Matched v62 timing run remains active under exact unit `ut-forge262-v62-minimized-v1.service` / game2177234 at latest check, with native Complementary activation and no completed arrays then. Next actions: owner resolve uncovered semantics observations and inspect matched timing results. No assist runtime ownership or matrix changes.

### Assist native label capture diagnosis (2026-12-03)

Same recovery branch/worktree/HEAD/full scope. `reconciliation-assist-20261128/acceptance-analysis/neo1202-name-semantics-hud-predicate-advisory.json` establishes exact native no-team Wraith shouldShowName depends on Minecraft.renderNames = !hideGui. Frozen harness F1 at1242 stays active through six captures; ALLOW bypass explains visible UT_ALLOW while DEFAULT/distance cases stay hidden. This diagnoses capture setup, not broken native or candidate distance behavior. CustomNameVisible=0 can still show a named mob when crosshair-targeted; hidden-case interpretation needs targeting context. Owner notified of narrow HUD-visible correction; no production/runtime/matrix changes by assist. Matched v62 control remains live on its original exact unit/game and results pending.

### Assist targeted distance retry preparation (2026-12-03)

Same recovery branch/worktree/HEAD/full scope and preserved dirty state. `reconciliation-assist-20261128/acceptance-analysis/neo1202-name-semantics-v2-prepared-review.json` confirms v2 changes only distance-short/long observer modes from DEFAULT to ALLOW. This isolates the native distance check from HUD/name eligibility; F1/targeting remain unchanged, so other DEFAULT/hidden captures retain their limits. Observer and distance-candidate hashes match prior review; fresh output/status paths preserve earlier attempts. Owner notified; no assist runtime/code/matrix changes. Matched v62 first raw 1,800-sample array is now complete at median152.2776405ms; original game2177234 remains live and two repeats/terminal verification remain pending. No final comparative verdict yet.

Matched v62 interim evidence: `reconciliation-assist-20261128/acceptance-analysis/forge262-v62-matched-minimized-v1-interim-review.json` records two completed positive 1,800-frame arrays at152.2776405/151.644413ms and a directly reviewed readable original indoor Wraith image. Third sample and terminal report remain pending on unchanged live unit/game. Same branch/worktree/HEAD/fullscope; no final matched percentage, no acceptance promotion or assist runtime changes.

### Assist completed matched v62/v63 performance comparison (2026-12-03)

Same recovery branch/worktree/HEAD/full scope; no matrix/source/runtime mutation by assist. `reconciliation-assist-20261128/acceptance-analysis/forge262-v62-v63-matched-minimized-comparison.json` verifies three positive 1,800-frame arrays per side and both final reports. Matched minimized-control medians-of-repeat-medians: v62=151.644413ms, v63=23.748458ms, observed reduction84.3393782%. All counts/medians/raw hashes match, both original indoor captures readable, no GPU-only attribution or other-pack inference. `forge262-v62-matched-minimized-v1-terminal-correlation.json` verifies capture/artifact/command/activation and exact owned cleanup; forced PID2176833 was Prism, with game exit separately recorded. Prior v63 terminal audit also retained. Owner notified; next action remains original all-stack reconciliation and pending targeted Neo semantics rows, not a broad repeat. Assist owns no runtime.

### Assist Forge 26.1.2 private Iris carry-forward reconciliation (2026-12-03)

Same recovery branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`, full original 16-artifact/21-runtime/60-stack scope and preserved owner-managed dirty state. Status snapshot refreshed in `/tmp/ut-assist-status-current.txt`; no source/runtime/matrix mutation by assist. `reconciliation-assist-20261128/acceptance-analysis/forge2612-private-iris-qa6-qa8-current-evidence-inventory.json` composes existing evidence references, preserving historical identities and limitations. `forge2612-irisqa6-qa8-scoped-carry-forward-performance-review.json` independently recomputes eight payload deltas and supports carrying QA6 broad environments/surfaces with QA8 focused affected outline/toggle evidence. QA6 missing-override logging did not cancel native fallback; QA8 identification adds no render pass, so missing QA8 timing alone creates no conditional requirement. No total-Iris performance or publisher qualification is claimed.

Owner changed next action from proposed full active BSL to installed-disabled QA8 control. `forge2612-irisqa8-disabled-full-v1-prepared-advisory.json` reviews its preparation only; no runtime result yet. Earlier BSL launcher disappeared before hashing/advisory save; mistaken saved-file message was promptly corrected and no such report is claimed. Next action: correlate actual disabled run, then owner compose private-stack qualification against remaining original requirements. Accepted rows remain unchanged; assist owns no runtime.

### Assist v33 guard and QA8 source preservation (2026-12-03)

Same recovery branch/worktree/HEAD and full original scope; status refreshed, existing dirty evidence preserved. `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-source-archive-manifest-correlation.json` confirms all795 declared QA8 inputs match exact saved archive members/hashes; no new reproducible build or strict-release pass claimed. `neo1202-zenkai-v33-version-guard-source-package-review.json` verifies narrowed pinned metadata admission and recorded fixture scope; helper entry payloads remain identical despite changed archive hash. `neo1202-zenkai-version-guard-v33-five-image-visual-review.json` reviews five matching originals. `neoforge1202-version-guard-v33-terminal-identity-correlation.json` verifies52 capture hashes/54 command feedback entries and exact owned process/cgroup cleanup; forced2203515 was Prism. No all-state/publisher/matrix promotion.

Forge2612 installed-disabled run remains live harness2204308, blocked on existing client-lock inode135976180; latest exact holder2203394 belongs to `ut-neo1202-publisher-name-semantics-optifine-v2.scope`. Terminal v33 no longer owns that wait. Owner notified; no lock/runtime mutation. Next action is review the new targeted semantics-v2 output and eventual disabled-control evidence, preserving original requirements. Assist owns no runtime.

### Assist targeted Neo name-distance result (2026-12-03)

Same recovery branch/worktree/HEAD/full scope; refreshed dirty-state snapshot and preserved all existing evidence. `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-name-semantics-optifine-v2-terminal-correlation.json` verifies candidate17cf47ab,28 capture hashes,26 command feedback entries, explicit ALLOW/UT_ALLOW in both distance snapshots, no forced kills and exact owned cleanup. `neo1202-publisher-name-semantics-optifine-v2-six-image-visual-review.json` directly reviews six originals: UT_ALLOW appears in ALLOW and distance32, absent in distance2/DEFAULT/DENY/hidden. Root independently viewed the distance pair; actual CHAT confirms2.0/32.0. This supplies the targeted distance-dependent observation missing from native-v1, while absent DEFAULT still prevents a visual DENY-cancellation claim. No all-semantics or matrix promotion.

Owner notified. Forge2612 installed-disabled control now runs under its existing unit/harness2204308 with X2215482/Prism2215534/game2216303 and report pending at latest observation. Next action: correlate that run's completed scene/surface evidence and lifecycle, while owner reconciles remaining original stack requirements. Assist owns no runtime and changed no implementation or matrix.

### Assist completed QA8 installed-disabled evidence review (2026-12-03)

Same recovery branch `codex/recovery-checkpoint-20261010`, absolute worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`, full original scope and owner-managed dirty state; status refreshed without deletion. `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-disabled-full-v1-live-configuration-snapshot.json` preserves actual input/isolation/disabled-state observation. `forge2612-irisqa8-disabled-full-v1-environment-visual-review.json` directly reviews12 originals and correlates unchanged hashes to final report. `forge2612-irisqa8-disabled-full-v1-state-surface21-visual-review.json` directly reviews the other21 behavior originals with matching final hashes, retaining static-animation/projectile/crafting limitations and authored disabled Wraith transparency.

`forge2612-irisqa8-disabled-full-v1-terminal-correlation.json` verifies80 capture hashes,119 command feedback entries plus4advancement notifications, two native hurt checks10ticks each,373 inactive/zeroactive probes and exact owned cleanup. Forced2215534 was Prism; game exit is recorded separately, with raw startup/shutdown errors retained and no numeric exit inferred from collected defaults. Owner notified of all33 directly reviewed behavioral originals. Next action: owner compose these exact private-stack records with previously scoped QA6/QA8 active evidence and remaining original acceptance requirements. No source/matrix changes or runtime ownership by assist; no publisher-certification claim.

### Assist exact-stack requirement and v63 carry-forward review (2026-12-03)

Same recovery branch/worktree/HEAD/full scope and preserved dirty state; no implementation, matrix or runtime mutation. `reconciliation-assist-20261128/acceptance-analysis/forge2612-private-versus-publisher-requirement-reconciliation.json` identifies a potential unsupported publication gate: current checks0/1 are generic runtime placeholders, and the prior scope map explicitly required no publisher release. Owner must check direct human requirements before treating upstream publication as mandatory. This bounded audit does not itself promote private evidence or certify a publisher; all original scenarios remain required.

`v62-v63-directive-reuse-scoped-carry-forward.json` records unchanged consumers/parser/geometry/disabled paths and committed immutable owner-result reuse. Existing v62 surfaces/states/disabled retain their identities and scoped support; matched v63 initial/repeated-frame evidence is fresh. Explicit v63 resize/reload/OFFON is not established by timing or minimized settings, but unchanged invalidation/retirement code does not independently require a full rerun. Correct matched medians remain151.644413/23.748458ms. Owner notified; next action remains exact private-stack/package reconciliation and any genuinely uncovered changed scenario, preserving distinct publisher failures. Assist owns no runtime.

### Assist QA8 reproduction input audit (2026-12-03)

Same recovery branch/worktree/HEAD/full scope; dirty snapshot refreshed and existing evidence preserved. Owner confirmed the generic Forge2612 checks did not require upstream publication and is auditing exact private-package qualification. `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-reproduction-input-cautions.json` verifies that the QA8 archive carries inherited QA6 reproduction.json, not QA8 reproduction proof; records matching archived build inputs, FG7.0.35/Gradle9.3.1/Forge64.0.8/Java25 pins, archived DHApi and exact external Sodium80c085 dependency. Archive alone does not prove all transitive/toolchain inputs; no additional runtime gate inferred. Owner notified and preparing `research/forge2612-iris-qa8-rebuild-v1`; no assist build/runtime/source/matrix mutation. Next action is review actual fresh rebuild evidence and owner exact-stack composition. Assist owns no runtime.

### Assist fresh QA8 reproducibility confirmation (2026-12-03)

Same recovery branch/worktree/HEAD/full original scope; status refreshed and dirty work preserved. `reconciliation-assist-20261128/acceptance-analysis/forge2612-irisqa8-rebuild-v1-independent-correlation.json` verifies all795 declared inputs unchanged in fresh owner rebuild source and exact rebuilt artifact7f705217 matching the runtime-tested QA8. Saved raw journal confirms BUILD SUCCESSFUL23s/3tasks executed;11warnings and notes retained, no strict-warning pass or numeric exit inferred from collected defaults. Rebuild cgroup absent. This is distinct fresh QA8 evidence, not inherited QA6 reproduction.json, and not hermetic arbitrary-host proof. Owner notified. Next action: exact private-stack composition against original scenario/package requirements and remaining target matrix; no assist runtime/source/matrix mutation.

### Assist native name-distance comparison and tooltip baseline (2026-12-03)

Same recovery branch/worktree/HEAD/fullscope and preserved dirty state. `reconciliation-assist-20261128/acceptance-analysis/neoforge1202-name-semantics-native-v3-terminal-correlation.json` verifies28hashes/26feedback/native identity/cleanup; saved harness delta changes distanceDEFAULT toALLOW, leaving F1 hidden. `neo1202-publisher-name-semantics-native-v3-six-image-visual-review.json` matches distance2absent/32UT_ALLOW behavior to candidate-v2; DEFAULT/DENY/hidden absence remains inconclusive for cancellation.

`neo1202-tooltip-native-v1-three-image-visual-review.json` directly verifies three native baseline originals: modified text/color tooltip present, absent, restored. `neo1202-tooltip-observer-harness-semantics-review.json` distinguishes callback/mutation counters from visible outcomes, expected-zero control from compatibility success, and restoration without fresh acknowledgment. Candidate/control tooltip lifecycle and results remain separate. Owner notified; next action is exact subsequent tooltip evidence and owner Forge composition. No assist runtime/source/matrix changes.

### Assist Forge2612 closure audit and tooltip defect (2026-12-03)

Same recovery branch/worktree/HEAD/fullscope; status refreshed, no assist source/runtime/matrix mutation. `reconciliation-assist-20261128/acceptance-analysis/forge2612-private-qa8-promotion-independent-reconciliation.json` checks owner exact private-stack composition:22references hash-match and all16required scenario keys map to defined evidence, composing previously reviewed QA6/QA8/baseline/disabled/rebuild records with limits intact. Current matrix19/21runtimes,48/60stacks; other targets remain open.

Tooltip audits `neo1202-tooltip-control-candidate-v1-six-image-visual-review.json` and `neoforge1202-tooltip-native-control-candidate-v1-terminal-correlation.json` verify native/control/candidate saved outputs and cleanup. Control retains standard Diamond in all modes/zero callbacks; candidate adds text and cancels/restores but loses colored background. Root independently confirmed candidate transparency against native magenta panel. `neo1202-tooltip-transparent-background-overload-diagnosis.json` links this to logged ambiguous name-only TooltipRenderUtil.renderTooltipBackground lookup and skipped fallback, not Color mutation semantics. Owner notified with exact native10argument descriptor. Next action: owner targeted overload correction and fresh affected tooltip evidence; no overall tooltip-parity pass claimed. Assist owns no runtime.

### Assist Neo tooltip background-v2 reconciliation (2026-12-03)

Continuing `codex/recovery-checkpoint-20261010`, `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; refreshed status preserves 29 tracked dirty files and existing untracked evidence. Full original scope remains 16 artifacts, 21 runtimes and 60 stack checks; accepted rows remain scoped and remaining rows are not closed by this audit.

`reconciliation-assist-20261128/acceptance-analysis/neo1202-tooltip-background-v2-source-package-review.json` confirms only Reflector.class initializer changes to select GuiGraphics plus nine primitive int arguments. `neo1202-tooltip-background-v2-three-image-visual-review.json` directly confirms native-style magenta panel, Diamond/UT_TOOLTIP, cancellation and restoration. `neoforge1202-tooltip-background-v2-terminal-correlation.json` verifies 24 capture hashes, 24 command feedback entries, exact three PIDs absent and cgroup gone; forced Prism2245470 remains separate from clean game exit. Restoration fresh-ack limitation and v1 failure remain preserved. Owner notified; no assist source, matrix or runtime mutation.

Precise next action: independently review owner Forge26.2 exact pre1 bytecode/private guard diagnostic configuration and outcome, retaining official-versus-private artifact distinction. Assist owns no runtime or display.

### Assist exact pre1 guard audit and Neo v35 full BSL review (2026-12-03)

Same recovery branch/worktree/HEAD and full original scope; no assist source, matrix or runtime mutation. `reconciliation-assist-20261128/acceptance-analysis/forge262-k2pre1-guard-independent-bytecode-review.json` independently parses exact pre1 class Code154–155 and confirms unconditional shader disable. Private diagnostic changes exactly two bytes per identical srg/notch Shaders entry; other payloads unchanged and existing AA/Fabulous guards preserved. `forge262-k2pre1-guard-bsl-v1-configuration-review.json` records exact inputs and bounded waiting-on-lock state, not final outcome or original publisher certification.

Neo v35 full BSL originals are reviewed in environment12, state14 and surfaces7-toggle6 visual records (last includes two additional before-outline controls). The combined unique set is39 behavior originals. Readable active bodies, actual precipitation, red/pink hurt, white outline edges with colored interiors, restored active bodies and readable surfaces are recorded; static animation/flight/crafting limitations remain. `neoforge1202-zenkai-bsl-full-v35-terminal-correlation.json` verifies96 capture hashes,115 feedback entries, environment12 terminal manifest correlation, toggle transitions and native hurt9/10ticks. Exact game/display/Prism PIDs and old cgroup absent; forced2254204 is Prism, distinct from clean game exit. Raw errors retained. Next action: reconcile exact v33-to-v35 package delta and subsequent Forge private diagnostic outcome, with main owner retaining all matrix decisions.

### Assist private pre1 guard diagnostic failure (2026-12-03)

Same branch/worktree/HEAD/fullscope; no assist source/runtime/matrix changes. `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-v33-v35-source-package-delta-review.json` confirms unchanged bridge/source/mappings/dependencies/harness for fresh full BSL v35. Owner has the combined identity/visual/lifecycle evidence.

`forge262-k2pre1-guard-bsl-v1-visual-review.json` directly reviews all10 original diagnostic images: two indoor behavior captures show sky/fog without chamber or readable entities, while remaining UI images render. This is a visual failure, not a pass from captures_complete. `forge262-k2pre1-guard-bsl-v1-terminal-correlation.json` verifies20 capture hashes,26feedback and126active probes, retaining raw diagnostics and exact cleanup; forced2263080 was Prism. The two-byte private guard removal permits active state but does not fix rendering; original publisher acceptance remains distinct. Owner notified. Next actions: bounded saved-log failure-layer diagnosis and independent visual/configuration review of owner Neo Complementary full v36 now in progress. Assist owns no runtime.

### Assist Neo Complementary v36 evidence reconciliation (2026-12-03)

Same branch/worktree/HEAD/fullscope and no assist runtime/source/matrix mutation. `reconciliation-assist-20261128/acceptance-analysis/forge262-k2pre1-guard-bsl-v1-failure-layer-review.json` distinguishes successful BSL loading/framebuffer creation from later missing-scene pixels, records three Reflector argument mismatches, and finds no logged GL1282/SMCERR. Prior pre5 binding diagnosis is not established here. Owner received exact saved-log analysis.

Neo v36 environment, state16, toggle6 and surfaces7 visual reports directly cover39 unique originals (41 entries including duplicated indoor controls). Bodies, hurt tint, outline edges/colored interiors, toggle restoration and surfaces are readable. Native rain state is recorded, but no unambiguous rain streak/splash in the two environment originals; do not turn weather readback into visible precipitation proof. Dark spectator forms remain uncertain; narrow Ghost dark slivers recorded without causal claim. Static animation/flight/crafting limits and empty Infuser output remain.

`neoforge1202-zenkai-complementary-full-v36-terminal-correlation.json` verifies96 capture hashes and41 reviewed entries,115 commands, weather/hurt readbacks and toggles, preserving raw errors and cleanup distinctions. Forced2268736 is Prism. Owner notified; next action remains owner exact-stack composition and targeted resolution of genuine remaining evidence gaps, alongside Forge pre1 rendering diagnosis. Assist owns no runtime.

### Assist focused Complementary rain v37 diagnosis (2026-12-03)

Same recovery branch/worktree/HEAD/fullscope; refreshed matrix remains19/21runtimes and48/60stackchecks with Neo1.20.2 and Forge26.2 open. `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-complementary-rain-v37-six-image-visual-review.json` directly verifies dense rain streaks/splashes OFF, but haze without discernible precipitation in initial/restored active frames. Entities remain readable. `neoforge1202-zenkai-complementary-rain-v37-terminal-correlation.json` verifies32capture hashes/32feedback and fresh rain predicates across toggles; same v36inputs/harness, cleanup and raw errors retained.

`neo1202-complementary-v37-rain-source-config-review.json` inspects exact fed6c879 pack: default opacity reduces rain alpha to0.25, Improved Weather routes through colortex12 and depth checks in composite1; qualifying water particles are dithered. Reduced visibility is source-supported; total absence is not established as intended. Weather-buffer content/depth inputs remain unobserved. Owner notified with specific candidate diagnostic boundary; no matrix promotion or assist runtime ownership. Next action is reconcile owner targeted weather/render diagnostic evidence without repeating accepted full runs.

### Assist rain-option comparison and disabled v41 completion (2026-12-03)

Same branch/worktree/HEAD/fullscope, no assist runtime/source/matrix changes. `reconciliation-assist-20261128/acceptance-analysis/neo1202-zenkai-rain-v38-v40-visual-comparison.json` reviews18originals with terminal hash matches: option-disabled Improved Rain v38 has faint visible active/restored streaks; lower v39 and overhead-cleared v40 retain haze without clear active precipitation. OFF controls show rain. Root directly corroborated two v38 frames. `neoforge1202-zenkai-rain-v38-v40-terminal-comparison.json` verifies each32capture hashes and32/32/36feedback; requested setting changes remain distinct from default configuration acceptance.

Disabled v41 environment12 and state14-surfaces7 visual reports cover33originals with terminal hash matches. Authored transparent Wraith, readable faces/arms, actual rain streaks/splashes, hurt tint, outlines, invisibility and readable surfaces are recorded, preserving static-animation/flight/crafting limits. `neoforge1202-zenkai-disabled-full-v41-terminal-correlation.json` records88hashes,115feedback,347inactive probes and both nativehurt10ticks, exact artifact/configuration and cleanup roles; forced2318595 is Prism. Owner notified of full scoped evidence.

`forge262-k2pre1-draw-probe-source-review.json` audits source snapshot: opt-in counter repair is a behavior change matching pre5 normal-path intent, exact pre1 hash/unique anchor checked; method-entry GL probes do not prove completed draws. Transformer exceptions may leave original bytecode running, so actual application marker remains necessary. No unsaved fixture execution claimed. Next action: owner exact-stack composition and new Forge draw-probe runtime outcome; assist owns no runtime.

### Assist Forge pre1 counterbalance-v9 review (2026-12-03)

Same branch/worktree/HEAD/fullscope; no assist runtime/source/matrix mutation. Confirmed `ut-forge262-k2pre1-counterbalance-v9.service` live before audit; it became terminal during inspection. `reconciliation-assist-20261128/acceptance-analysis/forge262-k2pre1-counterbalance-v9-source-package-review.json` verifies exact agent and enabled repair flag but no LevelRenderer transformation/application marker. Three other classes transformed and draw submissions were logged, as preserved in `forge262-k2pre1-counterbalance-v9-live-correlation.json`; its filename reflects initial observation, contents explicitly terminal. Source unchanged from earlier snapshot. Flag alone does not prove repair; incoming-class/rejection evidence is the next required diagnostic distinction.

`forge262-k2pre1-counterbalance-v9-visual-review.json` directly confirms two original indoor frames still show sky/fog without chamber or readable entities, hashes match. This is visual failure, not a proven failed application of the counter repair. Exact inputs, raw errors and owned cleanup roles retained; owner notified. Next action: review owner actual transformation/admission evidence and subsequent scoped outcome; preserve all original target/stack requirements. Assist owns no runtime.

### Assist v10 transformation rejection diagnosis (2026-12-03)

Same branch/worktree/HEAD/fullscope; current matrix still19/21runtimes,48/60stackchecks. Confirmed `ut-forge262-k2pre1-counterbalance-v10.service` active before audit. `reconciliation-assist-20261128/acceptance-analysis/forge262-k2pre1-counterbalance-v10-transform-rejection-review.json` links actual incoming LevelRenderer8c8dd944 to JVM exception at5.134s: selected lambda$addMainPass$0 has zero expected counter writes, guard throws before repair and Instrumentation catches it. Incoming identity differs retained pre1/native snapshots. This is a concrete swallowed anchor/schema rejection, not repaired-rendering failure. Owner notified; next action is actual incoming method/descriptor inspection before changing anchor. Assist owns no runtime and makes no matrix/source edits.

### Assist incoming overload diagnosis and current evidence inventory (2026-12-03)

Same recovery branch/worktree/HEAD/fullscope; no assist implementation, matrix or runtime mutation. `reconciliation-assist-20261128/acceptance-analysis/forge262-k2pre1-v11-incoming-overload-diagnosis.json` and preserved javap bind actual incoming8c8dd944: two lambda$addMainPass$0 overloads, Profiler-before-LevelRenderState has counter increment, reversed argument order has none. Name-only checks can reject the latter after finding the former. Owner current source now discriminates descriptor prefix. `forge262-k2pre1-incomingclass-v11-terminal-correlation.json` verifies20capture hashes/26feedback, actual dump identity and exact cleanup; forced2378617 Prism, live snapshot retained.

`forge262-k2pre1-counterbalance-v12-source-package-review.json` verifies agent91f97cc3 descriptor-prefix/schema checks but no enforced incoming-class hash; runtime hash logging must not be described as an enforced hash guard. `forge262-k2pre1-counterbalance-v12-live-correlation.json` observes only harness2387423, no game/output/application marker at that time. Confirmed live service is owned by main, untouched by assist. Next action is actual v12 application marker and scoped runtime outcome.

`neo1202-zenkai-current-full-evidence-inventory.json` consolidates exact BSLv35/Complementaryv36/disabledv41 and focused rain records plus bounded b6d21e no-loader admission. Updated SHA427f48a50c98ebb363fdf08703a9cf78902438585351d75ca7eb456cee761d92 adds scope clarification: observed default weather limitation creates no all-options gate and does not forbid option-specific v38 composition against original requirements. It also does not certify default settings from changed-option evidence. Owner notified of both distinction and inventory; no matrix promotion.

### Assist OptiFine pipeline candidate v46 interim review (2026-12-03)

Same branch/worktree/HEAD/fullscope and no assist implementation/matrix/runtime mutation. Confirmed Forge counterbalance-v12 active, waiting while `ut-neo1202-pipeline-candidate-complementary-v46.scope` runs. V46 is a separate private OptiFine-derived stack, not Oculus/Zenkai. `reconciliation-assist-20261128/acceptance-analysis/neo1202-pipeline-candidate-v46-source-package-review.json` binds loaderd6bced28/runtime62c5e015/mainb6d21e/Complementaryfed6c879 and native sprite-constructor metadata change; no weather-specific repair identified.

V46 environment-toggle16 and state16 visual records directly inspect exact original hashes: readable active bodies, hurt tint, white outline edges with colored interiors, faint spectators on light panel; dark spectator detail uncertain. Rain remains haze without discernible streaks. Root sheep-outline visual record directly covers before/active/disabled originals: clear active/OFF edges and colored interiors. Restored sheep not available at root review. No surfaces reviewed yet; an attempted first surface read found no file and was not converted into a pass. `neoforge1202-pipeline-candidate-complementary-v46-correlation.json` is explicitly a live snapshot; no terminal/cleanup claim. Next action: actual terminal manifest/probe/cleanup correlation, remaining new captures if present, and v12 actual repair application once launched. Assist owns no runtime.


### Lighting remedy assist: v63 terminal review (2026-12-08)

Branch `codex/recovery-checkpoint-20261010`, worktree `/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`; existing tracked dirty files and untracked evidence preserved. Full original 60-check scope remains; 58 accepted, Forge26.2 OptiFine-derived BSL and Complementary still open. This assist made evidence-review changes only.

`research/remedy-01a25559-neoforge-optifine/forge-v63-incremental-visual-review.json` binds 35 directly reviewed v63 originals to final report/disk hashes, 119 accepted commands, 12 batches of 1800 positive native frame samples, native hurt acknowledgements (Ghost10/Wraith8), no shader compile errors/black scenes, and clean game exit. The OCR correction passed and both indoor toggle sequences completed. Active outlines fail visually: sheep has a continuous white silhouette with shaders disabled but not active; Wraith active also lacks its border. Readability/state/surface observations remain scoped evidence, not full BSL acceptance. Matched performance controls remain required. v62 outdoor/rain evidence stays separately identified.

Verified scope `useful-tools-spectral-forge262-bsl-full-v63.scope` inactive/dead with empty ControlGroup; game2686132, Xvfb2685734 and Prism2685779 absent; display :92 socket/locks absent. Forced cleanup PID2685779 was Prism, not the cleanly exited game. This assist owns no runtime. Coordinator informed. Precise next action: Forge owner diagnoses exact26.2 active outline path, then targeted validation and matched controls; complete Complementary and reconcile all60 before closure.


Performance-scope clarification from lighting remedy assist (2026-12-08): the original `SHADER_SUPPORT_2.3.2.md:55` gate compares repeatable frame times before/after extra passes. Earlier assist wording “disabled-lighting-layer” was too broad. For Forge26.2, isolate the forthcoming restored outline work, retaining unrelated light-floor/texture behavior. The no-MixinConfigs artifact finding remains factual but creates no new gate. No comparator artifact was built; current v63 timings are pre-fix evidence pending matching conditions. See `research/remedy-01a25559-neoforge-optifine/forge262-performance-control-design-check.json`.

### 2026-12-08 remedy chat: v64 failed diagnostic and exact donor review

Continuation remains on `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
34 tracked dirty files remain preserved; no branch or main-mod changes by this
review. Full scope remains all original 60 selected stack checks across all
maintained targets. Accepted 58 remain accepted; Forge26.2 OptiFine-derived
BSL10.1.2 and Complementary5.7.1 remain incomplete.

v64 run `73b03e6ce7ba4725a6db35921339ace6` failed at world entry with
`LevelRenderer.onPlayerPositionSet()` NoSuchMethodError, zero scenario commands
and six entry captures. Independent review found exact publisher lambda
signature/slot mismatch in the diagnostic and native LevelExtractor bytes
replacing publisher extraction behavior. Evidence and exact donor disassembly:
`research/remedy-01a25559-neoforge-optifine/forge-v64-failure-review.json`.
The publisher itself has onPlayerPositionSet; API stubbing is not the remedy.
The publisher extractor also explicitly disables outline eligibility whenever
Config.isShaders is true; this source finding does not establish downstream
rendering correctness or a runtime pass.

Verified all four v64 recorded PIDs absent, owned scope inactive/dead with empty
cgroup, and :92 lock/socket absent. Failure evidence retained. Forge owner
continues offline exact donor composition repair (including LevelExtractor),
then a reviewed fresh bounded diagnostic. Remedy chat supplies independent
source/evidence review only and does not launch or input. Next action: inspect
owner's corrected packaged composition result and fresh trace, then affected
outline validation and original before/after performance comparison. Complete
Complementary required coverage and final full60 evidence/cleanup audit remain.

### 2026-12-08 remedy chat: v65 diagnostic terminal audit

Same branch/worktree/HEAD and full original60 scope continue. v65 run
`635ab3892676436884c83e1d4fc6566d` completed64/64 accepted commands and64 captures,
clean client exit, no forced kills or shader compile errors. Six directly viewed
images match terminal report and disk hashes. This is a confirmed outline
failure diagnosis, not an acceptance pass: active BSL Ghost/Wraith/sheep have
white glowing state but false eligibility, no queued outline and empty target;
shader-disabled sheep has true eligibility/queued outline,3610 nonzero target
pixels after drawing, and a clearly visible continuous white edge.

Review: `research/remedy-01a25559-neoforge-optifine/forge-v65-incremental-visual-review.json`.
Trace hit512-line cap after capturing the paired evidence; later missing trace
is unobserved. Verified game2755361,Prism2755140,Xvfb2755091 absent; v65scope
inactive/dead with empty cgroup; :92lock/socket absent. No live run handoff.
Owner next implements a narrow publisher eligibility repair and validates its
actual outline rendering/interiors and required affected performance. BSL and
Complementary Forge26.2 remain the two open rows; accepted58 carry forward.

### 2026-12-08 remedy chat: v66 targeted outline repair verified

Branch/worktree/HEAD and original60 scope unchanged. v66 run
`bf10b91edfbe4bec89ad120de95d01ee` finished64/64 accepted commands,64 captures,
clean exit. Four directly viewed active Ghost/Wraith/sheep and disabled sheep
captures match terminal report/disk hashes. Active outlines now have continuous
white edges and retain colored interiors. Ghost frame7869 trace confirms
shader-active guardtrue/queuedtrue, nonzero outline mask, four postpass stages
and final blit; the512-line cap limits later trace interpretation.
Evidence: `research/remedy-01a25559-neoforge-optifine/forge-v66-incremental-visual-review.json`.
Verified game2777691,Prism2777457,Xvfb2777412 absent;scopeinactive/dead emptycgroup;
:92lock/socket absent; no forcedkills. No live resources retained.

This closes the targeted outline failure, not the full BSL row. v66 did not
request native-frame trials. Next: owner reconciles valid v62/v63 carryforward
with v66 and obtains required before/after outline-pass timing, then full
remaining Complementary5.7.1 coverage. Exact local Complementary input verified
in `research/remedy-01a25559-neoforge-optifine/forge262-complementary571-input-readiness.json`.
Accepted58 unchanged; both Forge26.2 OptiFine rows still incomplete until full
evidence and cleanup audit.

### 2026-12-08 remedy chat: v67 timing preparation review

Continue branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
34 tracked dirty files and existing untracked evidence remain preserved.
Full original60 scope unchanged;58 accepted, Forge26.2 OptiFine-derived BSL
and Complementary remain open. This chat owns no runtime or input.

v67 preparation review caught duplicated bridge-javaagent options and frame
output parsing of the wrong equals sign. Owner corrected both; invocation
`c6800beee17985c4b9621a3e78205d47b7440fbba978e741b72b0fa4af2c2c68`,
19 manifest entries and saved scoped no-launch preflight verified. Frozen scene
and timing harness files match v63 byte-for-byte. No runtime pass claimed.

Independent timing review identified residual per-frame outline observation:
512-line cap limits writes, not reflection/signature work. Owner now separates
observation from the actual eligibility repair before measuring. Exact native
26.2 Minecraft bytecode skips FramerateLimiter.limitDisplayFPS for values >=260;
260 is the unlimited sentinel, not evidence of a260fps cap. The selected donor
contains no Minecraft.class. Disassembly and review saved in
`research/remedy-01a25559-neoforge-optifine/forge262-native-Minecraft-framerate.javap.txt`
and `forge-v67-invocation-review.json` in that directory. Coordinator informed.

Precise next action: review owner observer-free timing bundle without disabling
the predicate repair, obtain post-fix timings against preserved comparable v63
evidence, reconcile BSL carry-forward, then complete Complementary5.7.1 and
full60 evidence/cleanup audit. Owner active at cursor815; coordinator313.

Remedy follow-up (2026-12-08): v68 source separates `OutlinePredicate262`
from `OutlineObserver262`, retaining the exact shadow-pass predicate and
conditionally omitting observer callbacks. Intermediate source snapshot is
`research/remedy-01a25559-neoforge-optifine/forge-v68-predicate-only-review.json`;
it is not a frozen invocation approval or runtime pass. Owner reported strict
Java25 `--release25 -proc:none -Xlint:all -Werror` compile success and remains
active at cursor828; coordinator active322. No reviewer-owned runtime.
Next action remains frozen package/configuration verification, real BSL timing,
Complementary full coverage and original60 completion audit; accepted58 unchanged.

Remedy v68 frozen review (2026-12-08): all23 manifest entries match
manifest `f34571492bcf712273a4da0a8145d39796c418c90da918a6ff725e7a6e906e77`,
invocation `65b4f3a864fd53561c2c33e025665eacd2f50a8c876a6aabcf0c8b85343227dc`,
bridge `ebe9569b663bf77f1011889c58b78c348f229df779d9fd282de492ba4b8c0046`.
Latest saved preflight passes in6GiB owned scope with null audio and host
displays unset. Earlier harness-hash mismatch remains in log. Source confirms
predicate enabled/observer disabled; harness delta only records and checks
persisted FPS/vsync, preserving baseline scene/sampling. Review file updated:
`research/remedy-01a25559-neoforge-optifine/forge-v68-predicate-only-review.json`.
Owner active855/coordinator326; next action actual timing run and cleanup,
BSL reconciliation then Complementary5.7.1 full coverage. All60 goal remains
active; accepted58 unchanged. Reviewer owns no live resources.

### 2026-12-08 remedy chat: v68 timing terminal verification

Same recovery branch/worktree/HEAD and full60 scope. Run
`55a13f863da54f8a9c144334c335bd59` completed36/36 accepted commands and12×1800
positive native frame samples. Four directly inspected ordinary/outlined
Ghost/Wraith captures match final report and disk hashes; continuous outlined
edges preserve colored interiors. Raw sample hashes, medians and p95 all
independently recomputed. Ordinary→outlined median-of-trial-medians:
Ghost11.6105745→12.766408ms, Wraith11.506763→12.875896ms. Original paired gate
uses same-run ordinary/outlined arms with common compatibility hooks; v63 is
historical descriptive evidence. Retained instrumentation is disclosed, no
zero-overhead or arbitrary performance-threshold claim.

Review: `research/remedy-01a25559-neoforge-optifine/forge-v68-incremental-visual-review.json`.
Clean game exit; no shader compile errors/black scenes. Verified scope inactive/
dead with emptycgroup, PIDs2804000/2804002/2804027/2804074/2804278 absent and
:92lock/socket absent. Forced2804074 was Prism, not game. No live handoff.

Next action: owner composes BSL acceptance from scoped v62/v63/v66/v68 evidence,
then completes Complementary5.7.1 and original60 final evidence/cleanup audit.
Accepted58 unchanged pending matrix reconciliation; goal active.

### 2026-12-08 remedy chat: Complementary v69 preparation repaired

Same recovery branch/worktree/HEAD/full60 scope. BSL scoped evidence index and
accepted58 primary-reference integrity review saved under
`research/remedy-01a25559-neoforge-optifine/`: all60 referenced BSL captures
hash-match and293 primary accepted-row references resolve. These are integration
aids, not new runtime acceptance or a reason to repeat retained rows.

v69 initial frozen invocation had extra positional/stalev63 log/gate/frame
paths and a frame-probe path mismatch. Reviewer caught these before launch;
owner corrected them and a delimiter error in the strengthened guard. Corrected
invocation `3f32b7838bbfc5d7ddd6515492336ce67193f225a3d428ab7f4edd99b7024b0f`,
manifest `e938a82f2cf8008214d2cc5efddbe92253312d8c4312da4e809de9c29cf06b66`:12entries
and7 pinned inputs match. Latest scoped preflight passes6GiB/swap0/nullaudio/
unsethostdisplays. Same v68 predicate bridge, exact Complementary5.7.1, allsix
scenes and state/surface/toggle/rain/outline/timing controls. Review saved as
`forge-v69-invocation-review.json`.

Owner active906/coordinator351, preparing actual bounded launch. No runtime
result claimed and no reviewer-owned processes. Next inspect livev69 identity,
fresh captures/samples, terminal cleanup, then finish BSL/Complementary scoped
composition and full60 audit. Goal remains active.

### 2026-12-08 remedy chat: v69 observer-format failure diagnosed

Same branch/worktree/HEAD and original60 scope. v69 run
`b842a15ce404421a88fa91e706d624fc` failed after31/31 accepted commands, after
Wraith summon/noon and before its first capture. Seven directly viewed Ghost
day/night/rain/off/restored/dark/bright originals hash-match terminal report.
Preserve them as scoped partial evidence, not full Complementary acceptance.

Cause is private observer `traceTextureContent` throwing unsupported internal
format36758 before readback. Exact pinned LWJGL3.4.1 names it RGB8_SNORM; exact
Complementary5.7.1 `shaders/lib/pipelineSettings.glsl:3` requests RGB8_SNORM for
colortex1. Observer whitelist was BSL-specific and omits signed-normalized
formats. Owner received exact source/constants/Khronos references and narrow
normalized-format repair direction; no pack/renderer incompatibility proven.
Review/diagnosis: `research/remedy-01a25559-neoforge-optifine/forge-v69-incremental-visual-review.json`.

Verified scopeinactive/deademptycgroup, allfivePIDs2818294/2818317/2818369/2818489/
2818783absent,:92lock/socketabsent,noforcedkills. Game crashed, so this is verified
cleanup, not clean game exit. No live handoff. Next owner repairs observer then
continues uncovered Wraith/indoor/states/surfaces/outlines/timing; compose BSL
and Complementary evidence and audit all60 before completion. Goal active.

### 2026-12-08 remedy chat: v70 SNORM success and inactive-sampler diagnosis

Continue branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
34 tracked dirty files and existing evidence preserved. Original60 scope remains;
58 accepted rows retained, BSL composition and Complementary full row pending.

v70 frozen manifest23 entries and8 pinned inputs independently match; final
bridge3661a8e6, invocation08066570, manifest9dc36c28. Fresh scoped launch passed.
Run `e0cc53d1c329437a8204b5d0d603bab5` successfully sampled actual36758/36759
SNORM textures, closing the prior format failure. It then failed at31/31
accepted commands because read-only composite6 observer treats absent colortex1
location as invalid unit-1. Exact Complementary5.7.1 composite6 uses colortex3
and TAA inputs2/3/5/6; source already records inactive location then incorrectly
rejects its sentinel. This establishes another observer assumption, not renderer
incompatibility. Owner/coordinator informed; next narrow repair skips queries
for inactive sampler while preserving active-sampler/program/quad safeguards.

Seven directly viewed Ghost outdoor/rain/off/restored/background captures match
terminal report and disk hashes. Review and diagnosis:
`research/remedy-01a25559-neoforge-optifine/forge-v70-incremental-visual-review.json`.
Game2828123,Prism2827929,Xvfb2827883 absent; owned scope inactive/dead emptycgroup;
:92 lock/socket absent, no forcedkills. Crash cleanup, not clean game exit.
No reviewer-owned runtime. Precise next action: review owner inactive-sampler
repair/freeze, continue uncovered Complementary Wraith/indoor/states/surfaces/
outlines/timing, compose both remaining rows and audit original60 coverage.

Remedy v71 follow-up (2026-12-08): frozen source/package independently reviewed
in `research/remedy-01a25559-neoforge-optifine/forge-v71-inactive-sampler-review.json`.
25 manifest entries and8 pinned inputs match; bridge247eff6c, invocationdf5ff6cd,
manifeste05957ea. Fresh scoped no-launch preflight matches exact paths/hashes,
6GiB/swap0/nullaudio and original six-scene/state/surface/outline/timing controls.
StrictJDK25 compile and ASM/JVM verification pass; source/pack fixture is offline,
not liveGL proof. Coordinator notified. Owner active cursor961, coordinator386;
next await actual v71 run, confirm inactive sampler branch and inspect uncovered
Complementary captures/timing/cleanup. No reviewer-owned runtime. Goal active;
no complete-row claim added.

### 2026-12-08 remedy chat: v71 progressing past both observer failures

Same recovery branch/worktree/HEAD/full60 scope. Previous goal turn made concrete
progress diagnosing v70 and verifying v71; current turn verifies live run
`43f0562459b04ddd80b4670ae40c5220`, game2837429, Prism2837191, Xvfb2837142,
workdir `/home/braydon/.cache/useful-tools-spectral-active-runs/spectral-prism-o44la865`,
owned `useful-tools-spectral-forge262-comp571-full-v71.scope`, :92/nullaudio/
noWayland/6GiB. Forge owner retains runtime/input ownership; remedy owns none.

Actual composite6 trace records inactive colortex1 and proceeds with validquad;
SNORM and inactive-sampler failures are passed.17directlyviewed fresh captures
are recorded in `research/remedy-01a25559-neoforge-optifine/forge-v71-incremental-visual-review.json`:
all14Ghost/Wraith outdoors inclrainoff/restored/dark/bright plusGhostindoor/
outline/off. Readable bodies/faces; active Ghostoutline continuouswhiteedge
preservesgreeninterior. SixGhost rawtimingfiles each1800positive independently
hashed/recomputed: ordinarymedianofmedians12.192808ms,outlined13.560787ms.
These are incremental observations; finalreport scenario/hash/pairing andcleanup
remain pending. A Wraithphase commentary based on floor metadata was corrected:
actualfiles at latest snapshot remainGhosttiming; Wraithtiming notyetcertified.

Owner active cursor1022/coordinator402. Next review savedrestored/state/surface/
Wraithindoor+outline captures and remainingtiming, finalcommand/report/hash audit,
verifiedruntimecleanup, BSLcomposition and original60 finalcoverage. No rowcompletion
claim; accepted58 preserved. Goal active with liveverifiedowner/process.

### 2026-12-08 remedy chat: v71 full terminal evidence verified

Same recovery branch/worktree/HEAD and original60 scope. v71 run
`43f0562459b04ddd80b4670ae40c5220` terminal reportSHA
`bf0b1a330e3ce139e0e66ee77b789aeda4a1558682696dd72fd47c2344766fd8`:
141/141 accepted commands,106captures,48directlyviewed functional images all
match finalreport/diskhashes. Bothentities allsixscenes, rainoff/restored,
indooroff/restored, movement/damage/invisible/spectator/outline/interiors,
vanillasheepoutlineactive/disabled and7surfaces reviewed. Infuserimage proves
GUI/twoinputs rendering, not crafting output.

All12nativeframefiles each1800positive independentlyhashed/recomputed match
reportmedians/p95. Ordinary→outlined medianoftrialmedians Ghost12.192808→13.560787ms,
Wraith13.0378635→14.404807ms. Same-runcommoninstrumentation,10swarmup,uncapped260/
vsyncfalse; ordereddescriptivecomparison, nozerooverheadclaim. Nativehurt9ticks
bothentities, glowingackactiveboth, rainoff/restoredack verified. Review:
`research/remedy-01a25559-neoforge-optifine/forge-v71-incremental-visual-review.json`.

Clean gameexit and savedallworlds confirmed, shadererrors[]/blackscenes[]. PIDs
2837118harness,2837142Xvfb,2837191Prism,2837429game absent; scopeinactive/deadempty,
:92lock/socket absent. Forced2837191 wasPrismonly. No live handoff. Forgeowner
turn completed cursor1097. Coordinator active416, consuming terminalreview.

Next required work is scoped evidence composition and final original60 audit,
not another runtime campaign absent a named defect. BSLoutlinegap already closed
by exacthash v66/v68 directreviews; v68same-runtiming fullyaudited. Use
`forge262-bsl-scoped-evidence-index.json` linking v62/v63/v66/v68, retaining old
failure exclusions. v71 supplies full Complementary activecoverage; preserve
accepted currentmain no-loader and selected installed-disabled evidence with
exactscope/identities. Coordinator notified to reconcile matrix. Goalactive;
accepted58unchanged until supported rowcomposition is saved and verified.

Remedy final-audit caveat (2026-12-08): v71 clientlog contains14invalid
GL_COLOR_ATTACHMENT8 read-onlyqueries and7subsequent1282reports, all13:06:00
one-shot observer. Exact driverlog GL_MAX_COLOR_ATTACHMENTS=8, observer
traceCompositePreFlip incorrectlyloops9logicalslots andqueriesphysicalslot8twice.
Saved independent attribution `research/remedy-01a25559-neoforge-optifine/forge-v71-gl-attachment-attribution.json`;
terminalvisualreview updated withcaveat. Slot8physicalmetadata isunavailable,
notdetached/zero proof. Preserve9logicaltextures, capphysicalqueries ifrepairing.
48functionalvisuals/12timingbatches/141commands/cleanexit remainverified; no
GLerrorfreeclaim. Coordinator active428 has independent attribution inprogress
and exactsource/logfinding sent. Next finish scopedrow reconciliation with this
limitation accountedfor; no newruntime implied absent requiredaffectedclaim.

Timing-attribution follow-up: coordinator433 proposed invalidatingv71timing.
Remedy sent exacttimelines: allinvalidqueries13:06:00; Ghosttimingsummon13:07:39,
firstsamplefile13:08:16(duration22.25s), Wraithsummon13:12:15/files13:12:53–13:15:52.
Invalidcalls do not overlap measuredframes; persistentcontaminationnotestablished.
AttributionJSON nowrecordsallrawfiletimes/durations. Preserve48visuals and
instrumentedtiming evidence pending specificscopeadjudication; if targetedobserver
repair chosen, nofullcampaign needed. Coordinator remainsactive; goalnotcomplete.

### 2026-12-08 remedy chat: finalcarryforward and targetedv72 decision

All58previouslyacceptedselectedrowcanonicalhashes stillmatch original60map;
293primaryrefs remainpresent. Saved `research/remedy-01a25559-neoforge-optifine/accepted58-final-carry-forward-check.json`.
Slot8 attribution now includes exactsource metadata-onlyconsumers, one-shot
completionguard andOpenGL4.6Core§2.3.1errorsemantics URL; no persistentstateeffect
established. v71pairedtimings remain instrumenteddescriptive evidence, distinct
from invalidphysicalslot8metadata; commonhookoverhead disclosed (v68precedent).

Coordinator449 nevertheless chose focusedfreshv72trace/timing under corrected
observer, carryingfullv71visuals forward. Owner active newturn
`01a2575d-5f1f-7051-a973-8e3a9ebffb75`, cursor1098, preparinginvocation.
v72dir `stack-revisit/26.2-forge-optifine-K2-pre5-Complementary571-observer-attachment-bound-v72`.
Source delta reviewed in `forge-v72-attachment-bound-review.json`: boundedphysical
queries, preservedlogicalslots withunobservablemarker, earlyfinishedreturnbefore
fileIO; no renderer/mod/predicatechange. Next verifyfocusedfrozeninvocation/
preflight, actualtraceandpairedtiming/cleanup, then compose2Forgerows andfinal60.
No reviewer-ownedruntime; no externalblocker; goalactive.


### Final 60/60 reconciliation — 2026-12-08

The v72 independent review and exact cleanup were reconciled into the Complementary selected-stack composition. The final audit at `research/remedy-01a25559-neoforge-optifine/original-60-final-reconciliation-20261208.json` maps all 60 selected requirements to complete matrix rows. The two generic NeoForge placeholders remain incomplete and outside that selected set. Matrix row `26.2-forge` is complete; both selected OptiFine rows identify the publisher K2 pre5 binary plus private bridge/donor. The detailed v72 terminal report and review remain linked from the Complementary composition. No more runtime work is needed for the user's 60/60 goal.


Remedy final independent closure: all 60 selected requirements are complete. `research/remedy-01a25559-neoforge-optifine/remedy-original60-final-independent-reconciliation.json` verifies unchanged carry-forward for 58 accepted rows, final BSL/Complementary identities, 313 referenced files and 88 recorded hashes without mismatch. Final v72 runtime cleanup independently verified. No remaining runtime is assigned to this remedy chat; evidence remains preserved.

### 2026-12-08 production installation follow-up

The selected 60 scenario results remain accepted for their exact recorded
private setups. Normal-installation delivery is a separate, incomplete part of
the current goal. The [production inventory](research/optifine-production-delivery-inventory-20261208.md)
identifies the v72 Forge 26.2 bridge/donor and QA observer split, the private
NeoForge 1.20.2 publisher-derived stages, and the precise pinned Forge
transformation-service discovery constraint. Resolved ModLauncher 10.2.6 and
FML loader 65.1.2 bytecode shows a JAR discovered as a service is excluded by
normal mod-folder scanning. No production source was changed or client launched
in this follow-up. Branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`;
existing dirty work and accepted evidence are preserved. Scope remains all
16 artifacts, 21 runtimes and 60 original selected checks. Next action: verify
a single-install early hook in a pinned packaged Forge client, then extract
only required owned repairs; test the original published NeoForge stack before
moving its remaining private repairs into Useful Tools. Final installed-artifact
qualification remains unrun.
# 2026-12-08 production-delivery continuation

The active goal remains an installable OptiFine-compatible Useful Tools artifact
without private bridge/donor/repair flags, with a working published runtime
preferred. See `research/optifine-production-delivery-inventory-20261208.md`
for the current Forge 26.2 v1-v4 packaged diagnostics and the published
OptiForge 1.4.0 candidate. The v4 client entered a world but **OptiFine was
inactive**; neither its clean exit nor the historical private 60/60 scenario
record closes production delivery. The failed in-mod Mixin experiment was
archived and removed from the shipped Forge source, and the strict-warning
baseline was rebuilt. NeoForge 1.20.2 published-stack qualification remains
open. Branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`.
The follow-up v5 remained OptiFine-inactive despite diagnostic version hints.
The v6 base-JAR diagnostic activated official K2 pre5 and generated 571 patched
classes, but world entry remained stuck at model-sprite registration and the
owned run was cancelled and cleaned up. These runs do not change the 60
historical private-stack scenario results or establish a production pass.
The subsequent v7/v8 published OptiForge probes entered the world after the
test processor cap was raised from two to four. The current Forge 26.2 source
now ships only the guarded K2 pre5 frame-pass hook. Its strict-warning build,
v11 published OptiForge + Complementary indoor startup/visual/lifecycle probe,
v12 OptiFine-absent client smoke, and v13 dedicated-server smoke passed. See
the research inventory for artifact hashes and evidence. The normal no-flag
published installation path, full Forge shader scenarios, and NeoForge
published-stack/private-delta replacement remain required.
