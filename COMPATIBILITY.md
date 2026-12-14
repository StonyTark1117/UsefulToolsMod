# Compatibility and migration

## Target matrix

| Minecraft | Java | Forge | Fabric | NeoForge | Quilt |
|---|---:|:---:|:---:|:---:|:---:|
| 1.7.10 | 8 | yes | - | - | - |
| 1.20.1 | 17 | yes | yes | yes | Fabric jar passes on Quilt 0.30.0 |
| 1.20.2 | 17 | yes | yes | yes | Fabric jar passes on Quilt 0.30.0 |
| 1.21.1 | 21 | yes | yes | yes | Fabric jar passes on Quilt 0.30.0 |
| 26.1.2 | 25 | yes | yes | yes | Fabric jar passes on Quilt 0.30.0 |
| 26.2 | 25 | yes | yes | yes | Fabric jar passes on Quilt 0.30.0 |

The 1.20.1 NeoForge line uses NeoForge's transitional `net.neoforged:forge`
artifact and Forge-compatible API namespace. It remains a distinct
NeoForge-built artifact. Its build uses ModDevGradle's legacy-Forge adapter;
the older NeoGradle UserDev adapter misapplies the transitional artifact's
coremods in a named development runtime.

## Stable data

- Namespace: `usefultoolsmod`
- Current logical release: `2.3.2`
- Canonical catalog: 638 direct item definitions, 23 block items/blocks, four entities, 87 tool materials, 45 armor materials, 688 recipe definitions, 854 advancements, and 126 config descriptors.
- Renamed config keys migrate from `pointedDripstoneEnabled` and `pointedDripstoneEffects` to `dripstoneEnabled` and `dripstoneEffects` where the persistence format supports aliases.
- Existing registry IDs are retained and documented in [CLASSIC_MIGRATION.md](CLASSIC_MIGRATION.md); prefix-free variants are explicitly remapped. An independently captured published-v1.6 world passes the migration gate with zero missing mappings.

## Minecraft 1.7.10 substitutions

The classic adapter retains the original v1.6 registrations and adds the complete lowercase 2.3.1 catalog. Its generated recipes use documented version-native ingredients rather than requiring content mods or backporting unrelated vanilla systems. The authoritative mapping is [`catalog/classic_1_7_substitutions.json`](catalog/classic_1_7_substitutions.json). Examples include quartz for amethyst, stone/cobblestone for post-1.7 stone families, iron for copper, leather for rabbit hide and phantom membrane, End-themed pearls for chorus/shulker/echo materials, and the original Useful Tools iron nugget for modern iron-nugget recipes. Modern blasting recipes share their equivalent 1.7 furnace recipe.

RetroFuturaGradle `1.4.0` was requested in the original plan but has no published plugin marker in the upstream repository. The classic build therefore pins the final available 1.x release, `1.4.9`, with Gradle 8.8; Gradle runs on Java 21 and the Minecraft/mod toolchain remains Java 8.

## OptiFine installation decision (December 8, 2026)

The supported user experience is normal installation of Useful Tools and a
compatible published OptiFine/loader combination. Users must not need private
Java agents, donor archives, manually rewritten dependency JARs, or diagnostic
JVM flags. Useful Tools remains usable without OptiFine.

Prefer a compatible published runtime that works without a private bridge.
Where a runtime fix is demonstrably indispensable, ship the owned compatibility
implementation inside the target's Useful Tools artifact, enabled automatically
only on the physical client with the supported OptiFine version and bytecode/API
shape. Presence alone is insufficient. Do not apply speculative transformations
to unknown versions; preserve normal non-OptiFine behavior and identify an
unsupported combination clearly. Shader toggles must continue to work.

Do not bundle the diagnostic bridge wholesale. Its timing observers, capture
hooks and trace files stay in validation tooling. Extract necessary runtime
fixes into the target's supported early loading/transform mechanism; ordinary
late mod initialization cannot be assumed to replace a premain transformer.
Do not ship copied donor Minecraft/OptiFine classes as a shortcut. Use owned
patch code against installed dependencies with documented provenance, or a
compatible published integration. A separate shader loader required by the
platform is distinct from an undocumented private testing dependency.

An unavailable or failing public OptiFine loader does not by itself hold back
the Useful Tools JAR for that Minecraft/loader target. Once the target's normal
build, packaged artifact, OptiFine-absent client, server, and other applicable
release checks pass, it may ship with **public OptiFine compatibility untested**
for that exact combination. Record the published versions checked, the failing
layer and evidence, and recheck when a compatible loader is released. Do not
describe private-derived tests as public compatibility, and do not advertise
the untested pairing as supported. This release disposition does not waive
checks for a working published stack or change the historical shader matrix.

**Current public OptiFine qualification: partial.** The 60 selected validation
checks passed their recorded setups, but this does not prove normal
installation on every target. The local release bundle passes package audit;
the two exact untested public pairings below are permitted to ship with that
status:
the [target-by-target OptiFine delivery record](validation/shader-support-2.3.2/recovery/implementation/production-install/optifine-release-disposition-20261213.md)
separates direct public-stack evidence from private setup results and the
two exact targets allowed to release with public compatibility untested.

- Forge 26.2 K2 pre5 historical acceptance used an external `-javaagent`
  bridge plus a donor archive. The guarded in-mod repair now covers its
  frame-pass, shader-menu, outline and native program-cache fixes. The native
  bind repair also resets OptiFine's uniform registries; matched diagnostics
  removed the earlier `entityColor`/`renderStage` GL warnings. A packaged
  Useful Tools JAR passed no-hint published OptiForge 1.4.0 + OptiFine K2 pre5
  BSL and Complementary shader toggles, outline controls and six lighting
  scenes without that bridge, donor or repair properties. Fresh runs of the
  rebuilt artifact passed Ghost/Wraith on/off/on toggles and seven surface
  captures per pack, with 73/73 surface commands, 26/26 toggle commands, clean
  exits and no shader backend errors. Fresh entity-state and outline runs also
  passed 62/62 commands per pack, including vanilla sheep glowing controls.
  Fresh full-scene sweeps then passed 44/44 commands per pack for Ghost and
  Wraith across day, night, rain, dark and bright backdrops, and indoor scenes;
  all twelve originals per pack were visually reviewed with no shader compile
  or backend errors.
  OptiFine-absent client/server smokes passed. A synthetic packaged-client
  differential showed that the loaded version guard adds its repair method
  for official K2 pre5 and skips it when only the loaded version constant
  differs. Actual public unsupported-version shader behavior is untested.
  The older bridge captures remain historical evidence only.
- NeoForge 1.20.2 packages optional outline, I7 pre1 macro-parser, native
  Reflector entity, render-stage and tooltip repairs, and the guarded
  `SpriteContents` constructor repair. The sprite repair has a strict build,
  exact private-candidate byte comparison, and absent-client/server controls;
  it has not passed a normal OptiFine-present install. The Reflector repair has
  a strict build, absent-client/server smokes, and packaged diagnostics that
  observed restored stage callbacks and tooltip text, color, cancellation and
  restoration. The accepted I7-derived runtime and loader still contain other
  private changes. Original published OptifiNeoforge 2.0.0 plus OptiFine I7
  pre1 fails during early service scanning at the pinned SecureJarHandler
  constructor; its published JAR also lacks the generated payload used by the
  private derived loader. A fresh single-artifact additional-class-locator
  probe reached Useful Tools' early service but could not intercept that
  module-layer class; the same constructor failure remained. Public-runtime
  installation remains unqualified. The maintained Useful Tools JAR contains
  no nested loader, OptiFine, donor, or dependency JAR; see the dated package
  audit in the recovery evidence.
- Forge 26.1.2's earlier OptiFine K1 pre2 shader checks used a private
  admission bridge and donor renderer. A fresh
  [publisher probe](validation/shader-support-2.3.2/recovery/implementation/production-install/forge2612-published-optiforge-probes-20261213.md)
  on pinned Forge 64.0.8 reached a world with OptiForge 1.4.0 but did not
  load OptiFine. The publisher-listed OptiForge 1.0.2 archive failed
  SecureJar creation with an invalid ZIP entry size before world entry.
  The author's documented K1 pre2 world-loading example uses Forge 64.1.5,
  a different runtime. Public OptiFine compatibility on the maintained pin
  remains untested; these exact probes do not establish general
  incompatibility. The older pinned active-pack composition supplied a
  private admission harness and `-Doptiforge.*` discovery properties, so its
  published loader binary alone does not qualify a no-hint installation.
  An otherwise qualified JAR may release with public OptiFine untested.
- Several older Forge targets already contain optional outline integrations.
  Their accepted evidence remains valid for its stated configuration; this
  decision does not require adding hooks to unaffected targets.

The checked published OptiFine pairings have a recorded delivery disposition.
Recheck Forge 26.1.2 and NeoForge 1.20.2 when a compatible public loader is
released; until then their public OptiFine status is untested under the release
rule above. The Forge 26.2 published stack passed the scoped behavior in the
dated production evidence. Other private shader backends in the historical
matrix retain their recorded setup identities and are not public-install claims.

The December 13 [publisher file list](https://www.curseforge.com/minecraft/mc-mods/optifineoforge/files/all)
still shows 2.0.0 as the 1.20.2 NeoForge release; later versions on that list
target different Minecraft versions. This search does not prove that no other
compatible implementation exists. An [official K2 pre4 diagnostic](validation/shader-support-2.3.2/recovery/implementation/production-install/forge262-k2pre4-guard-control-20261213.md)
on pinned Forge 65.1.2 reached a world without loading OptiFine's `Shaders`
target. The [synthetic loaded-version differential](validation/shader-support-2.3.2/recovery/implementation/production-install/forge262-loaded-version-guard-20261213.md)
checks the plugin gate without treating an altered archive as a public
compatibility result.

On December 13, the complete 16-target build matrix and catalog audit passed.
The local release assembler and release audit produced 16 binary and 16 source
JARs in `release/2.3.1`; the previous local bundle is preserved separately.
This verifies packaging, not publication or OptiFine-present compatibility for
the untested public pairing.

## Optional integrations

On modern targets, Ghost and Wraith retain their original emissive translucent
render path when no shader pack is active. With an Iris-compatible shader pack
active, they use Minecraft's lit entity render path with a modest minimum block
light level. Their textures contain only opaque and transparent pixels, so this
avoids the washed-out emissive pass while keeping faces readable at night. The
shader integration is optional and has no hard Iris dependency. The 1.20.x and
1.21.1 Fabric renderers and the classic target already use their normal entity
render paths; they were not changed for this fix. Shader pack appearance still
depends on each pack's lighting and bloom settings. See
[the Ghost/Wraith visual validation](validation/ghost-shader-qa/README.md).

JEI, WTHIT/Jade, REI, JER, Magnetization, and Mod Menu are declared or compiled only on lines where compatible upstream APIs exist. Their absence must not prevent the base mod from loading. Mod Menu is only a route to Fabric's built-in config screen; it is not required for configuration persistence.

WTHIT is optional. On supported targets it reports both Ghost and Wraith combat
contracts; Wraith entries include live Ectoplasm Lantern suppression and whether the
player's held weapon satisfies the ectoplasm-infusion damage requirement. No
WTHIT API is packaged on 26.2 Forge because upstream does not publish that
loader/version combination.

Create: Ore Excavation support is data-driven on 1.20.1 Fabric and 1.21.1
NeoForge. The 1.20.1 Forge integration is expected to work in a packaged
runtime, but cannot be certified by the Forge development harness because
Create's mixin/refmap translation is blocked by Forge's dev-environment
limitation (`m_21211_` versus `getUseItem`). The integration remains harmlessly
data-only and no Create or Ore Excavation dependency is required to load Useful
Tools.

NeoForge 1.20.1 has no compatible REI runtime: REI 12 publishes a Forge jar
whose Architectury mixins target fields absent from NeoForge 47.1. Useful Tools
therefore keeps the REI and Architectury APIs compile-only on that one line and
offers no incompatible runtime opt-in. Jade 11.13.3 is the supported overlay
profile.

Useful Tools itself has no Architectury runtime dependency. Minecraft 1.21.1
uses three independent native projects; the 1.20.x Forge/NeoForge source sets
retain compile-only Architectury solely because their optional REI APIs expose
Architectury types. Base runtime profiles and packaged metadata exclude it.

## Release status

### Upcoming 2.3.2 lighting

The base mod gives placed Hardened Glowstone normal block light at level 15.
Install the optional **Useful Tools Lighting** companion in the client's `mods`
folder for held, worn, and extended visual lighting. Choose the jar matching
both Minecraft and the loader; keep Useful Tools installed as well. The
companion supplies its own lighting backend and does not require LambDynamicLights
or a shader loader. It does not need to be installed on a dedicated server.

| Source | Activation | Level | Visual radius |
|---|---|---:|---:|
| Ectoplasm Lantern and legacy Soul Lantern | Either available hand | 12 | 12 blocks |
| Hardened Glowstone block, material, and five tools | Either available hand | 15 | 30 blocks |
| Any Hardened Glowstone armor piece | Held or worn in its armor slot | 15 | 30 blocks |
| Placed Hardened Glowstone | Always | 15 | 30 blocks with the companion |
| Ordinary Glowstone reference | Held | 15 | 15 blocks |

Minecraft 1.7.10 has one native hand. Every target checks all of its native
armor slots. Equipment on visible players and living mobs uses its strongest
source; hands and armor do not add their brightness together. Visual light falls
off linearly and remains active underwater. Switching equipment, moving,
removing blocks, unloading chunks, leaving a world, and changing dimensions
update or clear the client field. Lantern and Infuser world lighting remains
unchanged. Spectral crystals, ectoplasm equipment, and idle Infuser items gain
no new emission.

The companion changes renderer light samples and schedules affected render
sections. It does not write server light, saved light arrays, or spawning rules.
The placed block's ordinary level-15 world light still has Minecraft's normal
gameplay effects. Its additional reach is visual.

Optional LambDynamicLights integration uses its documented registration API.
When both companions are present, Useful Tools Lighting owns these mod sources
and registers zero emission with LambDynamicLights to avoid duplicate handling.
The build pins are API 4.4.0 for Fabric 1.20.1, legacy API 2.3.3 for Fabric
1.20.2, API 4.8.0 for Fabric/NeoForge 1.21.1, API 4.11.2 for Fabric/NeoForge
26.1.2, and API 4.12.4 for Fabric/NeoForge 26.2. Runtime verification is recorded
separately from compilation in the
[lighting coverage record](validation/dynamic-lighting-2.3.2/coverage.json).
Fabric-on-Quilt companion checks pass on all five maintained Fabric versions
with Quilt Loader 0.31.0-beta.4, including native equipment, world-light
invariants, disconnect, and clean shutdown. Exact artifacts are recorded in
the coverage record.

Actual renderer-cache checks also pass with Embeddium 0.3.31 on Forge
1.20.1 and [Embeddium 0.2.10 on Forge 1.20.2](https://modrinth.com/mod/embeddium/version/0.2.10%2Bmc1.20.2).
The shader stacks below exercise their applicable Sodium/Embeddium/Beddium
cache paths as well. Repaired private Sodium Forge ports now pass native cache
acceptance on 26.1.2 and 26.2. The earlier startup failures remain recorded.
These private experimental ports are not public installation recommendations.
Classic uses native Forge transformer hooks. On Forge 10.13.4.1614,
Beddium 1.2.5-j8 with FalsePatternLib 1.12.2 and UniMixins 0.3.1 passes
22 native cache cases, ten advanced lighting checks, all 18 held/worn
capture scenes, and fixed-camera source movement/removal without a manual
renderer reload. The fresh [native Beddium review](validation/dynamic-lighting-2.3.2/packaged/beddium-native-cache-dirty-scenes-1.7.10-forge-durable-v2/native-beddium-visual-review.json)
records artifact equality, distance comparisons, isolation, and clean exit.
This baseline profile uses no shader pack; the classic OptiFine shader checks
use separate configurations. These results certify the recorded backend versions.

Hardened Glowstone block, item, tool, and armor textures include LabPBR 1.3
emission maps. Use a shader profile that reads LabPBR material textures. The
verified Fabric 1.21.1 profiles use Iris 1.8.8, Sodium 0.6.13, and
LambDynamicLights 4.8.11 with these matched settings:

| Shader pack | Material and comparison settings |
|---|---|
| BSL 8.4.02.2 / 10.1.2 / 10.1.5 | Advanced Materials on; Material Format 1 (LabPBR); Exposure 0.00; Auto Exposure off; Bloom Strength 1.00 |
| Complementary Reimagined 5.9.3 | Resource Pack Mode 3 (LabPBR); Exposure 1.00; Bloom Strength 0.12; Custom Emission Intensity 100 |

These settings stay constant between ordinary and Hardened Glowstone. The
following exact stacks have reviewed BSL and Complementary captures: placed
blocks at 10, 15, 20, and 29 blocks, every held source, each armor slot worn
individually, and shader toggling. Hardened Glowstone illuminates more of the
corridor; tool shapes, armor silhouettes, and the simple block texture remain
recognizable. Measurements combine shader emission and companion illumination;
they do not isolate material emission or measure physical radiance.

Separate BSL and Complementary material controls pass on all three 1.20.1
loaders, all three 1.20.2 loaders, all three 1.21.1 loaders, all three 26.1.2 loaders,
and all three 26.2 loaders. The 1.7.10 Forge BSL and Complementary controls also
pass with OptiFine E7 and the isolated software renderer.
The Forge 26.x results use the private renderer ports disclosed
below. In these controls,
the companion's renderer light boosts are bypassed after full native acceptance,
LambDynamicLights is absent, and only emission alpha is changed in the control
artifact. All original diffuse images and specular RGB channels remain identical.
Both profiles brighten the block face and every requested held and individually
worn Hardened Glowstone source. The remaining target comparisons are underway;
their status and reviewed images are recorded in the
[material emission certification record](validation/dynamic-lighting-2.3.2/material-emission-certification.json).

On Forge 1.21.1, the companion bridges the two texture trackers in published
Oculus 1.8.8 so its PBR lookup receives registered textures. Both current-artifact
shader profiles and both separate emission-map comparisons pass with the
original Oculus and Beddium jars and the current companion.

| Target | Verified shader backend | BSL version |
|---|---|---|
| 1.7.10 Forge | OptiFine E7 | 8.4.02.2 |
| 1.20.1 Forge | OptiFine I6 | 10.1.2 |
| 1.20.1 Fabric | Iris 1.7.6 + Sodium 0.5.13 | 10.1.2 |
| 1.20.1 NeoForge | Oculus 1.8.0 + Embeddium 0.3.31 | 10.1.2 |
| 1.20.2 Forge | OptiFine I7 pre1 | 10.1.2 |
| 1.20.2 Fabric | Iris 1.6.14 + Sodium 0.5.5 | 10.1.2 |
| 1.20.2 NeoForge | **Private experimental** Oculus 1.8.0 NeoForge QA2 + Embeddium 0.2.10 with native renderer-bounds repair | 10.1.2 |
| 1.21.1 Forge | Oculus 1.8.8 + Beddium 1.0.11 | 10.1.2 |
| 1.21.1 Fabric | Iris 1.8.8 + Sodium 0.6.13 | 10.1.2 |
| 1.21.1 NeoForge | Iris 1.8.14 beta1 + Sodium 0.8.13 | 10.1.2 |
| 26.1.2 Fabric | Iris 1.11.4 + Sodium 0.9.2 on pinned Loader 0.19.2; optional LambDynamicLights 4.11.0 | 10.1.5 |
| 26.2 Fabric | Iris 1.11.4 + Sodium 0.9.2 | 10.1.5 |
| 26.1.2 / 26.2 NeoForge | Iris 1.11.4 + Sodium 0.9.2, matching Minecraft version | 10.1.5 |
| 26.1.2 Forge | **Private experimental** native Iris/Sodium port; both profiles reviewed | 10.1.5 |
| 26.2 Forge | **Private experimental** native Iris/Sodium port; both profiles reviewed | 10.1.5 |

All reviewed Complementary runs use Reimagined 5.9.3; 26.2 uses its recorded
Minecraft 26.2 pack variant. NeoForge 1.20.2's private backend is a test result,
not a claim that the public Forge Oculus jar supports that target. OptiFine
1.20.x profiles retain startup OpenGL and shader-option warnings; their shader
programs load and the requested captures/toggle checks complete. Exact artifacts,
settings, acknowledged equipment, image hashes, visual reviews, and warnings are
recorded in the [shader certification record](validation/dynamic-lighting-2.3.2/shader-certification.json).

Forge 26.1.2's tested OptiFine K1 pre2 fails at `GlStateManager.init`; a full
prepatched experiment fails module resolution, and a bounded bridge experiment
fails native Options/Config initialization. Forge 26.2's OptiFine K2 pre1 fails
at `Identifier(String)`. The community Oculus 26.2 beta lacks terrain/entity
gbuffers, shadows, and LabPBR support; BSL fails native compilation and
Complementary rejects an unsupported uniform. Later private native Iris/Sodium
repairs preserve Forge's actual frustum and weather APIs and supply native pack
metadata. Both ports pass native lighting/cache acceptance. BSL
and Complementary on both Forge versions also complete the distance, equipment,
and shader-toggle checks with reviewed captures and exact native resource formats.
The remaining isolated material comparisons are underway.
The companion's held/worn and
30-block lighting passes on both Forge targets.
Retained attempts and native diagnostics are in the
[unavailable-profile record](validation/dynamic-lighting-2.3.2/unavailable-shader-profiles.json).

All 16 native adapters have passed equipment, movement, water, block placement
and removal, dimension, disconnect, saved-world reopening, server-light-array,
and spawn-eligibility checks in isolated Xvfb. Real two-client loopback sessions
also pass on all 16 targets: 21 stages on 1.7.10 Forge and 34 stages on each
modern target, including replicated equipment, movement, water, removal,
disconnect, and clean shutdown. The equipped-mob checks use native client
fixtures. All 16 companion jars also pass dedicated-server loading.
Per-target logs, captures, hashes, cleanup records, and sampled adapter CPU/FPS
comparisons are kept with the coverage record. These measurements use virtual
displays and do not establish a hardware-independent FPS guarantee. Shader
certification remains incomplete for the remaining isolated material comparisons; those checks remain visible in the
coverage record. LambDynamicLights 4.11.0 declares compatibility with its pinned
Fabric Loader 0.19.2; both pinned shader profiles pass native source ownership, equipment, cache, movement, and cleanup checks with that version.
Versions 4.11.1 and 4.11.2 require Loader 0.19.3, so those alternate-loader runs
do not certify the maintained Fabric 26.1.2 configuration.

Version 2.3.1 repairs the Ectoplasm Lantern and Mining Charge block rendering
and adds Wraith WTHIT coverage. Its matrix gates and manual visual review are
recorded in [FUTURE_WORK.md](1.21.1/FUTURE_WORK.md).
