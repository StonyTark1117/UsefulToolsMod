# 2.3.2 local release candidate

Publication completed on 2026-12-14; see
[the verified destination record](publication-20261214.md). The sections below
retain the pre-publication build and artifact provenance.

Source checkout: `/home/braydon/Useful-Tools`, branch
`codex/recovery-checkpoint-20261010`, base HEAD
`64e24b9e01a4ac5f496a7a5feee63d03339b07ed`, plus the retained prerelease
working-tree implementation and the 2.3.2 version/release edits. The local
bundle was built before a release commit or tag; the artifact hashes below,
not the base HEAD alone, identify its exact binaries.

- `scripts/build-matrix.sh` performed clean builds for all 16 maintained
  targets, with the repository's strict-warning gate on the 15 modern builds.
  The final catalog audit passed. The saved `build-matrix.log` SHA-256 is
  `117e3284689ae60ed829d578e3dea3da149a12f7778b33b10633c7ac10d84a62`.
- `scripts/assemble-release.py` produced 16 binary and 16 source JARs in
  `release/2.3.2/`. The release audit passed. `artifacts.json` SHA-256 is
  `091573ab172a552fcef46dadce283921220fe20978baf5a0951ec4bdde3a75fd`.
- Focused spectral and compatibility helper tests passed: 73 tests, one
  third-party pytest deprecation warning. The saved `focused-tests.log`
  SHA-256 is
  `7d0cbbdc3fc8847167d276b9fe6c1add8f82bb228108ecadd3e12c46c3b30ae0`.
- `previous-bundle-comparison.json` compares each binary ZIP entry with the
  accepted local 2.3.1 prerelease bundle. Entry sets are identical. Across
  the 15 modern binaries only version metadata or the archive manifest changed.
  The three changed classic entries are byte-identical after replacing the
  embedded `2.3.1` string with `2.3.2`. This is a scoped carry-forward of
  previous gameplay/render evidence, not a claim of new 2.3.2 client runs.
- The [shader acceptance matrix](../shader-support-2.3.2/recovery/acceptance-matrix.json)
  records 21 complete target/runtime rows and 60 complete selected shader
  checks. Two historical generic NeoForge placeholders remain marked
  incomplete outside the selected 60. The [production OptiFine disposition](../shader-support-2.3.2/recovery/implementation/production-install/optifine-release-disposition-20261213.md)
  labels Forge 26.1.2 and NeoForge 1.20.2 public OptiFine compatibility
  untested, under the project's recorded release rule.
- `publishing-plan.json` names all 16 Modrinth/CurseForge uploads, exact binary
  hashes, GitHub assets, loader tags, prior Modrinth dependency relationships,
  and draft/manual-release metadata. It contains no credentials. No external
  release, platform upload, remote tag, or push was performed during assembly.

Client, server, display and audio tests were not launched for this version-only
rebuild. The earlier acceptance evidence remains at its original artifact
identities; the entry comparison above scopes the carry-forward. No runtime
resources were started by this release preparation.

The release candidate was committed and tagged locally as `v2.3.2`.
Next action: obtain the owner's publication approval before
pushing the tag and creating or listing the GitHub, CurseForge and Modrinth
releases. The working tree also retains unstaged tracked Python bytecode and
large untracked raw validation captures; those remain preserved in place and
are not release payloads. The 16 maintained artifacts and all five Fabric-on-
Quilt compatibility rows remain in scope, with the 60 selected shader checks
carried forward as recorded in the acceptance matrix.
