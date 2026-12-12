# Security review preparation

## Purpose
User-authorized local archiving of incoming WhatsApp and WhatsApp Business notifications. This is not a WhatsApp product. It cannot recover messages that were never received as notifications and does not reliably identify deletion.

## Data handling
Notification access is requested through Android settings. The service filters for WhatsApp package names. Message title, text and time are stored locally using Android Keystore AES-256-GCM. No internet permission, external server or Firebase is intended. Backups are disabled. Users can revoke notification access in Android settings and clear app data to erase records.

## Review checklist
- Verify final APK manifest and signature.
- Use a developer-controlled permanent signing key, never commit private keys.
- Test encryption, permission revocation, data clearing and notification handling on physical devices.
- Explain notification access prominently before consent and provide an accessible privacy policy.
- Submit the final signed APK for Google Play Protect review if blocked: https://support.google.com/googleplay/android-developer/contact/protectappeals

Review status: not submitted or approved. Existing test builds are not approved for public distribution.
