package ma.formations.rest.dtos.article;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class AddArticleRequest {
    @NotEmpty
    @Size(min = 5)
    private String description;
    @Positive
    @NotNull
    private Double price;
    @Positive
    @NotNull
    private Double quantity;
}
