package tr.edu.sakarya.bil002.bdd;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.exception.InsufficientBalanceException;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;
import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.service.AccountService;

public class ParaTransferiAdimlari {

    @Autowired
    private AccountService accountService;

    private Account kaynak;
    private Account hedef;
    private double eskiKaynakBakiye;
    private double eskiHedefBakiye;
    private AccountStatus eskiKaynakDurum;
    private AccountStatus eskiHedefDurum;
    private Exception yakalananHata;

    @Given("transfer için kaynak hesapta {int} TL ve hedef hesapta {int} TL mevcut")
    public void transferHesaplariMevcut(int kaynakBakiye, int hedefBakiye) {
        kaynak = accountService.createAccount(
                "Aynur", "STANDARD", (double) kaynakBakiye);

        hedef = accountService.createAccount(
                "Ali", "STANDARD", (double) hedefBakiye);
    }

    @Given("hedef hesap dondurulur")
    public void hedefHesapDondurulur() {
        hedef = accountService.freezeAccount(hedef.getAccountNumber());
    }

    @When("müşteri hedef hesaba {int} TL transfer eder")
    public void musteriTransferEder(int tutar) {
        accountService.transfer(
                kaynak.getAccountNumber(),
                hedef.getAccountNumber(),
                (double) tutar);
    }

    @When("müşteri hedef hesaba {int} TL transfer etmeyi dener")
    public void musteriTransferEtmeyiDener(int tutar) {
        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        eskiKaynakBakiye = guncelKaynak.getBalance();
        eskiHedefBakiye = guncelHedef.getBalance();
        eskiKaynakDurum = guncelKaynak.getStatus();
        eskiHedefDurum = guncelHedef.getStatus();

        try {
            accountService.transfer(
                    kaynak.getAccountNumber(),
                    hedef.getAccountNumber(),
                    (double) tutar);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    // R-4.6
    @Then("kaynak hesap bakiyesi {int} TL, hedef hesap bakiyesi {int} TL olur")
    public void transferBakiyeleriDogrulanir(int kaynakBakiye, int hedefBakiye) {
        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        assertAll(
                () -> assertEquals(
                        kaynakBakiye, guncelKaynak.getBalance(), 0.001),
                () -> assertEquals(
                        hedefBakiye, guncelHedef.getBalance(), 0.001));
    }

    // R-4.5, G-4, G-5
    @Then("yetersiz bakiye nedeniyle transfer reddedilir ve hesaplar değişmez")
    public void yetersizBakiyeTransferKontrolu() {
        transferReddiniDogrula(InsufficientBalanceException.class);
    }

    // R-4.3, G-4, G-5
    @Then("dondurulmuş hedef nedeniyle transfer reddedilir ve hesaplar değişmez")
    public void dondurulmusHedefTransferKontrolu() {
        transferReddiniDogrula(InvalidAccountStateException.class);
    }

    private void transferReddiniDogrula(
            Class<? extends Exception> beklenenHata) {

        var guncelKaynak = accountService.getAccount(
                kaynak.getAccountNumber());

        var guncelHedef = accountService.getAccount(
                hedef.getAccountNumber());

        assertAll(
                () -> assertInstanceOf(beklenenHata, yakalananHata),
                () -> assertEquals(
                        eskiKaynakBakiye, guncelKaynak.getBalance(), 0.001),
                () -> assertEquals(
                        eskiHedefBakiye, guncelHedef.getBalance(), 0.001),
                () -> assertEquals(
                        eskiKaynakDurum, guncelKaynak.getStatus()),
                () -> assertEquals(
                        eskiHedefDurum, guncelHedef.getStatus()));
    }
}