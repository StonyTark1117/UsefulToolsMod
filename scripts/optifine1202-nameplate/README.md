# Experimental NeoForge 1.20.2 nameplate transformation

This utility reproduces one **private diagnostic** correction to a particular
OptiFine-derived loader used during shader research. It restores the native
NeoForge name-tag event and distance hook in one transformed `EntityRenderer`.
It is **not** an installer for the published OptifiNeoforge release, does not
assemble OptiFine, and does not establish public shader compatibility.

The input is the already-derived loader with SHA-256
`9d70447a4d03970fa7b02e8d485b9af3dda8f0f47dab2daf3270feb209b915b3`.
It is not supplied by this repository. The command refuses other input bytes;
it also checks ASM 9.6, the original class, both transformed classes, and the
archive entry diff. Run `python3 scripts/optifine1202-nameplate/prepare.py
--help` for inputs. Use a Java 17 JDK and a new output directory. The tool does
not modify its input, change a launcher, or start a client.

The known output JAR has SHA-256
`17cf47ab6ec3221d6268d013290eda37953d9c9affeec54a15e046c66455de9c`.
Its scoped NeoForge 20.2.93/Complementary nameplate tests, the native control,
and their limitations are in
`validation/dynamic-lighting-2.3.2/neoforge1202-private-stack-recovery-continuation.json`.
That evidence does not cover the full shader matrix, other OptiFine features,
or unchanged publisher artifacts. The complete input assembly and distribution
path remains unfinished.
