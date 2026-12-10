# BIL 002 Dönem Projesi Test Raporu

**Öğrenci Adı:**
Aynur Yıldız

**Öğrenci No:**
24010903084

**Tarih:**

**Kısım 1 Repo URL (BankAccount):**
https://github.com/aynuryldz/bil002-bankaccount

**Kısım 2 Repo URL (Selenium + Cucumber):**

---

# KISIM 1 — BankAccount API Testleri

## 1. Statik Test Sonuçları
(SonarQube / Checkstyle bulguları)

| # | Araç | Dosya:Satır | Kural / Bulgu | Önem | Yorum |
|---|------|-------------|---------------|------|-------|
| 1 | | | | | |

---

## 2. Kara Kutu Test Vakaları

### 2.1 Denklik Sınıfı Tablosu

| Test ID | Giriş | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| EP-01 | ACTIVE hesap, 1000 TL bakiye, 500 TL yatırma | Bakiye 1500 TL olmalı | Bakiye 1500 TL oldu, durum ACTIVE kaldı | ✔ |
| EP-02 | ACTIVE hesap, 0 TL yatırma | İşlem reddedilmeli | İstisna fırlatılmadı | ✘ (H-01) |
| EP-03 | ACTIVE hesap, -500 TL yatırma | İşlem reddedilmeli, bakiye ve durum değişmemeli | İşlem reddedildi, bakiye ve durum değişmedi | ✔ |
| EP-04 | FROZEN hesap, 500 TL yatırma | İşlem reddedilmeli, bakiye ve durum değişmemeli | İşlem reddedildi, bakiye ve durum değişmedi | ✔ |
| EP-05 | CLOSED hesap, 500 TL yatırma | İşlem reddedilmeli, bakiye ve durum değişmemeli | İşlem reddedildi, bakiye ve durum değişmedi | ✔ |
| EP-06 | PREMIUM hesap türü | Hesap oluşturulmalı | PREMIUM hesap oluşturuldu | ✔ |
| EP-07 | GOLD hesap türü | Reddedilmeli | Reddedildi | ✔ |
| EP-08 | standard hesap türü | Reddedilmeli | Reddedildi | ✔ |
| EP-09 | null hesap türü | Reddedilmeli | Reddedildi | ✔ |

### Test ID ve Metot Eşleştirmeleri

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| EP-01 | deposit_gecerliMiktar_basarili | R-2.5 |
| EP-02 | deposit_sifirMiktar_reddedilmeli | R-2.2 |
| EP-03 | deposit_negatifMiktar_reddedilmeli | R-2.2, G-4 |
| EP-04 | deposit_dondurulmusHesap_reddedilmeli | R-2.3, G-4 |
| EP-05 | deposit_kapaliHesap_reddedilmeli | R-2.3, G-4 |
| EP-06 | createAccount_premiumHesap_basarili | R-1.2 |
| EP-07 | createAccount_gecersizHesapTuru_reddedilmeli | R-1.2 |
| EP-08 | createAccount_kucukHarfHesapTuru_reddedilmeli | R-1.2 |
| EP-09 | createAccount_nullHesapTuru_reddedilmeli | R-1.2 |

EP-02 testinde istisna doğrulaması başarısız olduğu için
G-4 kontrollerine ulaşılamamıştır.

[İlk dört başarılı EP testinin sonucu](img/EP-test-sonuclari.png)

### 2.2 Sınır Değer Analizi Tablosu

| Test ID | Değişken | Sınır | Test Değeri | Beklenen | Gerçekleşen | Sonuç |
|---------|----------|-------|-------------|----------|-------------|-------|
| BVA-01 | | | | | | ✔ / ✘ |

### 2.3 Karar Tablosu

| Koşul / Eylem | K1 | K2 | K3 | K4 | ... |
|---------------|----|----|----|----|-----|
| **Koşul:** | | | | | |
| **Eylem:** | | | | | |
| Test ID | | | | | |
| Sonuç | | | | | |

### 2.4 Durum Geçiş Tablosu

| Test ID | Başlangıç Durumu | Olay | Beklenen Durum | Gerçekleşen Durum | Sonuç |
|---------|------------------|------|----------------|-------------------|-------|
| ST-01 | | | | | ✔ / ✘ |

---

## 3. Beyaz Kutu Test Sonuçları
(JaCoCo ekran görüntüsü ve açıklama)

- Branch Coverage: %
- Statement Coverage: %

| Metot | Dal (koşul) | Test Metodu | Kapsandı mı? |
|-------|-------------|-------------|--------------|
| | | | |

---

## 4. TDD Uygulaması
(Hangi özellik için, nasıl uygulandı)

- **Özellik:**
- **Kırmızı (Red):** Yazılan başarısız test ve hata çıktısı
- **Yeşil (Green):** Testi geçiren en küçük kod değişikliği
- **Yeniden düzenleme (Refactor):** Yapılan iyileştirme
- **İlgili commit'ler:**

---

## 5. BDD Senaryoları
(Feature dosyalarının listesi ve açıklamaları)

| Feature Dosyası | Senaryo Sayısı | Açıklama | Sonuç |
|-----------------|----------------|----------|-------|
| | | | |

---

## 6. Entegrasyon ve API Testleri
(Postman koleksiyonu özeti)

| Test ID | Metot | Endpoint | Beklenen Kod | Gerçekleşen Kod | Sonuç |
|---------|-------|----------|--------------|-----------------|-------|
| API-01 | | | | | ✔ / ✘ |

---

## 7. Performans Testi Sonuçları
(JMeter raporu özeti, grafik)

| Senaryo | Kullanıcı Sayısı | Ort. Yanıt Süresi (ms) | 90p (ms) | Throughput (istek/sn) | Hata % |
|---------|------------------|------------------------|----------|-----------------------|--------|
| | | | | | |

---

## 8. CI/CD Pipeline
(GitHub Actions ekran görüntüsü)

---

## 9. Bulunan Hatalar

| Hata No | Açıklama | Hangi Teknikle Bulundu | Etki Seviyesi |
|---|---|---|---|
| H-01 | Sıfır TL yatırma işleminin reddedilmemesi | Denklik Sınıfı Bölümleme (EP) | Orta |

### H-01 — Sıfır Tutar Yatırma Hatası

| Alan | Açıklama |
|---|---|
| Hata No | H-01 |
| Açıklama | Sıfır TL tutarında para yatırma işleminin reddedilmemesi. |
| İhlal edilen gereksinim | R-2.2 |
| Yeniden üretme adımları | 1. STANDARD türünde 1000 TL bakiyeli hesap oluşturulur. 2. Hesaba 0 TL yatırılmaya çalışılır. |
| Beklenen davranış | İşlem reddedilmeli ve istisna fırlatılmalıdır. |
| Gerçekleşen davranış | Beklenen istisna fırlatılmamıştır. |
| Yakalayan test | AccountServiceBlackBoxTest.deposit_sifirMiktar_reddedilmeli |
| Hangi teknikle bulundu | Denklik Sınıfı Bölümleme (EP) |
| Etki seviyesi | Orta |
| Test etiketi | `@Tag("hata")` |

**Hata kanıtı:**

![H-01 test sonucu](img/H-01-sifir-tutar-hatasi.png)

---

> Her hata için: ilgili gereksinim kodu (örn. R-3.4), hatayı yakalayan test metodu ve
> beklenen / gerçekleşen davranışı belirtin.

---

## 10. Sonuç ve Değerlendirme
