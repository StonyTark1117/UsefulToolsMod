# NeoForge 1.20.2 sprite repair delivery — 2026-12-13

Branch `codex/recovery-checkpoint-20261010`; worktree `/home/braydon/Useful-Tools`;
HEAD `64e24b9e01a4ac5f496a7a5feee63d03339b07ed`. This is a dirty-tree
artifact. Existing dirty files and untracked validation captures are preserved.
The original target set remains 16 maintained artifacts, 21 runtimes including
Quilt, and 60 selected shader checks. The prior 60/60 accepted private setups
retain their exact identities; production installation remains incomplete.

The NeoForge 1.20.2 Useful Tools client Mixin plugin now rewrites the pinned
OptiFine I7 pre1 `SpriteContents` constructor by removing the Forge-only
`ForgeTextureMetadata` parameter and field. It runs only when the exact optional
OptiFine version is present. It verifies the delegate call, field store and
remaining argument uses before changing the class, and accepts a native or
already repaired class unchanged. The `SpriteContentsCompatibilityMarker` makes
this an in-mod transform; users need no repair flag or donor for this repair.
The private predecessor is
`scripts/optifine1202-publisher-pipeline/RestoreNativeSpriteMetadata.java`.

The pinned `scripts/build-matrix.sh 1.20.2-neoforge` strict-warning build and
catalog audit passed. Built mod JAR SHA-256:
`0af7bd47738c5e98b156b6e155840b4b7f89c119ffcd414cfe0c7f7f6040e6c1`.
An offline exact-input fixture invoked the compiled plugin method on the saved
pre-repair publisher loader class. Its output matched the saved private final
loader class byte for byte; applying the method again was idempotent. This is
bytecode verification, not an OptiFine-present runtime pass. The fixture source
is `UsefulToolsSpriteCheck.java` and its captured result is
`neoforge1202-sprite-fixture.log` (source SHA-256
`f0f208475641b9132ee75a7c5617d66f2c1bd6343994dcab6bee5af5b0647424`).

OptiFine-absent controls for this source passed:

- `neoforge1202-sprite-optifine-absent-client-v3/1.20.2-neoforge.json`: Java 17,
  NeoForge 20.2.93, owned Xvfb `:90` 1280x720x24, `ALSOFT_DRIVERS=null`,
  8 GiB scope, 512-task limit and four visible processors. Config opened,
  disposable world joined, fresh world image inspected, clean exit and no
  remaining owned PIDs. Scope and Xvfb socket/lock verified released.
- `neoforge1202-sprite-optifine-absent-server-v1/1.20.2-neoforge.json`: Java 17,
  NeoForge 20.2.93, 6 GiB scope, no GUI or audio, ready and graceful save/stop,
  no remaining owned PIDs and port 25565 free. Scope verified released.

The offline client attempt `v1` stopped before window creation because the
clean build removed a cached Minecraft executable; the online `v2` then hit the
256-task process limit. Both are retained as setup failures, not mod results.
The changed `v3` setup passed.

**Open delivery requirement:** Original published OptifiNeoforge 2.0.0 plus
official OptiFine I7 pre1 still fails during `OptiFineTransformationService.completeScan`
at `SimpleJarMetadata(String,String,Set,List)` before this or any Useful Tools
Mixin can run. Earlier ordinary service, class-transformer, module-resource,
20.2.88 publisher-pairing and dependency-override attempts are recorded in
`../research/optifine-production-delivery-inventory-20261208.md`; none provided
a working public install. The published loader also lacks the prepared payload
used by the accepted private runtime. Do not claim this sprite repair solves
those early dependencies or qualifies BSL/Complementary on a normal install.

Current [release disposition](../../../../../COMPATIBILITY.md#optifine-installation-decision-december-8-2026):
the otherwise qualified NeoForge 1.20.2 JAR may release with public OptiFine
compatibility explicitly **untested** while this exact published loader fails
before mod transforms. Recheck for a working exact-version publisher loader;
if one appears, run original published inputs with BSL and Complementary,
exact shader scenes/toggles, absent and unsupported-version controls, and
server isolation. The current [target-by-target record](optifine-release-disposition-20261213.md)
keeps private-derived captures separate. Forge 26.2's rebuilt JAR has since
passed its fresh public-stack surfaces, states, toggles and full scenes; carry
forward unchanged 16-artifact/21-runtime/60-check evidence by its original
identity.
