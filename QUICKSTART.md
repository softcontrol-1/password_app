# ⚡ Hızlı Başlangıç

## 1️⃣ Android Studio'da Projeyi Aç

1. Android Studio'yu aç
2. `File > Open` 
3. `c:\Users\Bunyamin\Desktop\şifre` klasörünü seç
4. "Trust Project" tıkla

## 2️⃣ Gradle Sync Yap

Proje açıldığında Android Studio size sorabilir:
- Gradle sync gerekse, "Sync Now" tıkla
- Dependencies indirilecek (ilk kez biraz zaman alır)

## 3️⃣ Virtual Cihaz Oluştur (varsa Geç)

Eğer emulator yoksa:
1. `Tools > Device Manager`
2. `+ Create Device`
3. `Pixel 5` seç
4. `Android 15` (API 35) seç
5. `Finish`

## 4️⃣ Uygulamayı Çalıştır

```
Keyboard: Ctrl + Shift + F10
veya
Menu: Run > Run 'app'
```

## 5️⃣ İlk Adımlar

### ✅ Giriş
- Master Şifre gir: `sifremin123`
- "Giriş Yap" tıkla

### ✅ Şifre Ekle
- "➕ Şifre Ekle" tıkla
- **Uygulama Adı**: Discord
- **Kullanıcı Adı**: user@example.com
- **Şifre**: mySecurePassword
- **Emoji 1**: 💬 seç
- **Emoji 2**: 🎮 seç
- "Kaydet" tıkla

### ✅ Şifre Kopyala
- Listede "Discord" (💬🎮) satırını bul
- 📋 ikonuna tıkla
- Şifre panoya kopyalandı ✓

### ✅ Çıkış
- "Çıkış" tıkla
- Şifre temizlenecek, login gerekli

## 🎯 Emoji Seçme Tıpları

Mantıklı kombinasyonlar:

| Platform | Emoji 1 | Emoji 2 | Anlamı |
|----------|---------|---------|--------|
| Discord | 💬 | 🎮 | Sohbet + Oyun |
| Gmail | 📧 | 💻 | Mail + Bilgisayar |
| Twitter | 📱 | 🐦 | Sosyal + Kuş |
| Banka | 🏦 | 💳 | Banka + Kart |
| GitHub | 👨‍💻 | 💾 | Geliştirici + Kod |
| Spotify | 🎵 | 🎧 | Müzik + Kulaklık |

## ❓ Sorun Mu Var?

### Emulator başlamıyor
```
Tools > Device Manager > Seçili device'ı sil > Yenisini oluştur
```

### Kotlin hatası
```
File > Invalidate Caches > Invalidate and Restart
```

### Veritabanı hatası
```
// Uygulamayı silip, yeniden kur
// Şifrelerin hepsi silinecek (Master şifre unutulmuş ise)
```

## 📚 Öğrendiklerimiz

✅ Master şifre sistemi
✅ AES-256 encryption
✅ SQLite database (Room)
✅ Material Design 3
✅ MVVM architecture
✅ Coroutines

## 🚀 Sonraki Adımlar

1. **Şifre Generator** ekle
2. **Arama** fonksiyonu
3. **Dark Mode** support
4. **Biyometrik** giriş
5. **Şifre import/export**

---

**Eğer her şey çalıştıysa, tebrikler! 🎉**
