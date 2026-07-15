package cl.duoc.cursos.cursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CrearInscripcionRequest(
    @NotBlank
    @Size(max = 100)
    String estudianteId,

    @NotNull
    Long cursoId
) {
}
