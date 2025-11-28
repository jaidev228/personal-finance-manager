package expense_service.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="expenses")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Expense {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String category;
    private String description;
    private Double amount;
}
