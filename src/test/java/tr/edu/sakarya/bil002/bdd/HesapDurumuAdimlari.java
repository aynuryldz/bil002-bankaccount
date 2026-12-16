package tr.edu.sakarya.bil002.bdd;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;
import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.service.AccountService;

public class HesapDurumuAdimlari {

    @Autowired
    private AccountService accountService;

    private Account hesap;
    private double eskiBakiye;
    private AccountStatus eskiDurum;
    private Exception yakalananHata;

    @Given("{int} TL bakiyeli {word} bir banka hesabı mevcut")
    public void bankaHesabiMevcut(int bakiye, String durum) {
        hesap = accountService.createAccount(
                "Aynur", "STANDARD", (double) bakiye);

        if ("FROZEN".equals(durum)) {
            hesap = accountService.freezeAccount(
                    hesap.getAccountNumber());
        }

        assertEquals(AccountStatus.valueOf(durum), hesap.getStatus());
    }

    // R-5.1, R-5.2
    @When("müşteri hesabı dondurur")
    public void musteriHesabiDondurur() {
        accountService.freezeAccount(hesap.getAccountNumber());
    }

    // R-6.1, R-6.2
    @When("müşteri dondurmayı kaldırır")
    public void musteriDondurmayiKaldirir() {
        accountService.unfreezeAccount(hesap.getAccountNumber());
    }

    // R-7.1, R-7.2, R-7.3
    @When("müşteri hesabı kapatır")
    public void musteriHesabiKapatir() {
        accountService.closeAccount(hesap.getAccountNumber());
    }

    @When("müşteri hesabı kapatmayı dener")
    public void musteriHesabiKapatmayiDener() {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        eskiBakiye = guncelHesap.getBalance();
        eskiDurum = guncelHesap.getStatus();

        try {
            accountService.closeAccount(hesap.getAccountNumber());
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    @Then("hesap durumu {word} ve bakiye {int} TL olur")
    public void hesapDurumuVeBakiyeDogrulanir(String durum, int bakiye) {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertAll(
                () -> assertEquals(
                        AccountStatus.valueOf(durum), guncelHesap.getStatus()),
                () -> assertEquals(
                        bakiye, guncelHesap.getBalance(), 0.001));
    }

    // R-7.2, G-4
    @Then("bakiyeli hesabın kapatılması reddedilir ve hesap değişmez")
    public void bakiyeliHesapKapatmaKontrolu() {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertAll(
                () -> assertInstanceOf(
                        InvalidAccountStateException.class, yakalananHata),
                () -> assertEquals(
                        eskiBakiye, guncelHesap.getBalance(), 0.001),
                () -> assertEquals(
                        eskiDurum, guncelHesap.getStatus()));
    }
}