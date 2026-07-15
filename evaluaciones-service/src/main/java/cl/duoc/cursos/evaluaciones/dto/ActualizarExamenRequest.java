package cl.duoc.cursos.evaluaciones.dto;

import jakarta.validation.constraints.*;

public record ActualizarExamenRequest(
    @NotBlank
    @Size(max = 150)
    String titulo,

    @NotBlank
    @Size(max = 1000)
    String pregunta,

    @NotNull
    @Positive
    Double puntajeMaximo,

    boolean publicado
) {
}
