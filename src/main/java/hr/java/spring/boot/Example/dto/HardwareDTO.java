package hr.java.spring.boot.Example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HardwareDTO {
    Long id;

    @NotBlank(message = "Hardware name cannot be blank")
    String name;

    @NotNull(message = "Hardware price cannot be null")
    @PositiveOrZero(message = "Hardware price must be positive or zero")
    long price;

    private Long typeId;
}
