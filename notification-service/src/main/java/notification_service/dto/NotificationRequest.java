package notification_service.dto;
public record NotificationRequest(String category, Double budgetAmount, String description, Double expenseAmount) {}
