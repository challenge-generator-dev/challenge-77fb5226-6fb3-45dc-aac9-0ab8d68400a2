package domain;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record Product(
    Long id,

    @NotNull(message = "El nombre del producto no puede ser nulo")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    String name,

    @NotNull(message = "La descripción no puede ser nula")
    @Size(max = 500, message = "La descripción no puede exceder los 500 caracteres")
    String description,

    @NotNull(message = "El precio no puede ser nulo")
    @Positive(message = "El precio debe ser positivo")
    BigDecimal price,

    @NotNull(message = "El stock no puede ser nulo")
    @Positive(message = "El stock debe ser positivo o cero")
    Integer stock,

    @NotNull(message = "La categoría no puede ser nula")
    @Size(min = 3, max = 50, message = "La categoría debe tener entre 3 y 50 caracteres")
    String category
) {
    // Constructor canónico generado automáticamente por el record
}