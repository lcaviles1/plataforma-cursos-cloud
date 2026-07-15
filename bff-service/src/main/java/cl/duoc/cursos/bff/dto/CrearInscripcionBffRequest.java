package cl.duoc.cursos.bff.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CrearInscripcionBffRequest(
    @NotBlank
    @Size(max = 100)
    String estudianteId,

    @NotNull
    Long cursoId
) {
}
