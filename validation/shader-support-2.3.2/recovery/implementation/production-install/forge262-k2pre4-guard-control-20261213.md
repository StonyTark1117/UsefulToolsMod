# Forge 26.2 official K2 pre4 guard control — 2026-12-13

The [official OptiFine downloads](https://www.optifine.net/downloads) list
`preview_OptiFine_26.2_HD_U_K2_pre4.jar`. The exact downloaded archive is
7,849,149 bytes, SHA-256
`3155323734f5268837f78e3251e0dd33d77880dac1441a94c6c3aad6c25bb033`.
The [OptiForge author page](https://www.curseforge.com/minecraft/mc-mods/optiforge-reforged)
lists K2 pre4 with Forge 65.1.5 as a world-loading configuration; this is
different from Useful Tools' pinned Forge 65.1.2 and the K2 pre5 production
configuration tested here. No repository pin was changed.

An isolated packaged-client control used Useful Tools JAR SHA-256
`4da73ecad3a09474ac87b2e038db90d2feca0ab48f06ae66c16773b7d232e6a6`,
published OptiForge 1.4.0 SHA-256
`2ed894bd8c67c7657f169f20cf94d849ff9d33e67bb8eead551ac70baea39141`,
official K2 pre4, Forge 65.1.2, Java 25, Xvfb `:90` at 1280x720x24,
VirtualGL EGL0 and `ALSOFT_DRIVERS=null`. Shader loading was disabled for
this guard control. The [report](forge262-optiforge140-k2pre4-guard-20261213/report.json)
SHA-256 is `2f5c5731032749e8beff92631391e0da0529e751437c479328b954c729167374`.
The client entered the disposable world, accepted its camera command,
produced a fresh visually inspected [room frame](forge262-optiforge140-k2pre4-guard-20261213/base-camera-move.png),
then saved and exited cleanly. Its debug log says Mixin skipped virtual target
`net.optifine.shaders.Shaders`. There is no OptiFine version banner or
`Applied OptiFine` / unsupported-version guard message. Thus the archive was
present but OptiFine did not load in this pinned pairing. The retained
[`optiforge/diagnose.txt`](forge262-optiforge140-k2pre4-guard-20261213/optiforge-diagnose.txt)
copied from the run's private game directory records the
preparation failure: `module reads: could not identify the game module
across 2 layers`. The launcher then continued without a generated OptiFine
pack. The run verifies
neither K2 pre4 compatibility nor Useful Tools' loaded unsupported-version
guard. The earlier official K2 pre1 control reached the same absent-target
branch. Both remain diagnostic, and the guard remains unverified.

The run scope `run-p1522071-i1519173.scope` is inactive/dead, and Xvfb
`:90` socket and lock are absent. Its null audio route touched no physical
device. The copied K2 pre4 input template is preserved under
`research/optiforge-publisher-v140/template-k2pre4`.
