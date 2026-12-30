# Arabic World Scoreboard — Android prototype

Initial source project for the GT MEDIA Combo 4K running Android 9 / Mars firmware.

## What this first milestone does
- Provides an Android app shell targeting Android 9 (API 28).
- Requests the Android overlay permission.
- Displays a basic Arabic scoreboard overlay above normal Android app windows.
- Includes an explicit demo-clock label so it cannot be mistaken for a synchronised broadcast clock.

## Important hardware limitation
This prototype does **not** yet read the satellite DVB video or recognise the broadcaster's clock. Some receiver firmwares render DVB video through a hardware decoder/surface that ordinary Android apps cannot capture. Android's overlay permission also does not guarantee that the overlay is composited above the receiver's video plane. This must be tested on the actual GT MEDIA Combo 4K / Mars firmware before choosing the capture/integration method.

## Build
Open the folder in Android Studio (JDK 17 recommended) and allow Gradle sync. Build `app` > `assembleDebug`. The generated APK will be under `app/build/outputs/apk/debug/`.

## Planned milestones
1. Verify overlay composition over live DVB video on the actual receiver.
2. Determine whether Mars exposes DVB frames or a supported capture API. If not, investigate a firmware/vendor integration path; a normal APK cannot guarantee access.
3. Implement broadcast-clock OCR and temporal tracking. The visible clock in the broadcast must be the primary timing reference; internet match events are secondary.
4. Add confidence checks, clock freeze/half-time/extra-time handling, and drift alarms. Never display a confirmed time when OCR confidence is weak.
5. Add match-data provider integration, team/league catalogue, Arabic names and logos, and league-specific graphic templates.

## Accuracy acceptance test
For a sample of live matches, compare the overlay clock against the original clock at regular intervals and during clock stoppages, half-time, added time and stream discontinuities. Record OCR confidence and offset. Do not claim frame-accurate synchronisation until it is measured on the receiver.
