package notification_service.controller;
import notification_service.dto.NotificationRequest;
import notification_service.service.NotificationService;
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
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
@Tag(name = "Notification Management", description = "APIs for managing budget exceeded notifications")
public class NotificationController {
    private final NotificationService service;

    @PostMapping
    @Operation(summary = "Create a notification", 
            description = "Creates a notification when a budget is exceeded. This is typically called automatically by the expense service.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notification created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<Void> notify(@RequestBody NotificationRequest req) {
        service.send(req);
        return ResponseEntity.ok().build();
    }
}
