package cl.duoc.cursos.bff.service;

import cl.duoc.cursos.bff.config.RabbitMqConfig;
import cl.duoc.cursos.bff.dto.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class InscripcionProductorService {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public InscripcionProductorService(
        RabbitTemplate rabbitTemplate,
        ObjectMapper objectMapper
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public InscripcionMensaje publicar(
        CrearInscripcionBffRequest request
    ) {
        InscripcionMensaje mensaje =
            new InscripcionMensaje(
                UUID.randomUUID(),
                request.estudianteId(),
                request.cursoId(),
                LocalDateTime.now()
            );

        try {
            String mensajeJson =
                objectMapper.writeValueAsString(mensaje);

            rabbitTemplate.convertAndSend(
                RabbitMqConfig.EXCHANGE,
                RabbitMqConfig.INSCRIPCIONES_ROUTING_KEY,
                mensajeJson
            );

            return mensaje;
        } catch (Exception exception) {
            throw new IllegalStateException(
                "No fue posible publicar la inscripción",
                exception
            );
        }
    }
}
