# Blackout Rehearsal — v0.1
A synthetic rescue drill about choosing the recovery order, not a reconstruction of any real infrastructure.
Open Blackout-Rehearsal-preview.html in a desktop browser for the standalone interaction prototype. No server, account, or internet required. This is not a PICO package.

## Play
Try Dispatch, then Backup Vault → Identity Core → Dispatch: recover at T+11, one minute late.
Reset. Try Backup Vault → Identity Core → Dispatch: recover at T+8, two minutes early.
Each success records evidence; an attempted recovery without a proved dependency costs three simulated minutes.

## Native target
Make the dependency physically readable: three station anchors, stepping deeper from Vault on the left through Identity in the center to Dispatch on the right, route lines that illuminate after verified recovery, a trace anchored under the action, and a reset within reach. Keep the two outcomes available from the same spawn. Never force head or camera movement. Design an obvious controller click path for emulator review.
Use the official Native Spatial SDK Stage template. On a supported Windows/macOS computer with Node 20+, review the [organizer's setup](https://picospaceprogram.com/) and [PICO quickstart](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/) before installing. Provision 32 GB free for the emulator. Generate the blank project:
```
pico-cli project create --sdk-type spatial --name BlackoutRehearsal --package com.ryadsaka.blackout --template stage --dir native
```
Validate the official blank app first. Then integrate engine/Recovery.kt under the Android source root. The Kotlin module mirrors the tested JS rules but has not been compiled. Start the official emulator (not a generic Android emulator), install the APK, test both runs/reset, record the real app.
Keep AI assistance notes for disclosure. Submission requires an APK, code, testing instructions and real screen capture. Nothing published or submitted.

## Evidence
- Node test runner: seven engine checks.
- Standalone generated JS: smoke verified using a DOM shim (not browser rendering).
- PICO emulator: not run. Current cloud machine is Linux with no /dev/kvm and under 8 GB free; no official SDK/runtime installed.
