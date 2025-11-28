package expense_service.controller;
import expense_service.dto.*;
import expense_service.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
@Tag(name = "Expense Management", description = "APIs for managing expenses with budget validation")
public class ExpenseController {
    private final ExpenseService service;

    @PostMapping
    @Operation(summary = "Create a new expense", 
            description = "Creates an expense and validates it against the budget. If the expense exceeds the budget, a notification is automatically triggered.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Expense created successfully",
                    content = @Content(schema = @Schema(implementation = ExpenseResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Budget not found for the category")
    })
    public ResponseEntity<ExpenseResponse> post(@RequestBody ExpenseRequest req) {
        return ResponseEntity.status(201).body(service.addExpense(req));
    }
}
