package ma.formations.rest.dtos.customer;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class AddCustomerRequest {
    @NotEmpty
    @Size(min = 3, max = 10)
    private String username;
    @NotEmpty
    @Size(min = 7)
    private String identityRef;
    @NotEmpty
    private String firstname;
    @NotEmpty
    private String lastname;
}
