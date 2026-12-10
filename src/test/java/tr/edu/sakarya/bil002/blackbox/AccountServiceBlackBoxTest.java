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

        // Arrange: Test icin hesap olustur.
        var hesap = accountService.createAccount(
            "Aynur", "STANDARD", 1000.0);

        // Act: Hesaba 500 TL yatir.
        var sonuc = accountService.deposit(
            hesap.getAccountNumber(), 500.0);

        // Assert: Bakiyenin 1500 TL oldugunu dogrula.
     assertEquals(1500.0, sonuc.getBalance(), 0.001);
    }
    @Tag("hata")
    @Test
    void deposit_sifirMiktar_reddedilmeli() {
        // EP-02 - R-2.2
        // H-01: Sifir TL yatirma islemi reddedilmiyor.

        // Arrange: Yeni bir hesap olustur.
        var hesap = accountService.createAccount(
            "Aynur", "STANDARD", 1000.0);

        // Act ve Assert: Sifir TL yatirma islemi reddedilmeli.
        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 0.0));
    }

    @Test
    void deposit_negatifMiktar_reddedilmeli() {
        // EP-03 - R-2.2

        // Arrange: 1000 TL bakiyeli hesap olustur.
        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        // Act ve Assert: Negatif tutar reddedilmeli.
        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -500.0));
    }

    @Test
    void deposit_dondurulmusHesap_reddedilmeli() {
        // EP-04 - R-2.3

        // Arrange: Yeni bir hesap olustur.
        var hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        // Hesabi dondur.
        accountService.freezeAccount(
                hesap.getAccountNumber());

        // Act ve Assert: Dondurulmus hesaba
        // para yatirma islemi reddedilmeli.
        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));
    }

    @Test
    void deposit_kapaliHesap_reddedilmeli() {
        // EP-05 - R-2.3

        // Arrange: Sifir bakiyeli hesap olustur.
        var hesap = accountService.createAccount(
            "Aynur", "STANDARD", 0.0);//Kuralı ihlal etmesin diye 0 bakiye kullandık.

        // Hesabi kapat.
        accountService.closeAccount(
                hesap.getAccountNumber());

        // Act ve Assert: Kapali hesaba
        // para yatirma islemi reddedilmeli.
        assertThrows(Exception.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));
    }

    // ===================== BVA TESTLERİ — Sınır Değer Analizi =====================

    @Test
    void deposit_sifirTL_sinirDegeri() {
        // TODO
    }

    @Test
    void deposit_birKurus_minimumGecerli() {
        // TODO
    }

    @Test
    void deposit_standartMaksimum_10000TL() {
        // TODO
    }

    @Test
    void deposit_standartMaksimumuAsan_10001TL() {
        // TODO
    }

    @Test
    void withdraw_tamBakiye_cekilebilmeli() {
        // TODO
    }

    @Test
    void withdraw_bakiyedenFazla_reddedilmeli() {
        // TODO
    }

    // ===================== DURUM GEÇİŞ TESTLERİ =====================

    @Test
    void hesap_aktiftenDonduruldu() {
        // TODO
    }

    @Test
    void hesap_donduruldutanAktife() {
        // TODO
    }

    @Test
    void hesap_aktiftenKapali() {
        // TODO
    }

    @Test
    void hesap_kapaliHesapYenidenAcilamaz() {
        // TODO
    }

    @Test
    void hesap_dondurulmusHesapKapatma_bakiyeSifirsa() {
        // TODO
    }

    // ===================== KARAR TABLOSU — Transfer kuralları =====================

    @Test
    void transfer_ikisiDeAktif_basarili() {
        // TODO
    }

    @Test
    void transfer_kaynakDondurulmus_reddedilmeli() {
        // TODO
    }

    @Test
    void transfer_hedefDondurulmus_reddedilmeli() {
        // TODO
    }

    @Test
    void transfer_ayniHesap_reddedilmeli() {
        // TODO
    }
}
