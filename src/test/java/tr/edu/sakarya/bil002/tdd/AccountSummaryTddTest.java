package tr.edu.sakarya.bil002.tdd;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.service.AccountService;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class AccountSummaryTddTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountService accountService;

    // TDD-01 - Islem gecmisi bulunan hesabin ozeti
    @Test
    void getAccountSummary_islemliHesap_dogruOzet() throws Exception {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        accountService.deposit(hesapNo, 500.0);
        accountService.deposit(hesapNo, 200.0);
        accountService.withdraw(hesapNo, 100.0);

        mockMvc.perform(get("/api/accounts/{accountNumber}/summary", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalDeposited").value(700.0))
                .andExpect(jsonPath("$.totalWithdrawn").value(100.0))
                .andExpect(jsonPath("$.transactionCount").value(3));
    }

    // TDD-02 - Islem gecmisi bulunmayan hesabin ozeti
    @Test
    void getAccountSummary_islemsizHesap_sifirOzet() throws Exception {
        Account hesap = accountService.createAccount(
                "Aynur", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        mockMvc.perform(get("/api/accounts/{accountNumber}/summary", hesapNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalDeposited").value(0.0))
                .andExpect(jsonPath("$.totalWithdrawn").value(0.0))
                .andExpect(jsonPath("$.transactionCount").value(0));
    }
}