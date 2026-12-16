package tr.edu.sakarya.bil002.integration;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import tr.edu.sakarya.bil002.service.AccountService;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class AccountControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AccountService accountService;

    @Tag("hata")
    @Test
    void getAccount_bulunamayan_404Donmeli() throws Exception {
        // API-01 - R-10.2, Bolum 7 - H-13

        long numara = 1000000000L;

        while (accountService.findAccount(String.valueOf(numara)).isPresent()) {
            numara++;
        }

        mockMvc.perform(get("/api/accounts/{accountNumber}", numara))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createAccount_gecerliIstek_201Donmeli() throws Exception {
        // API-02 - R-1.2, R-1.4, R-1.6

        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "ownerName": "Aynur",
                                    "accountType": "STANDARD",
                                    "initialBalance": 1000.0
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNumber").isString())
                .andExpect(jsonPath("$.ownerName").value("Aynur"))
                .andExpect(jsonPath("$.accountType").value("STANDARD"))
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void deposit_aktifHesap_200Donmeli() throws Exception {
        // API-03 - R-2.3, R-2.5

        var sonuc = mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "ownerName": "Aynur",
                                    "accountType": "STANDARD",
                                    "initialBalance": 1000.0
                                }
                                """))
                .andExpect(status().isCreated())
                .andReturn();

        String hesapNumarasi = objectMapper
                .readTree(sonuc.getResponse().getContentAsString())
                .get("accountNumber").asText();

        mockMvc.perform(post("/api/accounts/{accountNumber}/deposit",
                        hesapNumarasi)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "amount": 500.0
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1500.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1500.0));
    }

    @Test
    void getAccount_mevcutHesap_200Donmeli() throws Exception {
        // API-04 - R-10.1

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(hesapNumarasi))
                .andExpect(jsonPath("$.ownerName").value("Aynur"))
                .andExpect(jsonPath("$.accountType").value("STANDARD"))
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void createAccount_gecersizHesapTuru_400Donmeli() throws Exception {
        // API-05 - R-1.2, Bolum 7

        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "ownerName": "Aynur",
                                    "accountType": "GOLD",
                                    "initialBalance": 1000.0
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void getAllAccounts_gecerliIstek_200Donmeli() throws Exception {
        // API-06 - API Referansi, Hesap Listeleme

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(get("/api/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[*].accountNumber",
                        hasItem(hesapNumarasi)));
    }
    
    @Test
    void deposit_negatifMiktar_400Donmeli() throws Exception {
        // API-07 - R-2.2, G-4, Bolum 7

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/deposit",
                        hesapNumarasi)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "amount": -100.0
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void withdraw_gecerliMiktar_200Donmeli() throws Exception {
        // API-08 - R-3.6

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/withdraw",
                        hesapNumarasi)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "amount": 300.0
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(700.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(700.0));
    }

    @Test
    void withdraw_yetersizBakiye_422Donmeli() throws Exception {
        // API-09 - R-3.4, G-4, Bolum 7

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/withdraw",
                        hesapNumarasi)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "amount": 1200.0
                                }
                                """))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void freeze_aktifHesap_200Donmeli() throws Exception {
        // API-10 - R-5.1, R-5.2

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/freeze",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"))
                .andExpect(jsonPath("$.balance").value(1000.0));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));
    }

    @Test
    @Tag("hata")
    void freeze_dondurulmusHesap_409Donmeli() throws Exception {
        // API-11 - R-5.1, G-4, Bolum 7 - H-07

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/freeze",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));

        mockMvc.perform(post("/api/accounts/{accountNumber}/freeze",
                        hesapNumarasi))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"))
                .andExpect(jsonPath("$.balance").value(1000.0));
    }

    @Test
    void unfreeze_dondurulmusHesap_200Donmeli() throws Exception {
        // API-12 - R-6.1, R-6.2

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/freeze",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));

        mockMvc.perform(post("/api/accounts/{accountNumber}/unfreeze",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.balance").value(1000.0));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void unfreeze_aktifHesap_409Donmeli() throws Exception {
        // API-13 - R-6.1, G-4, Bolum 7

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/unfreeze",
                        hesapNumarasi))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.balance").value(1000.0));
    }

    @Test
    void close_sifirBakiyeliHesap_200Donmeli() throws Exception {
        // API-14 - R-7.1, R-7.2, R-7.3

        String hesapNumarasi = hesapOlustur(0.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/close",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CLOSED"))
                .andExpect(jsonPath("$.balance").value(0.0));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CLOSED"));
    }
    @Tag("hata")
    @Test
    void close_bakiyeliHesap_409Donmeli() throws Exception {
        // API-15 - R-7.2, G-4, Bolum 7 - H-06

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/close",
                        hesapNumarasi))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.balance").value(1000.0));
    }

    @Test
    void interest_aktifHesap_200Donmeli() throws Exception {
        // API-16 - R-8.2, R-8.3, R-8.4

        String hesapNumarasi = hesapOlustur(12000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/interest",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(12030.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(12030.0));
    }

    @Test
    void interest_dondurulmusHesap_409Donmeli() throws Exception {
        // API-17 - R-8.1, G-4, Bolum 7

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/freeze",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));

        mockMvc.perform(post("/api/accounts/{accountNumber}/interest",
                        hesapNumarasi))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("FROZEN"));
    }

    @Test
    void getTransactions_mevcutHesap_200Donmeli() throws Exception {
        // API-18 - R-2.6, R-9.2

        String hesapNumarasi = hesapOlustur(1000.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/deposit",
                        hesapNumarasi)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "amount": 500.0
                                }
                                """))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/accounts/{accountNumber}/transactions",
                        hesapNumarasi))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].accountNumber").value(hesapNumarasi))
                .andExpect(jsonPath("$[0].type").value("DEPOSIT"))
                .andExpect(jsonPath("$[0].amount").value(500.0))
                .andExpect(jsonPath("$[0].balanceAfter").value(1500.0))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));
    }

    @Test
    void getTransactions_bulunamayanHesap_404Donmeli() throws Exception {
        // API-19 - R-9.1, Bolum 7

        String hesapNumarasi = bulunmayanHesapNumarasi();

        mockMvc.perform(get("/api/accounts/{accountNumber}/transactions",
                        hesapNumarasi))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void getAccountSummary_bulunamayanHesap_404Donmeli() throws Exception {
        // API-20 - TDD ozelligi, Bolum 7

        String hesapNumarasi = bulunmayanHesapNumarasi();

        mockMvc.perform(get("/api/accounts/{accountNumber}/summary",
                        hesapNumarasi))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void getAllAccounts_desteklenmeyenFormat_406Donmeli() throws Exception {
        // API-21 - G-3, HTTP icerik uzlasmasi

        mockMvc.perform(get("/api/accounts")
                        .accept(MediaType.APPLICATION_XML))
                .andExpect(status().isNotAcceptable());
    }
    
    private String bulunmayanHesapNumarasi() {
        long numara = 1000000000L;

        while (accountService.findAccount(String.valueOf(numara)).isPresent()) {
            numara++;
        }

        return String.valueOf(numara);
    }
    
    private String hesapOlustur(double bakiye) throws Exception {
        var istek = objectMapper.createObjectNode()
                .put("ownerName", "Aynur")
                .put("accountType", "STANDARD")
                .put("initialBalance", bakiye);

        var sonuc = mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(istek.toString()))
                .andExpect(status().isCreated())
                .andReturn();

        return objectMapper
                .readTree(sonuc.getResponse().getContentAsString())
                .get("accountNumber").asText();
    }

}