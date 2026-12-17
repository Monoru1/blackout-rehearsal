# Blackout Rehearsal — native delivery gates
**Current:** Web interaction prototype + compiled Kotlin engine. The native stage has a successful PICO SDK debug build with the artifacts verified. It has not been run on a headset or official emulator. This is not a submission-ready release.

| Gate | Exit evidence |
| --- | --- |
| 1. Project and behavior | Public GitHub repository, reproducible web demo, Kotlin/JS parity on 1,365 sequences. |
| 2. Native 3D vertical slice | Install a debug APK on the **official** PICO emulator. Confirm three distinct anchors, including different depth, and the trace above the play area. Controller input must reach all stations and Reset without relying on eye tracking. |
| 3. Playability and polish | Two fresh runs: clean order T+8 / OBJECTIVE MET, early Dispatch T+11 / OBJECTIVE MISSED. Show the denial and why it happened; reset clears all events. Verify focus, text readability, stable frames, no forced camera movement, resume after focus loss, and no network requirement. Add visible evidence paths and restrained sound only after Gate 2. |
| 4. Submission | Pin exact commit and APK SHA-256, GitHub repository and license, build/install instructions, public YouTube screen recording under 3 min from the real emulator, English Devpost copy and AI tool disclosure. Grant only the organizer's named judge read access if the repo remains private. Leave artifacts unchanged through judging. Save submission receipt. |

## Development sequence
1. Validate PICO's 6.3.4 reference app intact on a supported build host. Source: https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-SpatialUI/tree/38b48fce94d0a8ddcedf1a98ee8aa4ef27fb4742.
2. Start a fresh Native Spatial SDK Stage project with the official CLI, or prepare a local integration branch with the exact reference bootstrap. Use native/Main.kt and engine/Recovery.kt. Confirm the Stage declaration against the SDK docs and replace sample identity/assets before building the release.
3. Build first; never accept unsupported API assumptions as proof. Verify actual 3D placement and pointer hit areas in the emulator. Obtain the expected T+8/T+11 replays before adding extra screens or modes.
4. Production target: one short drill, discoverable in ten seconds, clear in one minute. Out of scope: accounts, backend, multiplayer, live enterprise data, extra contest entries.

## Evidence and sources
- `node --test preview/engine.test.mjs`: seven passing logic checks.
- `node preview/ui-smoke.cjs`: desktop controls/success/failure/reset smoke using DOM shim. This is not browser or XR evidence.
- Kotlin 2.1.21 / JDK 21: engine compiled for JVM 11. Byte-identical to JavaScript on 1,365 sequences (all prefixes up to length 5, including invalid input); output SHA-256 `ec4efc6f7b747ae7623465f85678a661ae5db4d68aaf0199a3d805078021a9b3`.
- SDK stage documentation: https://developer.picoxr.com/document/spatial-sdk/register-stages/
- Android and official emulator setup: https://developer.picoxr.com/document/pico-cli/quickstart-spatial/
- Hackathon: https://pico-space-program.devpost.com/rules — closes 1 February 2027, 21:00 Paris. Internal goals: freeze 24 January; native replay/capture by 27 January; submit by 29 January if gates pass.

## Pinned integration scaffold
`python3 native/prepare.py PATH_TO_PINNED_SPATIALUI_REFERENCE native-build` generates the Android project with the Stage overlay, unique application ID and engine. This was materialized locally. In the generated folder run `gradlew.bat assembleDebug` (Windows) or `./gradlew assembleDebug` (macOS/Linux), after the Android SDK and license setup. The SDK build and emulator gates remain separate. PICO sample license/notices are retained by the generator; replace the sample launcher artwork before an official release.

## Linux build evidence (17 December 2026, Claude handoff)
Executed on a Linux x86_64 cloud workspace, OpenJDK 21.0.13, no KVM. Debug build only; no emulator or headset run.
- Reference: Pico-Developer/PICO-Spatial-SDK-Sample-SpatialUI at `38b48fce…`, clean checkout. Generated with `python3 native/prepare.py <reference> native-build`.
- Toolchain from the project itself: Gradle wrapper 8.10.2, AGP 8.8.2, Kotlin 2.0.0, PICO Spatial BOM 6.3.4 (Volcengine Maven), compileSdk/minSdk/targetSdk 35, JVM target 11.
- Android SDK: official command-line tools 13114758 (zip SHA-256 `7ec965280a073311c339e571cd5de778b9975026cfcbe79f2b1cdcb1e15317ee`), `platforms;android-35`, `build-tools;35.0.0`, `platform-tools`, licenses accepted with `sdkmanager --licenses`; `sdk.dir` set in `local.properties`.
- `./gradlew --no-daemon assembleDebug`: BUILD SUCCESSFUL. `app-debug.apk`, 48,130,695 bytes, SHA-256 `8697200c54da296fd72aa7a681cb33df4ff0e69dbe814f25384c0d5ef3240d82` (debug signature; unreproducible across machines, not a submission artifact). aapt2: package `com.ryadsaka.blackout`, label `Blackout Rehearsal`, `pico.spatial.stage.id=MainStage`, `pico.spatial.stage.style=1`, native code `arm64-v8a` only. The dex contains `com.ryadsaka.blackout.engine.*`; `SpatialApplication` launches `mainApp`.
- `./gradlew --no-daemon testDebugUnitTest --tests 'com.ryadsaka.blackout.engine.*'`: 4/4 JVM tests pass (clean order T+8 OBJECTIVE MET; early Dispatch denied, then T+11 OBJECTIVE MISSED; reset state empty; input ignored after recovery). Engine only — not UI, not XR.
- Compilation proves that the PICO APIs used by native/Main.kt exist with these signatures in 6.3.4. It does not prove 3D placement, depth, pointer hit areas, controller input, or Reset in the stage.
- Open items before Gate 2: confirm the emulator's ABI accepts an arm64-v8a-only APK; sample pages, Coil and assets are still compiled in (48 MB APK); `versionName` is still the sample's 6.3.4; sample launcher art unchanged.

Independent review: APK size, SHA-256, archive integrity and native ABI matched the supplied build evidence; build and JVM logs show success. I ran the four JUnit engine tests and the seven JS tests independently. This is not an independent full Android rebuild or XR playtest.

## V2 stage depth (17 December 2026, branch claude/pico-native-v2, base 7227212)
Only change to native code: Dispatch Z from -3.0 to -3.7. Anchors are now Vault (-1.3, 1.3, -3.0), Identity (0, 1.3, -3.35), Dispatch (1.3, 1.3, -3.7); clock unchanged at (0, 2.0, -3.0). Left/centre/right order, engine, application ID and tool versions unchanged. The README now matches the V2 layout. Depths are scene units as written in code; real distance from the user is unverified until the emulator run.
- Same host, same SDK install and licenses as the first Linux build (no new agreement). `./gradlew --no-daemon assembleDebug testDebugUnitTest --tests 'com.ryadsaka.blackout.engine.*'`: BUILD SUCCESSFUL. 4/4 JVM engine tests, 7/7 JS tests.
- `app-debug.apk`, 48,130,695 bytes, SHA-256 `1f7cf7442ba2a8f84a7836bd5dbc9c62bfd4fea1a8f4590b240528fd0ad4f672` (debug signature). aapt2: `com.ryadsaka.blackout`, stage `MainStage` style 1, native code `arm64-v8a` only. The float constant -3.7 is present in the dex.
- Not run: emulator, headset, rendering, depth perception, pointer or controller input.

## Gate 2 pre-install check: guest ABI (record before `adb install`)
The APK ships native code for `arm64-v8a` only. Measure what the running official emulator guest actually exposes; do not infer it from the host CPU.
```
adb devices -l
adb -s <PICO_SERIAL> shell getprop ro.product.cpu.abilist
adb -s <PICO_SERIAL> shell getprop ro.product.cpu.abi
adb -s <PICO_SERIAL> shell getprop ro.dalvik.vm.native.bridge
adb -s <PICO_SERIAL> shell uname -m
aapt2 dump badging app-debug.apk | grep native-code
```
Choose the official emulator serial shown by adb devices, not another connected device. Record emulator version, host OS/CPU and the raw outputs. Decision: if `abilist` contains `arm64-v8a`, install. Otherwise do not change abiFilters by guess; stop and record the outputs (a non-zero native bridge only suggests translation, the install result is the proof). Then run `adb install -r app-debug.apk` and keep the exact output (`Success` or the `INSTALL_FAILED_*` code), plus `adb shell pm list packages | grep com.ryadsaka.blackout`.

## Gate 2 input protocol: controller ray, separate from desktop pointer
`Modifier.clickable` compiling proves nothing about ray input. Run two separate passes from a fresh launch, eye tracking not used, and log each pass separately:
1. **Controller pass (counts for Gate 2):** input only through the emulator's virtual controller (ray + trigger/select), mouse not used to click panels. For each target — Vault, Identity, Dispatch, Reset — record: ray visibly hits the panel (yes/no), hover/focus feedback (yes/no), trigger press changes state (yes/no), screenshot or capture timestamp.
2. **Pointer pass (diagnostic only):** same targets with the desktop mouse/pointer, if the emulator offers it. A pointer success never substitutes for a controller failure.
3. With the controller only: Dispatch first → blocked, then Vault, Identity, Dispatch → clock shows T+11 and OBJECTIVE MISSED. Reset → T+0, every station offline, last trace cleared. Vault, Identity, Dispatch → T+8 and OBJECTIVE MET. Record the screen for both runs.
4. Depth: confirm visually that three panels sit at three different distances, with Dispatch farthest; note any panel unreachable or occluded.
Any cell left blank or failed means Gate 2 is not passed; leave it as recorded, do not fill it from code reading.
