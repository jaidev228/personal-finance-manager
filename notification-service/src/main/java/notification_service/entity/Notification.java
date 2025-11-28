package notification_service.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="notifications")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String category;
    private Double budgetAmount;
    private String expenseDescription;
    private Double expenseAmount;
}
