# Coffee Bliss ☕

**Coffee Bliss** adalah aplikasi Android berbasis **Jetpack Compose** yang dirancang untuk manajemen keanggotaan (membership) coffee shop. Aplikasi ini memungkinkan pengguna untuk mendaftar sebagai anggota, mengumpulkan poin reward, dan melacak riwayat transaksi secara praktis dan modern.

## 🚀 Fitur Utama

- **Digital Membership Card**: Identitas digital unik untuk setiap pelanggan.
- **Transaction History**: Pencatatan otomatis setiap pembelian kopi untuk melacak pengeluaran.
- **Reward System**: Kumpulkan poin dari setiap transaksi dan tukarkan dengan hadiah menarik.
- **User Profile**: Kelola data diri dan status keanggotaan dengan mudah.
- **Modern UI**: Antarmuka responsif dan estetis menggunakan Material Design 3.

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Navigation**: Compose Navigation
- **Database**: Room Persistence Library
- **Architecture**: MVVM (Model-View-ViewModel)
- **Dependency Management**: Gradle Version Catalog (libs.versions.toml)
- **Processing**: KSP (Kotlin Symbol Processing)

## 🔧 Konfigurasi Penting

Proyek ini memerlukan konfigurasi khusus agar dapat berjalan dengan lancar (terutama untuk integrasi KSP dan AndroidX):

### 1. Repository Google (settings.gradle.kts)
Untuk memastikan plugin KSP dapat ditemukan, pastikan repository Google tidak dibatasi secara ketat:
```kotlin
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*") // Diperlukan untuk KSP
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
```

### 2. Properti Proyek (gradle.properties)
Aktifkan AndroidX untuk mendukung library modern:
```properties
android.useAndroidX=true
```

## 📂 Struktur Proyek

- `app/src/main/java/com/example/coffeebliss/data/`: Berisi Database, DAO, dan Repository (Room).
- `app/src/main/java/com/example/coffeebliss/ui/`: Berisi layar-layar Compose (Screen.kt, HomeScreen.kt, dll) dan ViewModel.
- `app/src/main/java/com/example/coffeebliss/MainActivity.kt`: Entry point utama dengan konfigurasi NavHost.

## 💻 Contoh Kode Utama (MainActivity)

Aplikasi menggunakan `NavHost` untuk mengatur alur navigasi antar layar:

```kotlin
@Composable
fun CoffeeApp(viewModel: CoffeeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(onGetStarted = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        // ... rute lainnya (Home, Register, MemberCard, dll)
    }
}
```

## 🏗️ Cara Menjalankan
1. Clone repository ini.
2. Buka di **Android Studio Ladybug (atau versi terbaru)**.
3. Tunggu proses **Gradle Sync** selesai.
4. Jalankan pada Emulator atau Perangkat Fisik dengan API level 24+.

---
Dibuat dengan ❤️ untuk para penikmat kopi.
