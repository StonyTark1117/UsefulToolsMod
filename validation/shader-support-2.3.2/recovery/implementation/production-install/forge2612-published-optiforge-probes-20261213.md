# Forge 26.1.2 published OptiForge probes — 2026-12-13

Useful Tools pins Minecraft 26.1.2 / Forge 64.0.8 / Java 25. The
[OptiForge author page](https://www.curseforge.com/minecraft/mc-mods/optiforge-reforged)
lists an official OptiFine K1 pre2 world-loading combination with Forge
64.1.5, which is an **alternate Forge version**, not the maintained pin. The
[v1.4.0 GitHub release](https://github.com/Kynarain/OptiForge/releases/tag/v1.4.0)
publishes the 26.1.2 asset with SHA-256
`153116e6a69d58b554cfcec8725a667d9a9cb56e3591ae412b63316871c94cb6`,
matching the local test input. The
[publisher file page](https://www.curseforge.com/minecraft/mc-mods/optiforge-reforged/files/9299900)
lists `OptiForge-Reforged-1.0.2+mc26.1.2.jar` for Minecraft 26.1.2. The
official OptiFine K1 pre2 archive used here is SHA-256
`f8eb9026e4da2444e18d5601d3dede2bd19cf514d02095ffcdb0e101687c2172`.
No repository pin was changed.

Two isolated, shader-disabled packaged-client probes used the current
Useful Tools Forge 26.1.2 JAR SHA-256
`2656dc0285cc4c340482745e8863836fce0eb24dea02d409f904d848ee345484`,
Xvfb `:90` at 1280x720x24, VirtualGL EGL0, null OpenAL audio and a copied
26.1.2 world:

| Published loader | Result | Report SHA-256 |
| --- | --- | --- |
| [OptiForge 1.4.0](forge2612-optiforge140-k1pre2-pinned-baseline-20261213/report.json), SHA-256 `153116e6a69d58b554cfcec8725a667d9a9cb56e3591ae412b63316871c94cb6` | Entered world, accepted camera move, saved and exited cleanly; no OptiFine version banner, `ShaderUniformBase` Mixin target skipped, and no generated OptiForge payload. This is an OptiFine-absent outcome. | `7a838c40dbdfda93a83df691d1b015828dc84aeae374b833b3c3db9cc6f27bdb` |
| [OptiForge 1.0.2](forge2612-optiforge102-k1pre2-pinned-baseline-20261213/report.json), SHA-256 `c973b3171667579b8606738bae5d127c5a27cd934ceb4add5bd541984dd4356e` | Failed before world entry. The [fresh crash report](forge2612-optiforge102-k1pre2-pinned-baseline-20261213/crash-reports/crash-2026-12-13_18.59.50-fml.txt) says SecureJar creation failed for this loader JAR: `invalid entry size (expected 22740992 but got 207 bytes)`. `unzip -t` independently reports overlapping ZIP components. This is a dependency/archive load failure, not a Useful Tools renderer verdict. | `6996fc6936af3111c0ec36f9687213dcbe14216ab038e4ab8963f4b1e0b5f925` |

These probes do not establish a working published OptiFine stack on the
maintained pin, nor do they prove that every publisher version or alternate
Forge release is incompatible. The author-listed 64.1.5 combination remains
an alternate-runtime research lead; it cannot replace a pinned-runtime pass
or justify changing the repository pin merely to obtain one. Under the
[release disposition](../../../../../COMPATIBILITY.md#optifine-installation-decision-december-8-2026),
an otherwise qualified Forge 26.1.2 JAR may ship with public OptiFine
compatibility marked **untested** while the exact published failure evidence
is retained. Earlier K1 pre2 private bridge/donor shader captures remain
diagnostic for their own configuration.

The earlier [scoped composition](../research/forge2612-publisher-stack-scoped-integration-20261203.json)
did use the same published OptiForge 1.4.0 binary and official K1 pre2, but
its active BSL invocation ran a **private admission harness** and supplied
`-Doptiforge.mc`, `-Doptiforge.forge`, `-Doptiforge.optifine` and
`-Doptiforge.vanilla` repair/discovery properties. Its active captures remain
valid for that recorded setup; they do not contradict the fresh no-hint
installation result or qualify the normal user path. The current mod JAR
SHA-256 matches that prior selected run, so the difference is the launch
setup, not a new Useful Tools artifact.

Scopes `run-p1601795-i1627753.scope` and `run-p1615469-i1493672.scope`
are inactive/dead; Xvfb `:90` socket and lock are absent. No physical audio
device was used. The failed crash report is preserved.
