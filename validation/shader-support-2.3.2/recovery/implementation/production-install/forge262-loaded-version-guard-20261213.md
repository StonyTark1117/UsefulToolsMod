# Forge 26.2 loaded OptiFine version guard — 2026-12-13

The public official K2 pre1 and K2 pre4 archives did not load OptiFine's
`Shaders` class with the repository-pinned Forge 65.1.2 / published OptiForge
1.4.0 pairing, so neither could exercise the loaded unsupported-version
branch. The [K2 pre4 control](forge262-k2pre4-guard-control-20261213.md)
records its exact public archive and result. This separate experiment tests
the Useful Tools version gate with OptiFine actually loaded. It is a
**synthetic diagnostic**, not a public compatibility configuration or release
input.

The control copied the working official K2 pre5 archive, then changed only
the `Config.VERSION` constant from `OptiFine_26.2_HD_U_K2_pre5` to
`OptiFine_26.2_HD_U_K2_pre4` in its `srg/` and `notch/` `Config.class`
entries. Both strings have equal length. A ZIP entry comparison found 7,382
identical names and exactly those two changed entries. The official source
archive SHA-256 is
`db8ddfdc045742c53fcda95fee21ca5a4ca9fcbc370238a1f78c5e92a1cee5d2`;
the synthetic archive SHA-256 is
`4d26f10618135c359f0ddca7d759012020e1b953758b42281768058402c3cdd6`.
The synthetic file is retained only in the diagnostic template, never in the
mod or local release bundle.

Two isolated packaged-client controls used the same Useful Tools JAR
`4da73ecad3a09474ac87b2e038db90d2feca0ab48f06ae66c16773b7d232e6a6`,
Forge 65.1.2, published OptiForge 1.4.0, Java 25, Xvfb `:90` at
1280x720x24, VirtualGL EGL0, null OpenAL audio and shader-disabled world
entry. Both used `-Dmixin.debug.export=true` to retain the transformed class.
The OptiFine log banners and exported class inspection show:

| Input | Packaged-client report SHA-256 | Exported `Shaders.class` SHA-256 | Repair method |
| --- | --- | --- | --- |
| [Official K2 pre5](forge262-optiforge140-k2pre5-guard-export-20261213/report.json) | `6099bae41495ef050ca352fa305265ca01544cc0d756b326fc55ca7d80bc5334` | `f435bda53e968ac4467c3b6d1ec79e0917eff1c264e116afdb039a1461245785` | `public static void usefulToolsInvalidateActiveProgram()` present in [export](forge262-optiforge140-k2pre5-guard-export-20261213/exported-Shaders.class) |
| [Synthetic pre4 version constant](forge262-optiforge140-synthetic-version-guard-export-20261213/report.json) | `47d2d0960e447c77e3f3f49ae37d169dcdcb8f1f8a61405f6b1bebd8e19a48c4` | `1943517e5ead9bc540f914159e63af041b3ad4a6562556a7024b40f98d8c85dd` | Absent from [export](forge262-optiforge140-synthetic-version-guard-export-20261213/exported-Shaders.class) |

Both logs show Mixin mixing the `OptifineShadersProgramMarker` into the
loaded `net.optifine.shaders.Shaders` target. Both clients entered a world,
accepted a camera command, saved and exited cleanly. The version banner in
the synthetic run is `OptiFine_26.2_HD_U_K2_pre4`; the official control
reports K2 pre5. This differential validates that the packaged Useful Tools
plugin activates its method only for the expected loaded version. It does
not establish shader compatibility for any actual unsupported OptiFine
archive. The earlier BSL/Complementary production runs cover real K2 pre5
shader behavior.

Scopes `run-p1541753-i1569917.scope` and
`run-p1550673-i1570372.scope` are inactive/dead. Xvfb `:90` socket and
lock were absent after both runs. Only the dedicated null audio route was
used. The harness attached its QA state probe; no compatibility bridge,
donor archive or repair property was used by the release JAR.
