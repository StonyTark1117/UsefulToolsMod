# Experimental Oculus 1.20.2 NeoForge bridge

This directory builds a separate Java agent and bootstrap helper for experiments
with the **unchanged** Oculus 1.20.2 publisher JAR on Minecraft 1.20.2 and
NeoForge 20.2.93. It translates version-specific Forge namespaces, SRG member
names, access rules, and registry calls at runtime. It does not alter the Oculus
JAR. The original publisher targets Forge, and this bridge is not a publisher
release or a general Forge-to-NeoForge compatibility layer.

The bridge is **experimental**. It changes the Mixin refmap reader and selected
Minecraft access flags within the launched JVM, and it has not been qualified
against arbitrary mods, versions, game configurations, shader packs, or all
Oculus features. Do not describe it as a completed public compatibility promise.
The current task handoff and shader acceptance matrix record exactly what was
and was not tested.

## Prepare

Use a Java 17 JDK and provide these files explicitly:

- The publisher's `oculus-mc1.20.2-1.8.0.jar` (SHA-256
  `e566bf7783cd66b90fdb25f87f611b7eacb1f62e0b2a1fd122d07a294ce08327`).
- ForgeGradle's 1.20.2 `srg_to_official_1.20.2.tsrg` (SHA-256
  `a165bf17e26038540ae3925ce9e93d617796503c0ff47524345a2beda08bae55`).
- The ASM 9.6 core, tree, and commons JARs. Their hashes are checked by the
  preparation command.

Run `python3 scripts/zenkai1202-bridge/prepare.py --help` for the required input
paths. `--output` must name a new directory. The command checks all input hashes,
compiles with Java 17, and writes the bridge, generated mapping files, access
rules, and `preparation.json`. The latter contains JVM arguments to configure in
an isolated profile; it does not edit a launcher or start a client. Install the
original Oculus JAR and the exact compatible NeoForge Embeddium dependency in
that profile separately. Keep generated paths stable while using the profile.
The generated class list limits remapping to class names in that publisher JAR.
For direct class-definition transforms, the agent also checks that the class is
in the named Oculus module and that its backing JAR has the expected hash. The
separate Mixin bytecode-reader hook verifies its input against per-class hashes
from the publisher JAR. It rejects modified input for those classes; the reader
does not expose a source handle, and this byte check alone does not establish
the active game or loader version. The loader annotation rewrite is also conditioned on
the scanned Iris class and its containing archive matching the publisher bytes.
The Forge GUI refmap owner adjustment is restricted to the publisher's
`MixinForgeGui` class; unrelated mixin class names retain their original values.

When the named Minecraft and NeoForge classes are defined, the agent checks
their union-backed source JARs for the pinned Minecraft 1.20.2 and NeoForge
20.2.93 version metadata. This experimental guard targets the packaged runtime
tested here; it may reject other launch arrangements and does not run before
every earlier loader transformation.

The configuration must use the stated game and loader versions. The preparation
command checks its input JAR but cannot ensure a launcher actually loads that
same JAR or the correct loader. Verify those independently. Runtime and visual
validation must follow the repository's Xvfb, audio, resource, and cleanup rules.

The agent rejects class definition if one of its transformations throws. A
repeatable synthetic check of the scanner and registry failure paths is available
as `python3 tests/zenkai1202_failclosed_fixture.py PREPARED_DIR --java-home JDK`.
This check does not establish correct operation in a client or fully guard
against loading an unintended Oculus JAR, game, loader, or other mod.
