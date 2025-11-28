package budget_service.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="budgets", indexes = @Index(columnList = "category", unique = true))
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Budget {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true)
    private String category;
    @Column(nullable=false)
    private Double amount;
}
