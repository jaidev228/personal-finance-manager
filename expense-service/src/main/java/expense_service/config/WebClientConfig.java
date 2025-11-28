package expense_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${budget.service.base-url}")
    private String budgetBaseUrl;

    @Value("${notification.service.base-url}")
    private String notificationBaseUrl;

    @Bean
    public WebClient budgetWebClient() {
        return WebClient.builder()
                .baseUrl(budgetBaseUrl)
                .build();
    }

    @Bean
    public WebClient notificationWebClient() {
        return WebClient.builder()
                .baseUrl(notificationBaseUrl)
                .build();
    }
}
