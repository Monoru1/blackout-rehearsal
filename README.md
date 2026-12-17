# Blackout Rehearsal

A synthetic disaster-recovery drill. Restore three services in order before the simulated deadline. It does not connect to real infrastructure.

## What is ready

- **Native V2 debug APK:** built with PICO Spatial SDK 6.3.4 for `arm64-v8a`; package `com.ryadsaka.blackout`. The build logs and artifact checksum were reviewed. Four Kotlin engine tests and seven JavaScript tests passed. This is build and engine evidence, not proof of playability in XR.
- **XR validation pending:** installation, spatial depth, controller-ray selection, and Reset have not yet been verified on the official PICO OS 6 emulator or hardware. There is no public APK release or XR demo video yet.
- **Browser preview:** open `Blackout-Rehearsal-preview.html` to try the standalone 2D interaction prototype. It is not the native app.

## Try both paths

1. Select **Dispatch** first. The attempt is denied and costs three simulated minutes. Recover **Backup Vault → Identity Core → Dispatch** to finish at **T+11 / OBJECTIVE MISSED**.
2. Select **Reset**. Recover **Backup Vault → Identity Core → Dispatch** without the extra attempt to finish at **T+8 / OBJECTIVE MET**.

## Build and test the native stage

Follow [DELIVERY.md](DELIVERY.md) for the pinned PICO sample, Android SDK setup, Gradle commands, expected debug APK checksum, and the emulator protocol. Use the [official PICO emulator guide](https://developer.picoxr.com/document/pico-cli/emulator-guide/). Check the guest ABI before installation. Use the virtual controller ray for validation; a desktop mouse click is not a substitute.

The V2 stage places Vault left and nearest, Identity center at intermediate depth, and Dispatch right and deepest. Those placements are defined in code; their appearance and reachability still need a native run.
