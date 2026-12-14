# OptiFine production disposition — 2026-12-13

This record reconciles the OptiFine-specific selected rows of the original
21-runtime/60-selected-scenario matrix with normal installation of the
locally assembled 16-target Useful Tools release. Selected historical
scenario passes remain attached to their exact setup; a private admission
property, classpath JAR, bridge or donor never becomes a public-install pass
merely because the OptiFine or loader binary was published. The user's
release disposition allows an otherwise qualified JAR to ship with **public
OptiFine compatibility untested** when the checked exact-target public path
does not work. No publication occurred.

| Maintained OptiFine target | Local release status | Current evidence and limit |
| --- | --- | --- |
| 1.7.10 Forge / E7 | Existing selected direct OptiFine evidence carried forward | [Classic current Wraith report](../reconciliation-assist-20261128/runs/classic-bsl8209-current-wraith-v1/report.json) lists official E7 and no compatibility `-D` flags. The local release JAR has byte-identical ZIP entries to that accepted artifact; see [entry comparison](optifine-jar-carry-forward-20261213.json). Historical Ghost and other pack scenarios retain their own source identities. |
| 1.20.1 Forge / I6 | Existing selected direct OptiFine evidence carried forward | [Production supersession](../research/forge1201-optifine-outline-scoped-supersession-20261128.json) references packaged BSL/Complementary reports whose invocations list only official I6 as the client dependency and no compatibility properties. Current release JAR entries match accepted artifact byte for byte. |
| 1.20.2 Forge / I7 pre1 | Existing selected direct OptiFine evidence carried forward | [Production integration](../research/forge1202-production-acceptance-integration-20261128.json) binds packaged BSL/Complementary reports using the official I7 pre1 client JAR and no compatibility properties. Current release JAR entries match accepted artifact byte for byte. |
| 1.21.1 Forge / J1 | Existing selected direct OptiFine evidence carried forward | [Production integration](../research/forge1211-optifine-production-acceptance-integration-20261128.json) binds packaged BSL/Complementary reports using official J1 and no compatibility properties. Current release JAR entries match accepted artifact byte for byte. |
| 26.1.2 Forge / K1 pre2 | **Public no-hint compatibility untested**; otherwise qualified JAR may release with that label | The [fresh publisher probes](forge2612-published-optiforge-probes-20261213.md) found that GitHub-published OptiForge 1.4.0 did not stage OptiFine on pinned Forge 64.0.8 without discovery properties; the CurseForge-listed 1.0.2 archive failed SecureJar validation. The older accepted active and disabled runs used a private admission harness and four `-Doptiforge.*` properties. Their scenario evidence remains valid for that setup. The current release JAR exactly matches that accepted JAR SHA-256, but it does not remove the private launch dependency. |
| 26.2 Forge / K2 pre5 | **Public-stack behavior verified for the scoped BSL/Complementary requirements** | The rebuilt release JAR passed [fresh direct runs](forge262-uniform-reset-20261213.md) with GitHub-published OptiForge 1.4.0 and official K2 pre5: surfaces, native shader toggles, entity states/outline, six Ghost/Wraith scenes per pack, absent-client and dedicated-server controls. No compatibility bridge, donor or repair property was used. A [synthetic loaded-version differential](forge262-loaded-version-guard-20261213.md) verifies the packaged version gate; actual public unsupported-version shader behavior is untested. Earlier private bridge/donor captures remain historical. |
| 1.20.2 NeoForge / I7 pre1 | **Public no-hint compatibility untested**; otherwise qualified JAR may release with that label | The exact published OptifiNeoforge 2.0.0 + official I7 pre1 install fails in early SecureJarHandler linkage before Useful Tools transformations, as recorded in [delivery inventory](../research/optifine-production-delivery-inventory-20261208.md) and [in-mod sprite handoff](neoforge1202-sprite-inmod-20261213.md). The historical selected disabled row additionally used a private native-game-layer classpath JAR and FML early-window override; selected active rows used private-derived loader/runtime payloads. None is a no-hint public pass. The latest 1.20.2 publisher file checked remains 2.0.0. |

The [entry comparison](optifine-jar-carry-forward-20261213.json) hashes the
accepted and locally released binaries for 1.7.10, 1.20.1, 1.20.2, 1.21.1
and 26.1.2 Forge. Every entry name and uncompressed byte sequence matches;
whole-JAR hashes differ for the first four, so those older captures are
carried forward with their original artifact identity rather than relabeled
as new runs. Forge 26.2 has new current-JAR evidence instead. NeoForge
1.20.2's new I7 constructor hook is build and byte-fixture verified, with
OptiFine-absent client/server controls, while the public OptiFine-present
loader fails before it can execute. These are distinct evidence levels.

The other maintained Forge/Fabric/NeoForge targets and Fabric-on-Quilt
runtimes remain in the original matrix. Their non-OptiFine shader rows are
not reassigned by this OptiFine delivery record. The local
`scripts/audit-release.py` passed for 16 binary and 16 source JARs; this
checks package contents, not every external shader integration. The required
release disposition is in `COMPATIBILITY.md` and `CONTRIBUTING.md`. The
[full pinned build log](full-build-20261213.log) records 16 successful target
builds and the catalog audit. After the Forge 26.2 uniform change, its
[targeted pinned build](forge262-uniform-reset-build-20261213.log) and catalog
audit passed. No game client, server, Xvfb display or test audio server is
left running from the new probes; the owned systemd scopes were checked
inactive and the X90 socket/lock are absent.
