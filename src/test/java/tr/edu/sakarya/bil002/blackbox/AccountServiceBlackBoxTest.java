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
