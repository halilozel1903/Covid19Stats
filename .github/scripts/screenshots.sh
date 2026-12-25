#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
sleep 15
tap "Cases"
sleep 5
shot countries "USA"
tap "Search for a country"
adb shell input text "tur"
sleep 3
shot search "Turkey"
tap "Turkey"
sleep 3
shot country "Recovered"
