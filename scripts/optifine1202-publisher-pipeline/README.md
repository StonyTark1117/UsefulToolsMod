# NeoForge 1.20.2 publisher payload preparation experiment

This runs the preparation stages from the published OptifiNeoforge 2.0.0
loader: the publisher's OptiFine patch pipeline, SRG-to-official remapper,
member-restoration plan, and hierarchy plan. It packages those plans, donor
classes, and patched game classes into a diagnostic intermediate loader and
runtime archive, then applies the publisher's version-specific fixer to two
runtime classes and an experimental native API alias plan to both archives. It
then applies the diagnostic keep-runtime plan and relocates one native
bounding-box field reference, checking the before/after class hashes. A
version-specific GUI donor repair retains the publisher's inherited click
handler after verifying its dispatch and the native no-op override. Subsequent
diagnostic stages correct the native block-entity data key and multipart calls,
compose entity lifecycle methods from the exact pinned NeoForge client, and
restore native fluid sprite and tint integration in the rendering body. The
overlay stage composes its native dispatch from the pinned client; it
normalizes only parameter/local debug metadata to reproduce the previously
tested private class, with exact donor and output class hashes checked. A
guarded living-render event stage restores native pre/post event dispatch.
The outline stages restore the native outline program handling and the
OptiFine program after entity post-processing. The final outline intermediate
omits a private shader-name logging probe from the earlier experiment, so it
requires a fresh runtime check. Later stages compose the previously tested
entity and render-stage reflection, nameplate, tooltip, and sprite metadata
repairs into one private candidate. Qualification is specific to the recorded
runtime, mod artifact, shader pack, settings, and scenarios.
The macro stage preserves conditional directive processing while preventing
`#define` and `#undef` in inactive branches from changing the macro environment.
The exact I7 parser otherwise selects Complementary's inactive rain output
attachment even when GLSL compiles the native-rain branch. The stage checks
the parser's input/output hashes and changes only `MacroState.class`; it does
not modify shader packs. CPU fixtures and the complete preparation reproduction
are recorded under
`validation/shader-support-2.3.2/recovery/implementation/research/remedy-01a25559-neoforge-optifine/`.
Offline reproduction alone does not establish shader acceptance. The current
final runtime `7cc48339` and loader `d6bced28`, paired with mod `20395f0b`, have
fresh integrated runtime evidence: Complementary Reimagined 5.9.3 is qualified
with `IMPROVED_RAIN_DEFINE=0`; BSL 10.1.2 is qualified with default pack settings,
including its matched indoor timing comparison. See
`complementary-final-acceptance-v4.json` and `bsl-final-acceptance-v4.json`
in that evidence directory. These are private derived artifacts, not unchanged
publisher binaries.

The pipeline checks the exact input hashes for Minecraft 1.20.2, the user's
OptiFine I7 pre1, NeoForge 20.2.93 donors and mappings, the publisher loader,
and ASM 9.10.1. Inputs are supplied by path and are not distributed here.

**This pipeline is not an installer.** Intermediate stage archives remain
diagnostic artifacts. The final candidate's qualification is limited to the
exact configurations and evidence above; it does not establish general mod
compatibility or qualify other Minecraft versions, loaders, or shader packs.

Run `python3 scripts/optifine1202-publisher-pipeline/prepare.py --help` for
required paths. Use a Java 17 JDK, a new output directory on persistent
storage, and a bounded preparation process group. For example, on a suitable
Linux host, invoke the command under `systemd-run --user --scope -p MemoryMax=4G
-p TasksMax=128` with a finite timeout, after checking host headroom. The tool
limits each publisher stage to 180 seconds and each Java heap to 2 GiB. It does
not launch a game, edit an existing profile, modify inputs, or download files.

The generated `preparation.json` records inputs, commands, output hashes, and
donor class hashes; the four logs retain publisher output. A run on the
recorded inputs reproduced the two plans and 77 donors byte for byte. Its
intermediate loader and runtime archive have the same 556 and 2,522 entry
names and contents as the earlier experimental assembly, though ZIP ordering
and whole-archive hashes differ. The publisher-fixed runtime likewise matches
the earlier fixed archive entry for entry. The two alias-stage archives also
match their earlier private counterparts entry for entry. Type aliases alone
do not restore all native NeoForge semantics. The keep-runtime and field
relocation outputs likewise match the earlier diagnostic archives by content;
retaining game classes can bypass OptiFine behavior and still needs validation.
The GUI-stage archive also matches the earlier diagnostic archive by content.
The block-entity, multipart, lifecycle, and fluid stages match their respective
prior private archives by content, as does the overlay stage. These
transformations and the matching living-event stage do not establish general
persistence, lifecycle, custom-fluid, overlay, or mod compatibility.
The current task handoff records the comparison and its limitations.
