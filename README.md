# Tab Reorder

A small LSPosed module that arranges WhatsApp's bottom tabs as **Chats, Updates, Calls, You**.

## [⬇️ Download the latest APK](https://github.com/nicolous260/tabreorder/releases/latest)

## Requirements

- Rooted phone with LSPosed or Vector
- 64-bit (arm64) phone, Android 9 or newer
- WhatsApp or WhatsApp Business

## Install

1. Download and install the APK from the link above.
2. In LSPosed / Vector, enable **Tab Reorder** and tick WhatsApp.
3. Force-stop WhatsApp, then open it again.

**Updating:** if Android won't install the new version, uninstall the old one first, then enable the module again.

## Not working?

Send your LSPosed logs in a [new issue](https://github.com/nicolous260/tabreorder/issues), with your WhatsApp version. Look for lines starting with `TabReorder:`. Logs can contain private information, and issues are public, so check them before posting.

To remove it, disable or uninstall the module and force-stop WhatsApp.

## Warning

This is an unofficial module, not affiliated with WhatsApp. WhatsApp updates may break it, and modifying WhatsApp can get your account banned. Use it at your own risk.

## Custom order

Edit `ORDER` in [Hook.java](app/src/main/java/com/nicolous/tabreorder/Hook.java): `200` = Chats, `300` = Updates, `400` = Calls.
