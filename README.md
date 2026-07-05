# 📚 KutuphaneKitapKayitOtomasyonu

[![Java](https://img.shields.io/badge/Java-21-orange.svg?style=flat-square&logo=java)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg?style=flat-square&logo=mysql)](https://www.mysql.com/)
[![Swing](https://img.shields.io/badge/GUI-Swing-red.svg?style=flat-square)](#)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=flat-square)](LICENSE)

Java Swing ve MySQL kullanılarak geliştirilmiş, kütüphane yöneticilerinin kitap kayıtlarını, üye bilgilerini ve emanet (ödünç alma) işlemlerini dijital ortamda yönetmesini sağlayan kapsamlı bir masaüstü otomasyon sistemidir.

---

## 🚀 Özellikler

- **Güvenli Yönetici Girişi:** Admin yetkilendirmesi (Kullanıcı Adı ve Şifre) ile sisteme güvenli erişim.
- **Yeni Yönetici Kaydı:** Mevcut yöneticiler tarafından yeni admin hesaplarının oluşturulabilmesi.
- **Kitap Kayıt Yönetimi (CRUD):** 
  - Kütüphaneye yeni kitap ekleme.
  - Kitap bilgilerini güncelleme (Kitap adı, yazar vb.).
  - Mevcut kitap kayıtlarını silme.
  - Dinamik arama ve filtreleme özellikleri.
- **Emanet / Ödünç Takibi:** Kitapların hangi üyeye (Ad/Soyad, Telefon No) hangi tarihte emanet verildiğinin kaydı ve takibi.
- **İlişkisel Veritabanı:** MySQL veritabanı entegrasyonu sayesinde verilerin kalıcı (persistent) ve güvenli saklanması.

---

## 🛠️ Teknolojiler ve Kütüphaneler

- **Dil:** Java (JDK 8 veya üzeri)
- **Arayüz (GUI):** Java Swing (JFrame, JDialog, JTable vb.)
- **Veritabanı:** MySQL
- **Bağlantı Arayüzü:** JDBC (Java Database Connectivity) / Connector/J

---

## 📁 Proje Yapısı

```
KutuphaneKitapKayitOtomasyonu/
│
├── src/
│   ├── Database.java             # MySQL bağlantı ayarları ve sabitler
│   ├── KayitIslemleri.java       # SQL sorguları ve veritabanı CRUD işlemleri
│   ├── Kayit.java                # Kitap ve Üye veri modeli (Model)
│   ├── GirisYapEkrani.java/.form # Kullanıcı giriş arayüzü
│   ├── KayitEkrani.java/.form    # Ana yönetim paneli arayüzü
│   └── YeniAdminOlustur.java/.form # Yeni admin ekleme arayüzü
│
├── kutuphane.sql                 # Veritabanı şeması ve örnek veriler
└── README.md                     # Proje dökümantasyonu
```

---

## 📊 Veritabanı Şeması (MySQL)

Sistem iki ana tablo üzerine kurulmuştur:
1. **`adminpanel`:** Yönetici giriş bilgilerini (`username`, `password`) tutar.
2. **`kitapkayit`:** Kitap bilgilerini ve ödünç alan kişilerin detaylarını tutar:
   - `ID` (Primary Key, Auto Increment)
   - `kitapAd` (Kitap Adı)
   - `kitapYazar` (Kitabın Yazarı)
   - `kisiAdSoyad` (Ödünç Alan Üye)
   - `telNo` (Üye Telefon Numarası)
   - `tarih` (Ödünç Verme Tarihi)

---

## ⚙️ Kurulum ve Çalıştırma

### 1. Önkoşullar
* Bilgisayarınızda **Java JDK** (sürüm 8 veya üstü) kurulu olmalıdır.
* Bilgisayarınızda **MySQL Server** kurulu ve çalışır durumda olmalıdır.

### 2. Veritabanının Hazırlanması
1. MySQL sunucunuza bağlanın (örneğin XAMPP veya MySQL Workbench aracılığıyla).
2. `kutuphane` adında yeni bir veritabanı oluşturun:
   ```sql
   CREATE DATABASE kutuphane;
   ```
3. Proje dizininde yer alan `kutuphane.sql` dosyasını bu veritabanında çalıştırarak (import ederek) gerekli tabloları ve örnek verileri yükleyin.

### 3. Veritabanı Bağlantı Ayarları
`src/Database.java` dosyasını açarak MySQL sunucunuza uygun bilgileri güncelleyin:
```java
public class Database {
    public static final String kullanici_adi = "root";   // MySQL Kullanıcı Adınız
    public static final String parola = "parolanız";     // MySQL Parolanız
    public static final String database_ismi = "kutuphane";
    public static final String host = "localhost";
    public static final int port = 3306;
}
```

### 4. Derleme ve Çalıştırma
Projeyi favori IDE'nizde (NetBeans, IntelliJ IDEA veya Eclipse) açıp `GirisYapEkrani.java` sınıfını çalıştırarak uygulamayı başlatabilirsiniz.

**Varsayılan Yönetici Giriş Bilgileri:**
- **Kullanıcı Adı:** `admin`
- **Parola:** `admin`

---

## 📝 Lisans

Bu proje **MIT Lisansı** altında lisanslanmıştır. Detaylar için `LICENSE` dosyasına göz atabilirsiniz.
