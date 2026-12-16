package tr.edu.sakarya.bil002.bdd;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.exception.InsufficientBalanceException;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;
import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.service.AccountService;

public class ParaCekmeAdimlari {

    @Autowired
    private AccountService accountService;

    private Account hesap;
    private double oncekiBakiye;
    private double cekilenTutar;
    private AccountStatus oncekiDurum;
    private Exception yakalananHata;

    @Given("para çekilecek {word} hesapta {int} TL mevcut")
    public void paraCekilecekHesapMevcut(String hesapTuru, int bakiye) {
        hesap = accountService.createAccount(
                "Aynur", hesapTuru, (double) bakiye);
    }

    @Given("hesap dondurulur")
    public void hesapDondurulur() {
        hesap = accountService.freezeAccount(hesap.getAccountNumber());
    }

    @When("müşteri {int} TL para çeker")
    public void musteriParaCeker(int tutar) {
        cekilenTutar = tutar;
        accountService.withdraw(hesap.getAccountNumber(), (double) tutar);
    }

    @When("müşteri {int} TL çekmeyi dener")
    public void musteriParaCekmeyiDener(int tutar) {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        oncekiBakiye = guncelHesap.getBalance();
        oncekiDurum = guncelHesap.getStatus();

        try {
            accountService.withdraw(hesap.getAccountNumber(), (double) tutar);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    @Then("hesapta kalan tutar {int} TL olur")
    public void kalanTutarDogrulanir(int beklenen) {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(beklenen, guncelHesap.getBalance(), 0.001);
    }

    @Then("çekim işlem geçmişinde görünür")
    public void cekimIslemGecmisindeGorunur() {
        boolean varMi = accountService
                .getTransactionHistory(hesap.getAccountNumber())
                .stream()
                .anyMatch(t -> t.getType() == TransactionType.WITHDRAWAL
                        && t.getStatus() == TransactionStatus.SUCCESS
                        && Math.abs(t.getAmount() - cekilenTutar) < 0.001);

        assertTrue(varMi);
    }

    @Then("yetersiz bakiye nedeniyle çekim reddedilir ve bakiye değişmez")
    public void yetersizBakiyeKontrolu() {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertAll(
                () -> assertInstanceOf(
                        InsufficientBalanceException.class, yakalananHata),
                () -> assertEquals(
                        oncekiBakiye, guncelHesap.getBalance(), 0.001),
                () -> assertEquals(
                        oncekiDurum, guncelHesap.getStatus()));
    }

    @Then("dondurulmuş hesap nedeniyle çekim reddedilir ve bakiye değişmez")
    public void dondurulmusHesapKontrolu() {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertAll(
                () -> assertInstanceOf(
                        InvalidAccountStateException.class, yakalananHata),
                () -> assertEquals(
                        oncekiBakiye, guncelHesap.getBalance(), 0.001),
                () -> assertEquals(
                        oncekiDurum, guncelHesap.getStatus()));
    }
}