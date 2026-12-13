#!/usr/bin/env bash
set -euo pipefail
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell am instrument -w pl.aiotunerhub.camviewnext.stable.test/androidx.test.runner.AndroidJUnitRunner | tee smoke-instrumentation.txt
grep -q 'OK (2 tests)' smoke-instrumentation.txt
adb shell am start -W -n pl.aiotunerhub.camviewnext.stable/pl.aiotunerhub.camviewnext.MainActivity | tee smoke-launch.txt
sleep 2
adb shell uiautomator dump /sdcard/smoke-ui.xml
adb pull /sdcard/smoke-ui.xml smoke-ui.xml
grep -q 'AIO CamView NEXT' smoke-ui.xml
# Use UIAutomator coordinates for the actual launcher form; no camera is reachable on the emulator.
