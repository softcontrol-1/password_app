# 🔐 Şifre Yöneticisi - Android

Kotlin ile yazılmış, şifrelerinizi güvenli bir şekilde yönetmek için tasarlanmış Android uygulaması.

## ✨ Özellikler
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



## 🔐 Güvenlik Not Defteri

- Bu uygulama **internetsiz** çalıştığı için güvenli, ancak
 Cihazın kendisini güvenli tutmak önemli (bilinmeyen uygulamalar kurma vb.)


## 📄 Lisans

Bu proje kişisel kullanım içindir.


**Sorular veya öneriler için**: Lütfen geri bildirim ver! 🎉
