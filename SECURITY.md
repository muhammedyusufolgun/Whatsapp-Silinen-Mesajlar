# Güvenlik ve gizlilik

Uygulama yalnızca cihaz sahibinin açıkça izin verdiği WhatsApp bildirimlerini yerel olarak kaydetmek için tasarlanmıştır. Bildirim erişimi isteğe bağlıdır. İnternet izni ve bulut yedekleme bulunmaz.

Mevcut mesaj kayıtları uygulamanın özel alanında tutulur; Android Keystore tabanlı şifreleme henüz uygulanmamıştır.

## Release imzalama
GitHub Actions için RELEASE_KEYSTORE_BASE64, RELEASE_STORE_PASSWORD, RELEASE_KEY_ALIAS ve RELEASE_KEY_PASSWORD sırları depo sahibi tarafından tanımlanmalıdır. Özel anahtar kaynak koduna eklenmemelidir. Play Protect açık tutulmalı ve engellenen APK Google incelemesine sunulmalıdır. İmzalama tek başına Play Protect onayı sağlamaz.

Bildirim geçmişi silinen mesajların kesin tespitini garanti etmez.
