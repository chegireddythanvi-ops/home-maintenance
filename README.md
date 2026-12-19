# Home Maintenance Reminder (Project No. 48)

Offline Android app to schedule, track and get reminders for household maintenance
(AC servicing, water purifier filter, washing machine cleaning, refrigerator care, electrical work, bills).

## Tech stack (workshop requirements)
| Requirement | Used |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose (Material 3) |
| Database | SQLite via Room |
| Architecture | MVVM (UI -> ViewModel -> Repository -> Room/DataStore) |
| Preferences | Jetpack DataStore (reminder time, PIN hash) |
| Reminders | WorkManager + local notifications |
| Auth (optional) | Local 4-digit PIN |
| Backend / internet | None |

## Build the APK
1. Install Android Studio (Koala or newer, JDK 17 is bundled).
2. File > Open > select this folder, wait for Gradle sync (needs internet once to download dependencies).
3. Run on an emulator/phone with the green Run button, or
   Build > Build Bundle(s) / APK(s) > Build APK(s).
4. APK: `app/build/outputs/apk/debug/app-debug.apk`

If sync complains about the Gradle wrapper, use Android Studio's own Gradle (Settings > Build > Gradle) or run `gradle wrapper --gradle-version 8.9` once.

## Features
- Add / edit / delete maintenance tasks (title, category, due date, notes)
- Recurring: weekly, monthly, every 3 or 6 months, yearly
- Offline notification on the due date at your chosen time (Settings)
- Mark as done: one-time tasks move to Completed, recurring tasks roll to the next due date
- History of every completion
- Dashboard with Overdue / Upcoming / Completed counts
- Optional PIN lock

## Project structure
```
app/src/main/java/com/example/homemaintenance/
  data/    Models.kt, MaintenanceDao.kt, AppDatabase.kt, UserPrefs.kt, MaintenanceRepository.kt
  notify/  ReminderScheduler.kt, ReminderWorker.kt, NotificationHelper.kt
  ui/      ViewModels.kt, AppRoot.kt (navigation), Dashboard / EditTask / History / Settings / Lock screens
  HomeMaintenanceApp.kt (manual DI container), MainActivity.kt
```

## Application flow
Dashboard -> Add task -> pick date and repeat -> saved in Room -> WorkManager job scheduled ->
notification fires -> tap Done -> history entry written (and next date set if recurring).

## Testing tips
- Add a task dated yesterday: its reminder fires immediately.
- Allow the notification permission on Android 13+ when asked.
- WorkManager is battery-friendly, so reminders can arrive a few minutes late.

## Viva talking points
- Why Room: type-safe SQLite, Flow gives live UI updates.
- Why WorkManager: reminders survive app close and device reboot, no internet needed.
- Why DataStore: modern replacement for SharedPreferences, async and safe.
- MVVM: Compose screens only observe StateFlow from ViewModels; the Repository owns all data and scheduling logic.
- PIN is stored only as a SHA-256 hash in DataStore.

## Get the APK without Android Studio (GitHub Actions)
1. Create a free account at github.com and make a new repository (e.g. `home-maintenance`).
2. Upload everything in this folder, including the hidden `.github` folder, to the repository (Add file > Upload files, or `git push`).
3. Open the **Actions** tab. The "Build APK" workflow runs automatically (about 5 minutes). If not, click it and choose **Run workflow**.
4. When it shows a green tick, open the run and download **HomeMaintenance-debug-apk** under Artifacts. Unzip it to get `app-debug.apk`.
5. Copy the APK to your phone and install it (allow "install unknown apps").
