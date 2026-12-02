#!/data/data/com.termux/files/usr/bin/bash
set -e

echo "=== KyrosAirMouse Local Runner (Termux / Linux) ==="
echo "1) Download hand_landmarker.task model"
echo "2) Launch Browser Simulator on http://localhost:8080"
echo "3) Run Gradle Unit Tests (requires JDK 17 + Gradle)"
read -p "Choose an option [1-3]: " CHOICE

case "$CHOICE" in
  1)
    mkdir -p app/src/main/assets
    curl -L -o app/src/main/assets/hand_landmarker.task \
      https://storage.googleapis.com/mediapipe-models/hand_landmarker/hand_landmarker/float16/1/hand_landmarker.task
    echo "Model downloaded to app/src/main/assets/hand_landmarker.task"
    ;;
  2)
    echo "Starting local web server at http://localhost:8080 ..."
    python3 -m http.server 8080 -d web-simulator
    ;;
  3)
    gradle testDebugUnitTest
    ;;
  *)
    echo "Invalid option."
    ;;
esac
