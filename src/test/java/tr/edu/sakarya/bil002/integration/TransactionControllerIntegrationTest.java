package tr.edu.sakarya.bil002.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import tr.edu.sakarya.bil002.service.AccountService;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class TransactionControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
        
    @Autowired
    private AccountService accountService;

    @Test
    void transfer_gecerliIstek_200Donmeli() throws Exception {
        // API-22 - R-4.3, R-4.5, R-4.6, G-5

        String kaynak = hesapOlustur(1000.0);
        String hedef = hesapOlustur(500.0);

        mockMvc.perform(post("/api/transactions/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transferIstegi(kaynak, hedef, 300.0)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").isNotEmpty())
                .andExpect(jsonPath("$.fromAccount").value(kaynak))
                .andExpect(jsonPath("$.toAccount").value(hedef))
                .andExpect(jsonPath("$.amount").value(300.0));

        mockMvc.perform(get("/api/accounts/{accountNumber}", kaynak))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(700.0));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hedef))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(800.0));
    }

    @Test
    void transfer_yetersizBakiye_422Donmeli() throws Exception {
        // API-23 - R-4.5, G-4, G-5, Bolum 7

        String kaynak = hesapOlustur(1000.0);
        String hedef = hesapOlustur(500.0);

        mockMvc.perform(post("/api/transactions/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transferIstegi(kaynak, hedef, 1200.0)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422));

        mockMvc.perform(get("/api/accounts/{accountNumber}", kaynak))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hedef))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(500.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Tag("hata")
    @Test
    void transfer_dondurulmusHedef_409Donmeli() throws Exception {
        // API-24 - R-4.3, G-4, G-5, Bolum 7 - H-07

        String kaynak = hesapOlustur(1000.0);
        String hedef = hesapOlustur(500.0);

        mockMvc.perform(post("/api/accounts/{accountNumber}/freeze", hedef))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FROZEN"));

        mockMvc.perform(post("/api/transactions/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transferIstegi(kaynak, hedef, 300.0)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));

        mockMvc.perform(get("/api/accounts/{accountNumber}", kaynak))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(1000.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        mockMvc.perform(get("/api/accounts/{accountNumber}", hedef))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(500.0))
                .andExpect(jsonPath("$.status").value("FROZEN"));
    }

    @Test
    void getHistory_mevcutHesap_200Donmeli() throws Exception {
        // API-25 - R-4.7, R-9.2

        String kaynak = hesapOlustur(1000.0);
        String hedef = hesapOlustur(500.0);

        mockMvc.perform(post("/api/transactions/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transferIstegi(kaynak, hedef, 300.0)))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/transactions/{accountNumber}", kaynak))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].accountNumber").value(kaynak))
                .andExpect(jsonPath("$[0].type").value("TRANSFER"))
                .andExpect(jsonPath("$[0].amount").value(300.0))
                .andExpect(jsonPath("$[0].balanceAfter").value(700.0))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));

        mockMvc.perform(get("/api/transactions/{accountNumber}", hedef))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].accountNumber").value(hedef))
                .andExpect(jsonPath("$[0].type").value("TRANSFER"))
                .andExpect(jsonPath("$[0].amount").value(300.0))
                .andExpect(jsonPath("$[0].balanceAfter").value(800.0))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));
    }

    @Test
    void getHistory_bulunamayanHesap_404Donmeli() throws Exception {
        // API-26 - R-9.1, Bolum 7

        long numara = 1000000000L;

        while (accountService.findAccount(String.valueOf(numara)).isPresent()) {
            numara++;
        }

        mockMvc.perform(get("/api/transactions/{accountNumber}", numara))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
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

    private String transferIstegi(String kaynak, String hedef, double tutar) {
        return objectMapper.createObjectNode()
                .put("fromAccount", kaynak)
                .put("toAccount", hedef)
                .put("amount", tutar)
                .toString();
    }
}