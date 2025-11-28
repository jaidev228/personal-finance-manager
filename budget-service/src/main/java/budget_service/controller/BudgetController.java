package budget_service.controller;
import budget_service.dto.*;
import budget_service.service.BudgetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/budgets")
@RequiredArgsConstructor
@Tag(name = "Budget Management", description = "APIs for managing budgets")
public class BudgetController {
    private final BudgetService service;

    @PostMapping
    @Operation(summary = "Create a new budget", description = "Creates a budget for a specific category with an amount")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Budget created successfully",
                    content = @Content(schema = @Schema(implementation = BudgetResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<BudgetResponse> create(@RequestBody BudgetRequest req) {
        var r = service.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(r);
    }

    @GetMapping("/{category}")
    @Operation(summary = "Get budget by category", description = "Retrieves budget information for a specific category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Budget found",
                    content = @Content(schema = @Schema(implementation = BudgetResponse.class))),
            @ApiResponse(responseCode = "404", description = "Budget not found")
    })
    public ResponseEntity<BudgetResponse> get(
            @Parameter(description = "Category name", required = true, example = "Groceries")
            @PathVariable String category) {
        return ResponseEntity.ok(service.getByCategory(category));
    }
}
