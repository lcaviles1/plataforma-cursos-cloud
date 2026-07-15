package cl.duoc.cursos.cursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ActualizarCursoRequest(
    @NotBlank
    @Size(max = 120)
    String titulo,

    @NotBlank
    @Size(max = 500)
    String descripcion,

    boolean publicado
) {
}
