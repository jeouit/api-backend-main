package ma.formations.rest.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Article {
    @Id
    @GeneratedValue
    private Long id;
    @Column(unique = true)
    private String description;
    private Double price;
    private Double quantity;
}
