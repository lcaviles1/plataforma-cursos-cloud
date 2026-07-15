package cl.duoc.cursos.bff.service;

import cl.duoc.cursos.bff.config.RabbitMqConfig;
import cl.duoc.cursos.bff.dto.InscripcionMensaje;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.*;

@Service
public class InscripcionConsumidorService {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final RestClient cursosRestClient;

    public InscripcionConsumidorService(
        RabbitTemplate rabbitTemplate,
        ObjectMapper objectMapper,
        RestClient cursosRestClient
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
        this.cursosRestClient = cursosRestClient;
    }

    public Optional<Map<String, Object>> procesarSiguiente() {
        Object mensajeRecibido =
            rabbitTemplate.receiveAndConvert(
                RabbitMqConfig.INSCRIPCIONES_QUEUE,
                2000
            );

        if (mensajeRecibido == null) {
            return Optional.empty();
        }

        String mensajeJson =
            mensajeRecibido.toString();

        try {
            InscripcionMensaje mensaje =
                objectMapper.readValue(
                    mensajeJson,
                    InscripcionMensaje.class
                );

            Map<String, Object> solicitud =
                new LinkedHashMap<>();

            solicitud.put(
                "estudianteId",
                mensaje.estudianteId()
            );

            solicitud.put(
                "cursoId",
                mensaje.cursoId()
            );

            @SuppressWarnings("unchecked")
            Map<String, Object> inscripcion =
                cursosRestClient
                    .post()
                    .uri("/api/inscripciones")
                    .body(solicitud)
                    .retrieve()
                    .body(Map.class);

            Map<String, Object> respuesta =
                new LinkedHashMap<>();

            respuesta.put(
                "idMensaje",
                mensaje.idMensaje()
            );

            respuesta.put(
                "estado",
                "PROCESADA"
            );

            respuesta.put(
                "inscripcion",
                inscripcion
            );

            return Optional.of(respuesta);

        } catch (Exception exception) {
            rabbitTemplate.convertAndSend(
                RabbitMqConfig.ERROR_EXCHANGE,
                RabbitMqConfig.ERROR_ROUTING_KEY,
                mensajeJson
            );

            throw new IllegalStateException(
                "La inscripción fue enviada a la cola de errores",
                exception
            );
        }
    }
}
