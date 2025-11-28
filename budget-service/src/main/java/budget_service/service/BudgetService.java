package budget_service.service;
import budget_service.dto.*;
import budget_service.entity.Budget;
import budget_service.repository.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class BudgetService {
    private final BudgetRepository repo;

    public BudgetResponse create(BudgetRequest req) {
        var b = Budget.builder().category(req.category()).amount(req.amount()).build();
        b = repo.save(b);
        return new BudgetResponse(b.getId(), b.getCategory(), b.getAmount());
    }

    public BudgetResponse getByCategory(String category) {
        var b = repo.findByCategory(category).orElseThrow(() -> new RuntimeException("Budget not found"));
        return new BudgetResponse(b.getId(), b.getCategory(), b.getAmount());
    }
}
