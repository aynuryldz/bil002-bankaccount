package tr.edu.sakarya.bil002.bdd;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.service.AccountService;

public class HesapOlusturmaAdimlari {

    @Autowired
    private AccountService accountService;

    private String hesapSahibi;
    private Account hesap;
    private Exception yakalananHata;

    @Given("müşteri yeni bir banka hesabı açmak ister")
    public void musteriHesapAcmaIstegi() {
        hesapSahibi = "Aynur";
        hesap = null;
        yakalananHata = null;
    }

    @When("müşteri {word} türünde {int} TL ile hesap açar")
    public void musteriHesapAcar(String hesapTuru, int bakiye) {
        hesap = accountService.createAccount(
                hesapSahibi, hesapTuru, (double) bakiye);
    }

    @When("müşteri {word} türünde {int} TL ile hesap açmayı dener")
    public void musteriHesapAcmaDenemesi(String hesapTuru, int bakiye) {
        try {
            hesap = accountService.createAccount(
                    hesapSahibi, hesapTuru, (double) bakiye);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    // R-1.2, R-1.4, R-1.6
    @Then("yeni hesabın türü {word}, bakiyesi {int} TL ve durumu ACTIVE olur")
    public void yeniHesapDogrulanir(String hesapTuru, int bakiye) {
        assertNotNull(hesap);

        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertAll(
                () -> assertEquals(
                        hesapTuru, guncelHesap.getAccountType()),
                () -> assertEquals(
                        bakiye, guncelHesap.getBalance(), 0.001),
                () -> assertEquals(
                        AccountStatus.ACTIVE, guncelHesap.getStatus()));
    }

    // R-1.7
    @Then("hesap açılışı için işlem kaydı oluşmaz")
    public void hesapAcilisindaIslemKaydiOlusmaz() {
        assertTrue(accountService
                .getTransactionHistory(hesap.getAccountNumber())
                .isEmpty());
    }

    // R-1.2, R-1.4
    @Then("hesap açma isteği reddedilir")
    public void hesapAcmaIstegiReddedilir() {
        assertAll(
                () -> assertInstanceOf(
                        IllegalArgumentException.class, yakalananHata),
                () -> assertNull(hesap));
    }
}