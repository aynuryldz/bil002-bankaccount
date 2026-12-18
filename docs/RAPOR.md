# BIL 002 Dönem Projesi Test Raporu

**Öğrenci Adı:** Aynur Yıldız

**Öğrenci No:** 24010903084

**Tarih:** 18.12.2026

**Kısım 1 Repo URL (BankAccount):** [https://github.com/aynuryldz/bil002-bankaccount](https://github.com/aynuryldz/bil002-bankaccount)

**Kısım 2 Repo URL (Selenium + Cucumber):** [https://github.com/aynuryldz/bil002-selenium](https://github.com/aynuryldz/bil002-selenium)

---

# KISIM 1 — BankAccount API Testleri

## 1. Statik Test Sonuçları
(SonarQube / Checkstyle bulguları)

| # | Araç | Dosya:Satır | Kural / Bulgu | Önem | Yorum |
|---|------|-------------|---------------|------|-------|
| 1 | Checkstyle | - | Kural ihlali bulunmadı | - | BUILD SUCCESS, 0 ihlal |

Statik kod analizi Checkstyle kullanılarak gerçekleştirilmiştir.

Çalıştırılan komut: `mvn checkstyle:check`

- Kontrol tarihi: 14.12.2026
- Tespit edilen ihlal sayısı: 0
- Çalıştırma sonucu: BUILD SUCCESS

Checkstyle tarafından denetlenen kurallar kapsamında
herhangi bir ihlal tespit edilmemiştir.

![Checkstyle Test Sonuçları](img/Checkstyle-test-sonuclari.png)

Beyaz kutu testleri tamamlandıktan sonra Checkstyle
kontrolü tekrarlanmıştır. Herhangi bir kural ihlali
tespit edilmemiştir.

![Beyaz Kutu Sonrası Checkstyle Sonucu](img/Checkstyle-beyaz-kutu-test-sonuclari.png)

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

![İlk dört başarılı EP testinin sonucu](img/EP-test-sonuclari.png)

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

Karar tablosu tekniği kapsamında transfer işlemleri ve
hesap türlerine bağlı limit kuralları değerlendirilmiştir.
Test senaryoları R-4.3, R-4.4, R-4.5, R-4.6, R-2.4,
R-3.5, G-4 ve G-5 gereksinimleri esas alınarak
oluşturulmuştur.

#### 2.3.1 Transfer Karar Tablosu

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 | K7 | K8 |
|---|---|---|---|---|---|---|---|---|
| Kaynak hesap durumu | ACTIVE | FROZEN | ACTIVE | ACTIVE | ACTIVE | ACTIVE | CLOSED | ACTIVE |
| Hedef hesap durumu | ACTIVE | ACTIVE | FROZEN | ACTIVE | ACTIVE | CLOSED | ACTIVE | ACTIVE |
| Aynı hesap mı? | Hayır | Hayır | Hayır | Evet | Hayır | Hayır | Hayır | Hayır |
| Kaynak bakiye yeterli mi? | Evet | Evet | Evet | Evet | Hayır | Evet | Hayır | Evet |
| Tam bakiye transferi mi? | Hayır | Hayır | Hayır | Hayır | Hayır | Hayır | Hayır | Evet |
| Beklenen eylem | Kabul | Ret | Ret | Ret | Ret | Ret | Ret | Kabul |
| Gerçekleşen eylem | Kabul | Ret | Kabul | Kabul | Ret | Kabul | Ret | Kabul |
| Test ID | DT-01 | DT-02 | DT-03 | DT-04 | DT-05 | DT-06 | DT-07 | DT-08 |
| Sonuç | PASS | PASS | FAIL (H-04) | FAIL (H-05) | PASS | FAIL (H-04) | PASS | PASS |

Reddedilen transfer işlemlerinde G-4 ve G-5 gereği
kaynak ve hedef hesapların bakiyelerinin ve durumlarının
değişmemesi beklenmektedir.

DT-03, DT-04 ve DT-06 testlerinde beklenen istisna
fırlatılmadığı için sonraki bakiye ve durum
doğrulamalarına ulaşılamamıştır.

R-7.2 gereksinimine göre hesap kapatılırken bakiyesi
sıfır olmalıdır. DT-07 senaryosunda kaynak hesabın
başlangıç bakiyesi 0 TL olarak belirlenmiştir.

Bu nedenle hem kaynak hesabın CLOSED durumunda olması
hem de bakiyenin yetersiz olması transferin reddedilmesini
gerektirmektedir. Test başarılı olsa da kaynak hesap
durumu kontrolünü tek başına doğrulamamaktadır.

#### Test ID ve Test Metodu Eşleştirmeleri

Test sınıfı: `AccountServiceBlackBoxTest`

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| DT-01 | `transfer_ikisiDeAktif_basarili` | R-4.3, R-4.5, R-4.6, G-5 |
| DT-02 | `transfer_kaynakDondurulmus_reddedilmeli` | R-4.3, G-4, G-5 |
| DT-03 | `transfer_hedefDondurulmus_reddedilmeli` | R-4.3, G-4, G-5 |
| DT-04 | `transfer_ayniHesap_reddedilmeli` | R-4.4, G-4 |
| DT-05 | `transfer_yetersizBakiye_reddedilmeli` | R-4.5, G-4, G-5 |
| DT-06 | `transfer_hedefKapali_reddedilmeli` | R-4.3, G-4, G-5 |
| DT-07 | `transfer_kaynakKapali_reddedilmeli` | R-4.3, G-4, G-5 |
| DT-08 | `transfer_tamBakiye_basarili` | R-4.5, R-4.6, G-5 |

#### 2.3.2 Para Yatırma Limiti Karar Tablosu

R-2.4 gereksinimine göre STANDARD hesaplarda tek seferlik
para yatırma limiti 10000 TL, PREMIUM hesaplarda ise
50000 TL'dir.

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 |
|---|---|---|---|---|---|---|
| Hesap türü | STANDARD | STANDARD | STANDARD | PREMIUM | PREMIUM | PREMIUM |
| Yatırma tutarı (TL) | 9999.99 | 10000 | 10000.01 | 49999.99 | 50000 | 50000.01 |
| Limit aşıldı mı? | Hayır | Hayır | Evet | Hayır | Hayır | Evet |
| Beklenen eylem | Kabul | Kabul | Ret | Kabul | Kabul | Ret |
| Gerçekleşen eylem | Kabul | Kabul | Ret | Kabul | Kabul | Ret |
| Test ID | BVA-06 | BVA-04 | BVA-05 | BVA-09 | BVA-07 | BVA-08 |
| Sonuç | PASS | PASS | PASS | PASS | PASS | PASS |

Her iki hesap türünde de para yatırma limitlerinin
test edilen sınır değerlerinde gereksinime uygun
çalıştığı görülmüştür.

Mevcut BVA testleri karar tablosu kapsamında yeniden
kullanılmıştır. Aynı test senaryoları için tekrar
test metodu oluşturulmamıştır.

#### 2.3.3 Günlük Para Çekme Limiti Karar Tablosu

R-3.5 gereksinimine göre STANDARD hesaplarda günlük
çekim limiti 5000 TL, PREMIUM hesaplarda ise 20000 TL'dir.
Günlük başarılı çekimlerin toplamı dikkate alınmaktadır.

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 |
|---|---|---|---|---|---|---|
| Hesap türü | STANDARD | STANDARD | STANDARD | PREMIUM | PREMIUM | PREMIUM |
| Günlük toplam çekim talebi (TL) | 4999.99 | 5000 | 5000.01 | 19999.99 | 20000 | 20000.01 |
| Limit aşıldı mı? | Hayır | Hayır | Evet | Hayır | Hayır | Evet |
| Beklenen eylem | Kabul | Kabul | Ret | Kabul | Kabul | Ret |
| Gerçekleşen eylem | Kabul | Kabul | Ret | Kabul | Ret | Ret |
| Test ID | BVA-15 | BVA-13 | BVA-14 | BVA-18 | BVA-16 | BVA-17 |
| Sonuç | PASS | PASS | PASS | PASS | FAIL (H-03) | PASS |

STANDARD hesaplarda günlük çekim limiti test edilen
değerlerde doğru çalışmaktadır. PREMIUM hesaplarda ise
günlük limite eşit çekim tutarının reddedilmesi
H-03 gereksinim ihlali olarak tespit edilmiştir.

Mevcut sınır değer analizi testleri kullanılmıştır.
H-03 için yeni bir hata numarası oluşturulmamıştır.

#### Karar Tablosu Değerlendirmesi

Transfer işlemleri için iskeletteki 4 test metodu
doldurulmuş ve 4 yeni test metodu eklenmiştir.
Toplam 8 transfer testi gerçekleştirilmiştir.

- Başarılı transfer testi: 5
- Başarısız transfer testi: 3
- Transfer testleri başarı oranı: %62,5

Para yatırma ve günlük para çekme limitleri için
12 mevcut BVA testinden yararlanılmıştır.

Karar tablosu kapsamında toplam 20 test sonucu
değerlendirilmiştir.

- Başarılı test sonucu: 16
- Başarısız test sonucu: 4
- Başarı oranı: %80
- Doldurulan iskelet test metodu: 4
- Yeni eklenen test metodu: 4
- Yeniden kullanılan BVA testi: 12

Transfer testleri sonucunda aktif olmayan hedef hesaba
transfer yapılabilmesi ve aynı hesaba transfer
yapılabilmesi gereksinim ihlalleri olarak tespit edilmiştir.

DT-03 ve DT-06, R-4.3 gereksiniminin farklı durumlarda
ihlal edildiğini göstermektedir. İki bulgunun ortak
kök nedeni beyaz kutu aşamasında doğrulanmış ve
H-04 hata kaydı altında birleştirilmiştir.

DT-04 testinde R-4.4 gereksiniminin ihlal edildiği
tespit edilmiş ve H-05 hata kaydı oluşturulmuştur.

Başarısız testler @Tag("hata") ile işaretlenmiş,
uygulamanın kaynak koduna müdahale edilmemiştir.

### 2.4 Durum Geçiş Tablosu

Gereksinimler belgesinin 4.2 bölümünde belirtilen
tüm geçerli ve geçersiz durum geçişleri test edilmiştir.

| Test ID | Başlangıç Durumu | Olay | Beklenen Durum | Gerçekleşen Durum | Sonuç |
|---|---|---|---|---|---|
| ST-01 | ACTIVE | freezeAccount | FROZEN | FROZEN | PASS |
| ST-02 | ACTIVE | unfreezeAccount | Ret, ACTIVE | Ret, ACTIVE | PASS |
| ST-03 | ACTIVE | closeAccount (0 TL) | CLOSED | CLOSED | PASS |
| ST-04 | ACTIVE | closeAccount (1000 TL) | Ret, ACTIVE | Kapatma kabul edildi | FAIL (H-06) |
| ST-05 | FROZEN | freezeAccount | Ret, FROZEN | Dondurma kabul edildi | FAIL (H-07) |
| ST-06 | FROZEN | unfreezeAccount | ACTIVE | ACTIVE | PASS |
| ST-07 | FROZEN | closeAccount (0 TL) | CLOSED | CLOSED | PASS |
| ST-08 | FROZEN | closeAccount (1000 TL) | Ret, FROZEN | Kapatma kabul edildi | FAIL (H-06) |
| ST-09 | CLOSED | freezeAccount | Ret, CLOSED | Ret, CLOSED | PASS |
| ST-10 | CLOSED | unfreezeAccount | Ret, CLOSED | Ret, CLOSED | PASS |
| ST-11 | CLOSED | closeAccount | Ret, CLOSED | Ret, CLOSED | PASS |

#### Test ID ve Test Metodu Eşleştirmeleri

Test sınıfı: `AccountServiceBlackBoxTest`

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| ST-01 | `hesap_aktiftenDonduruldu` | R-5.1, R-5.2 |
| ST-02 | `hesap_aktifHesapDondurmaKaldirma_reddedilmeli` | R-6.1, G-4 |
| ST-03 | `hesap_aktiftenKapali` | R-7.1, R-7.2, R-7.3 |
| ST-04 | `hesap_aktifBakiyeliKapatma_reddedilmeli` | R-7.2, G-4 |
| ST-05 | `hesap_tekrarDondurma_reddedilmeli` | R-5.1, G-4 |
| ST-06 | `hesap_donduruldutanAktife` | R-6.1, R-6.2 |
| ST-07 | `hesap_dondurulmusHesapKapatma_bakiyeSifirsa` | R-7.1, R-7.2, R-7.3 |
| ST-08 | `hesap_dondurulmusBakiyeliKapatma_reddedilmeli` | R-7.2, G-4 |
| ST-09 | `hesap_kapaliHesapDondurma_reddedilmeli` | R-5.1, R-7.4, G-4 |
| ST-10 | `hesap_kapaliHesapYenidenAcilamaz` | R-6.1, R-7.4, G-4 |
| ST-11 | `hesap_tekrarKapatma_reddedilmeli` | R-7.1, G-4 |

#### Durum Geçiş Testlerinin Değerlendirilmesi

- Toplam test sayısı: 11
- Başarılı test sayısı: 8
- Başarısız test sayısı: 3
- Başarı oranı: %72,73
- Yeni hata kaydı sayısı: 2 (H-06 ve H-07)

ACTIVE ve FROZEN durumlarındaki bakiyeli hesapların
kapatılabildiği tespit edilmiştir. Bu iki bulgu R-7.2
gereksiniminin ihlali nedeniyle geçici olarak H-06
hata kaydı altında birleştirilmiştir.

FROZEN durumundaki hesabın tekrar dondurulabilmesi
R-5.1 gereksiniminin ihlali olarak H-07 hata kaydına
eklenmiştir.

Başarısız testlerde beklenen istisna fırlatılmadığı
için sonraki bakiye ve durum doğrulamalarına
ulaşılamamıştır.

Hata yakalayan üç test @Tag("hata") ile
işaretlenmiştir.
---
### Kara Kutu Testlerinin Genel Değerlendirilmesi

| Test Tekniği | Test Metodu Sayısı | Başarılı | Başarısız |
|---|---:|---:|---:|
| Denklik Sınıfı Bölümleme (EP) | 9 | 8 | 1 |
| Sınır Değer Analizi (BVA) | 18 | 15 | 3 |
| Karar Tablosu (DT) | 8 | 5 | 3 |
| Durum Geçiş Testi (ST) | 11 | 8 | 3 |
| Toplam | 46 | 36 | 10 |

- Toplam test metodu sayısı: 46
- Başarılı test sayısı: 36
- Hata yakalayan test sayısı: 10
- Başarı oranı: %78,26
- Oluşturulan hata kaydı sayısı: 7

Karar tablosundaki limit kuralları için daha önce
yazılan 12 BVA testinden yararlanılmıştır.
Bu testler toplam metot sayısına ikinci kez
eklenmemiştir.

EP-02 ve BVA-01 aynı test girdisini farklı test
teknikleri açısından değerlendirmektedir.

Kara kutu testleri uygulamanın kaynak kodu
incelenmeden, gereksinimler belgesi esas alınarak
tasarlanmıştır.

#### Etiketsiz Testlerin Toplu Sonucu

Çalıştırılan komut:

`mvn "-Dtest=AccountServiceBlackBoxTest" "-DexcludedGroups=hata" test`

- Tests run: 36
- Failures: 0
- Errors: 0
- Skipped: 0
- BUILD SUCCESS

![Kara Kutu Test Sonuçları](img/Kara-kutu-test-sonuclari.png)

#### Hata Etiketli Testlerin Toplu Sonucu

Çalıştırılan komut:

`mvn "-Dtest=AccountServiceBlackBoxTest" "-Dgroups=hata" "-DexcludedGroups=" test`

- Tests run: 10
- Failures: 8
- Errors: 2
- Skipped: 0
- BUILD FAILURE

Hata etiketli testlerin başarısız olması beklenen
bir sonuçtur. Bu testler uygulamanın gereksinimlere
aykırı davranışlarını göstermektedir.

![Kara Kutu Hata Test Sonuçları](img/Kara-kutu-hata-test-sonuclari.png)

## 3. Beyaz Kutu Test Sonuçları
(JaCoCo ekran görüntüsü ve açıklama)

AccountService ve TransactionService sınıflarının
kaynak kodları incelenerek beyaz kutu testleri
tasarlanmıştır. Koşulların doğru ve yanlış sonuçları,
metotların çalışma yolları ve gereksinimlere
uygunlukları değerlendirilmiştir.

Kapsama ölçümünde kara kutu ve beyaz kutu testlerinden
birlikte yararlanılmıştır.

### 3.1 Kod Kapsama Sonuçları
Bu kapsama ölçümü, kara kutu ve beyaz kutu testleri
tamamlandıktan sonra, TDD özelliği eklenmeden önce
gerçekleştirilmiştir.
Paket: `tr.edu.sakarya.bil002.service`

- Branch Coverage: %100
- Statement Coverage (satır kapsamı esas alınarak): %98,35
- Instruction Coverage: %98,55
- Method Coverage: %92,31
- Class Coverage: %100

| Kapsam Türü | Kapsanan | Kapsanmayan | Toplam | Oran |
|---|---:|---:|---:|---:|
| Branch | 48 | 0 | 48 | %100 |
| Instruction | 613 | 9 | 622 | %98,55 |
| Line | 119 | 2 | 121 | %98,35 |
| Method | 24 | 2 | 26 | %92,31 |
| Class | 2 | 0 | 2 | %100 |

### Sınıf Bazında Kapsama Sonuçları

| Sınıf | Kapsanan Dal | Kapsanmayan Dal | Branch Coverage | Instruction Coverage | Line Coverage |
|---|---:|---:|---:|---:|---:|
| AccountService | 48 | 0 | %100 | %98,38 | %98,13 |
| TransactionService | 0 | 0 | N/A | %100 | %100 |
| Service paketi | 48 | 0 | %100 | %98,55 | %98,35 |

TransactionService sınıfında JaCoCo tarafından
dal olarak sayılan bir karar yapısı bulunmadığından
Branch Coverage değeri N/A olarak gösterilmektedir.

JaCoCo doğrudan Statement Coverage metriği
sunmadığından raporda Line Coverage değeri
yaklaşık gösterge olarak kullanılmıştır.

![JaCoCo Service Paketi Kapsama Sonuçları](img/JaCoCo-service-kapsama.png)

Güncel JaCoCo CSV raporu Bölüm 3.6'da verilmiştir.

### 3.2 Dal ve Test Metodu Eşleştirmeleri

Aşağıdaki tabloda kaynak kodunda bulunan koşullar
ve bu koşulları çalıştıran test metotları verilmiştir.

EP, BVA, DT ve ST kodlu testler
AccountServiceBlackBoxTest sınıfına;

WB kodlu testler AccountServiceWhiteBoxTest
sınıfına aittir.

| Metot | Dal (koşul) | Test Metodu | Kapsandı mı? |
|---|---|---|---|
| createAccount | ownerName == null: doğru | WB-05 | Evet |
| createAccount | ownerName == null: yanlış | WB-06, EP-01 | Evet |
| createAccount | ownerName.isBlank(): doğru | WB-06 | Evet |
| createAccount | ownerName.isBlank(): yanlış | EP-01 | Evet |
| createAccount | !STANDARD.equals(accountType): doğru | EP-06, EP-07 | Evet |
| createAccount | !STANDARD.equals(accountType): yanlış | EP-01 | Evet |
| createAccount | !PREMIUM.equals(accountType): doğru | EP-07, EP-08, EP-09 | Evet |
| createAccount | !PREMIUM.equals(accountType): yanlış | EP-06 | Evet |
| createAccount | initialBalance != null: doğru | EP-01 | Evet |
| createAccount | initialBalance != null: yanlış | WB-07 | Evet |
| deposit | amount == null: doğru | WB-08 | Evet |
| deposit | amount == null: yanlış | EP-01, EP-03 | Evet |
| deposit | amount negatif | EP-03 | Evet |
| deposit | amount negatif değil | EP-01, EP-02 | Evet |
| withdraw | amount == null: doğru | WB-09 | Evet |
| withdraw | amount == null: yanlış | WB-10, WB-03 | Evet |
| withdraw | Tutar sıfır veya negatif | WB-10 | Evet |
| withdraw | Tutar pozitif | WB-03, WB-04 | Evet |
| transfer | amount == null: doğru | WB-11 | Evet |
| transfer | amount == null: yanlış | WB-12, DT-01 | Evet |
| transfer | Tutar sıfır veya negatif | WB-12 | Evet |
| transfer | Tutar pozitif | DT-01 | Evet |
| transfer | Kaynak bakiye yetersiz | DT-05 | Evet |
| transfer | Kaynak bakiye yeterli | DT-01, DT-08 | Evet |
| freezeAccount | Hesap CLOSED | ST-09 | Evet |
| freezeAccount | Hesap CLOSED değil | ST-01, ST-05 | Evet |
| unfreezeAccount | Hesap FROZEN değil | ST-02, ST-10 | Evet |
| unfreezeAccount | Hesap FROZEN | ST-06 | Evet |
| closeAccount | Hesap CLOSED | ST-11 | Evet |
| closeAccount | Hesap CLOSED değil | ST-03, ST-04, ST-07, ST-08 | Evet |
| calculateInterest | Hesap türü STANDARD | WB-01 | Evet |
| calculateInterest | Hesap türü PREMIUM | WB-02 | Evet |
| requireActive | Hesap ACTIVE | EP-01 | Evet |
| requireActive | Hesap ACTIVE değil | EP-04, EP-05 | Evet |
| validateTransferParties | Kaynak hesap ACTIVE | DT-01 | Evet |
| validateTransferParties | Kaynak hesap ACTIVE değil | DT-02 | Evet |
| ensureSufficientBalance | Tutar bakiyeye eşit veya büyük | BVA-10, BVA-11 | Evet |
| ensureSufficientBalance | Tutar bakiyeden küçük | BVA-12 | Evet |
| checkDepositLimit | STANDARD hesap limiti seçimi | BVA-04 | Evet |
| checkDepositLimit | PREMIUM hesap limiti seçimi | BVA-07 | Evet |
| checkDepositLimit | Yatırma limiti aşılmış | BVA-05, BVA-08 | Evet |
| checkDepositLimit | Yatırma limiti aşılmamış | BVA-04, BVA-07 | Evet |
| checkDailyWithdrawalLimit | STANDARD hesap dalı | WB-03 | Evet |
| checkDailyWithdrawalLimit | PREMIUM hesap dalı | WB-04 | Evet |
| checkDailyWithdrawalLimit | STANDARD toplam > 5000 | WB-03 | Evet |
| checkDailyWithdrawalLimit | STANDARD toplam <= 5000 | WB-03 | Evet |
| checkDailyWithdrawalLimit | PREMIUM toplam >= 20000 | WB-04, BVA-16 | Evet |
| checkDailyWithdrawalLimit | PREMIUM toplam < 20000 | WB-04 | Evet |
Tablodaki koşullar uygulamanın mevcut kaynak
koduna göre belirtilmiştir. Kapsanan bir koşulun
gereksinimlere uygun çalıştığı sonucu yalnızca
kapsama ölçümünden çıkarılamaz.

Test eşleştirmeleri kaynak kodu ve test girdileri
incelenerek yapılmıştır. Toplam dal kapsamı JaCoCo
raporu üzerinden doğrulanmıştır.

### 3.3 Beyaz Kutu Test ID ve Metot Eşleştirmeleri

Test sınıfı: `AccountServiceWhiteBoxTest`

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| WB-01 | `calculateInterest_standartHesap_dogruFaiz` | R-8.2, R-8.3, R-8.4 |
| WB-02 | `calculateInterest_premiumHesap_dogruFaiz` | R-8.2, R-8.3, R-8.4 |
| WB-03 | `withdraw_gunlukLimitKontrol_standart` | R-3.5, R-3.6, G-4 |
| WB-04 | `withdraw_gunlukLimitKontrol_premium` | R-3.5, R-3.6, G-4 |
| WB-05 | `createAccount_nullHesapSahibi_reddedilmeli` | R-1.1 |
| WB-06 | `createAccount_boslukHesapSahibi_reddedilmeli` | R-1.1 |
| WB-07 | `createAccount_nullBaslangicBakiyesi_sifirOlmali` | R-1.3, R-1.6 |
| WB-08 | `deposit_nullMiktar_reddedilmeli` | R-2.2, G-4 |
| WB-09 | `withdraw_nullMiktar_reddedilmeli` | R-3.2, G-4 |
| WB-10 | `withdraw_sifirMiktar_reddedilmeli` | R-3.2, G-4 |
| WB-11 | `transfer_nullMiktar_reddedilmeli` | R-4.1, G-4, G-5 |
| WB-12 | `transfer_sifirMiktar_reddedilmeli` | R-4.1, G-4, G-5 |
| WB-13 | `transfer_hedefHesapBulunamadi_reddedilmeli` | R-4.2, G-4, G-5 |
| WB-14 | `createAccount_negatifBaslangicBakiyesi_reddedilmeli` | R-1.4 |
| WB-15 | `withdraw_dondurulmusHesap_reddedilmeli` | R-3.3, G-4 |
| WB-16 | `deposit_reddedilenIslem_kaydedilmeli` | R-2.7, R-9.2 |
| WB-17 | `withdraw_reddedilenIslem_kaydedilmeli` | R-3.8, R-9.2 |
| WB-18 | `getDailyWithdrawalTotal_oncekiGun_dahilEdilmemeli` | R-3.5, G-6, Bölüm 3 |
| WB-19 | `getDailyWithdrawalTotal_sadeceBasariliCekimler` | R-3.5, R-4.8, Bölüm 3 |
| WB-20 | `getTransactionHistory_basariliIslemler_yeniTarihOnce` | R-2.6, R-3.7, R-9.2, R-9.3 |

### 3.4 TDD Öncesinde Kapsanmayan Kodların Açıklanması
JaCoCo raporuna göre service paketinde bulunan
48 dalın tamamı kapsanmıştır. Kapsanmayan dal
bulunmamaktadır.

Ancak AccountService sınıfındaki iki metot
bu aşamada çalıştırılmamıştır.

| Metot | Kapsanmama Nedeni |
|---|---|
| findAccount(String) | Doğrudan repository sorgusu gerçekleştirmekte olup karar dalı içermemektedir. |
| getAllAccounts() | Hesapları listeleyen bir repository çağrısı olup karar dalı içermemektedir. |

Bu iki metot nedeniyle 9 komut ve 2 kaynak kod
satırı kapsanmamıştır. Her iki metotta da karar
dalı bulunmadığından dal kapsamı etkilenmemiştir.

Hocanın belirlediği en az %80 service dal kapsamı
hedefi %100 olarak sağlanmıştır.

### 3.5 Beyaz Kutu Testlerinin Değerlendirilmesi

Beyaz kutu aşamasında toplam 20 test metodu
oluşturulmuştur.

Kaynak kodunun incelenmesi ve testlerin
gerçekleştirilmesi sonucunda aşağıdaki yeni
hata kayıtları oluşturulmuştur.

| Hata No | Açıklama | Test ID |
|---|---|---|
| H-08 | Yanlış faiz hesaplanması | WB-01, WB-02 |
| H-09 | Negatif başlangıç bakiyesinin kabul edilmesi | WB-14 |
| H-10 | Dondurulmuş hesaptan para çekilebilmesi | WB-15 |
| H-11 | Başarısız işlem kayıtlarının oluşturulmaması | WB-16, WB-17 |
| H-12 | Önceki günün çekimlerinin günlük limite dahil edilmesi | WB-18 |

Bulunan hataları yakalayan testler @Tag("hata")
ile işaretlenmiştir. Uygulamanın kasıtlı
hatalarına müdahale edilmemiştir.

Yüksek kod kapsamı uygulamanın hatasız olduğunu
göstermemektedir. Mevcut karar dallarının tamamı
çalıştırılmış olmasına rağmen gereksinim
ihlalleri tespit edilmiştir.
| Test Grubu | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Etiketsiz beyaz kutu testleri | 13 | 13 | 0 |
| Hata etiketli beyaz kutu testleri | 7 | 0 | 7 |
| Toplam | 20 | 13 | 7 |

Beyaz kutu testleri sonucunda 5 yeni hata kaydı
oluşturulmuştur. Kara kutu aşamasında bulunan 7 hata
kaydıyla birlikte toplam 12 hata kaydına ulaşılmıştır.

### 3.6. Tüm Testler Sonrasında Güncel Kod Kapsamı

| Ölçüm | Kapsanan | Kapsanmayan | Toplam | Oran |
|---|---:|---:|---:|---:|
| Branch | 54 | 2 | 56 | %96,43 |
| Instruction | 687 | 0 | 687 | %100 |
| Line | 137 | 0 | 137 | %100 |
| Method | 28 | 0 | 28 | %100 |
| Class | 2 | 0 | 2 | %100 |

TDD öncesindeki %100 dal kapsamı, hesap özeti
özelliği eklendikten sonra %96,43 olarak ölçülmüştür.
Ödevde belirtilen en az %80 dal kapsamı hedefi
sağlanmaktadır.

| Kapsanmayan Dal | Açıklama |
|---|---|
| getAccountSummary - SUCCESS dışındaki işlem durumu | Hesap özeti testlerinde başarısız işlem kaydı senaryosu çalıştırılmamıştır. |
| getAccountSummary - DEPOSIT ve WITHDRAWAL dışındaki başarılı işlem türü | Hesap özeti testlerinde transfer veya faiz gibi diğer işlem türleri kullanılmamıştır. |

![Güncel Service Kapsamı](img/JaCoCo-guncel-service-kapsama.png)

![Kapsanmayan Dallar](img/JaCoCo-guncel-kapsanmayan-dallar.png)

[Güncel JaCoCo CSV Raporu](kapsama/jacoco.csv)

---

## 4. TDD Uygulaması

### Özellik

Test Güdümlü Geliştirme (TDD) yöntemi kullanılarak uygulamaya
hesap özeti özelliği eklenmiştir.

Geliştirilen endpoint:

`GET /api/accounts/{accountNumber}/summary`

| JSON Alanı | Açıklama |
|---|---|
| totalDeposited | Başarılı para yatırma işlemlerinin toplam tutarı |
| totalWithdrawn | Başarılı para çekme işlemlerinin toplam tutarı |
| transactionCount | Hesaba ait toplam kayıtlı işlem sayısı |

Başlangıç bakiyesi para yatırma işlemi olarak değerlendirilmemiştir.
Mevcut uygulamadaki kasıtlı hatalara müdahale edilmemiştir.

### Kırmızı (Red)

Yeni özellik geliştirilmeden önce `AccountSummaryTddTest.java`
dosyasında iki test yazılmıştır.

| Test ID | Test Metodu | Beklenen Sonuç |
|---|---|---|
| TDD-01 | getAccountSummary_islemliHesap_dogruOzet | HTTP 200, yatırılan 700 TL, çekilen 100 TL, işlem sayısı 3 |
| TDD-02 | getAccountSummary_islemsizHesap_sifirOzet | HTTP 200, yatırılan 0 TL, çekilen 0 TL, işlem sayısı 0 |

Endpoint henüz geliştirilmediği için her iki test de
HTTP 200 yerine HTTP 404 yanıtı alarak başarısız olmuştur.

Hata çıktısı:

```text
Status expected:<200> but was:<404>
Tests run: 2, Failures: 2, Errors: 0, Skipped: 0
BUILD FAILURE
```

![RED test sonuçları](img/TDD-RED-test-sonuclari.png)

### Yeşil (Green)

Testleri başarılı hale getirmek için `AccountController.java`
sınıfına `getAccountSummary()` metodu eklenmiştir.

Bu metot ile hesabın işlem geçmişi alınmış, başarılı para
yatırma ve çekme işlemlerinin tutarları ayrı ayrı toplanmış,
kayıtlı işlem sayısı hesaplanmış ve sonuç JSON formatında
döndürülmüştür.

RED aşamasında yazılan iki test değiştirilmeden tekrar
çalıştırılmış ve başarılı olmuştur.

![GREEN test sonuçları](img/TDD-GREEN-test-sonuclari.png)

### Yeniden Düzenleme (Refactor)

GREEN aşamasında controller içerisinde bulunan hesaplama
mantığı, katmanların sorumluluklarını ayırmak amacıyla
TransactionService sınıfına taşınmıştır.

| Sınıf | Sorumluluk |
|---|---|
| AccountController | HTTP isteğini karşılamak ve yanıtı döndürmek |
| AccountService | Hesabın varlığını kontrol etmek |
| TransactionService | Hesap özeti değerlerini hesaplamak |

Bu düzenleme ile tek sorumluluk ilkesine ve katmanlı mimariye
daha uygun bir yapı oluşturulmuştur.

Özelliğin işlevi ve JSON yanıt yapısı değiştirilmemiştir.
Yeniden düzenleme sonrasında aynı iki test çalıştırılmış ve
her ikisi de başarılı olmuştur.

![REFACTOR test sonuçları](img/TDD-REFACTOR-test-sonuclari.png)

Checkstyle kontrolü sıfır ihlal ile tamamlanmıştır.

![Checkstyle sonucu](img/TDD-Checkstyle-sonuclari.png)

### İlgili Commit'ler

| Aşama | Commit Hash | Commit Mesajı |
|---|---|---|
| RED | `92feae0` | test(red): hesap ozeti icin basarisiz testler |
| GREEN | `4102f72` | feat(green): hesap ozeti endpointi eklendi |
| REFACTOR | `42f5aee` | refactor: ozet hesaplamasini TransactionService katmanina tasi |

### Test Sonuçları

| Aşama | Toplam | Başarılı | Başarısız | Sonuç |
|---|---:|---:|---:|---|
| RED | 2 | 0 | 2 | BUILD FAILURE |
| GREEN | 2 | 2 | 0 | BUILD SUCCESS |
| REFACTOR | 2 | 2 | 0 | BUILD SUCCESS |

### CI/CD Doğrulaması

REFACTOR commit'i GitHub'a gönderildikten sonra 13 numaralı
CI/CD pipeline çalışması 54 saniyede başarılı olmuştur.

Önceden hata etiketi ile işaretlenen 17 testin tamamı
hataları yakalamaya devam etmiştir.

![TDD pipeline sonucu](img/TDD-CI-Pipeline.png)

RED, GREEN ve REFACTOR aşamaları ayrı commit'ler halinde
gerçekleştirilerek TDD döngüsü tamamlanmıştır.

---

## 5. BDD Senaryoları

BDD (Behavior Driven Development) yaklaşımı kapsamında
Cucumber ve Gherkin kullanılarak uygulamanın iş kuralları
senaryolarla test edilmiştir.

Örnek feature dosyası değiştirilmemiş, ödev rehberinin
5.4 bölümüne uygun olarak beş yeni feature dosyası
oluşturulmuştur.

### 5.1 Feature Dosyaları ve Test Sonuçları

| Feature Dosyası | Senaryo Sayısı | Açıklama | Sonuç |
|---|---:|---|---|
| `para_cekme.feature` | 4 | Geçerli çekim, yetersiz bakiye ve dondurulmuş hesaptan çekim | 3 PASS, 1 FAIL |
| `para_transferi.feature` | 3 | Başarılı transfer, yetersiz bakiye ve dondurulmuş hedef hesap | 2 PASS, 1 FAIL |
| `hesap_durumu.feature` | 4 | Dondurma, aktifleştirme ve hesap kapatma | 3 PASS, 1 FAIL |
| `faiz_hesaplama.feature` | 4 | STANDARD ve PREMIUM faiz hesaplama, faiz kaydı ve dondurulmuş hesap kontrolü | 2 PASS, 2 FAIL |
| `hesap_olusturma.feature` | 4 | Geçerli hesap türleri, geçersiz hesap türü ve negatif başlangıç bakiyesi | 3 PASS, 1 FAIL |
| **Toplam** | **19** | **Öğrenci tarafından yazılan senaryo vakaları** | **13 PASS, 6 FAIL** |

Hocanın verdiği `ornek_senaryo.feature` dosyasında bulunan
iki başarılı senaryo bu tabloya dahil edilmemiştir.

Örnek senaryolar dahil toplam 21 senaryo vakası bulunmaktadır.

### 5.2 Adım Tanımları

Adım tanımları `tr.edu.sakarya.bil002.bdd` paketinde
oluşturulmuştur.

| Feature Dosyası | Java Adım Tanımı |
|---|---|
| `para_cekme.feature` | `ParaCekmeAdimlari.java` |
| `para_transferi.feature` | `ParaTransferiAdimlari.java` |
| `hesap_durumu.feature` | `HesapDurumuAdimlari.java` |
| `faiz_hesaplama.feature` | `FaizHesaplamaAdimlari.java` |
| `hesap_olusturma.feature` | `HesapOlusturmaAdimlari.java` |

Para çekme, faiz hesaplama ve hesap oluşturma
senaryolarında farklı hesap türlerini test etmek için
Scenario Outline ve Examples yapıları kullanılmıştır.

Senaryolar iş diliyle yazılmış ve ilgili gereksinim
kodları yorum satırlarında belirtilmiştir. Java adım
tanımlarında beklenen işlem sonuçları, hesap bakiyeleri,
hesap durumları ve gerekli işlem kayıtları doğrulanmıştır.

### 5.3 BDD ile Doğrulanan Hatalar

| Hata No | Feature Dosyası | Senaryo | İhlal Edilen Gereksinim |
|---|---|---|---|
| H-04 | `para_transferi.feature` | Dondurulmuş hedef hesaba transfer | R-4.3, G-4 |
| H-06 | `hesap_durumu.feature` | Bakiyeli hesabın kapatılmasının reddedilmesi | R-7.2, G-4 |
| H-08 | `faiz_hesaplama.feature` | STANDARD ve PREMIUM hesapların aylık faizinin hesaplanması | R-8.3 |
| H-09 | `hesap_olusturma.feature` | Negatif bakiye ile hesap oluşturma | R-1.4 |
| H-10 | `para_cekme.feature` | Dondurulmuş hesaptan para çekme | R-3.3, G-4 |

Bu hatalar önceki kara kutu ve beyaz kutu aşamalarında
tespit edilmiş olup BDD tekniğiyle yeniden doğrulanmıştır.

Aynı hatalar için yeni hata numarası oluşturulmamıştır.
H-08 iki farklı hesap türünde ortaya çıktığından toplam
beş hata kaydı altı başarısız senaryo ile doğrulanmıştır.

Kasıtlı hatalara müdahale edilmemiş ve ilgili senaryolar
`@hata` etiketiyle işaretlenmiştir.

### 5.4 Test Çalıştırma Sonuçları

Normal senaryoların çalıştırılması:

`mvn "-Dtest=CucumberRunnerTest" "-DexcludedGroups=hata" test`

- Çalıştırılan senaryo: 15
- Başarılı: 15
- Başarısız: 0
- Sonuç: BUILD SUCCESS

![BDD Başarılı Test Sonuçları](img/BDD-test-sonuclari.png)

Hata etiketli senaryoların çalıştırılması:

`mvn "-Dtest=CucumberRunnerTest" "-Dgroups=hata" "-DexcludedGroups=" test`

- Çalıştırılan senaryo: 6
- Başarılı: 0
- Başarısız: 6
- Sonuç: BUILD FAILURE (beklenen)

![BDD Hata Test Sonuçları](img/BDD-hata-test-sonuclari.png)

### 5.5 Değerlendirme

Ödev rehberinde belirtilen, örnek dosya hariç en az
beş feature dosyası oluşturma şartı sağlanmıştır.

BDD testleri sayesinde uygulamanın gereksinimlere
uygunluğu iş diliyle ifade edilen senaryolar üzerinden
değerlendirilmiş ve daha önce bulunan iş kuralı
ihlalleri yeniden kanıtlanmıştır.

BDD aşamasından sonra gerçekleştirilen Checkstyle
kontrolünde herhangi bir kural ihlali tespit edilmemiştir.

![BDD Sonrası Checkstyle Sonucu](img/Checkstyle-BDD-test-sonuclari.png)

---

## 6. Entegrasyon ve API Testleri

### 6.1 MockMvc Entegrasyon Testleri

Spring Boot ve MockMvc kullanılarak HTTP isteklerinin
controller, service ve veritabanı katmanları arasındaki
akışı test edilmiştir.

API Referansı ve Gereksinimler belgesinin 7. bölümü
esas alınarak HTTP durum kodları ve JSON yanıtları
doğrulanmıştır.

Testler aşağıdaki iki sınıfta gerçekleştirilmiştir:

- `AccountControllerIntegrationTest.java`
- `TransactionControllerIntegrationTest.java`

| Test ID | Metot | Endpoint | Beklenen Kod | Gerçekleşen Kod | Sonuç |
|---|---|---|---:|---:|---|
| API-01 | GET | /api/accounts/{no} | 404 | 200 | FAIL (H-13) |
| API-02 | POST | /api/accounts | 201 | 201 | PASS |
| API-03 | POST | /api/accounts/{no}/deposit | 200 | 200 | PASS |
| API-04 | GET | /api/accounts/{no} | 200 | 200 | PASS |
| API-05 | POST | /api/accounts | 400 | 400 | PASS |
| API-06 | GET | /api/accounts | 200 | 200 | PASS |
| API-07 | POST | /api/accounts/{no}/deposit | 400 | 400 | PASS |
| API-08 | POST | /api/accounts/{no}/withdraw | 200 | 200 | PASS |
| API-09 | POST | /api/accounts/{no}/withdraw | 422 | 422 | PASS |
| API-10 | POST | /api/accounts/{no}/freeze | 200 | 200 | PASS |
| API-11 | POST | /api/accounts/{no}/freeze | 409 | 200 | FAIL (H-07) |
| API-12 | POST | /api/accounts/{no}/unfreeze | 200 | 200 | PASS |
| API-13 | POST | /api/accounts/{no}/unfreeze | 409 | 409 | PASS |
| API-14 | POST | /api/accounts/{no}/close | 200 | 200 | PASS |
| API-15 | POST | /api/accounts/{no}/close | 409 | 200 | FAIL (H-06) |
| API-16 | POST | /api/accounts/{no}/interest | 200 | 200 | PASS |
| API-17 | POST | /api/accounts/{no}/interest | 409 | 409 | PASS |
| API-18 | GET | /api/accounts/{no}/transactions | 200 | 200 | PASS |
| API-19 | GET | /api/accounts/{no}/transactions | 404 | 404 | PASS |
| API-20 | GET | /api/accounts/{no}/summary | 404 | 404 | PASS |
| API-21 | GET | /api/accounts | 406 | 406 | PASS |
| API-22 | POST | /api/transactions/transfer | 200 | 200 | PASS |
| API-23 | POST | /api/transactions/transfer | 422 | 422 | PASS |
| API-24 | POST | /api/transactions/transfer | 409 | 200 | FAIL (H-04) |
| API-25 | GET | /api/transactions/{no} | 200 | 200 | PASS |
| API-26 | GET | /api/transactions/{no} | 404 | 404 | PASS |

API-21 testinde desteklenmeyen XML yanıt formatı
talep edilerek HTTP içerik uzlaşması doğrulanmıştır.
406 durum kodu, Gereksinimler belgesinde özel olarak
belirtilmeyen bir HTTP protokolü kontrolüdür.

TDD aşamasında eklenen hesap özeti endpoint'inin
başarılı istekleri TDD-01 ve TDD-02 testleriyle,
bulunamayan hesap durumu ise API-20 ile doğrulanmıştır.

### 6.2 Entegrasyon Testlerinin Toplu Sonuçları

| Test Sınıfı | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| AccountControllerIntegrationTest | 21 | 18 | 3 |
| TransactionControllerIntegrationTest | 5 | 4 | 1 |
| **Toplam** | **26** | **22** | **4** |

- Toplam entegrasyon testi: 26
- Başarılı test: 22
- Hata yakalayan test: 4
- Başarı oranı: %84,62
- Yeni hata kaydı: H-13

H-04, H-06 ve H-07 hataları önceki test teknikleriyle
bulunmuş olup entegrasyon testlerinde yeniden
doğrulanmıştır.

H-13 hatası, bulunamayan hesap sorgusuna 404 yerine
200 yanıtı verilmesi nedeniyle tespit edilmiştir.

Hata yakalayan testler @Tag("hata") ile işaretlenmiştir.
Uygulamanın kasıtlı hatalarına müdahale edilmemiştir.

Normal entegrasyon testlerinin çalıştırılması:

`mvn "-Dtest=AccountControllerIntegrationTest,TransactionControllerIntegrationTest" "-DexcludedGroups=hata" test`

![Entegrasyon Test Sonuçları](img/Entegrasyon-test-sonuclari.png)

Hata etiketli entegrasyon testlerinin çalıştırılması:

`mvn "-Dtest=AccountControllerIntegrationTest,TransactionControllerIntegrationTest" "-Dgroups=hata" "-DexcludedGroups=" test`

![Entegrasyon Hata Test Sonuçları](img/Entegrasyon-hata-test-sonuclari.png)

Entegrasyon aşamasından sonra Checkstyle kontrolü
gerçekleştirilmiştir.

![Entegrasyon Sonrası Checkstyle Sonucu](img/Checkstyle-entegrasyon-test-sonuclari.png)

### 6.3 Postman API Testleri

API testleri Postman kullanılarak yerel ve canlı servis
ortamlarında gerçekleştirilmiştir.

İsteklerde HTTP durum kodları, JSON yanıtları, hesap
durumları, bakiye değişimleri ve işlem kayıtları
`pm.test()` kullanılarak doğrulanmıştır.

Hesap numaraları ortam değişkenleri aracılığıyla
istekler arasında taşınmıştır.

#### Ortam Değişkenleri

| Değişken | Açıklama |
|---|---|
| baseUrl | Yerel veya canlı servisin temel adresi |
| hesapNo | Kaynak hesabın numarası |
| hedefHesapNo | Transfer hedef hesabının numarası |
| sifirBakiyeliHesapNo | Hesap kapatma testinde kullanılan hesap numarası |

Yerel ve canlı servis için BIL002-Yerel ve BIL002-Canli
olmak üzere iki ayrı ortam oluşturulmuştur.

Kişisel canlı servis token'ı GitHub deposuna eklenmemiştir.

#### Postman Test Senaryoları

| Test ID | Senaryo | Beklenen Kod | Yerel | Canlı | Sonuç |
|---|---|---:|---:|---:|---|
| PM-01 | Geçerli hesap oluşturma | 201 | 201 | 201 | PASS |
| PM-02 | Mevcut hesabı sorgulama | 200 | 200 | 200 | PASS |
| PM-03 | Geçerli para yatırma | 200 | 200 | 200 | PASS |
| PM-04 | Negatif para yatırma | 400 | 400 | 400 | PASS |
| PM-05 | Geçerli para çekme | 200 | 200 | 200 | PASS |
| PM-06 | Yetersiz bakiye ile para çekme | 422 | 422 | 422 | PASS |
| PM-07 | Aktif hesabı dondurma | 200 | 200 | 200 | PASS |
| PM-08 | Dondurulmuş hesabı tekrar dondurma | 409 | 200 | 200 | FAIL (H-07) |
| PM-09 | Dondurulmuş hesabı aktifleştirme | 200 | 200 | 200 | PASS |
| PM-10 | Aktif hesabı tekrar aktifleştirme | 409 | 409 | 409 | PASS |
| PM-11 | STANDARD hesap faiz hesaplama | 200 | 200 | 200 | PASS |
| PM-12 | Transfer hedef hesabı oluşturma | 201 | 201 | 201 | PASS |
| PM-13 | Başarılı para transferi | 200 | 200 | 200 | PASS |
| PM-14 | Yetersiz bakiye ile transfer | 422 | 422 | 422 | PASS |
| PM-15 | Hesap işlem geçmişini sorgulama | 200 | 200 | 200 | PASS |
| PM-16 | Hedef hesap işlem geçmişi | 200 | 200 | 200 | PASS |
| PM-17 | Transfer hedef hesabını dondurma | 200 | 200 | 200 | PASS |
| PM-18 | Dondurulmuş hedef hesaba transfer | 409 | 200 | 200 | FAIL (H-04) |
| PM-19 | Bakiyeli hesabı kapatma | 409 | 200 | 200 | FAIL (H-06) |
| PM-20 | Sıfır bakiyeli hesap oluşturma | 201 | 201 | 201 | PASS |
| PM-21 | Sıfır bakiyeli hesabı kapatma | 200 | 200 | 200 | PASS |
| PM-22 | Bulunamayan hesabı sorgulama | 404 | 200 | 200 | FAIL (H-13) |
| PM-23 | Geçersiz hesap türü | 400 | 400 | 400 | PASS |
| PM-24 | Tüm hesapları listeleme | 200 | 200 | 200 | PASS |

#### Toplu Çalıştırma Sonuçları

| Ölçüt | Yerel Ortam | Canlı Ortam |
|---|---:|---:|
| Koleksiyondaki istek sayısı | 24 | 24 |
| Toplam doğrulama | 51 | 51 |
| Başarılı doğrulama | 44 | 44 |
| Başarısız doğrulama | 7 | 7 |
| Çalıştırma hatası | 0 | 0 |
| Atlanan doğrulama | 0 | 0 |
| Başarı oranı | %86,27 | %86,27 |
| Ortalama yanıt süresi | 8 ms | 280 ms |

24 koleksiyon isteğinin 20'si başarılı, 4'ü
başarısız olmuştur. Bir istek içerisinde birden
fazla doğrulama bulunabildiğinden toplam doğrulama
sayısı istek sayısından farklıdır.

![İlk başarılı Postman isteği](img/Postman-PM-01-hesap-olusturma.png)

![Postman yerel test sonuçları](img/Postman-yerel-test-sonuclari.png)

![Postman canlı test sonuçları](img/Postman-canli-test-sonuclari.png)

#### Postman ile Doğrulanan Hatalar

| Hata No | Test ID | Açıklama |
|---|---|---|
| H-07 | PM-08 | Dondurulmuş hesabın tekrar dondurulabilmesi |
| H-04 | PM-18 | Dondurulmuş hedef hesaba transfer yapılabilmesi |
| H-06 | PM-19 | Bakiyesi bulunan hesabın kapatılabilmesi |
| H-13 | PM-22 | Bulunamayan hesap için yanlış HTTP durum kodu dönülmesi |

![H-07 Postman hata kanıtı](img/Postman-PM-08-tekrar-dondurma-H-07.png)

![H-04 Postman hata kanıtı](img/Postman-PM-18-dondurulmus-hedef-transfer-H-04.png)

![H-06 Postman hata kanıtı](img/Postman-PM-19-bakiyeli-hesap-kapatma-H-06.png)

![H-13 Postman hata kanıtı](img/Postman-PM-22-bulunamayan-hesap-H-13.png)

Daha önce tespit edilen dört hata Postman testleriyle
yeniden doğrulanmıştır. Aynı hatalar için yeni hata
numarası oluşturulmamıştır.

Yerel ve canlı ortamda aynı koleksiyon kullanılmıştır.
Çalıştırmalarda herhangi bir istek veya script
çalıştırma hatası oluşmamıştır.

Koleksiyon dosyası:

[Postman API Test Koleksiyonu](postman/bankaccount.postman_collection.json)

### 6.4. Canlı Servis Bağımsız Kabul Testleri

Ödev rehberinin 5.9 bölümüne uygun olarak canlı
serviste bağımsız kabul senaryoları gerçekleştirilmiştir.
Her senaryo için yeni test hesapları oluşturulmuş
ve yalnızca API üzerinden işlemler yapılmıştır.

| Test ID | Senaryo | Gereksinim | Beklenen HTTP | Gerçekleşen HTTP | Sonuç |
|---|---|---|---:|---:|---|
| KABUL-01 | Dondurulmuş hedef hesaba transfer | R-4.3, G-4 | 409 | 200 | FAIL (H-04) |
| KABUL-02 | Bakiyeli hesabın kapatılması | R-7.2 | 409 | 200 | FAIL (H-06) |
| KABUL-03 | Dondurulmuş hesabın tekrar dondurulması | R-5.1 | 409 | 200 | FAIL (H-07) |
| KABUL-04 | Bulunamayan hesabın sorgulanması | R-10.2 | 404 | 200 | FAIL (H-13) |

KABUL-01 senaryosunda kaynak hesabın bakiyesi
1000 TL'den 700 TL'ye, dondurulmuş hedef hesabın
bakiyesi 500 TL'den 800 TL'ye değişmiştir.

KABUL-02 senaryosunda 1000 TL bakiyesi bulunan
hesap CLOSED durumuna geçmiştir.

KABUL-03 senaryosunda tekrar dondurma işlemi
hatalı biçimde kabul edilmiştir.

KABUL-04 senaryosunda bulunmayan hesap için
404 yerine 200 yanıtı alınmıştır.

Dört bağımsız kabul senaryosu önceki hata
kayıtlarını yeniden doğrulamıştır. Aynı hatalar
için yeni hata numarası oluşturulmamıştır.

![Bağımsız Canlı Servis Kabul Testleri](img/Canli-servis-bagimsiz-kabul-testleri.png)
---

## 7. Performans Testi Sonuçları

(JMeter raporu özeti, grafik)

Performans testi Apache JMeter 5.6.3 kullanılarak
canlı BankAccount API servisi üzerinde gerçekleştirilmiştir.

### 7.1. Test Senaryosu ve Yapılandırması

| Parametre | Değer |
|---|---|
| Test ID | PERF-01 |
| Test ortamı | Canlı servis |
| Kullanıcı sayısı | 50 |
| Test süresi | 60 saniye |
| Ramp-up süresi | 1 saniye |
| HTTP metodu | POST |
| Endpoint | /api/accounts/{accountNumber}/deposit |
| Hesap türü | STANDARD |
| Başlangıç bakiyesi | 1000 TL |
| Her işlemde yatırılan tutar | 1 TL |
| Beklenen HTTP durum kodu | 200 |
| İlgili gereksinimler | R-2.5, R-2.6 |

Test kapsamında 50 eşzamanlı kullanıcının aynı banka
hesabına 60 saniye boyunca para yatırması sağlanmıştır.
Test sonunda hesap bakiyesi ve işlem geçmişi sorgulanarak
bakiye tutarlılığı kontrol edilmiştir.

![JMeter Test Planı](../performans/sonuclar/JMeter-test-plani.png)

### 7.2. Performans Ölçümleri

| Senaryo | Kullanıcı Sayısı | Ort. Yanıt Süresi (ms) | 90p (ms) | Throughput (istek/sn) | Hata % |
|---|---:|---:|---:|---:|---:|
| PERF-01 - Eşzamanlı para yatırma | 50 | 294,09 | 449 | 166,97 | 0,01 |

| Ek Ölçüm | Sonuç |
|---|---:|
| Toplam istek sayısı | 10141 |
| Başarılı istek sayısı | 10140 |
| Başarısız istek sayısı | 1 |
| Başarı oranı | %99,99 |
| Medyan yanıt süresi | 234 ms |
| P95 yanıt süresi | 796 ms |
| Minimum yanıt süresi | 6 ms |
| Maksimum yanıt süresi | 3251 ms |
| APDEX | 0,951 |

![JMeter Terminal Sonuçları](../performans/sonuclar/JMeter-yuk-testi-sonucu.png)

![JMeter Aggregate Report](../performans/sonuclar/JMeter-aggregate-report.png)

![JMeter Dashboard](../performans/sonuclar/JMeter-dashboard.png)

![JMeter Yanıt Süresi Grafiği](../performans/sonuclar/JMeter-yanit-suresi-grafigi.png)

### 7.3. Bakiye Tutarlılığı Kontrolü

| Kontrol | Beklenen / Gerçekleşen |
|---|---:|
| Başlangıç bakiyesi | 1000 TL |
| Başarılı para yatırma sayısı | 10140 |
| Başarılı işlem geçmişi kaydı | 10140 |
| İşlem geçmişindeki toplam yatırılan tutar | 10140 TL |
| Beklenen bakiye | 11140 TL |
| Gerçekleşen bakiye | 7968 TL |
| Bakiye farkı | 3172 TL |
| Test sonucu | FAIL (H-14) |

Beklenen bakiye:

1000 + (10140 × 1) = 11140 TL

Gerçekleşen bakiye 7968 TL olarak ölçülmüştür.
Başarılı para yatırma kayıtlarının tutarları toplamı
10140 TL olmasına rağmen hesap bakiyesi 3172 TL
eksik güncellenmiştir.

![JMeter Bakiye Tutarsızlığı](../performans/sonuclar/JMeter-bakiye-tutarsizligi-H-14.png)

![JMeter İşlem Geçmişi Doğrulaması](../performans/sonuclar/JMeter-islem-gecmisi-dogrulama-H-14.png)

### 7.4. Sonuçların Değerlendirilmesi

Canlı servis 50 eşzamanlı kullanıcı altında saniyede
166,97 istek işleyebilmiştir. Ortalama yanıt süresi
294,09 ms, 90. persentil yanıt süresi ise 449 ms olarak
ölçülmüştür.

10141 HTTP isteğinden yalnızca biri
NoHttpResponseException nedeniyle başarısız olmuştur.
Hata oranı %0,01'dir.

Maksimum yanıt süresinin 3251 ms'ye ulaşması, bazı
isteklerde yüksek gecikme yaşandığını göstermektedir.
Bununla birlikte tek bir yük senaryosu ile performans
darboğazının kesin kaynağı belirlenememiştir.

HTTP başarı oranının yüksek olmasına rağmen hesap
bakiyesi tutarlı şekilde güncellenmemiştir.
Eşzamanlı bakiye güncellemelerinde meydana gelen
tutarsızlık nedeniyle R-2.5 gereksinimi ihlal edilmiştir.

Bu bulgu H-14 numaralı yeni hata kaydı olarak
raporlanmıştır. Hata bu çalışma kapsamında canlı
serviste eşzamanlı yük altında tespit edilmiştir.

### 7.5. Performans Testi Dosyaları

- [JMeter Test Planı](../performans/bankaccount-yuk-testi.jmx)
- [JMeter CSV Test Sonuçları](../performans/sonuclar/yuk-testi.csv)

---

## 8. CI/CD Pipeline

GitHub Actions kullanılarak otomatik derleme, statik analiz,
test çalıştırma ve raporlama işlemleri gerçekleştirilmiştir.

Pipeline yapılandırması `.github/workflows/ci.yml`
dosyasında bulunmaktadır.

| Pipeline Aşaması | Sonuç |
|---|---|
| Kaynak kodun alınması | Başarılı |
| Java 17 kurulumu | Başarılı |
| Maven bağımlılıklarının önbelleğe alınması | Başarılı |
| Checkstyle kontrolü | Başarılı |
| Derleme | Başarılı |
| Normal testlerin çalıştırılması | Başarılı |
| Hata etiketli testlerin ayrı çalıştırılması | Tamamlandı |
| JaCoCo raporunun oluşturulması | Başarılı |
| Test ve analiz raporlarının yüklenmesi | Başarılı |

### 8.1. Pipeline Çalışma Sonuçları

| Ölçüm | Sonuç |
|---|---|
| Pipeline çalışma numarası | 20 |
| Commit | a777907 |
| Dal | main |
| Pipeline durumu | SUCCESS |
| Toplam çalışma süresi | 53 saniye |
| Oluşturulan artifact sayısı | 3 |

![Başarılı CI/CD Pipeline](img/CI-CD-pipeline-sonucu.png)

### 8.2. Normal Test Sonuçları

Normal testler aşağıdaki komutla çalıştırılmıştır:

`mvn -B test -DexcludedGroups=hata`

| Ölçüm | Sonuç |
|---|---:|
| Toplam normal test | 88 |
| Başarılı test | 88 |
| Başarısız test | 0 |
| Hata | 0 |
| Atlanan test | 0 |

![CI/CD Normal Test Sonuçları](img/CI-CD-normal-test-sonuclari.png)

### 8.3. Hata Etiketli Testler

Kasıtlı hataları yakalayan testler `@Tag("hata")`
veya `@hata` ile etiketlenmiştir.

Bu testler aşağıdaki komutla ayrı olarak çalıştırılmıştır:

`mvn -B test -Dgroups=hata`

| Ölçüm | Sonuç |
|---|---:|
| Toplam hata etiketli test | 27 |
| Hatayı yakalayan test | 27 |
| Geçen test | 0 |

Hata etiketli testlerin başarısız olması beklenen davranıştır.
Bu nedenle ilgili pipeline adımında
`continue-on-error: true` yapılandırması kullanılmaktadır.

Normal testlerin tamamı başarılı olmuş, hata etiketli
testlerin tamamı beklenen hataları yakalamış ve
pipeline SUCCESS durumunda tamamlanmıştır.

JMeter ile tespit edilen H-14 hatası Maven test
sayılarına dahil değildir.

![CI/CD hata etiketli testlerin özeti](img/CI-CD-pipeline-sonucu.png)
---

## 9. Bulunan Hatalar

| Hata No | Açıklama | Hangi Teknikle Bulundu | Etki Seviyesi |
|---|---|---|---|
| H-01 | Sıfır TL yatırma işleminin reddedilmemesi | EP, BVA | Orta |
| H-02 | Hesap bakiyesinin tamamının çekilememesi | BVA | Orta |
| H-03 | PREMIUM günlük çekim limitine eşit tutarın reddedilmesi | BVA | Orta |
| H-04 | FROZEN ve CLOSED hedef hesaplara transfer yapılabilmesi | DT, BDD, API, Postman | Yüksek |
| H-05 | Aynı hesaba para transferi yapılabilmesi | DT | Yüksek |
| H-06 | Bakiyesi sıfır olmayan ACTIVE ve FROZEN hesapların kapatılabilmesi | ST, BDD, API, Postman | Yüksek |
| H-07 | FROZEN hesabın tekrar dondurulabilmesi | ST, API, Postman | Yüksek |
| H-08 | Yanlış faiz hesaplanması | Beyaz Kutu, BDD | Kritik |
| H-09 | Negatif başlangıç bakiyesinin kabul edilmesi | Beyaz Kutu, BDD | Yüksek |
| H-10 | Dondurulmuş hesaptan para çekilebilmesi | Beyaz Kutu, BDD | Kritik |
| H-11 | Başarısız işlem kayıtlarının oluşturulmaması | Beyaz Kutu | Düşük |
| H-12 | Önceki günün çekimlerinin günlük limite dahil edilmesi | Beyaz Kutu | Yüksek |
| H-13 | Bulunamayan hesap sorgusunda 404 yerine 200 dönülmesi | API / Entegrasyon, Postman | Orta |
| H-14 | Eşzamanlı para yatırma işlemlerinde bakiye tutarsızlığı | Performans / Canlı Servis (JMeter) | Kritik |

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

![H-01 EP-02 Hata Kanıtı](img/H-01-sifir-tutar-hatasi.png)

![H-01 BVA-01 Hata Kanıtı](img/BVA-01-H-01.png) 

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

![H-02 Hata Kanıtı](img/H-02-tam-bakiye-cekim-hatasi.png)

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

### H-04 — Aktif olmayan hedef hesaba transfer yapılabilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-04 |
| Açıklama | FROZEN veya CLOSED durumundaki hedef hesaplara para transferi yapılabilmektedir. |
| İhlal edilen gereksinim | R-4.3 |
| Yeniden üretme adımları (DT-03) | 1. 1000 TL bakiyeli kaynak hesap oluştur. 2. 500 TL bakiyeli hedef hesap oluştur. 3. Hedef hesabı dondur. 4. Kaynak hesaptan hedef hesaba 300 TL transfer etmeyi dene. |
| Yeniden üretme adımları (DT-06) | 1. 1000 TL bakiyeli kaynak hesap oluştur. 2. 0 TL bakiyeli hedef hesap oluştur. 3. Hedef hesabı kapat. 4. Kaynak hesaptan hedef hesaba 300 TL transfer etmeyi dene. |
| Beklenen | Her iki senaryoda da transfer reddedilmeli, hesapların bakiyeleri ve durumları değişmemelidir. |
| Gerçekleşen | Her iki senaryoda da transfer kabul edilmiş ve beklenen istisna fırlatılmamıştır. |
| Yakalayan test | `AccountServiceBlackBoxTest.transfer_hedefDondurulmus_reddedilmeli` ve `AccountServiceBlackBoxTest.transfer_hedefKapali_reddedilmeli` |
| Test ID | DT-03, DT-06 |
| Hangi teknikle bulundu | Karar Tablosu (DT) |
| Etki seviyesi | Yüksek |

Her iki senaryoda da R-4.3 gereksinimine aykırı olarak
aktif olmayan hedef hesaba transfer yapılabilmektedir.

Beklenen istisna fırlatılmadığı için G-4 ve G-5
kapsamındaki sonraki bakiye ve durum kontrollerine
ulaşılamamıştır.

Beyaz kutu incelemesi sonucunda iki bulgunun
ortak kök nedeni belirlenmiştir.

AccountService sınıfındaki validateTransferParties
metodunda yalnızca kaynak hesabın ACTIVE durumda
olup olmadığı kontrol edilmektedir. Hedef hesabın
durumu kontrol edilmemektedir.

Bu nedenle iki bulgunun H-04 hata kaydı altında
birleştirilmesi doğrulanmıştır.

Her iki test de `@Tag("hata")` ile işaretlenmiştir.
BDD aşamasında `para_transferi.feature` dosyasındaki
"Dondurulmuş hedef hesaba transfer" senaryosu ile hata
yeniden doğrulanmıştır.

Kaynak hesap bakiyesi 1000 TL'den 700 TL'ye,
hedef hesap bakiyesi 500 TL'den 800 TL'ye değişmiştir.
Beklenen istisna fırlatılmamıştır. Bu sonuçlar R-4.3
ve G-4 gereksinimlerinin ihlal edildiğini göstermektedir.

API-24 entegrasyon testinde dondurulmuş hedef hesaba
transfer isteğinin 409 yerine 200 döndürdüğü
doğrulanmıştır.

PM-18 Postman testiyle hata yerel ve canlı servis
ortamlarında yeniden doğrulanmıştır.

![H-04 API Hata Kanıtı](img/API-dondurulmus-hedef-transfer-H-04.png)

![H-04 BDD Hata Kanıtı](img/BDD-para-transferi-H-04.png)

![H-04 DT-03 Hata Kanıtı](img/H-04-dondurulmus-hedef-transfer-hatasi.png)

![H-04 DT-06 Hata Kanıtı](img/H-04-kapali-hedef-transfer-hatasi.png)

### H-05 — Aynı hesaba para transferi yapılabilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-05 |
| Açıklama | Bir hesabın kendi hesap numarasına para transferi yapmasına hatalı şekilde izin verilmektedir. |
| İhlal edilen gereksinim | R-4.4 |
| Yeniden üretme adımları | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. Kaynak ve hedef olarak aynı hesap numarasını kullan. 3. 300 TL transfer etmeyi dene. |
| Beklenen | Transfer reddedilmeli, hesabın bakiyesi ve durumu değişmemelidir. |
| Gerçekleşen | Transfer kabul edilmiş ve beklenen istisna fırlatılmamıştır. |
| Yakalayan test | `AccountServiceBlackBoxTest.transfer_ayniHesap_reddedilmeli` |
| Test ID | DT-04 |
| Hangi teknikle bulundu | Karar Tablosu (DT) |
| Etki seviyesi | Yüksek |

R-4.4 gereksiniminde yasaklanmasına rağmen uygulama
aynı hesaba transfer yapılmasına izin vermektedir.

Beklenen istisna fırlatılmadığı için G-4 kapsamındaki
sonraki bakiye ve durum kontrollerine ulaşılamamıştır.

Test `@Tag("hata")` ile işaretlenmiştir.

![H-05 Hata Kanıtı](img/H-05-ayni-hesaba-transfer-hatasi.png)

### H-06 — Bakiyesi bulunan hesabın kapatılabilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-06 |
| Açıklama | Bakiyesi sıfır olmayan ACTIVE ve FROZEN hesapların kapatılmasına izin verilmektedir. |
| İhlal edilen gereksinim | R-7.2 |
| Yeniden üretme adımları (ST-04) | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. ACTIVE durumundaki hesabı kapatmayı dene. |
| Yeniden üretme adımları (ST-08) | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. Hesabı dondur. 3. FROZEN durumundaki hesabı kapatmayı dene. |
| Beklenen | Kapatma işlemi reddedilmeli, hesap durumu ve 1000 TL bakiye korunmalıdır. |
| Gerçekleşen | Her iki senaryoda da kapatma işlemi kabul edilmiş ve beklenen istisna fırlatılmamıştır. |
| Yakalayan test | `AccountServiceBlackBoxTest.hesap_aktifBakiyeliKapatma_reddedilmeli` ve `AccountServiceBlackBoxTest.hesap_dondurulmusBakiyeliKapatma_reddedilmeli` |
| Test ID | ST-04, ST-08 |
| Hangi teknikle bulundu | Durum Geçiş Testi (ST) |
| Etki seviyesi | Yüksek |

R-7.2 gereksinimine göre yalnızca sıfır bakiyeli
hesaplar kapatılabilir.

Beklenen istisna fırlatılmadığından sonraki bakiye
ve durum kontrollerine ulaşılamamıştır. Bu nedenle
para kaybı gerçekleştiği henüz doğrulanmamıştır.

Beyaz kutu incelemesi sonucunda iki bulgunun
ortak kök nedeni belirlenmiştir.

AccountService sınıfındaki closeAccount metodunda
hesabın CLOSED durumda olup olmadığı kontrol
edilmektedir. Ancak hesap bakiyesinin sıfır
olmasını gerektiren kontrol bulunmamaktadır.

Bu nedenle iki bulgunun H-06 hata kaydı altında
birleştirilmesi doğrulanmıştır.

Her iki test @Tag("hata") ile işaretlenmiştir.
BDD aşamasında `hesap_durumu.feature` dosyasındaki
"Bakiyeli hesabın kapatılmasının reddedilmesi"
senaryosu ile hata yeniden doğrulanmıştır.

1000 TL bakiyeli hesabın ACTIVE durumunda kalması
beklenirken hesap CLOSED durumuna geçmiştir.

API-15 entegrasyon testinde bakiyeli hesabın kapatılması
isteğinin 409 yerine 200 döndürdüğü doğrulanmıştır.
JSON yanıtında hesabın bakiyesi 1000 TL ve durumu
CLOSED olarak görülmüştür.

PM-19 Postman testiyle hata yerel ve canlı servis
ortamlarında yeniden doğrulanmıştır.

![H-06 API Hata Kanıtı](img/API-bakiyeli-hesap-kapatma-H-06.png)

![H-06 BDD Hata Kanıtı](img/BDD-hesap-kapatma-H-06.png)

![H-06 ST-04 Hata Kanıtı](img/H-06-bakiyeli-hesap-kapatma-hatasi.png)

![H-06 ST-08 Hata Kanıtı](img/H-06-dondurulmus-bakiyeli-hesap-kapatma-hatasi.png)

### H-07 — Dondurulmuş hesabın tekrar dondurulabilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-07 |
| Açıklama | FROZEN durumundaki hesabın tekrar dondurulmasına izin verilmektedir. |
| İhlal edilen gereksinim | R-5.1 |
| Yeniden üretme adımları | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. Hesabı dondur. 3. Aynı hesap üzerinde tekrar dondurma işlemi gerçekleştir. |
| Beklenen | İkinci dondurma işlemi reddedilmeli, hesap FROZEN kalmalı ve bakiye değişmemelidir. |
| Gerçekleşen | İkinci dondurma işlemi kabul edilmiş ve beklenen istisna fırlatılmamıştır. |
| Yakalayan test | `AccountServiceBlackBoxTest.hesap_tekrarDondurma_reddedilmeli` |
| Test ID | ST-05 |
| Hangi teknikle bulundu | Durum Geçiş Testi (ST) |
| Etki seviyesi | Yüksek |

R-5.1 gereksinimine göre yalnızca ACTIVE durumundaki
hesaplar dondurulabilir.

Test @Tag("hata") ile işaretlenmiştir.

API-11 entegrasyon testinde dondurulmuş hesabın tekrar
dondurulması isteğinin 409 yerine 200 döndürdüğü
doğrulanmıştır.

PM-08 Postman testiyle hata yerel ve canlı servis
ortamlarında yeniden doğrulanmıştır.

![H-07 API Hata Kanıtı](img/API-tekrar-dondurma-H-07.png)

![H-07 Hata Kanıtı](img/H-07-tekrar-dondurma-hatasi.png)

### H-08 — Yanlış faiz hesaplanması

| Alan | Açıklama |
|---|---|
| Hata No | H-08 |
| Açıklama | Aylık faiz hesaplamasında ondalıklı kısmın kaybolması nedeniyle hesap bakiyesi yanlış hesaplanmaktadır. |
| İhlal edilen gereksinim | R-8.3 |
| Yeniden üretme adımları (WB-01) | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. calculateInterest metodunu çalıştır. 3. Hesap bakiyesini kontrol et. |
| Yeniden üretme adımları (WB-02) | 1. 1000 TL bakiyeli PREMIUM hesap oluştur. 2. calculateInterest metodunu çalıştır. 3. Hesap bakiyesini kontrol et. |
| Beklenen | STANDARD hesap bakiyesi 1002.50 TL, PREMIUM hesap bakiyesi 1004.17 TL olmalıdır. |
| Gerçekleşen | STANDARD hesap bakiyesi 1002.00 TL, PREMIUM hesap bakiyesi 1004.00 TL olarak hesaplanmıştır. |
| Yakalayan test | `AccountServiceWhiteBoxTest.calculateInterest_standartHesap_dogruFaiz` ve `AccountServiceWhiteBoxTest.calculateInterest_premiumHesap_dogruFaiz` |
| Test ID | WB-01, WB-02 |
| Hangi teknikle bulundu | Beyaz Kutu |
| Etki seviyesi | Kritik |

#### Kök Neden

AccountService sınıfındaki calculateInterest metodunda
aşağıdaki hesaplama yapılmaktadır:

`double interest = account.getBalance().longValue() * annualRate / 100 / 12;`

longValue() dönüşümü ve tam sayı bölmesi nedeniyle
ondalıklı değerler kaybolabilmektedir.

Test edilen STANDARD hesapta 0.50 TL, PREMIUM
hesapta ise 0.17 TL eksik faiz hesaplanmıştır.

Faiz oranlarının seçimi doğru olmakla birlikte
aylık faiz hesaplaması R-8.3 gereksinimine
uygun değildir.

İki test aynı hatalı hesaplama satırından
etkilendiği için tek hata kaydı altında
birleştirilmiştir.

Her iki test @Tag("hata") ile işaretlenmiştir.

BDD aşamasında `faiz_hesaplama.feature` dosyasındaki
Scenario Outline yapısı ile STANDARD ve PREMIUM
hesapların faiz hesaplama hataları yeniden doğrulanmıştır.

![H-08 BDD Hata Kanıtı](img/BDD-faiz-hesaplama-H-08.png)

![H-08 Hata Kanıtı](img/H-08-yanlis-faiz-hesaplama-hatasi.png)


### H-09 — Negatif başlangıç bakiyesinin kabul edilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-09 |
| Açıklama | Negatif başlangıç bakiyesi ile hesap oluşturulmasına izin verilmektedir. |
| İhlal edilen gereksinim | R-1.4 |
| Yeniden üretme adımları | 1. Geçerli hesap sahibi belirle. 2. Hesap türünü STANDARD olarak seç. 3. Başlangıç bakiyesini -100 TL girerek hesap oluşturmayı dene. |
| Beklenen | Hesap oluşturma işlemi reddedilmeli ve istisna fırlatılmalıdır. |
| Gerçekleşen | Hesap oluşturma işlemi reddedilmemiş ve beklenen istisna fırlatılmamıştır. |
| Yakalayan test | `AccountServiceWhiteBoxTest.createAccount_negatifBaslangicBakiyesi_reddedilmeli` |
| Test ID | WB-14 |
| Hangi teknikle bulundu | Beyaz Kutu |
| Etki seviyesi | Yüksek |

#### Kök Neden

AccountService sınıfındaki createAccount metodunda
başlangıç bakiyesinin null olup olmadığı kontrol
edilmektedir. Ancak başlangıç bakiyesinin negatif
olması durumunda işlemi reddeden bir kontrol
bulunmamaktadır.

R-1.4 gereksiniminde yasaklanan hesap oluşturma
işlemine izin verilmektedir.

Test @Tag("hata") ile işaretlenmiştir.

BDD aşamasında `hesap_olusturma.feature` dosyasındaki
"Negatif bakiye ile hesap oluşturma" senaryosu ile
-100 TL başlangıç bakiyeli hesap oluşturulabildiği
yeniden doğrulanmıştır.

![H-09 BDD Hata Kanıtı](img/BDD-hesap-olusturma-H-09.png)

![H-09 Hata Kanıtı](img/H-09-negatif-baslangic-bakiyesi-hatasi.png)


### H-10 — Dondurulmuş hesaptan para çekilebilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-10 |
| Açıklama | FROZEN durumundaki hesaptan para çekilmesine izin verilmekte ve hesap bakiyesi azalmaktadır. |
| İhlal edilen gereksinim | R-3.3, G-4 |
| Yeniden üretme adımları | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. Hesabı dondur. 3. Hesaptan 300 TL çekmeyi dene. 4. Hesap bakiyesini ve durumunu sorgula. |
| Beklenen | İşlem reddedilmeli, hesap FROZEN durumunda kalmalı ve bakiye 1000 TL olmalıdır. |
| Gerçekleşen | Beklenen istisna fırlatılmamış ve hesap bakiyesi 700 TL olmuştur. |
| Yakalayan test | `AccountServiceWhiteBoxTest.withdraw_dondurulmusHesap_reddedilmeli` |
| Test ID | WB-15 |
| Hangi teknikle bulundu | Beyaz Kutu |
| Etki seviyesi | Kritik |

#### Kök Neden

AccountService sınıfındaki withdraw metodunda
requireActive(account) kontrolü bulunmamaktadır.

Yalnızca tutar, bakiye yeterliliği ve günlük
çekim limiti kontrol edilmektedir.

Testte assertAll kullanılarak istisna kontrolü
başarısız olsa bile bakiye ve hesap durumu
kontrollerinin çalıştırılması sağlanmıştır.

Hesap bakiyesinin 1000 TL yerine 700 TL olduğu
doğrulandığından hata Kritik olarak
sınıflandırılmıştır.

Test @Tag("hata") ile işaretlenmiştir.

BDD aşamasında `para_cekme.feature` dosyasındaki
"Dondurulmuş hesaptan para çekme" senaryosu ile
hesap bakiyesinin 1000 TL'den 700 TL'ye düştüğü
yeniden doğrulanmıştır.

![H-10 BDD Hata Kanıtı](img/BDD-para-cekme-H-10.png)

![H-10 Hata Kanıtı](img/H-10-dondurulmus-hesaptan-cekim-hatasi.png)


### H-11 — Başarısız işlem kayıtlarının oluşturulmaması

| Alan | Açıklama |
|---|---|
| Hata No | H-11 |
| Açıklama | Reddedilen para yatırma ve çekme işlemleri işlem geçmişine kaydedilmemektedir. |
| İhlal edilen gereksinim | R-2.7, R-3.8, R-9.2, Bölüm 6 |
| Yeniden üretme adımları (WB-16) | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. İşlem geçmişinin boş olduğunu doğrula. 3. -100 TL yatırmayı dene. 4. İşlem geçmişini sorgula. |
| Yeniden üretme adımları (WB-17) | 1. 1000 TL bakiyeli STANDARD hesap oluştur. 2. İşlem geçmişinin boş olduğunu doğrula. 3. 1100 TL çekmeyi dene. 4. İşlem geçmişini sorgula. |
| Beklenen | Her iki reddedilen işlem için FAILED durumunda bir işlem kaydı oluşturulmalıdır. |
| Gerçekleşen | İşlemler reddedilmiş ancak işlem geçmişinde beklenen 1 kayıt yerine 0 kayıt bulunmuştur. |
| Yakalayan test | `AccountServiceWhiteBoxTest.deposit_reddedilenIslem_kaydedilmeli` ve `AccountServiceWhiteBoxTest.withdraw_reddedilenIslem_kaydedilmeli` |
| Test ID | WB-16, WB-17 |
| Hangi teknikle bulundu | Beyaz Kutu |
| Etki seviyesi | Düşük |

#### Kök Neden

AccountService sınıfında reddedilen yatırma ve
çekme işlemleri için FAILED işlem kaydı
oluşturma mekanizması bulunmamaktadır.

TransactionService sınıfındaki record metodu
işlem durumunu doğrudan TransactionStatus.SUCCESS
olarak belirlemektedir.

Testlerde başarısız işlem kaydının varlığı
kontrol edilmiştir. Kayıt oluşturulmadığından
beklenen FAILED durumunun ve diğer kayıt
alanlarının doğrulanması mümkün olmamıştır.

İki bulgu ortak kayıt eksikliği nedeniyle
aynı hata kaydı altında birleştirilmiştir.

Her iki test @Tag("hata") ile işaretlenmiştir.

![H-11 Hata Kanıtı](img/H-11-basarisiz-islem-kaydi-hatasi.png)


### H-12 — Önceki günün çekimlerinin günlük limite dahil edilmesi

| Alan | Açıklama |
|---|---|
| Hata No | H-12 |
| Açıklama | Günlük para çekme toplamı hesaplanırken önceki günlere ait başarılı çekimler de toplama dahil edilmektedir. |
| İhlal edilen gereksinim | R-3.5, G-6, Bölüm 3 |
| Yeniden üretme adımları | 1. 10000 TL bakiyeli STANDARD hesap oluştur. 2. Bugün 1000 TL çekim gerçekleştir. 3. Repository üzerinden önceki güne ait 4000 TL tutarında başarılı çekim kaydı oluştur. 4. getDailyWithdrawalTotal metodunu çalıştır. |
| Beklenen | Yalnızca bugünkü çekim hesaba katılmalı ve günlük toplam 1000 TL olmalıdır. |
| Gerçekleşen | Önceki günün çekimi de hesaba katılmış ve günlük toplam 5000 TL olarak hesaplanmıştır. |
| Yakalayan test | `AccountServiceWhiteBoxTest.getDailyWithdrawalTotal_oncekiGun_dahilEdilmemeli` |
| Test ID | WB-18 |
| Hangi teknikle bulundu | Beyaz Kutu |
| Etki seviyesi | Yüksek |

#### Kök Neden

TransactionService sınıfındaki
getDailyWithdrawalTotal metodu, repository
üzerinden hesap numarası, işlem türü ve
işlem durumu filtrelerini kullanmaktadır.

Ancak işlem tarihine göre filtreleme
yapılmamaktadır.

Bu nedenle günlük limit hesabında yalnızca
bugüne ait başarılı çekimlerin dikkate alınması
gereksinimi ihlal edilmektedir.

Önceki güne ait kayıt, test ortamında repository
kullanılarak hazırlanmıştır. Uygulamanın kaynak
kodunda herhangi bir değişiklik yapılmamıştır.

Test doğrudan günlük çekim toplamındaki hatayı
doğrulamaktadır. Sonraki bir çekim işleminin
reddedilmesi ayrıca test edilmemiştir.

Test @Tag("hata") ile işaretlenmiştir.

![H-12 Hata Kanıtı](img/H-12-gunluk-cekim-tarih-filtreleme-hatasi.png)

### H-13 — Bulunamayan hesap sorgusunda yanlış HTTP durum kodu

| Alan | Açıklama |
|---|---|
| Hata No | H-13 |
| Açıklama | Mevcut olmayan hesap sorgulandığında HTTP 404 yerine HTTP 200 dönmektedir. |
| İhlal edilen gereksinim | R-10.2, Bölüm 7 |
| Yeniden üretme adımları | 1. Mevcut olmayan bir hesap numarası belirle. 2. GET /api/accounts/{no} isteği gönder. 3. HTTP durum kodunu kontrol et. |
| Beklenen | HTTP 404 Not Found dönmelidir. |
| Gerçekleşen | HTTP 200 OK dönmüştür. |
| Yakalayan test | `AccountControllerIntegrationTest.getAccount_bulunamayan_404Donmeli` |
| Test ID | API-01 |
| Hangi teknikle bulundu | API / Entegrasyon |
| Etki seviyesi | Orta |

#### Kök Neden

AccountController sınıfındaki getAccount metodunda
hesap bulunamadığında `ResponseEntity.ok(null)`
döndürülmektedir.

Bu nedenle mevcut olmayan hesap için 404 yerine
200 durum kodu oluşmaktadır.

Test @Tag("hata") ile işaretlenmiştir.
Uygulamanın kaynak kodunda bu hataya müdahale edilmemiştir.

PM-22 Postman testiyle hata yerel ve canlı servis
ortamlarında yeniden doğrulanmıştır.

![H-13 API Hata Kanıtı](img/H-13-bulunamayan-hesap-404-hatasi.png)

### H-14 — Eşzamanlı para yatırma işlemlerinde bakiye tutarsızlığı

| Alan | Açıklama |
|---|---|
| Hata No | H-14 |
| Açıklama | Eşzamanlı para yatırma işlemleri başarılı olarak kaydedilmesine rağmen yatırılan tutarların tamamı hesap bakiyesine yansımamaktadır. |
| İhlal edilen gereksinim | R-2.5 |
| Yeniden üretme adımları | 1. Canlı serviste 1000 TL bakiyeli STANDARD hesap oluştur. 2. JMeter ile 50 eşzamanlı kullanıcı kullanarak 60 saniye boyunca aynı hesaba 1 TL yatırma istekleri gönder. 3. Başarılı işlem sayısını belirle. 4. Hesap bakiyesini ve işlem geçmişini sorgula. 5. Beklenen bakiye ile gerçekleşen bakiyeyi karşılaştır. |
| Beklenen | 11140 TL |
| Gerçekleşen | 7968 TL |
| Bakiye farkı | 3172 TL |
| Yakalayan test | bankaccount-yuk-testi.jmx |
| Test ID | PERF-01 |
| Hangi teknikle bulundu | Performans / Canlı Servis Yük Testi |
| Etki seviyesi | Kritik |

#### Olası Kök Neden

Eşzamanlı para yatırma işlemlerinde bakiye güncelleme
işlemlerinin birbirini ezmesi (lost update) muhtemel
kök nedendir. Kaynak kod düzeyindeki kesin neden
doğrulanmamıştır.

Başarılı 10140 para yatırma kaydının işlem geçmişinde
bulunması ve toplam yatırılan tutarın 10140 TL olması,
bakiye güncelleme tutarsızlığını doğrulamaktadır.

Uygulamanın kaynak kodunda bu hataya müdahale
edilmemiştir.

![H-14 Bakiye Tutarsızlığı](../performans/sonuclar/JMeter-bakiye-tutarsizligi-H-14.png)

![H-14 İşlem Geçmişi Kanıtı](../performans/sonuclar/JMeter-islem-gecmisi-dogrulama-H-14.png)

## 10. Sonuç ve Değerlendirme

Bu çalışmada BankAccount API uygulaması farklı yazılım
doğrulama ve sınama teknikleri kullanılarak incelenmiştir.
Testler sistem gereksinimleri referans alınarak
tasarlanmış ve gerçekleştirilmiştir.

### Test Çalışmalarının Genel Özeti

| Test Tekniği | Test / Senaryo Sayısı |
|---|---:|
| Kara kutu testleri | 46 |
| Beyaz kutu testleri | 20 |
| TDD testleri | 2 |
| BDD senaryoları (öğrenci tarafından hazırlanan) | 19 |
| MockMvc entegrasyon testleri | 26 |
| Postman API istekleri | 24 |
| Toplam | 137 |

Öğretim elemanı tarafından verilen iki örnek BDD
senaryosu dahil edildiğinde toplam sayı 139 olmaktadır.

GitHub Actions üzerinde çalıştırılan 115 otomatik testin
88'i başarılı olmuş, hata etiketli 27 testin tamamı
beklenen hataları yakalamıştır. Postman ve JMeter
çalışmaları bu Maven test sayısına dahil değildir.

Postman koleksiyonunda 24 istek ve 51 doğrulama
gerçekleştirilmiştir. Yerel ve canlı servis ortamlarında
44 doğrulama başarılı, 7 doğrulama başarısız olmuştur.

JMeter ile 10141 HTTP isteği gerçekleştirilmiştir.
Bu istekler bağımsız test senaryosu sayısı olarak
değerlendirilmemiştir.

Ayrıca dört bağımsız canlı servis kabul doğrulaması
gerçekleştirilmiştir. Bunlar mevcut Postman hata
senaryolarının yeniden doğrulaması olduğundan
137 test/istek toplamına eklenmemiştir.

### Test Tekniklerinin Hata Bulmadaki Katkısı

| Test Tekniği | Tespit Edilen Hatalar / Katkı |
|---|---|
| Denklik sınıfı ve sınır değer analizi | H-01, H-02, H-03 |
| Karar tablosu testi | H-04, H-05 |
| Durum geçiş testi | H-06, H-07 |
| Beyaz kutu testi | H-08, H-09, H-10, H-11, H-12 |
| BDD | H-04, H-06, H-08, H-09, H-10 hatalarının iş senaryolarıyla doğrulanması |
| Entegrasyon ve API testleri | H-13 hatasının bulunması ve önceki hataların HTTP katmanında doğrulanması |
| Performans testi | H-14 eşzamanlı bakiye güncelleme tutarsızlığının bulunması |
| TDD | Hesap özeti özelliğinin Red-Green-Refactor döngüsüyle geliştirilmesi |
| Statik analiz | Kaynak kodun Checkstyle kurallarına uygunluğunun kontrol edilmesi |

Toplam 14 farklı hata tespit edilmiştir. Aynı hatanın
birden fazla test tekniğiyle bulunması yeni bir hata
olarak sayılmamıştır.

### Kod Kapsamı ve Sürekli Entegrasyon

Tüm otomatik testler sonrasında service paketinin
dal kapsamı %96,43 olarak ölçülmüştür. Ödevde belirtilen
en az %80 dal kapsamı hedefi sağlanmıştır.

Checkstyle kontrolleri başarıyla tamamlanmış ve
GitHub Actions pipeline'ı başarılı sonuçlanmıştır.

### Canlı Servis ve Eşzamanlılık Bulguları

Canlı servis üzerinde gerçekleştirilen Postman testleri,
yerel ortamda belirlenen API hatalarının yeniden
doğrulanmasını sağlamıştır.

H-14 numaralı bakiye tutarsızlığı bu çalışma kapsamında
canlı servis üzerinde gerçekleştirilen eşzamanlı yük
testinde ortaya çıkmıştır.

10140 başarılı para yatırma işlemine rağmen hesap
bakiyesinde 3172 TL eksiklik oluşması, HTTP durum
kodlarının tek başına işlem doğruluğunu kanıtlamadığını
göstermiştir.

### Projeye Yeniden Başlanması Durumunda

Projeye yeniden başlanması durumunda:

- Gereksinim ve test senaryosu eşleştirmeleri başlangıçta hazırlanırdı.
- Test verilerinin birbirinden bağımsızlığına daha fazla dikkat edilirdi.
- Eşzamanlılık ve bakiye tutarlılığı testleri daha erken gerçekleştirilirdi.
- Kod kapsamı her geliştirme aşamasından sonra yeniden ölçülürdü.
- CI/CD kontrolleri geliştirme sürecinin başından itibaren takip edilirdi.

Sonuç olarak farklı test tekniklerinin birbirini
tamamladığı ve tek bir test tekniğinin uygulamadaki
bütün hata türlerini belirlemek için yeterli olmadığı
görülmüştür.


---

# KISIM 2 — Selenium + Cucumber (Web Otomasyonu)

## K2.1 Seçilen Uygulama

- **Site / uygulama:** The Internet
- **Site adresi:** https://the-internet.herokuapp.com/
- **Repo adresi:** https://github.com/aynuryldz/bil002-selenium

### Neden seçildi?

The Internet uygulaması, web otomasyon testleri için hazırlanmış,
herkese açık bir deneme uygulamasıdır. Kullanıcı girişi, oturum
yönetimi, açılır liste ve dinamik eleman yükleme gibi farklı web
işlevlerini test etme olanağı sağlamaktadır.

Gerçek kullanıcı hesabı, kişisel veri, CAPTCHA veya gerçek ödeme
gerektirmeden test yapılabilmesi nedeniyle tercih edilmiştir.
Testlerde uygulamanın sunduğu demo kullanıcı bilgileri kullanılmıştır.

### Test edilen akışlar

1. Kullanıcı girişi, hata mesajları ve oturum yönetimi.
2. Açılır listenin başlangıç durumu ve seçenek değiştirme işlemleri.
3. Gizli ve sonradan oluşturulan web elemanlarının dinamik yüklenmesi.

Testler Java 17, Maven, Selenium WebDriver 4.27.0,
Cucumber-JVM 7.20.1, JUnit 5 ve Google Chrome kullanılarak
gerçekleştirilmiştir.

## K2.2 Senaryo Tablosu

| Feature Dosyası | Senaryo Tanımı | Test Vakası | Pozitif/Negatif | Scenario Outline? | Kısa Açıklama |
|---|---:|---:|---|---|---|
| giris.feature | 3 | 5 | Pozitif ve negatif | Evet | Geçerli giriş, geçersiz giriş bilgileri, oturum kapatma ve yetkisiz erişim |
| dropdown.feature | 3 | 3 | Pozitif | Hayır | Başlangıç durumu, seçilebilir seçenekler ve seçim değiştirme |
| dinamik_yukleme.feature | 2 | 2 | Pozitif | Hayır | Gizli elemanın görünür olması ve yeni elemanın oluşturulması |
| **Toplam** | **8** | **10** | | | |

### Ayrıntılı Test Senaryoları

| Test ID | Senaryo | Beklenen Sonuç | Gerçekleşen Sonuç | Sonuç |
|---|---|---|---|---|
| SEL-01 | Geçerli bilgilerle giriş | Güvenli alan görüntülenmeli | Secure Area görüntülendi | Başarılı |
| SEL-02 | Geçersiz kullanıcı adı, parola ve boş kullanıcı adı | İlgili hata mesajı gösterilmeli ve giriş engellenmeli | Üç veri satırında da beklenen hata mesajı gösterildi | Başarılı |
| SEL-03 | Oturum kapatma ve güvenli alana tekrar erişme | Giriş sayfasına dönülmeli ve yetkisiz erişim engellenmeli | Oturum kapatıldı ve korumalı sayfaya erişim engellendi | Başarılı |
| SEL-04 | Açılır listenin başlangıç durumunu kontrol etme | Başlangıç seçeneği devre dışı ve iki seçenek seçilebilir olmalı | Beklenen başlangıç durumu ve seçenekler doğrulandı | Başarılı |
| SEL-05 | Option 1 seçeneğini seçme | Option 1 seçili olmalı | Option 1 seçildi | Başarılı |
| SEL-06 | Mevcut seçimi Option 2 olarak değiştirme | Option 2 seçili olmalı | Option 2 seçildi | Başarılı |
| SEL-07 | Gizli elemanın dinamik yüklenmesi | Başlangıçta gizli olan eleman görünür olmalı | Hello World! metni görüntülendi | Başarılı |
| SEL-08 | Başlangıçta bulunmayan elemanın oluşturulması | Yükleme sonrasında eleman oluşturulmalı ve görünür olmalı | Hello World! metni görüntülendi | Başarılı |

SEL-02 senaryosu Scenario Outline ve Examples kullanılarak
üç farklı giriş verisiyle çalıştırılmıştır. Bu nedenle sekiz
senaryo tanımından toplam on test vakası elde edilmiştir.

SEL-03 ve SEL-04 senaryoları ilk test çalıştırmasından sonra
ek doğrulamalarla güçlendirilmiştir. Dinamik yükleme senaryoları
SEL-07 ve SEL-08 ise test kapsamını genişletmek amacıyla eklenmiştir.

Tablodaki sonuçlar son başarılı test çalıştırmasına aittir.

## K2.3 Page Object Model Yapısı

| Page Sınıfı | Sorumluluğu |
|---|---|
| LoginPage.java | Kullanıcı adı, parola, giriş butonu, giriş ekranı ve hata mesajlarının kontrolü |
| SecurePage.java | Güvenli alan başlığının doğrulanması, oturum kapatma ve korumalı sayfaya erişim |
| DropdownPage.java | Açılır liste, seçilen seçenek, başlangıç durumu ve seçilebilir seçeneklerin kontrolü |
| DynamicLoadingPage.java | Yükleme işleminin başlatılması, dinamik elemanın varlık ve görünürlük kontrolü |

Web elemanlarına ait locator tanımları ilgili Page Object
sınıflarında tutulmuştur.

WebSteps.java sınıfı Gherkin adımlarını Page Object metotlarına
bağlamakta ve JUnit assertion metotlarıyla sonuçları doğrulamaktadır.
Step Definitions sınıfında doğrudan locator kullanılmamıştır.

CucumberTestRunner.java sınıfı JUnit Platform Suite kullanılarak
hazırlanmış ve features klasöründeki senaryoları çalıştıracak
şekilde yapılandırılmıştır.

## K2.4 Bekleme (Wait) Stratejisi

Testlerde sabit süreli Thread.sleep yerine Selenium WebDriverWait
ve ExpectedConditions kullanılmıştır.

| Page Sınıfı | Bekleme Koşulu | Süre |
|---|---|---:|
| LoginPage | Eleman görünürlüğü, tıklanabilirlik ve URL kontrolü | 10 saniye |
| SecurePage | Güvenli alan URL kontrolü, başlık görünürlüğü ve çıkış butonunun tıklanabilirliği | 10 saniye |
| DropdownPage | Açılır listenin görünürlüğü ve tıklanabilirliği | 10 saniye |
| DynamicLoadingPage | Başlatma butonunun tıklanabilirliği ve dinamik sonuç elemanının görünürlüğü | 15 saniye |

SEL-07 senaryosunda sonuç elemanının başlangıçta mevcut fakat
gizli olduğu; SEL-08 senaryosunda ise başlangıçta bulunmadığı
doğrulanmıştır.

Yükleme işlemi sonrasında her iki senaryoda sonuç elemanının
görünür olması WebDriverWait ile beklenmiş ve metin içeriğinin
Hello World! olduğu doğrulanmıştır.

Her senaryo için Cucumber @Before kancasıyla yeni tarayıcı
oturumu oluşturulmuş ve @After kancasıyla oturum kapatılmıştır.
Böylece senaryolar arasındaki oturum bağımlılığı azaltılmıştır.

## K2.5 Karşılaşılan Sorunlar ve Çözümler

### Dinamik yükleme senaryosunda erişim zaman aşımı

SEL-08 senaryosunun bir headless çalıştırmasında Selenium,
Start butonunun tıklanabilir olmasını beklerken TimeoutException
hatası üretmiştir.

Bu çalıştırmada toplam 10 test vakasından dokuzu başarılı olmuş,
bir testte çalışma hatası meydana gelmiştir.

Başarısız senaryolarda otomatik ekran görüntüsü alan @After
kancası sayesinde hata anındaki tarayıcı durumu incelenmiştir.
Ekran görüntüsünde ERR_TIMED_OUT mesajı görülmüş ve problemin
web sitesine erişim zaman aşımı ile ilişkili olduğu belirlenmiştir.

Zaman aşımının uzak sunucu veya ağ bağlantısından kaynaklanan
kesin nedeni belirlenememiştir.

Testin locator ve assertion kodları değiştirilmeden önce yalnızca
SEL-08 senaryosu yeniden çalıştırılmıştır. İlgili test başarılı
olduktan sonra tüm senaryolar tekrar çalıştırılmış ve 10 test
vakasının tamamı başarıyla sonuçlanmıştır.

![Selenium erişim zaman aşımı kanıtı](img/Selenium-erisim-zaman-asimi.png)

### Chrome DevTools Protocol uyarısı

Selenium sürümü ile kullanılan Chrome sürümü arasında CDP
uyumluluğuna ilişkin uyarı mesajları görülmüştür.

Testlerde doğrudan CDP işlemleri kullanılmadığından bu uyarılar
tek başına test başarısızlığı olarak değerlendirilmemiştir.
Son test çalıştırmasında standart WebDriver işlemleri başarıyla
gerçekleştirilmiştir.

## K2.6 Çalıştırma Sonucu

Testler normal tarayıcı modunda ve headless modda çalıştırılmıştır.

Normal çalıştırma komutu:

    mvn test

Headless çalıştırma komutu:

    mvn "-Dheadless=true" test

### Son Test Çalıştırması

| Ölçüt | Sonuç |
|---|---:|
| Feature dosyası sayısı | 3 |
| Senaryo tanımı sayısı | 8 |
| Çalıştırılan test vakası | 10 |
| Başarılı test | 10 |
| Başarısız test | 0 |
| Çalıştırma hatası | 0 |
| Atlanan test | 0 |
| Başarı oranı | %100 |
| Cucumber raporunda ölçülen süre | 61 saniye |

![Selenium headless test sonuçları](img/Selenium-headless-test-sonuclari.png)

![Cucumber HTML raporu](img/Selenium-Cucumber-raporu.png)

### GitHub Actions ile otomatik çalıştırma

Selenium projesine selenium-ci.yml isimli GitHub Actions
workflow dosyası eklenmiştir.

Java 17 ve headless Chrome kullanılarak Maven testlerinin
otomatik çalıştırılması sağlanmıştır.

| Ölçüt | Sonuç |
|---|---|
| Workflow | BIL002 Selenium CI |
| Görev | selenium-tests |
| Commit | 77e8cd8 |
| Dal | main |
| Sonuç | Success |
| Pipeline süresi | 1 dakika 26 saniye |
| Artifact | selenium-test-raporlari |

![Selenium CI pipeline sonucu](img/Selenium-CI-pipeline-sonucu.png)

![Selenium CI test sonuçları](img/Selenium-CI-test-sonuclari.png)

### Genel Değerlendirme

Selenium ve Cucumber ile üç farklı işlev üzerinde uçtan uca
test otomasyonu gerçekleştirilmiştir.

Üç feature dosyası, sekiz senaryo tanımı, on test vakası ve
dört Page Object sınıfı hazırlanmıştır. Pozitif ve negatif
testler uygulanmış, Scenario Outline ile veri güdümlü test
gerçekleştirilmiştir.

Explicit wait kullanımı, anlamlı assertion kontrolleri,
başarısız senaryolarda otomatik ekran görüntüsü, headless
çalıştırma, Cucumber HTML raporu ve GitHub Actions otomasyonu
ile test altyapısı desteklenmiştir.

Son başarılı çalıştırmada tüm test vakaları geçmiş ve
GitHub Actions pipeline'ı başarıyla tamamlanmıştır.

