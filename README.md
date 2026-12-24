# ComposeCanli — Android Jetpack Compose Projesi

Bu proje **ComposeCanlı** tarafından üretildi. XML layout dosyası (`res/layout/`) kullanılmaz; tüm ekranlar Kotlin + Jetpack Compose ile yazılmıştır.

## Otomatik Bağlanan Özellikler

- **NavHost Yönlendirme**: `MainActivity.kt` tüm ekranları ve buton geçişlerini otomatik bağlar.
- **REST API**: `logic/ApiClient.kt` (2 endpoint) butonlara otomatik bağlanır ve yanıtı `Snackbar` ile gösterir.
- **İzinler**: `logic/PermissionsHelper.kt` ve `AndroidManifest.xml` (2 izin) otomatik yapılandırılır.

## GitHub Actions APK Build

1. Bu dosyalar GitHub repository'sine yüklendiğinde `Build Android APK` iş akışı otomatik başlar.
2. Bitince **Actions → Artifacts** bölümünden `app-debug.apk` dosyasını indirip telefonunuza kurabilirsiniz.
