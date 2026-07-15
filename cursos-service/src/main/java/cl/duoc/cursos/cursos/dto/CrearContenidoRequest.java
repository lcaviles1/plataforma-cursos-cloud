package cl.duoc.cursos.cursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CrearContenidoRequest(
    @NotBlank
    @Size(max = 150)
    String titulo,

    @NotBlank
    @Size(max = 600)
    String archivoUrl
) {
}
