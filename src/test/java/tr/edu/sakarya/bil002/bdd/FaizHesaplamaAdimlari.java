package tr.edu.sakarya.bil002.bdd;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;
import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.service.AccountService;

public class FaizHesaplamaAdimlari {

    @Autowired
    private AccountService accountService;

    private Account hesap;
    private double eskiBakiye;
    private AccountStatus eskiDurum;
    private Exception yakalananHata;

    @Given("faiz uygulanacak {word} hesapta {double} TL mevcut")
    public void faizUygulanacakHesapMevcut(String hesapTuru, double bakiye) {
        hesap = accountService.createAccount(
                "Aynur", hesapTuru, bakiye);
    }

    @Given("faiz işlemi öncesinde hesap dondurulur")
    public void faizOncesiHesapDondurulur() {
        hesap = accountService.freezeAccount(
                hesap.getAccountNumber());
    }

    @When("müşteri aylık faiz uygulanmasını ister")
    public void musteriFaizUygulanmasiniIster() {
        accountService.calculateInterest(
                hesap.getAccountNumber());
    }

    @When("müşteri faiz uygulamayı dener")
    public void musteriFaizUygulamayiDener() {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        eskiBakiye = guncelHesap.getBalance();
        eskiDurum = guncelHesap.getStatus();

        try {
            accountService.calculateInterest(
                    hesap.getAccountNumber());
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    // R-8.2, R-8.3, R-8.4
    @Then("faiz sonrası bakiye {double} TL olur")
    public void faizSonrasiBakiyeDogrulanir(double beklenenBakiye) {
        var guncelHesap = accountService.getAccount(
                hesap.getAccountNumber());

        assertEquals(
                beklenenBakiye, guncelHesap.getBalance(), 0.001);
    }

    // R-8.5
    @Then("faiz işlem geçmişinde {double} TL olarak görünür")
    public void faizIslemKaydiDogrulanir(double faizTutari) {
        boolean varMi = accountService
                .getTransactionHistory(hesap.getAccountNumber())
                .stream()
                .anyMatch(t -> t.getType() == TransactionType.INTEREST
                        && t.getStatus() == TransactionStatus.SUCCESS
                        && Math.abs(t.getAmount() - faizTutari) < 0.001);

        assertTrue(varMi);
    }

    // R-8.1, G-4
    @Then("faiz işlemi reddedilir ve hesap değişmez")
    public void faizIslemiReddedilir() {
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