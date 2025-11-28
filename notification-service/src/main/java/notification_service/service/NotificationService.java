package notification_service.service;
import notification_service.dto.NotificationRequest;
import notification_service.entity.Notification;
import notification_service.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository repo;

    public void send(NotificationRequest req) {
        Notification n = Notification.builder()
                .category(req.category())
                .budgetAmount(req.budgetAmount())
                .expenseDescription(req.description())
                .expenseAmount(req.expenseAmount())
                .build();
        repo.save(n);
        // Production: push to email/sms or external notifier; for assignment store + print
        System.out.println("NOTIFY: budget exceeded for " + req.category());
    }
}
