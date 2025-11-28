package budget_service;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@WebMvcTest
public class BudgetControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void createAndGetBudget() throws Exception {
        // build JSON payload (use raw JSON or ObjectMapper)
        String json = """
            {"category":"Movies","amount":2000}
            """;

        // 1) Create budget
        mvc.perform(post("/api/v1/budgets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.category").value("Movies"))
                .andExpect(jsonPath("$.amount").value(2000.0));

        // 2) Get budget by category
        mvc.perform(get("/api/v1/budgets/Movies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.category").value("Movies"))
                .andExpect(jsonPath("$.amount").value(2000.0));
    }
}
