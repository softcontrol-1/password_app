# 🔐 Şifre Yöneticisi - Android

Kotlin ile yazılmış, şifrelerinizi güvenli bir şekilde yönetmek için tasarlanmış Android uygulaması.

## ✨ Özellikler

- **Master Şifre**: Tüm şifrelerinizi korumak için master şifre sistemi
- **AES-256 Encryption**: Şifreleriniz veritabanında şifrelenmiş şekilde depolanır
- **Emoji Sistemi**: 2 emoji kombinasyonu ile şifrelerinizi tanımlayın
  - Örnek: 💰🔐 = Banka hesabı
  - Örnek: 📱💬 = WhatsApp
- **Offline İşlem**: İnternet bağlantısı olmadan tam çalışır
- **SQLite Database**: Verilerin tümü cihazda depolanır
- **Material Design 3**: Modern ve kullanıcı dostu arayüz

## 🛠️ Teknoloji Stack

- **Language**: Kotlin
- **Database**: SQLite + Room
- **Encryption**: javax.crypto (AES-256)
- **UI**: Material Design 3
- **Architecture**: MVVM + Repository Pattern
- **Coroutines**: Async operations

## 📦 Gereksinimler

- Android Studio (Iguana veya üstü)
- Android SDK 35
- Minimum SDK: API 24 (Android 7.0)
- Kotlin 1.9+

## 🚀 Kurulum & Çalıştırma

### 1. Projeyi Android Studio'da Aç

```bash
# Workspace klasörüne git
cd c:\Users\Bunyamin\Desktop\şifre

# Android Studio'da aç
```

### 2. Gradle Sync Yap

- `File > Sync Now` tıkla veya
- Gradle dosyaları değiştiğinde otomatik sync yapılacak

### 3. Uygulamayı Çalıştır

- **Emulator**: `Run > Run 'app'` (Ctrl+Shift+F10)
- **Fiziksel Cihaz**: USB bağla, Device seç ve çalıştır

## 📱 Kullanım

### İlk Çalıştırma
1. App açılır → Master Şifre gir (İlk kez)
2. Şifre belirlendi ✓

### Şifre Ekleme
1. "➕ Şifre Ekle" butonuna tıkla
2. Uygulama adı gir (örn: Discord)
3. Kullanıcı adı/Email gir
4. Şifreyi gir
5. 2 emoji seç (kombinasyon şifreyi tanımlar)
6. "Kaydet" butonuna tıkla

### Şifre Kopyalama
1. Şifre listesinden seçenin yanında "📋" ikonuna tıkla
2. Şifre panoya kopyalanır

### Şifre Silme
1. Şifre yanında "🗑️" ikonuna tıkla
2. Onay ver, silinir

### Çıkış Yapma
- "Çıkış" butonuna tıkla
- Master şifreyi yeniden girmek gerekecek

## 🔒 Güvenlik Özellikleri

### Master Şifre Hash'leme
```kotlin
// Master şifre asla düz metin olarak saklanmaz
val hash = EncryptionUtil.hashPassword(masterPassword)
```

### Şifre Şifreleme
```kotlin
// Her şifre AES-256 ile şifrelenir
val encrypted = EncryptionUtil.encrypt(password, masterPassword)
```

### Veri Saklaması
- Şifreler yalnızca SQLite database'de depolanır
- Database dosyası cihazda özel dizinde tutulur
- Backup devre dışıdır

## 📁 Proje Yapısı

```
app/
├── src/main/
│   ├── kotlin/com/sifre/yoneticisi/
│   │   ├── data/
│   │   │   ├── db/          # Room Database
│   │   │   ├── dao/         # Data Access Objects
│   │   │   ├── model/       # Entity classes
│   │   │   └── repository/  # Repository pattern
│   │   ├── ui/
│   │   │   ├── MainActivity.kt
│   │   │   ├── AddPasswordActivity.kt
│   │   │   ├── adapter/     # RecyclerView adapters
│   │   │   └── viewmodel/   # MVVM ViewModels
│   │   ├── util/
│   │   │   ├── EncryptionUtil.kt
│   │   │   └── PreferencesManager.kt
│   │   └── SifreApp.kt
│   └── res/
│       ├── layout/          # XML layouts
│       ├── drawable/        # Icons
│       └── values/          # Resources
└── build.gradle.kts
```

## 🔄 Veri Akışı

```
User Input
    ↓
ViewModel (AddPasswordViewModel, MainViewModel)
    ↓
Repository (PasswordRepository)
    ↓
Encryption (EncryptionUtil)
    ↓
DAO (PasswordDao)
    ↓
Room Database (SifreDatabase)
    ↓
SQLite File
```

## 📚 Dependencies

Önemli kütüphaneler:

```gradle
// Material Design 3
com.google.android.material:material:1.12.0

// Room Database
androidx.room:room-runtime:2.6.1
androidx.room:room-ktx:2.6.1

// Encryption
androidx.security:security-crypto:1.1.0-alpha06

// Coroutines
org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1
```

## 🐛 Sorun Giderme

### "Gradle sync failed"
- File > Invalidate Caches > Invalidate and Restart

### Emulator çalışmıyor
- Android Studio > Device Manager > Yeni emulator oluştur

### Şifre şifrelenemez
- Master şifre boş olduğunu kontrol et
- EncryptionUtil'de hata mesajını oku

## 🚀 APK Oluşturma

### Release APK

```bash
# Terminal'de (Android Studio'nın Terminal'i)
./gradlew assembleRelease
```

APK konumu: `app/build/outputs/apk/release/app-release.apk`

### Unsigned APK (Test)

```bash
./gradlew assembleDebug
```

## 🔐 Güvenlik Not Defteri

- Master şifreni **hiç** yazma veya paylaşma
- Düzenli olarak şifrelerini güncelle
- Bu uygulama **internetsiz** çalıştığı için güvenli, ancak
- Cihazın kendisini güvenli tutmak önemli (bilinmeyen uygulamalar kurma vb.)

## 📝 TODO/Gelecek Özellikler

- [ ] Şifre göster/gizle butonu
- [ ] Şifre generator
- [ ] Kategoriler/Tags
- [ ] Arama fonksiyonu
- [ ] Dark mode desteği
- [ ] Biyometrik (Fingerprint) giriş
- [ ] Yedekleme (encrypted)
- [ ] Otomatik logout timer
- [ ] Şifre kuvveti göstergesi

## 📄 Lisans

Bu proje kişisel kullanım içindir.

## 👨‍💻 Geliştiriciler

Şifre Yöneticisi - Kotlin Android

---

**Sorular veya öneriler için**: Lütfen geri bildirim ver! 🎉
