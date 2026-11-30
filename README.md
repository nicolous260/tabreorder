# Tab Reorder (LSPosed): Chats, Updates, Calls, You

Not yet confirmed working on a device.

1. Push this folder to a GitHub repo (include the hidden `.github` folder).
2. Actions > Build APK > download `tabreorder-apk`, unzip, install.
3. LSPosed: enable Tab Reorder, tick WhatsApp.
4. Force-stop WhatsApp and reopen.
5. Check the LSPosed log for `TabReorder:`.

Test tapping AND swiping each tab, badges, and opening from a notification.
If it misbehaves, turn off Separate Groups / Hide Tabs in WaEnhancer and retest.
To change the order, edit `ORDER` in Hook.java.
arm64 phones only. APKs from CI get a new signing key each run: uninstall the old one before updating.
