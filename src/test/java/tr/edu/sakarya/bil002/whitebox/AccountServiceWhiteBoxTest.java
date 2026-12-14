package tr.edu.sakarya.bil002.whitebox;

import static org.junit.jupiter.api.Assertions.assertEquals;
import tr.edu.sakarya.bil002.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import static org.junit.jupiter.api.Assertions.assertThrows;
import tr.edu.sakarya.bil002.exception.LimitExceededException;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.service.AccountService;
import tr.edu.sakarya.bil002.exception.AccountNotFoundException;
import static org.junit.jupiter.api.Assertions.assertAll;
import tr.edu.sakarya.bil002.exception.InsufficientBalanceException;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;
import java.time.LocalDateTime;
import java.util.List;

import tr.edu.sakarya.bil002.model.Transaction;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.repository.TransactionRepository;
import tr.edu.sakarya.bil002.service.TransactionService;
/**
 * Beyaz kutu testleri: kaynak kodu inceleyerek dal kapsama (branch coverage) hedefleyin.
 * Her if-else dalı için en az bir test olmalı. Kapsama raporu: mvn test → target/site/jacoco/index.html
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
class AccountServiceWhiteBoxTest {

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private TransactionRepository transactionRepository;
    
    // WB-01 - R-8.2, R-8.3, R-8.4- H-08
    @Tag("hata")
    @Test
    void calculateInterest_standartHesap_dogruFaiz() {
        Account hesap = accountService.createAccount(
               "Aynur", "STANDARD", 1000.0);

        Account sonuc = accountService.calculateInterest(
                hesap.getAccountNumber());

        assertEquals(1002.50, sonuc.getBalance(), 0.001);

        assertEquals(1002.50, accountService.getAccount(
             hesap.getAccountNumber()).getBalance(), 0.001);
    }

    // WB-02 - R-8.2, R-8.3, R-8.4- H-08
    @Tag("hata")
    @Test
    void calculateInterest_premiumHesap_dogruFaiz() {
        Account hesap = accountService.createAccount(
               "Aynur", "PREMIUM", 1000.0);

        Account sonuc = accountService.calculateInterest(
                hesap.getAccountNumber());

        assertEquals(1004.17, sonuc.getBalance(), 0.001);

        assertEquals(1004.17, accountService.getAccount(
                hesap.getAccountNumber()).getBalance(), 0.001);
    }

    // WB-03 - R-3.5, R-3.6, G-4
    @Test
    void withdraw_gunlukLimitKontrol_standart() {
        Account hesap = accountService.createAccount(
            "Aynur", "STANDARD", 10000.0);

        String hesapNo = hesap.getAccountNumber();

        Account sonuc = accountService.withdraw(hesapNo, 5000.0);

        assertEquals(5000.0, sonuc.getBalance(), 0.001);

        assertThrows(LimitExceededException.class,
                () -> accountService.withdraw(hesapNo, 0.01));

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(5000.0, guncelHesap.getBalance(), 0.001);
        assertEquals(AccountStatus.ACTIVE, guncelHesap.getStatus());
    }

    // WB-04 - R-3.5, R-3.6, G-4
    @Test
    void withdraw_gunlukLimitKontrol_premium() {
        Account hesap = accountService.createAccount(
            "Aynur", "PREMIUM", 40000.0);

        String hesapNo = hesap.getAccountNumber();

        Account sonuc = accountService.withdraw(hesapNo, 19999.99);

        assertEquals(20000.01, sonuc.getBalance(), 0.001);

        assertThrows(LimitExceededException.class,
                () -> accountService.withdraw(hesapNo, 0.02));

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(20000.01, guncelHesap.getBalance(), 0.001);
        assertEquals(AccountStatus.ACTIVE, guncelHesap.getStatus());
    }
    // WB-05 - R-1.1
    @Test
    void createAccount_nullHesapSahibi_reddedilmeli() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(
                        null, "STANDARD", 1000.0));
    }

    // WB-06 - R-1.1
    @Test
    void createAccount_boslukHesapSahibi_reddedilmeli() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(
                        "   ", "STANDARD", 1000.0));
    }

    // WB-07 - R-1.3, R-1.6
    @Test
    void createAccount_nullBaslangicBakiyesi_sifirOlmali() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", null);

        assertEquals(0.0, hesap.getBalance(), 0.001);
        assertEquals(AccountStatus.ACTIVE, hesap.getStatus());
    }
    // WB-08 - R-2.2, G-4
    @Test
    void deposit_nullMiktar_reddedilmeli() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        assertThrows(IllegalArgumentException.class,
                () -> accountService.deposit(hesapNo, null));

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
        assertEquals(AccountStatus.ACTIVE, guncelHesap.getStatus());
    }

    // WB-09 - R-3.2, G-4
    @Test
    void withdraw_nullMiktar_reddedilmeli() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(hesapNo, null));

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
        assertEquals(AccountStatus.ACTIVE, guncelHesap.getStatus());
    }

    // WB-10 - R-3.2, G-4
    @Test
    void withdraw_sifirMiktar_reddedilmeli() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(hesapNo, 0.0));

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(1000.0, guncelHesap.getBalance(), 0.001);
        assertEquals(AccountStatus.ACTIVE, guncelHesap.getStatus());
    }    
        // WB-11 - R-4.1, G-4, G-5
    @Test
    void transfer_nullMiktar_reddedilmeli() {
        Account kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        Account hedef = accountService.createAccount(
                "Ali", "STANDARD", 500.0);

        String kaynakNo = kaynak.getAccountNumber();
        String hedefNo = hedef.getAccountNumber();

        assertThrows(IllegalArgumentException.class,
                () -> accountService.transfer(
                        kaynakNo, hedefNo, null));

        Account guncelKaynak = accountService.getAccount(kaynakNo);
        Account guncelHedef = accountService.getAccount(hedefNo);

        assertEquals(1000.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(500.0, guncelHedef.getBalance(), 0.001);

        assertEquals(AccountStatus.ACTIVE, guncelKaynak.getStatus());
        assertEquals(AccountStatus.ACTIVE, guncelHedef.getStatus());
    }

    // WB-12 - R-4.1, G-4, G-5
    @Test
    void transfer_sifirMiktar_reddedilmeli() {
        Account kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        Account hedef = accountService.createAccount(
                "Ali", "STANDARD", 500.0);

        String kaynakNo = kaynak.getAccountNumber();
        String hedefNo = hedef.getAccountNumber();

        assertThrows(IllegalArgumentException.class,
                () -> accountService.transfer(
                        kaynakNo, hedefNo, 0.0));

        Account guncelKaynak = accountService.getAccount(kaynakNo);
        Account guncelHedef = accountService.getAccount(hedefNo);

        assertEquals(1000.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(500.0, guncelHedef.getBalance(), 0.001);

        assertEquals(AccountStatus.ACTIVE, guncelKaynak.getStatus());
        assertEquals(AccountStatus.ACTIVE, guncelHedef.getStatus());
    }

    // WB-13 - R-4.2, G-4, G-5
    @Test
    void transfer_hedefHesapBulunamadi_reddedilmeli() {
        Account kaynak = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String kaynakNo = kaynak.getAccountNumber();

        assertThrows(AccountNotFoundException.class,
                () -> accountService.transfer(
                        kaynakNo, "0000000000", 300.0));

        Account guncelKaynak = accountService.getAccount(kaynakNo);

        assertEquals(1000.0, guncelKaynak.getBalance(), 0.001);
        assertEquals(AccountStatus.ACTIVE, guncelKaynak.getStatus());
    }

    // WB-14 - R-1.4- H-09
    @Tag("hata")
    @Test
    void createAccount_negatifBaslangicBakiyesi_reddedilmeli() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(
                        "Aynur", "STANDARD", -100.0));
    }

    // WB-15 - R-3.3, G-4- H-10
    @Tag("hata")
    @Test
    void withdraw_dondurulmusHesap_reddedilmeli() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        accountService.freezeAccount(hesapNo);

        assertAll(
                () -> assertThrows(InvalidAccountStateException.class,
                        () -> accountService.withdraw(hesapNo, 300.0)),

                () -> assertEquals(1000.0, accountService.getAccount(
                        hesapNo).getBalance(), 0.001),

                () -> assertEquals(AccountStatus.FROZEN,
                        accountService.getAccount(hesapNo).getStatus())
        );
    }

    // WB-16 - R-2.7, R-9.2- H-11
    @Tag("hata")
    @Test
    void deposit_reddedilenIslem_kaydedilmeli() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        assertEquals(0, accountService.getTransactionHistory(
                hesapNo).size());

        assertThrows(IllegalArgumentException.class,
                () -> accountService.deposit(hesapNo, -100.0));

        assertEquals(1, accountService.getTransactionHistory(
                hesapNo).size());
    }

    // WB-17 - R-3.8, R-9.2- H-11
    @Tag("hata")
    @Test
    void withdraw_reddedilenIslem_kaydedilmeli() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        assertEquals(0, accountService.getTransactionHistory(
                hesapNo).size());

        assertThrows(InsufficientBalanceException.class,
                () -> accountService.withdraw(hesapNo, 1100.0));

        assertEquals(1, accountService.getTransactionHistory(
                hesapNo).size());
    }
        
    // WB-18 - R-3.5, G-6,Bolum 3 - H-12 
    @Tag("hata")
    @Test
    void getDailyWithdrawalTotal_oncekiGun_dahilEdilmemeli() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 10000.0);

        String hesapNo = hesap.getAccountNumber();

        accountService.withdraw(hesapNo, 1000.0);

        Transaction eskiIslem = new Transaction(
                hesapNo, TransactionType.WITHDRAWAL,
                4000.0, 10000.0,
                "Onceki gun para cekme",
                TransactionStatus.SUCCESS);

        eskiIslem.setTimestamp(LocalDateTime.now().minusDays(1));

        transactionRepository.save(eskiIslem);

        assertEquals(1000.0,
                transactionService.getDailyWithdrawalTotal(hesapNo),
                0.001);
    }

    // WB-19 - R-3.5, R-4.8, Bolum 3
    @Test
    void getDailyWithdrawalTotal_sadeceBasariliCekimler() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 10000.0);

        String hesapNo = hesap.getAccountNumber();

        Transaction basariliCekim = new Transaction(
                hesapNo, TransactionType.WITHDRAWAL,
                1000.0, 9000.0,
                "Basarili cekim", TransactionStatus.SUCCESS);

        Transaction basarisizCekim = new Transaction(
                hesapNo, TransactionType.WITHDRAWAL,
                2000.0, 9000.0,
                "Basarisiz cekim", TransactionStatus.FAILED);

        Transaction transfer = new Transaction(
                hesapNo, TransactionType.TRANSFER,
                300.0, 8700.0,
                "Transfer", TransactionStatus.SUCCESS);

        Transaction yatirma = new Transaction(
                hesapNo, TransactionType.DEPOSIT,
                500.0, 9200.0,
                "Para yatirma", TransactionStatus.SUCCESS);

        transactionRepository.saveAll(List.of(
                basariliCekim, basarisizCekim, transfer, yatirma));

        assertEquals(1000.0,
                transactionService.getDailyWithdrawalTotal(hesapNo),
                0.001);
    }

    // WB-20 - R-2.6, R-3.7, R-9.2, R-9.3
    @Test
    void getTransactionHistory_basariliIslemler_yeniTarihOnce() {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        accountService.deposit(hesapNo, 200.0);
        accountService.withdraw(hesapNo, 100.0);

        List<Transaction> gecmis =
                accountService.getTransactionHistory(hesapNo);

        assertEquals(2, gecmis.size());

        Transaction cekim = gecmis.get(0);
        Transaction yatirma = gecmis.get(1);

        assertEquals(hesapNo, cekim.getAccountNumber());
        assertEquals(TransactionType.WITHDRAWAL, cekim.getType());
        assertEquals(TransactionStatus.SUCCESS, cekim.getStatus());
        assertEquals(100.0, cekim.getAmount(), 0.001);
        assertEquals(1100.0, cekim.getBalanceAfter(), 0.001);

        assertEquals(hesapNo, yatirma.getAccountNumber());
        assertEquals(TransactionType.DEPOSIT, yatirma.getType());
        assertEquals(TransactionStatus.SUCCESS, yatirma.getStatus());
        assertEquals(200.0, yatirma.getAmount(), 0.001);
        assertEquals(1200.0, yatirma.getBalanceAfter(), 0.001);
    }
}
