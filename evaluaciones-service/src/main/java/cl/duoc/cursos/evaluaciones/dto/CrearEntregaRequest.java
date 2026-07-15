package cl.duoc.cursos.evaluaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CrearEntregaRequest(
    @NotBlank
    @Size(max = 100)
    String estudianteId,

    @NotBlank
    @Size(max = 3000)
    String respuesta
) {
}
