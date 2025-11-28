package expense_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "downstream")
public class DownstreamProperties {
    private String budgetBaseUrl;
    private String notificationBaseUrl;

    // getters & setters
    public String getBudgetBaseUrl() { return budgetBaseUrl; }
    public void setBudgetBaseUrl(String budgetBaseUrl) { this.budgetBaseUrl = budgetBaseUrl; }

    public String getNotificationBaseUrl() { return notificationBaseUrl; }
    public void setNotificationBaseUrl(String notificationBaseUrl) { this.notificationBaseUrl = notificationBaseUrl; }
}
