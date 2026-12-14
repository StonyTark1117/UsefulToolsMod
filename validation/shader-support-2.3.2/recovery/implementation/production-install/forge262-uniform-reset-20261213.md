# Forge 26.2 OptiFine uniform handoff — 2026-12-13

The published OptiForge 1.4.0 + official OptiFine K2 pre5 renderer uses
`ShaderUniforms.setProgram(int)` and optional `CustomUniforms.setProgram(int)`
when selecting an OptiFine program. The existing Useful Tools native-program
repair invalidated OptiFine's active-program fields when Minecraft bound a
native program, but retained the previous uniform program. Direct comparison
of the same BSL camera move showed early `entityColor`/`renderStage` GL errors
with the release mod JAR and none with the OptiForge-only control. A temporary
mod JAR with only its OptiFine Mixin registration removed also had no early GL
error. Those diagnostic controls are in the sibling `...camera-control...`,
`...no-usefultools-control...` and `...plugin-control...` directories; the
temporary diagnostic JAR is not in the release.

`Forge262OptifineFramePassPlugin` now resets the built-in and optional custom
uniform registries to program zero at the same native bind boundary. Its
version guard and exact expected field shapes remain. This changes only the
Forge 26.2 client repair for OptiFine K2 pre5; an absent OptiFine client and
dedicated server do not load the transform. The strict-warning target build
and catalog audit passed; [build log](forge262-uniform-reset-build-20261213.log)
SHA-256 `f69a468d2ba0bade4474f8a7869b698b4d60549cc8fdbafd567a647007082dd5`.
The rebuilt mod JAR SHA-256 is
`4da73ecad3a09474ac87b2e038db90d2feca0ab48f06ae66c16773b7d232e6a6`.

Fresh direct-launch packaged-client runs used pinned Forge 65.1.2, Java 25,
published OptiForge 1.4.0, official OptiFine K2 pre5, no external bridge,
donor or repair property, Xvfb `:90` at 1280x720x24, VirtualGL EGL0 and
null OpenAL audio. All scopes, owned clients and X90 sockets/locks were
verified stopped after each run.

| Pack and scenario | Result | Report SHA-256 |
| --- | --- | --- |
| [BSL 10.1.2 camera](forge262-optiforge140-bsl-uniform-reset-camera-20261213/report.json) | Active shader, accepted camera move, visible room and Wraith, clean exit; no GL warning | `ed80ce5b34e41c5e0ea4ea58666d7603b5db6672a679508006c10c76a7bee03c` |
| [BSL 10.1.2 surfaces](forge262-optiforge140-bsl-surfaces-uniform-reset-20261213/report.json) | 73/73 commands, seven fresh captures, clean exit; no shader compile or backend errors, black scene or `CameraOffset` mismatch | `7c2e8d04e8e642f4f9d2317f03c710d027fa5ef29bd23381c8f6666a9695a800` |
| [Complementary r5.7.1 surfaces](forge262-optiforge140-complementary-surfaces-uniform-reset-v2-20261213/report.json) | 73/73 commands, seven fresh captures, clean exit; no shader compile or backend errors or black scene | `5d4eb9be05b2fb0e90e820e2d753865af6b5e3c57a25d24b205ea6c2010f7e10` |
| [BSL native toggle](forge262-optiforge140-bsl-uniform-reset-toggle-20261213/report.json) | Ghost and Wraith on/off/on, 26/26 commands, clean exit, no backend errors | `fb157ed5ef58ee091d515a0541664c6033764b4641cfdde1d38202ecd062b17a` |
| [Complementary native toggle](forge262-optiforge140-complementary-uniform-reset-toggle-20261213/report.json) | Ghost and Wraith on/off/on, 26/26 commands, clean exit, no backend errors | `94a6d8784034749f8e471abed4e8f2fb7b3186991131a2417f5f60a91b7a667b` |
| [BSL entity states](forge262-optiforge140-bsl-uniform-reset-states-20261213/report.json) | Ghost/Wraith movement, damage, invisibility, spectator and outlines plus vanilla sheep outline; 62/62 commands, clean exit, no backend errors | `dc1aa14e78be261439af3d87d815b9984a98bb02b68be3d144671858e8be5016` |
| [Complementary entity states](forge262-optiforge140-complementary-uniform-reset-states-20261213/report.json) | Same state and vanilla sheep controls; 62/62 commands, clean exit, no backend errors | `fd715dfc3a2b5f62993988f7ddb4dd2ce25b92eb0c550d57564a74ea88811cda` |
| [BSL full scenes](forge262-optiforge140-bsl-uniform-reset-full-scenes-20261213/report.json) | Ghost/Wraith day, night, rain, dark and bright backdrops, indoor; 44/44 commands, 12 scene originals reviewed, clean exit, no backend errors | `f91d06462fbdf08aae5455b0829e8ecc9e574ecac5ebc3d99ede8b3605438a68` |
| [Complementary full scenes](forge262-optiforge140-complementary-uniform-reset-full-scenes-20261213/report.json) | Same scenes; 44/44 commands, 12 scene originals reviewed, clean exit, no backend errors | `b776946cc0147bb366b7ff85250489cf767ca19d562de65099760ca90caa5e36` |

Direct visual inspection of the seven originals in each fresh surface run
confirmed that the night unlit/lit and day block fixtures remain visible;
charge and Infuser lights change as commanded; worn armor, sword, inventory
previews, projectiles and Infuser GUI remain readable. The six principal
on/off/restored entity images per pack were also reviewed: Ghost/Wraith remain
visible on restoration. Complementary's shader-off Wraith uses the existing
sparser normal torso texture, as documented for the older artifact. Still
images do not establish glint animation or frame-time behavior.
All 21 principal state images per pack were directly inspected. Both entities
remain visible in normal states, disappear when invisible, show an outline
around their interior when glowing, and retain the expected faint spectator
appearance against dark and bright backdrops. The vanilla sheep has its normal
interior before glowing and a distinct outline with the pack active and
disabled. Native damage checks and movement commands are accepted; a still
frame does not by itself establish flash duration or movement speed.
The full-scene originals were also directly inspected: Ghost and Wraith are
visible in day, night, rain, dark and bright backdrop, and indoor scenes with
both packs active. Rain streaks and the indoor room are visible. The two
full-scene runs had no shader compile errors, backend diagnostics or black
entity scenes; both accepted all 44 native commands and saved/quit cleanly.

The [OptiFine-absent client smoke](forge262-uniform-reset-optifine-absent-client-20261213/26.2-forge.json)
opened config, joined a disposable world, showed a visible world frame and
exited cleanly. The [dedicated-server smoke](forge262-uniform-reset-optifine-absent-server-20261213/26.2-forge.json)
reached ready, saved and stopped cleanly, with port 25565 and owned PIDs free.
Both used the pinned target and no OptiFine. The first Complementary surface
attempt used a nonexistent pack path and failed before client launch; the
corrected v2 run above is the valid result.

The local [release manifest](/home/braydon/Useful-Tools/release/2.3.1/artifacts.json)
SHA-256 `8acc7150238b3fe453b37e29ce53d4e781a4f02202932f1ea947af381c80aa6d`
contains this exact Forge binary. The assembler and release audit again passed
for 16 binaries and 16 source JARs. The previous local bundle is preserved at
`release/2.3.1-before-uniform-reset-20261213`. No publication occurred.
The loaded unsupported-version guard passed a
[synthetic differential packaged-client control](forge262-loaded-version-guard-20261213.md):
OptiFine loaded in both runs, and the exported repair method was present for
official K2 pre5 but absent after changing only its `Config.VERSION` constant.
Actual public unsupported-version shader compatibility remains untested.
An [official K2 pre1 control](forge262-optiforge140-k2pre1-guard-20261213/report.json)
with shaders disabled reached a world and exited cleanly, but its log says the
`net.optifine.shaders.Shaders` target was absent. It therefore exercised the
OptiFine-absent branch, not a loaded unsupported-version branch. Do not count
it as K2 pre1 shader compatibility.
An [official K2 pre4 control](forge262-k2pre4-guard-control-20261213.md)
with the same pinned runtime likewise entered a world but did not load
OptiFine's `Shaders` target. Its exact archive, setup, report and cleanup
are recorded there. It also does not exercise the loaded unsupported-version
guard; the OptiForge publisher's K2 pre4 example uses Forge 65.1.5, not the
repository-pinned 65.1.2.
