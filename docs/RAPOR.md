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

Sınır değer analizi kapsamında para yatırma tutarının alt
sınırı, STANDARD ve PREMIUM hesapların para yatırma
limitleri, tam bakiye çekimi ve günlük para çekme limitleri
test edilmiştir. Her sınır için sınırın altındaki, sınırdaki
ve sınırın üzerindeki değerler değerlendirilmiştir.

| Test ID | Değişken | Sınır (TL) | Test Değeri (TL) | Beklenen | Gerçekleşen | Sonuç |
|---|---|---:|---:|---|---|---|
| BVA-01 | Yatırma tutarı | 0 | 0 | İşlem reddedilmeli | İşlem kabul edildi | FAIL (H-01) |
| BVA-02 | Yatırma tutarı | 0 | 0.01 | Bakiye 1000.01 | Bakiye 1000.01 | PASS |
| BVA-03 | Yatırma tutarı | 0 | -0.01 | İşlem reddedilmeli | İşlem reddedildi | PASS |
| BVA-04 | STANDARD yatırma limiti | 10000 | 10000 | Bakiye 11000 | Bakiye 11000 | PASS |
| BVA-05 | STANDARD yatırma limiti | 10000 | 10000.01 | İşlem reddedilmeli | İşlem reddedildi | PASS |
| BVA-06 | STANDARD yatırma limiti | 10000 | 9999.99 | Bakiye 10999.99 | Bakiye 10999.99 | PASS |
| BVA-07 | PREMIUM yatırma limiti | 50000 | 50000 | Bakiye 51000 | Bakiye 51000 | PASS |
| BVA-08 | PREMIUM yatırma limiti | 50000 | 50000.01 | İşlem reddedilmeli | İşlem reddedildi | PASS |
| BVA-09 | PREMIUM yatırma limiti | 50000 | 49999.99 | Bakiye 50999.99 | Bakiye 50999.99 | PASS |
| BVA-10 | Tam bakiye çekimi | 1000 | 1000 | Bakiye 0 | InsufficientBalanceException | FAIL (H-02) |
| BVA-11 | Tam bakiye çekimi | 1000 | 1000.01 | İşlem reddedilmeli | İşlem reddedildi | PASS |
| BVA-12 | Tam bakiye çekimi | 1000 | 999.99 | Bakiye 0.01 | Bakiye 0.01 | PASS |
| BVA-13 | STANDARD günlük çekim | 5000 | 5000 | Bakiye 5000 | Bakiye 5000 | PASS |
| BVA-14 | STANDARD günlük çekim | 5000 | 5000.01 | İşlem reddedilmeli | İşlem reddedildi | PASS |
| BVA-15 | STANDARD günlük çekim | 5000 | 4999.99 | Bakiye 5000.01 | Bakiye 5000.01 | PASS |
| BVA-16 | PREMIUM günlük çekim | 20000 | 20000 | Bakiye 20000 | LimitExceededException | FAIL (H-03) |
| BVA-17 | PREMIUM günlük çekim | 20000 | 20000.01 | İşlem reddedilmeli | İşlem reddedildi | PASS |
| BVA-18 | PREMIUM günlük çekim | 20000 | 19999.99 | Bakiye 20000.01 | Bakiye 20000.01 | PASS |

#### Test ID ve Test Metodu Eşleştirmeleri

Test sınıfı: `AccountServiceBlackBoxTest`

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| BVA-01 | `deposit_sifirTL_sinirDegeri` | R-2.2, G-4 |
| BVA-02 | `deposit_birKurus_minimumGecerli` | R-2.2, R-2.5, G-1 |
| BVA-03 | `deposit_sifirinAlti_reddedilmeli` | R-2.2, G-4 |
| BVA-04 | `deposit_standartMaksimum_10000TL` | R-2.4, R-2.5 |
| BVA-05 | `deposit_standartMaksimumuAsan_10001TL` | R-2.4, G-4 |
| BVA-06 | `deposit_standartMaksimumunAlti_basarili` | R-2.4, R-2.5 |
| BVA-07 | `deposit_premiumMaksimum_50000TL` | R-2.4, R-2.5 |
| BVA-08 | `deposit_premiumMaksimumuAsan_reddedilmeli` | R-2.4, G-4 |
| BVA-09 | `deposit_premiumMaksimumunAlti_basarili` | R-2.4, R-2.5 |
| BVA-10 | `withdraw_tamBakiye_cekilebilmeli` | R-3.4, R-3.6 |
| BVA-11 | `withdraw_bakiyedenFazla_reddedilmeli` | R-3.4, G-4 |
| BVA-12 | `withdraw_bakiyeninAlti_basarili` | R-3.4, R-3.6 |
| BVA-13 | `withdraw_standartGunlukLimit_5000TL` | R-3.5, R-3.6 |
| BVA-14 | `withdraw_standartGunlukLimitiAsan_reddedilmeli` | R-3.5, G-4 |
| BVA-15 | `withdraw_standartGunlukLimitinAlti_basarili` | R-3.5, R-3.6 |
| BVA-16 | `withdraw_premiumGunlukLimit_20000TL` | R-3.5, R-3.6 |
| BVA-17 | `withdraw_premiumGunlukLimitiAsan_reddedilmeli` | R-3.5, G-4 |
| BVA-18 | `withdraw_premiumGunlukLimitinAlti_basarili` | R-3.5, R-3.6 |
#### Sınır Değer Analizi Değerlendirmesi

Toplam 18 sınır değer testi gerçekleştirilmiştir.

- Başarılı test sayısı: 15
- Başarısız test sayısı: 3
- Başarı oranı: %83,33

STANDARD hesaplarda günlük 5000 TL çekim sınırı doğru
çalışmaktadır. PREMIUM hesaplarda ise günlük 20000 TL
sınırına eşit toplam çekim tutarı hatalı biçimde
reddedilmektedir.

Ayrıca sıfır tutarlı para yatırma işleminin kabul edilmesi
ve hesabın mevcut bakiyesinin tamamının çekilememesi
gereksinim ihlali olarak tespit edilmiştir.

H-01 hatası hem denklik sınıfı bölümleme hem de sınır
değer analizi tekniği ile tespit edilmiştir. Aynı hata
olduğundan ayrı bir hata numarası oluşturulmamıştır.

Başarısız testler @Tag("hata") ile işaretlenmiş ve
uygulamanın kaynak koduna müdahale edilmemiştir.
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
| H-01 | Sıfır TL yatırma işleminin reddedilmemesi | EP, BVA | Orta |
| H-02 | Hesap bakiyesinin tamamının çekilememesi | BVA | Orta |
| H-03 | PREMIUM günlük çekim limitine eşit tutarın reddedilmesi | BVA | Orta |

### H-01 — Sıfır tutarlı para yatırma işleminin kabul edilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-01 |
| Açıklama | Sıfır TL tutarındaki para yatırma işlemi hatalı şekilde kabul edilmektedir. |
| İhlal edilen gereksinim | R-2.2 |
| Yeniden üretme adımları | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. Hesaba 0 TL yatırmayı dene. |
| Beklenen | İşlem reddedilmeli ve hata fırlatılmalıdır. |
| Gerçekleşen | İşlem kabul edilmiş ve beklenen hata fırlatılmamıştır. |
| Yakalayan test | `AccountServiceBlackBoxTest.deposit_sifirMiktar_reddedilmeli` ve `AccountServiceBlackBoxTest.deposit_sifirTL_sinirDegeri` |
| Test ID | EP-02, BVA-01 |
| Hangi teknikle bulundu | Denklik Sınıfı Bölümleme (EP), Sınır Değer Analizi (BVA) |
| Etki seviyesi | Orta |

Her iki test de `@Tag("hata")` ile işaretlenmiştir.

G-4 kapsamındaki bakiye ve durum kontrollerine,
beklenen istisna oluşmadığı için ulaşılamamıştır.

![H-01 Hata Kanıtı](img/H-01-sifir-tutar-hatasi.png) 

### H-02 — Hesap bakiyesinin tamamının çekilememesi

| Alan | Açıklama |
|---|---|
| Hata No | H-02 |
| Açıklama | Hesabın mevcut bakiyesine eşit tutardaki para çekme işlemi hatalı şekilde reddedilmektedir. |
| İhlal edilen gereksinim | R-3.4 |
| Yeniden üretme adımları | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. Hesaptan 1000 TL çekmeyi dene. |
| Beklenen | Para çekme işlemi başarılı olmalı ve hesap bakiyesi 0 TL olmalıdır. |
| Gerçekleşen | InsufficientBalanceException (Yetersiz bakiye) hatası fırlatılmıştır. |
| Yakalayan test | `AccountServiceBlackBoxTest.withdraw_tamBakiye_cekilebilmeli` |
| Test ID | BVA-10 |
| Hangi teknikle bulundu | Sınır Değer Analizi (BVA) |
| Etki seviyesi | Orta |

Test sonucu:

Tests run: 1, Failures: 0, Errors: 1, Skipped: 0

Test `@Tag("hata")` ile işaretlenmiştir.
Hata tekrar çalıştırılarak doğrulanmıştır.

![H-01 EP-02 Hata Kanıtı](img/H-01-sifir-tutar-hatasi.png)

![H-01 BVA-01 Hata Kanıtı](img/BVA-01-H-01.png)

### H-03 — PREMIUM günlük çekim limitine eşit tutarın reddedilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-03 |
| Açıklama | PREMIUM hesaplarda günlük toplam çekim tutarı 20000 TL olduğunda işlem hatalı şekilde reddedilmektedir. |
| İhlal edilen gereksinim | R-3.5, Bölüm 3 |
| Yeniden üretme adımları | 1. 40000 TL bakiyeli PREMIUM hesap oluştur. 2. Hesaptan 12000 TL çek. 3. Aynı gün içerisinde 8000 TL daha çekmeyi dene. |
| Beklenen | İkinci çekim kabul edilmeli ve hesap bakiyesi 20000 TL olmalıdır. |
| Gerçekleşen | İkinci çekimde LimitExceededException (Günlük çekim limiti aşıldı: 20000.0 TL) hatası fırlatılmıştır. |
| Yakalayan test | `AccountServiceBlackBoxTest.withdraw_premiumGunlukLimit_20000TL` |
| Test ID | BVA-16 |
| Hangi teknikle bulundu | Sınır Değer Analizi (BVA) |
| Etki seviyesi | Orta |

Günlük toplam çekim talebi 12000 + 8000 = 20000 TL'dir.
Gereksinime göre limit kapsayıcı olmasına rağmen işlem
reddedilmiştir.

Test `@Tag("hata")` ile işaretlenmiştir.

![H-03 Hata Kanıtı](img/H-03-premium-gunluk-limit-hatasi.png)
> Her hata için: ilgili gereksinim kodu (örn. R-3.4), hatayı yakalayan test metodu ve
> beklenen / gerçekleşen davranışı belirtin.

---

## 10. Sonuç ve Değerlendirme
