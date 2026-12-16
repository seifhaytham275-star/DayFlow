# DayFlow

DayFlow is a personal life dashboard for students, Muslims, fitness enthusiasts and developers.

## Stack
- React + TypeScript + Vite
- Capacitor Android shell
- Local-first data storage (localStorage)
- Adhan prayer-time calculations
- Android local notifications

## Run locally
```bash
npm install
npm run dev
```

## Android build
The GitHub Actions workflow creates the Capacitor Android project, applies the native DayFlow integration, builds a debug APK and uploads it as an artifact. Install the APK from the workflow run's Artifacts section.

## Focus mode limitations
Android does not let an ordinary app silently disable every other app. DayFlow uses an explicitly enabled Accessibility Service to detect selected distracting apps and show a blocking screen during a focus session. Android requires the user to enable that service in Settings. Emergency/system surfaces remain available, and a recovery path is provided.

## Privacy
No account, cloud database, analytics or remote sync. Personal data stays on this device. Location is used only to calculate prayer times and is not uploaded.
