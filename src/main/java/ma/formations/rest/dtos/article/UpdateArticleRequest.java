package ma.formations.rest.dtos.article;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class UpdateArticleRequest {
    private String description;
    private Double price;
    private Double quantity;
}
