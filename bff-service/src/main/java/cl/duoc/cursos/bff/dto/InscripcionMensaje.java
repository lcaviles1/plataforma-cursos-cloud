package cl.duoc.cursos.bff.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record InscripcionMensaje(
    UUID idMensaje,
    String estudianteId,
    Long cursoId,
    LocalDateTime fechaSolicitud
) {
}
