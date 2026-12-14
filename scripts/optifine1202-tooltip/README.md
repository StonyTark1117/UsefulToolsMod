# Private NeoForge 1.20.2 tooltip experiment

This reproduces the two private, derived artifacts used in the scoped tooltip
experiment recorded in the current lighting handoff. It is not a public
OptiFine installer and does not establish compatibility of the publisher's
unmodified release or completion of the shader acceptance matrix.

`prepare.py` requires the exact previously derived nameplate loader and
OptiFine artifacts, ASM 9.6 and ASM Tree 9.6, a Java 17 JDK, and a new output
directory. It checks input and intermediate class hashes, compiles the three
targeted transformations, and checks that each resulting archive differs from
its input only in the intended class. Supply paths with `--loader`,
`--optifine`, `--asm`, `--asm-tree`, `--java-home`, and `--output-dir`.
The generated preparation record includes the input and output hashes.

The transformations route tooltip events to the pinned NeoForge API, invoke
its cancellation interface, and select the exact tooltip-background overload.
The recorded isolated run exercised event delivery, modified text and color,
cancellation, and restoration with Complementary Reimagined 5.9.3 active.
The scope of that evidence is limited to those behaviors and those exact
artifacts; the remaining publisher integration and lighting scenarios are open.
