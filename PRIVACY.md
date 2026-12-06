# Kintline privacy policy

*Effective 3 December 2026. Applies to the Kintline app (`com.poelys.kintline`) by Poelys.*

**Kintline does not collect, store off the device, share or sell any data.** It has no accounts,
analytics, advertising, crash reporting or tracking, and no third-party libraries.

## What stays on your phone

| Data | Why Kintline uses it | Where it goes |
|---|---|---|
| Notifications (only if you grant notification access) | To show app icons and the latest message on the strip | Held in memory only, drawn on the strip. Never written to storage, never sent anywhere. |
| Pictures and videos you pick for the strip background | To draw them behind the strip | A copy is kept in Kintline's own folder on the phone. Remove one in the app, or uninstall to delete them all. |
| Settings (line position, buttons, colours) | To remember your setup | Kintline's own folder on the phone |

Android cloud backup and device transfer are switched off for Kintline, so none of the above is
copied to Google or to another phone.

## Permissions

- **Internet (network sockets):** Android needs this for any socket, even one inside the phone.
  Kintline uses it **only** to connect the app to its own engine at `127.0.0.1` (localhost) on the
  same phone. It never contacts any server.
- **Notification access** (optional): see above.
- **Foreground service:** keeps the strip drawn while you use other apps.
- **Run at startup:** with root, restarts the engine after a reboot; otherwise checks that the
  screen came back at its normal size.
- **Vibrate:** a light tick when you tap a strip button.

## Contact

Questions: open an issue on the project's source repository.
