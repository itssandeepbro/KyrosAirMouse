# KyrosAirMouse

Complete Android (Kotlin + Jetpack Compose + CameraX + MediaPipe Hand Landmarker + AccessibilityService) project plus a local Browser Simulator and Termux runner.

## Quick Start

### 1. Run in Browser (Instant)
Open `web-simulator/index.html` directly in any browser, or run:
```bash
python3 -m http.server 8080 -d web-simulator
```

### 2. Run in Termux
```bash
chmod +x run_termux.sh
./run_termux.sh
```

### 3. Build Android APK
1. Download `hand_landmarker.task` into `app/src/main/assets/` (Option 1 in `run_termux.sh`).
2. Push to GitHub to trigger `.github/workflows/build-debug-apk.yml`, or open in Android Studio and build.
