package gateway.gateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/budget")
    public ResponseEntity<String> budgetFallback() {
        return ResponseEntity.status(503).body("Budget service is temporarily unavailable. Please try later.");
    }

    @GetMapping("/expense")
    public ResponseEntity<String> expenseFallback() {
        return ResponseEntity.status(503).body("Expense service is temporarily unavailable. Please try later.");
    }
}
