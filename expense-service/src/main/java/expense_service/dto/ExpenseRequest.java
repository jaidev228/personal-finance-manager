package expense_service.dto;
public record ExpenseRequest(String category, String description, Double amount) {}
// BudgetDTO used to map budget service response:
//public record BudgetDTO(Long id, String category, Double amount) {}