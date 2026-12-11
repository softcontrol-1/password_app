# 🔐 Şifre Yöneticisi - Android

Kotlin ile yazılmış, şifrelerinizi güvenli bir şekilde yönetmek için tasarlanmış Android uygulaması.

## ✨ Özellikler
- **AES-256-GCM şifreleme**: Şifreler, anahtarı Android KeyStore'da duran AES-256-GCM ile şifrelenerek saklanır
- **Uygulama kilidi**: Açılışta ve 30 saniyeden uzun arka planda kalınca parmak izi/yüz veya cihaz PIN'i ister
- **Ekran görüntüsü engeli**: Şifre ekranları ekran görüntüsünde ve son uygulamalar önizlemesinde görünmez
- **Güvenli pano**: Kopyalanan şifre hassas olarak işaretlenir ve 30 saniye sonra panodan silinir
- **Emoji Sistemi**: 2 emoji kombinasyonu ile şifrelerinizi tanımlayın
  - Örnek: 💰🔐 = Banka hesabı
  - Örnek: 📱💬 = WhatsApp
- **Uygulama ikonları**: Google, Gmail, YouTube ve diğer popüler hizmetler için ikon seçin; listede yoksa iki emoji kullanın
- **Yedek dışa aktarma**: Ayarlar menüsünden tüm kayıtları ve şifre geçmişini metin dosyasına aktarın
- **Koyu tema**: Ayarlar menüsünden açıp kapatın
- **Offline İşlem**: İnternet bağlantısı olmadan tam çalışır
- **SQLite Database**: Verilerin tümü cihazda depolanır
- **Material Design 3**: Modern ve kullanıcı dostu arayüz

## 🛠️ Teknoloji Stack

- **Language**: Kotlin
- **Database**: SQLite + Room
- **Encryption**: javax.crypto AES-256-GCM + Android KeyStore
- **Kilit**: androidx.biometric (BiometricPrompt)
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
5. Popüler bir uygulama ikonu seçin veya listede yoksa 2 emoji seçin
6. "Kaydet" butonuna tıkla

### Şifreleri Yedekleme
1. Ana ekrandaki sağ üst ayarlar simgesine dokunun
2. "Şifreleri dışa aktar" seçeneğini seçin ve uyarıyı onaylayın
3. Dosya konumunu seçin

Yedek dosyası şifreleri okunabilir, şifresiz metin olarak içerir. Dosyayı güvenli bir yerde saklayın ve başkalarıyla paylaşmayın.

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
│   │   ├── security/
│   │   │   ├── AppLock.kt         # Kilit durumu ve zaman aşımı
│   │   │   ├── LockActivity.kt    # Biyometrik kilit ekranı
│   │   │   └── SecureActivity.kt  # FLAG_SECURE + kilit kontrolü
│   │   ├── util/
│   │   │   ├── AppIconUtil.kt
│   │   │   ├── ClipboardUtil.kt
│   │   │   └── EncryptionUtil.kt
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

- Uygulama internete hiç bağlanmaz; veriler buluta yedeklenmez.
- Uygulama kilidi cihazın ekran kilidine dayanır. Telefonda ekran kilidi yoksa uygulama da kilitlenemez.
- Şifre geçmişindeki eski şifreler yalnızca göz simgesine dokunulduğunda görünür.
- Dışa aktarılan yedek dosyası şifresizdir; güvenli bir yerde saklayın.


## 📄 Lisans

Bu proje kişisel kullanım içindir.


**Sorular veya öneriler için**: Lütfen geri bildirim ver! 🎉
