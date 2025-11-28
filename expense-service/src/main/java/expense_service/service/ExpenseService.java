package expense_service.service;

import expense_service.dto.*;
import expense_service.entity.Expense;
import expense_service.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository repo;
    private final WebClient budgetWebClient;
    private final WebClient notificationWebClient;

    /**
     * addExpense: Try to call Budget service to validate the category/budget.
     * - CircuitBreaker + Retry protect budget call.
     * - If budget call fails / circuit open → fallback method stores expense as PENDING.
     */
    @CircuitBreaker(name = "budgetService", fallbackMethod = "budgetFallback")
    @Retry(name = "budgetService")
    public ExpenseResponse addExpense(ExpenseRequest req) {
        // 1. Call Budget service (blocking for simplicity)
        BudgetDTO budget = budgetWebClient.get()
                .uri("/api/v1/budgets/{category}", req.category())
                .retrieve()
                .bodyToMono(BudgetDTO.class)
                .block(); // small blocking for assignment simplicity

        // 2. Save expense
        Expense e = repo.save(Expense.builder()
                .category(req.category())
                .description(req.description())
                .amount(req.amount())
                .build());

        // 3. If exceeded, call notification service (fire-and-forget)
        if (budget != null && req.amount() > budget.amount()) {
            notificationWebClient.post()
                    .uri("/api/v1/notifications")
                    .bodyValue(new NotificationRequest(req.category(), budget.amount(), req.description(), req.amount()))
                    .retrieve()
                    .bodyToMono(Void.class)
                    .subscribe(); // async
        }

        return new ExpenseResponse(e.getId(), e.getCategory(), e.getDescription(), e.getAmount());
    }

    /**
     * Fallback for circuit-breaker: budget service is unavailable or failing.
     * Save the expense as pending (or add marker) so it can be reconciled later.
     *
     * Signature: original method args + Throwable last parameter
     */
    public ExpenseResponse budgetFallback(ExpenseRequest req, Throwable t) {
        // Save expense with a marker in description to indicate pending validation
        Expense e = repo.save(Expense.builder()
                .category(req.category())
                .description(req.description() + " (PENDING_BUDGET_CHECK)")
                .amount(req.amount())
                .build());

        // Optionally: log the fallback and exception
        System.out.println("budgetFallback: saved pending expense due to budget service error: " + t.toString());

        // Return response (we saved the expense locally)
        return new ExpenseResponse(e.getId(), e.getCategory(), e.getDescription(), e.getAmount());
    }
}
