# Forge 26.2 BSL camera control — 2026-12-13

Two isolated direct-launch runs used Forge 65.1.2, published OptiForge 1.4.0,
official OptiFine K2 pre5, BSL 10.1.2, Java 25, Xvfb `:90` at 1280x720x24,
VirtualGL EGL0 and `ALSOFT_DRIVERS=null`. The copied QA world and accepted
`tp @s 3.5 200 1.5` camera move were the same. Each recorded active BSL,
one accepted teleport, a fresh camera image, no shader compile error and a
clean exit. The owned scopes were verified inactive/dead; X90 socket and lock
were removed after each run. The control harnesses derive from the v21 frozen
direct launcher and differ only in whether they stage the Useful Tools JAR and
in the narrow camera-move scenario. The exact harness SHA-256 values are
`6e1e0d4c9b3705fba0202e9be1529af534d0f3be6d9b724a4aec8c18d5d4d8bc`
without Useful Tools and
`241929b725ad7b1c85bb650fa4437fe5db516f0474a687e5f50e7bbe07041de1`
with it.

The [OptiForge-only report](forge262-optiforge140-bsl-no-usefultools-control-20261213/run-camera/report.json)
SHA-256 `7628b984bc0b025ac9a770fd8f8bb86a546742d626c696185caed9eb22319bba`
lists only the published OptiForge JAR. Its directly reviewed camera image
SHA-256 is `829d38e6f543d4b4d326bb5af7d16f088e723c307d2048039ccd174b21b9788e`;
the stone room is visible, with no Useful Tools fixtures because the mod was
absent. The client log contains no `GL_INVALID_OPERATION`, `OpenGL error` or
`CameraOffset` entry. Loading the copied world without Useful Tools also
reported recoverable missing mod blocks, so the rendered item/block set is not
identical to the installed-mod case.

The [Useful Tools report](forge262-optiforge140-bsl-usefultools-camera-control-20261213/run/report.json)
SHA-256 `96e6d46303b377cdd6b60893ccc23d36a9da4165cfcc54bb946226630ea0`
lists the mod JAR SHA-256
`0d2ca0d63f9f8eae7833ff2bb1ea019f81bcee6da0737a60a828d6b57b183485`
and the same OptiForge input. Its log records `GL_INVALID_OPERATION` during
`entityColor` and `renderStage` at world entry, before the camera move. The
`entityColor` stack goes through OptiForge `ShaderUniform4f.setValue` and
first-person item rendering; no `CameraOffset` mismatch occurred in this
camera-only scenario.

**Inference limited to this control:** the early shader uniform warnings
correlate with Useful Tools being present or with the mod content loaded from
the copied world. This does not yet distinguish the mod's item render path,
the guarded OptiFine plugin, or OptiForge's handling of that content. The
later BSL `CameraOffset` mismatch remains tied to the larger staged-surface
scenario and is not reproduced by the camera move alone. Retain both warnings
as open compatibility diagnostics; do not claim the published stack is
error-free or that the mod is proven causal.
