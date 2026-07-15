package cl.duoc.cursos.evaluaciones.dto;

import jakarta.validation.constraints.*;

public record CalificarEntregaRequest(
    @NotNull
    @PositiveOrZero
    Double calificacion,

    @NotBlank
    @Size(max = 1000)
    String retroalimentacion
) {
}
