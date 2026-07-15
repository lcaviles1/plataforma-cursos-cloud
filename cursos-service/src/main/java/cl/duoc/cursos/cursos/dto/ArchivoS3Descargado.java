package cl.duoc.cursos.cursos.dto;

public record ArchivoS3Descargado(
    byte[] contenido,
    String contentType,
    String nombreArchivo
) {
}
