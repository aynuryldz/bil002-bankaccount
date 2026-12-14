package tr.edu.sakarya.bil002.blackbox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import tr.edu.sakarya.bil002.service.AccountService;

/**
 * Kara kutu testleri: yalnızca docs/GEREKSINIMLER.md belgesine bakarak yazılmalıdır.
 * Kaynak kodu okumadan, girdi/çıktı davranışını test edin.
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
class AccountServiceBlackBoxTest {

    @Autowired
    private AccountService accountService;

    // ===================== EP TESTLERİ — Denklik Sınıfı Bölümleme =====================

    @Test
    void deposit_gecerliMiktar_basarili() {
        // EP-01 - R-2.5
        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var sonuc = accountService.deposit(
                hesap.getAccountNumber(), 500.0);

        assertEquals(1500.0, sonuc.getBalance(), 0.001);

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(1500.0, guncelHesap.getBalance(), 0.001);
        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
    }

    @Tag("hata")
    @Test
    void deposit_sifirMiktar_reddedilmeli() {
        // EP-02 - R-2.2, G-4 - H-01

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var eskiBakiye = hesap.getBalance();
        var eskiDurum = hesap.getStatus();

        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 0.0));
        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void deposit_negatifMiktar_reddedilmeli() {
        // EP-03 - R-2.2, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var eskiBakiye = hesap.getBalance();
        var eskiDurum = hesap.getStatus();

        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -500.0));

        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void deposit_dondurulmusHesap_reddedilmeli() {
        // EP-04 - R-2.3, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var dondurulmusHesap = accountService.freezeAccount(
                hesap.getAccountNumber());

        var eskiBakiye = dondurulmusHesap.getBalance();
        var eskiDurum = dondurulmusHesap.getStatus();

        assertEquals("FROZEN", eskiDurum.toString());

        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));
        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void deposit_kapaliHesap_reddedilmeli() {
        // EP-05 - R-2.3, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 0.0);

        var kapaliHesap = accountService.closeAccount(
                hesap.getAccountNumber());

        var eskiBakiye = kapaliHesap.getBalance();
        var eskiDurum = kapaliHesap.getStatus();

        assertEquals("CLOSED", eskiDurum.toString());

        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));

        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void createAccount_premiumHesap_basarili() {
        // EP-06 - R-1.2

        var hesap = accountService.createAccount(
                "Aynur", "PREMIUM", 1000.0);

        assertEquals("PREMIUM", hesap.getAccountType());
    }

    @Test
    void createAccount_gecersizHesapTuru_reddedilmeli() {
        // EP-07 - R-1.2

        assertThrows(Exception.class,
                () -> accountService.createAccount(
                        "Aynur", "GOLD", 1000.0));
    }

    @Test
    void createAccount_kucukHarfHesapTuru_reddedilmeli() {
        // EP-08 - R-1.2

        assertThrows(Exception.class,
                () -> accountService.createAccount(
                       "Aynur", "standard", 1000.0));
    }

    @Test
    void createAccount_nullHesapTuru_reddedilmeli() {
        // EP-09 - R-1.2

        assertThrows(Exception.class,
                () -> accountService.createAccount(
                        "Aynur", null, 1000.0));
    }

    // ===================== BVA TESTLERİ — Sınır Değer Analizi =====================

   @Tag("hata")
    @Test
    void deposit_sifirTL_sinirDegeri() {
        // BVA-01 - R-2.2, G-4 - H-01

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var eskiBakiye = hesap.getBalance();
        var eskiDurum = hesap.getStatus();

        assertThrows(Exception.class,
               () -> accountService.deposit(
                        hesap.getAccountNumber(), 0.0));
        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void deposit_birKurus_minimumGecerli() {
        // BVA-02 - G-1, R-2.2, R-2.5

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var sonuc = accountService.deposit( 
                hesap.getAccountNumber(), 0.01);

        assertEquals(1000.01, sonuc.getBalance(), 0.001);
    }
    
    @Test
    void deposit_sifirinAlti_reddedilmeli() {
        // BVA-03 - R-2.2, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var eskiBakiye = hesap.getBalance();
        var eskiDurum = hesap.getStatus();

        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -0.01));
        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }
   
    @Test
    void deposit_standartMaksimum_10000TL() {
        // BVA-04 - R-2.4, R-2.5

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var sonuc = accountService.deposit(
                hesap.getAccountNumber(), 10000.0);

        assertEquals(11000.0, sonuc.getBalance(), 0.001);
    }

   @Test
    void deposit_standartMaksimumuAsan_10001TL() {
        // BVA-05 - R-2.4, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var eskiBakiye = hesap.getBalance();
        var eskiDurum = hesap.getStatus();

        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 10000.01));
        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }
    
    @Test
    void deposit_standartMaksimumunAlti_basarili() {
        // BVA-06 - R-2.4, R-2.5

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var sonuc = accountService.deposit(
                hesap.getAccountNumber(), 9999.99);

        assertEquals(10999.99, sonuc.getBalance(), 0.001);
    }

    @Test
    void deposit_premiumMaksimum_50000TL() {
        // BVA-07 - R-2.4, R-2.5

        var hesap = accountService.createAccount(
                "Aynur", "PREMIUM", 1000.0);

        var sonuc = accountService.deposit(
                hesap.getAccountNumber(), 50000.0);

        assertEquals(51000.0, sonuc.getBalance(), 0.001);
    }
    
    @Test
    void deposit_premiumMaksimumuAsan_reddedilmeli() {
        // BVA-08 - R-2.4, G-4

        var hesap = accountService.createAccount(
                "Aynur", "PREMIUM", 1000.0);

        var eskiBakiye = hesap.getBalance();
        var eskiDurum = hesap.getStatus();

        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 50000.01));
        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void deposit_premiumMaksimumunAlti_basarili() {
        // BVA-09 - R-2.4, R-2.5

        var hesap = accountService.createAccount(
                "Aynur", "PREMIUM", 1000.0);

        var sonuc = accountService.deposit(
                hesap.getAccountNumber(), 49999.99);

        assertEquals(50999.99, sonuc.getBalance(), 0.001);
    }

    @Tag("hata")
    @Test
    void withdraw_tamBakiye_cekilebilmeli() {
        // BVA-10 - R-3.4, R-3.6 -H-02

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 1000.0);

        assertEquals(0.0, sonuc.getBalance(), 0.001);
    }

    @Test
    void withdraw_bakiyedenFazla_reddedilmeli() {
        // BVA-11 - R-3.4, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var eskiBakiye = hesap.getBalance();
        var eskiDurum = hesap.getStatus();

        assertThrows(Exception.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), 1000.01));
        // G-4 kontrolu
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }
    @Test
    void withdraw_bakiyeninAlti_basarili() {    
        // BVA-12 - R-3.4, R-3.6

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var sonuc = accountService.withdraw(
                hesap.getAccountNumber(), 999.99);

        assertEquals(0.01, sonuc.getBalance(), 0.001);
    }

    @Test
    void withdraw_standartGunlukLimit_5000TL() {
        // BVA-13 - R-3.5, R-3.6

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 10000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 3000.0);

        assertEquals(7000.0, ilkSonuc.getBalance(), 0.001);

        var ikinciSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 2000.0);

        assertEquals(5000.0, ikinciSonuc.getBalance(), 0.001);
    }

    @Test
    void withdraw_standartGunlukLimitiAsan_reddedilmeli() {
        // BVA-14 - R-3.5, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 10000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 3000.0);

        assertEquals(7000.0, ilkSonuc.getBalance(), 0.001);

        var eskiBakiye = ilkSonuc.getBalance();
        var eskiDurum = ilkSonuc.getStatus();

        assertThrows(Exception.class, () ->
                accountService.withdraw(
                        hesap.getAccountNumber(), 2000.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void withdraw_standartGunlukLimitinAlti_basarili() {
        // BVA-15 - R-3.5, R-3.6

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 10000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 3000.0);

        assertEquals(7000.0, ilkSonuc.getBalance(), 0.001);

        var ikinciSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 1999.99);

        assertEquals(5000.01, ikinciSonuc.getBalance(), 0.001);
    }
    @Tag("hata")
    @Test
    void withdraw_premiumGunlukLimit_20000TL() {
        // BVA-16 - R-3.5, R-3.6 -H-03

        var hesap = accountService.createAccount(
                "Aynur", "PREMIUM", 40000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 12000.0);

        assertEquals(28000.0, ilkSonuc.getBalance(), 0.001);

        var ikinciSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 8000.0);

        assertEquals(20000.0, ikinciSonuc.getBalance(), 0.001);
    }

    @Test
    void withdraw_premiumGunlukLimitiAsan_reddedilmeli() {
        // BVA-17 - R-3.5, G-4

        var hesap = accountService.createAccount(
                "Aynur", "PREMIUM", 40000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 12000.0);

        assertEquals(28000.0, ilkSonuc.getBalance(), 0.001);

        var eskiBakiye = ilkSonuc.getBalance();
        var eskiDurum = ilkSonuc.getStatus();

        assertThrows(Exception.class, () ->
                accountService.withdraw(
                        hesap.getAccountNumber(), 8000.01));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(eskiBakiye, guncelHesap.getBalance(), 0.001);
        assertEquals(eskiDurum, guncelHesap.getStatus());
    }

    @Test
    void withdraw_premiumGunlukLimitinAlti_basarili() {
        // BVA-18 - R-3.5, R-3.6

        var hesap = accountService.createAccount(
                "Aynur", "PREMIUM", 40000.0);

        var ilkSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 12000.0);

        assertEquals(28000.0, ilkSonuc.getBalance(), 0.001);

        var ikinciSonuc = accountService.withdraw(
                hesap.getAccountNumber(), 7999.99);

        assertEquals(20000.01, ikinciSonuc.getBalance(), 0.001);
    }
    // ===================== DURUM GEÇİŞ TESTLERİ =====================

    @Test
    void hesap_aktiftenDonduruldu() {
        // ST-01 - R-5.1, R-5.2

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        assertEquals("ACTIVE", hesap.getStatus().toString());

        accountService.freezeAccount(hesap.getAccountNumber());

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("FROZEN", guncelHesap.getStatus().toString());
        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }

    @Test
    void hesap_aktifHesapDondurmaKaldirma_reddedilmeli() {
        // ST-02 - R-6.1, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        assertEquals("ACTIVE", hesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.unfreezeAccount(
                        hesap.getAccountNumber()));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }

    @Test
    void hesap_donduruldutanAktife() {
        // ST-06 - R-6.1, R-6.2

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var dondurulmusHesap = accountService.freezeAccount(
                hesap.getAccountNumber());

        assertEquals("FROZEN",
                dondurulmusHesap.getStatus().toString());

        accountService.unfreezeAccount(
                hesap.getAccountNumber());

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }

    @Test
    void hesap_aktiftenKapali() {
        // ST-03 - R-7.1, R-7.2, R-7.3

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 0.0);

        assertEquals("ACTIVE", hesap.getStatus().toString());

        accountService.closeAccount(hesap.getAccountNumber());

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED", guncelHesap.getStatus().toString());
        assertEquals(0.0, guncelHesap.getBalance(), 0.001);
    }

    @Tag("hata")
    @Test
    void hesap_aktifBakiyeliKapatma_reddedilmeli() {
        // ST-04 - R-7.2, G-4 - H-06

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        assertEquals("ACTIVE", hesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.closeAccount(
                        hesap.getAccountNumber()));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }
    @Tag("hata")
    @Test
    void hesap_tekrarDondurma_reddedilmeli() {
        // ST-05 - R-5.1, G-4 - H-07

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var dondurulmusHesap = accountService.freezeAccount(
                hesap.getAccountNumber());

        assertEquals("FROZEN",
                dondurulmusHesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.freezeAccount(
                        hesap.getAccountNumber()));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("FROZEN", guncelHesap.getStatus().toString());
        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }
    
    @Test
    void hesap_kapaliHesapYenidenAcilamaz() {
        // ST-10 - R-6.1, R-7.4, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 0.0);

        var kapaliHesap = accountService.closeAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED",
                kapaliHesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.unfreezeAccount(
                        hesap.getAccountNumber()));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED", guncelHesap.getStatus().toString());
        assertEquals(0.0, guncelHesap.getBalance(), 0.001);
    }

    @Test   
    void hesap_tekrarKapatma_reddedilmeli() {
        // ST-11 - R-7.1, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 0.0);

        var kapaliHesap = accountService.closeAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED",
                kapaliHesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.closeAccount(
                        hesap.getAccountNumber()));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED", guncelHesap.getStatus().toString());
        assertEquals(0.0, guncelHesap.getBalance(), 0.001);
    }

    @Test
    void hesap_dondurulmusHesapKapatma_bakiyeSifirsa() {
        // ST-07 - R-7.1, R-7.2, R-7.3

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 0.0);

        var dondurulmusHesap = accountService.freezeAccount(
                hesap.getAccountNumber());

        assertEquals("FROZEN",
                dondurulmusHesap.getStatus().toString());

        accountService.closeAccount(hesap.getAccountNumber());

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED", guncelHesap.getStatus().toString());
        assertEquals(0.0, guncelHesap.getBalance(), 0.001);
    }

    @Tag("hata")
    @Test
    void hesap_dondurulmusBakiyeliKapatma_reddedilmeli() {
        // ST-08 - R-7.2, G-4 - H-06

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var dondurulmusHesap = accountService.freezeAccount(
                hesap.getAccountNumber());

        assertEquals("FROZEN",
                dondurulmusHesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.closeAccount(
                        hesap.getAccountNumber()));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("FROZEN", guncelHesap.getStatus().toString());
        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
    }

    @Test
    void hesap_kapaliHesapDondurma_reddedilmeli() {
        // ST-09 - R-5.1, R-7.4, G-4

        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 0.0);

        var kapaliHesap = accountService.closeAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED",
                kapaliHesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.freezeAccount(
                        hesap.getAccountNumber()));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals("CLOSED", guncelHesap.getStatus().toString());
        assertEquals(0.0, guncelHesap.getBalance(), 0.001);
    }

    // ===================== KARAR TABLOSU — Transfer kuralları =====================

    @Test
    void transfer_ikisiDeAktif_basarili() {
        // DT-01 - R-4.3, R-4.5, R-4.6, G-5

        var kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

    var hedef = accountService.createAccount(
                "Deniz", "STANDARD", 500.0);

        assertEquals("ACTIVE", kaynak.getStatus().toString());
        assertEquals("ACTIVE", hedef.getStatus().toString());

        accountService.transfer(
                kaynak.getAccountNumber(),
                hedef.getAccountNumber(),
                300.0);

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        assertEquals(700.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(800.0, guncelHedef.getBalance(), 0.001);
    }
   
    @Test
    void transfer_kaynakDondurulmus_reddedilmeli() {
        // DT-02 - R-4.3, G-4, G-5

        var kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var hedef = accountService.createAccount(
                "Deniz", "STANDARD", 500.0);

        var dondurulmusKaynak = accountService.freezeAccount(
                kaynak.getAccountNumber());

        assertEquals("FROZEN",
                dondurulmusKaynak.getStatus().toString());

        assertEquals("ACTIVE", hedef.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(),
                        300.0));

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        // G-4 ve G-5 kontrolleri
        assertEquals(1000.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(500.0, guncelHedef.getBalance(), 0.001);

        assertEquals("FROZEN", guncelKaynak.getStatus().toString());
        assertEquals("ACTIVE", guncelHedef.getStatus().toString());
    }    

    @Tag("hata")
    @Test
    void transfer_hedefDondurulmus_reddedilmeli() {
        // DT-03 - R-4.3, G-4, G-5 - H-04

        var kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var hedef = accountService.createAccount(
                "Deniz", "STANDARD", 500.0);

        var dondurulmusHedef = accountService.freezeAccount(
                hedef.getAccountNumber());

        assertEquals("ACTIVE", kaynak.getStatus().toString());

        assertEquals("FROZEN",
                dondurulmusHedef.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(),
                        300.0));

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        // G-4 ve G-5 kontrolleri
        assertEquals(1000.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(500.0, guncelHedef.getBalance(), 0.001);

        assertEquals("ACTIVE", guncelKaynak.getStatus().toString());
        assertEquals("FROZEN", guncelHedef.getStatus().toString());
    }

    @Tag("hata")
    @Test
    void transfer_ayniHesap_reddedilmeli() {
        // DT-04 - R-4.4, G-4 - H-05

        var hesap = accountService.createAccount(
            "Aynur", "STANDARD", 1000.0);

        assertEquals("ACTIVE", hesap.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.transfer(
                        hesap.getAccountNumber(),
                        hesap.getAccountNumber(),
                        300.0));

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
        assertEquals("ACTIVE", guncelHesap.getStatus().toString());
    }

    @Test
    void transfer_yetersizBakiye_reddedilmeli() {
        // DT-05 - R-4.5, G-4, G-5

        var kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var hedef = accountService.createAccount(
                "Deniz", "STANDARD", 500.0);

        assertEquals("ACTIVE", kaynak.getStatus().toString());
        assertEquals("ACTIVE", hedef.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(),
                        1500.0));

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());
        // G-4 ve G-5 kontrolleri
        assertEquals(1000.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(500.0, guncelHedef.getBalance(), 0.001);

        assertEquals("ACTIVE", guncelKaynak.getStatus().toString());
        assertEquals("ACTIVE", guncelHedef.getStatus().toString());
    }

    @Tag("hata")
    @Test
    void transfer_hedefKapali_reddedilmeli() {
        // DT-06 - R-4.3, G-4, G-5 - H-04

        var kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        var hedef = accountService.createAccount(
                "Deniz", "STANDARD", 0.0);

        var kapaliHedef = accountService.closeAccount(
                hedef.getAccountNumber());

        assertEquals("ACTIVE", kaynak.getStatus().toString());
        assertEquals("CLOSED", kapaliHedef.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(),
                        300.0));

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        // G-4 ve G-5 kontrolleri
        assertEquals(1000.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(0.0, guncelHedef.getBalance(), 0.001);

        assertEquals("ACTIVE", guncelKaynak.getStatus().toString());
        assertEquals("CLOSED", guncelHedef.getStatus().toString());
    }

    @Test
    void transfer_kaynakKapali_reddedilmeli() {
        // DT-07 - R-4.3, G-4, G-5

        var kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 0.0);

        var hedef = accountService.createAccount(
                "Deniz", "STANDARD", 500.0);

        var kapaliKaynak = accountService.closeAccount(
                kaynak.getAccountNumber());

        assertEquals("CLOSED",
                kapaliKaynak.getStatus().toString());

        assertEquals("ACTIVE", hedef.getStatus().toString());

        assertThrows(Exception.class, () ->
                accountService.transfer(
                        kaynak.getAccountNumber(),
                        hedef.getAccountNumber(),
                        300.0));

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        assertEquals(0.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(500.0, guncelHedef.getBalance(), 0.001);

        assertEquals("CLOSED", guncelKaynak.getStatus().toString());
        assertEquals("ACTIVE", guncelHedef.getStatus().toString());
    }

    @Test
    void transfer_tamBakiye_basarili() {
        // DT-08 - R-4.5, R-4.6, G-5
        var kaynak = accountService.createAccount(
            "Aynur", "STANDARD", 1000.0);

    var hedef = accountService.createAccount(
                "Deniz", "STANDARD", 500.0);

        assertEquals("ACTIVE", kaynak.getStatus().toString());
        assertEquals("ACTIVE", hedef.getStatus().toString());

        accountService.transfer(
                kaynak.getAccountNumber(),
                hedef.getAccountNumber(),
                1000.0);

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        assertEquals(0.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(1500.0, guncelHedef.getBalance(), 0.001);
    }
}
