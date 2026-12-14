# Changelog

## 2.3.2 - 2026-12-14

- Restored Forge 1.7.10 block lighting parity: Ectoplasm Lantern and its legacy
  Soul Lantern alias emit level 12; Spectral Infuser emits level 13 while
  processing and turns off when idle, powered, or disabled. Lit-state changes
  preserve inventory and synchronize through vanilla block updates.

- Added shared 3D Dynamite and Grenade item models across every maintained target,
  including both hands, inventory, dropped items, and thrown Grenades. Forge
  1.7.10 renders the same geometry for canonical and legacy item registrations.
- Preserved regular Dynamite's instant detonation, explosive strength, and
  existing recipes and configuration. Regular Dynamite has no thrown entity.
- Added 3D Sticky Dynamite, Remote Detonator, and Spectral Resonator models on
  every maintained target. Adhesive straps distinguish the throwable bundle,
  and the handheld devices expose their trigger/display and crystal cage.
- Reused bounded Mining Charge and Ectoplasm Lantern geometry for modern held,
  inventory, and dropped items, with matching native held silhouettes on 1.7.10.
  Their placed models and collision behavior are preserved.
- Kept attached Sticky Dynamite visible outside block faces and entity bodies
  using separate visual metadata and lighting. Fuse timing, attachment
  coordinates, explosive strength, and the explosion centre remain unchanged.
- Made Ghost and Wraith shader-aware on modern Forge and NeoForge targets:
  preserve the emissive look without an active pack and use vanilla entity
  lighting with a modest minimum block light when Iris reports a pack active.
  Shader-loader detection remains optional and is checked while rendering.
- Completed the shader rendering pass across all maintained loaders, including
  Forge 1.7.10 and Fabric on Quilt. Ghost and Wraith retain readable faces and
  silhouettes in the selected BSL and Complementary scenes, and shader toggles
  restore their unshaded appearance. Reviewed entity states, the relevant block
  and item surfaces, and isolated frame-time comparisons for added outline work.
- Added guarded OptiFine compatibility paths for supported Forge builds and the
  NeoForge 1.20.2 compatibility hook. Public, normal-install OptiFine behavior
  remains untested on Forge 26.1.2 and NeoForge 1.20.2; see COMPATIBILITY.md
  for the exact pairings and limits.

## 2.3.1 - 2026-08-27

- Renamed the former Soul Lantern to Ectoplasm Lantern. New content uses
  `usefultoolsmod:ectoplasm_lantern`; `usefultoolsmod:soul_lantern` remains a
  deprecated save-compatibility alias.
- Replaced the transparent `cube_all` Ectoplasm Lantern and Mining Charge blocks with bounded, solid-backed models on all modern targets; added state-complete charge orientation and armed-indicator variants.
- Made newly placed Mining Charges remain stable when their block-entity data has no saved fuse, and added dedicated unlit, lit, directional, and glass-platform visual evidence.
- Split modern inventory sprites from placed-block geometry and restored bounded selection/collision plus non-occluding rendering, preventing adjacent floors and walls from being culled behind transparent pixels.
- Added the equivalent Forge 1.7.10 repair with opaque generated block faces, bounded legacy blocks, and separate original inventory sprites.
- Repaired the Forge 1.7.10 Wraith spawn egg to use Minecraft's complete two-pass egg texture with Wraith-specific colors instead of requesting a missing overlay texture.
- Added Wraith WTHIT coverage wherever WTHIT is supported, including live Ectoplasm Lantern suppression and ectoplasm-infused weapon eligibility; WTHIT remains optional.
- Decoupled natural Wraith spawning from the Ghost enable switch; Wraith spawning now follows its own enable and chance controls while retaining its distinct hostile behavior.
- Fixed event-driven advancements, including the Wraith encounter advancement, to award their declared remaining criteria instead of assuming every advancement used a criterion named `trigger`.
- Reduced the paged 1.20.x/1.21.1 config layout to seven entries per page so loader-provided buttons no longer overlap Useful Tools navigation controls.
- Added a 16-target static resolver gate and expanded release-JAR checks for blockstate, model, texture, and item-model completeness.
- Preserved all registry IDs, recipes, configurations, save formats, and published compatibility bounds.

## 2.3.0 - 2026-08-25

- Consolidated active, buildable sources for Forge, Fabric, and NeoForge across Minecraft 1.20.1, 1.20.2, 1.21.1, 26.1.2, and 26.2, plus Forge 1.7.10.
- Replaced the 1.21.1 Architectury multiproject with independent native Forge, Fabric, and NeoForge builds. Useful Tools no longer requires Architectury at runtime; 1.20.x retains only the compile-time API needed by optional REI sources.
- Restored the full modern catalog, Spectral Infuser, Ghost, explosives, world generation, material effects, recipes, advancements, optional recipe/viewer integrations, and 116 configuration controls in the modern lines.
- Added dependency-free in-game config screens and removed the Cloth Config requirement. Fabric exposes them through optional, version-pinned Mod Menu entrypoints, including the repaired 1.20.x lines.
- Added atomic config persistence and migration aliases for `pointedDripstone*` to `dripstone*` in shared JSON-config lines. The 1.20.x Fabric loaders now recover malformed values per key and clamp disk-loaded ghost spawn chance.
- Restored the missing Dynamite/Grenade recipe advancements on the 1.20.x and standalone 1.21.1 Forge lines, and migrated 1.20.x Fabric WTHIT integration to each WTHIT generation's universal plugin descriptor.
- Added complete source jars, exact loader-qualified metadata versions, a namespace-aware canonical generated catalog, CI, local matrix/release tooling, and artifact manifests with packaged dependency bounds, byte sizes, and SHA-256 hashes.
- Added a strict 32-artifact audit (including exact 682-recipe/848-advancement payload checks) and disabled unsafe shared build-cache reuse in the matrix after detecting that ForgeGradle could report a cached compile while emitting a resource-only jar.
- Added 60 dependency-free contract/unit gates, a full modern datagen reproducibility gate, and loader-native GameTests on all 15 modern targets (96 required invocations) for registration, recipes, tiers, Spectral Infuser processing/config gating, Ghost lifecycle and armor interaction, explosives, effects, and worldgen.
- Verified every ordinary Fabric release JAR unchanged on Quilt Loader 0.30.0. The 26.2 metadata now distinguishes its 0.19.3 build dependency from the compatible 0.19.2 runtime floor.
- Recovered the published 1.7.10 v1.6 implementation into a reproducible Java 8/Forge 10.13.4.1614 build, then added generated adapters for all 633 canonical items, 21 blocks, 87 tool materials, 45 armor materials, 672 crafting recipes, five furnace transforms, and 116 native config entries. Added the classic Ghost, spawn egg/renderer, Spectral Infuser tile/container/GUI, infusion NBT, damage/target bridges, passive effects, substitution manifest, achievements, Java-8 semantic tests, automated server/client scenarios, and published-v1.6 world migration acceptance.
- Added 16/16 isolated server and client gates, 42 absent/present optional-integration profiles, representative 2.2.2 Forge/Fabric/NeoForge world/config upgrades, visual acceptance, and repeatable Quilt 0.30.0 certification for all five unchanged Fabric jars.
- Corrected late Forge/NeoForge config-reload callbacks after spec unload and removed bedrock from the 1.21+/26.x SOB incorrect-mining tag so WTHIT can compare the custom tier hierarchy without error.
- Replaced the 1.21.1 Forge metadata's ineffective `[0,)` Forge/JavaFML floors with the supported Forge 52 major range and verified the rebuilt target in a fresh isolated server world.

- Added optional Create: Ore Excavation r-gold vein recipes for 1.20.1 Fabric and 1.21.1 NeoForge. The 1.20.1 Forge integration is expected to work in packaged runtimes, but Create's Forge mixin/refmap cannot be certified by the development harness.
