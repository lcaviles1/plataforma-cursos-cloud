package cl.duoc.cursos.cursos.service;

import cl.duoc.cursos.cursos.dto.ArchivoS3Descargado;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

import java.io.IOException;
import java.text.Normalizer;
import java.util.Optional;
import java.util.UUID;

@Service
public class AlmacenamientoS3Service {

    private final S3Client s3Client;
    private final String bucket;

    public AlmacenamientoS3Service(
        S3Client s3Client,
        @Value("${app.s3.bucket}") String bucket
    ) {
        this.s3Client = s3Client;
        this.bucket = bucket;
    }

    public String subir(
        Long cursoId,
        MultipartFile archivo
    ) {
        if (archivo == null || archivo.isEmpty()) {
            throw new IllegalArgumentException(
                "Debe seleccionar un archivo con contenido"
            );
        }

        String nombreSeguro = normalizarNombre(
            Optional.ofNullable(archivo.getOriginalFilename())
                .orElse("archivo.bin")
        );

        String clave = "cursos/%d/contenidos/%s-%s".formatted(
            cursoId,
            UUID.randomUUID(),
            nombreSeguro
        );

        String contentType = Optional.ofNullable(archivo.getContentType())
            .filter(tipo -> !tipo.isBlank())
            .orElse("application/octet-stream");

        PutObjectRequest solicitud = PutObjectRequest.builder()
            .bucket(bucket)
            .key(clave)
            .contentType(contentType)
            .contentLength(archivo.getSize())
            .build();

        try {
            s3Client.putObject(
                solicitud,
                RequestBody.fromInputStream(
                    archivo.getInputStream(),
                    archivo.getSize()
                )
            );

            return "s3://" + bucket + "/" + clave;
        } catch (IOException | S3Exception excepcion) {
            throw new IllegalStateException(
                "No fue posible almacenar el archivo en Amazon S3",
                excepcion
            );
        }
    }

    public ArchivoS3Descargado descargar(String archivoUrl) {
        String clave = extraerClave(archivoUrl);

        try {
            ResponseBytes<GetObjectResponse> respuesta =
                s3Client.getObjectAsBytes(
                    GetObjectRequest.builder()
                        .bucket(bucket)
                        .key(clave)
                        .build()
                );

            String contentType = Optional.ofNullable(
                respuesta.response().contentType()
            ).orElse("application/octet-stream");

            return new ArchivoS3Descargado(
                respuesta.asByteArray(),
                contentType,
                extraerNombreOriginal(clave)
            );
        } catch (S3Exception excepcion) {
            throw new IllegalStateException(
                "No fue posible descargar el archivo desde Amazon S3",
                excepcion
            );
        }
    }

    private String extraerClave(String archivoUrl) {
        String prefijo = "s3://" + bucket + "/";

        if (archivoUrl == null || !archivoUrl.startsWith(prefijo)) {
            throw new IllegalArgumentException(
                "El contenido no posee una referencia S3 válida"
            );
        }

        return archivoUrl.substring(prefijo.length());
    }

    private String normalizarNombre(String nombre) {
        String normalizado = Normalizer.normalize(
            nombre,
            Normalizer.Form.NFD
        ).replaceAll("\\p{M}", "");

        normalizado = normalizado.replaceAll(
            "[^a-zA-Z0-9._-]",
            "_"
        );

        return normalizado.isBlank()
            ? "archivo.bin"
            : normalizado;
    }

    private String extraerNombreOriginal(String clave) {
        String nombre = clave.substring(clave.lastIndexOf('/') + 1);

        return nombre.replaceFirst(
            "^[0-9a-fA-F-]{36}-",
            ""
        );
    }
}
