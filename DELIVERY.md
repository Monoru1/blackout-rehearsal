# Blackout Rehearsal — native delivery gates
**Current:** Web interaction prototype + compiled Kotlin engine. The PICO stage adapter is source only; it has not been built with the PICO SDK or run on a headset/emulator. This is not a submission-ready release.

| Gate | Exit evidence |
| --- | --- |
| 1. Project and behavior | Private GitHub repository, reproducible web demo, Kotlin/JS parity on 1,365 sequences. |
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
`python3 native/prepare.py PATH_TO_PINNED_SPATIALUI_REFERENCE native-build` generates the Android project with the Stage overlay, unique application ID and engine. This was materialized locally. In the generated folder run `gradlew.bat assembleDebug` (Windows) or `./gradlew assembleDebug` (macOS), after the Android SDK and license setup. The SDK build and emulator gates remain separate. PICO sample license/notices are retained by the generator; replace the sample launcher artwork before an official release.
