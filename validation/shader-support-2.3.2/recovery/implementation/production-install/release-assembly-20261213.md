# Local 2.3.1 release assembly — 2026-12-13

This is the first assembly snapshot, not the current OptiFine compatibility
verdict. The later
[Forge 26.2 uniform repair](forge262-uniform-reset-20261213.md) rebuilt one
binary and reassembled the local bundle; its manifest and artifact hashes are
the current release inputs. The first assembled bundle is preserved at
`release/2.3.1-before-uniform-reset-20261213`.

Branch `codex/recovery-checkpoint-20261010`, worktree
`/home/braydon/Useful-Tools`, HEAD
`64e24b9e01a4ac5f496a7a5feee63d03339b07ed` with retained working-tree
changes. `scripts/build-matrix.sh` passed all 16 maintained targets, including
the classic Forge target and all 15 modern strict-warning builds. The catalog
audit passed. [Build log](full-build-20261213.log) SHA-256
`3c13b4720d552b77d483d2e7bcff780d51fbca3e3c86c245433f136b5d1cf630`.
The bounded build scope `run-p1423543-i1446818.scope` exited and was verified
inactive/dead.

The assembler previously chose the newest arbitrary JAR in a target's
`build/libs`, where the small `usefultools-lighting` JAR can be newer than the
mod. It now requires exactly one `usefultoolsmod` binary and source JAR. The
previous local bundle was copied to `release/2.3.1-before-20261213`; its
manifest SHA-256 is
`84c8ee9543164276891c047388f6e008076b1595a5c2d6166cbd0fac86e61019`.
The fresh [assembly log](assemble-release-20261213.log) SHA-256
`da29211d68a80f29a8301b42757d0178e62d0a8a4b9f703937c3da221f16c102`
reports 16 binary JARs, 16 source JARs and a passing release audit. The
[manifest](/home/braydon/Useful-Tools/release/2.3.1/artifacts.json) SHA-256 is
`a3ca9382583d1f75917842909ff366575fe8cc34cca82a51b4361a3f58ac3c19`.
`git diff --check` passed. This is local assembly; no publishing operation was
performed.

The packaged Forge 26.2 mod JAR SHA-256
`0d2ca0d63f9f8eae7833ff2bb1ea019f81bcee6da0737a60a828d6b57b183485`
matches the fresh published OptiForge surface runs. The packaged NeoForge
1.20.2 mod JAR SHA-256 is
`ebfdebc802ed0580fb4917d44d6cf550aa1f111c9c11d8ebe18a4e2596205baf`;
the earlier sprite fixture and absent client/server controls identify a prior
JAR and remain scoped evidence for their unchanged source, not fresh runtime
checks on this assembled JAR. Both packages contain their owned compatibility
plugin classes and no bundled `net/optifine` or diagnostic bridge classes.

**Disposition at this snapshot:** The exact published NeoForge 1.20.2
OptifiNeoforge 2.0.0 + official OptiFine I7 pre1 pairing remains **public
OptiFine compatibility untested** because its early service scan fails before
Useful Tools transforms. The later [Forge 26.2 production runs](forge262-uniform-reset-20261213.md)
used the rebuilt JAR and passed the scoped published-stack BSL and
Complementary scenes, surfaces, toggles and states without shader backend
errors. The [current target-by-target disposition](optifine-release-disposition-20261213.md)
also records Forge 26.1.2 as public OptiFine compatibility untested. Actual
public unsupported-version shader behavior for Forge 26.2 remains untested.
