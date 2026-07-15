package cl.duoc.cursos.bff.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    public static final String EXCHANGE =
        "cursos.exchange";

    public static final String INSCRIPCIONES_QUEUE =
        "cursos.inscripciones";

    public static final String INSCRIPCIONES_ROUTING_KEY =
        "inscripciones.crear";

    public static final String ERROR_EXCHANGE =
        "cursos.errores.exchange";

    public static final String ERROR_QUEUE =
        "cursos.errores";

    public static final String ERROR_ROUTING_KEY =
        "inscripciones.error";

    @Bean
    DirectExchange cursosExchange() {
        return new DirectExchange(
            EXCHANGE,
            true,
            false
        );
    }

    @Bean
    DirectExchange erroresExchange() {
        return new DirectExchange(
            ERROR_EXCHANGE,
            true,
            false
        );
    }

    @Bean
    Queue inscripcionesQueue() {
        return QueueBuilder
            .durable(INSCRIPCIONES_QUEUE)
            .deadLetterExchange(ERROR_EXCHANGE)
            .deadLetterRoutingKey(ERROR_ROUTING_KEY)
            .build();
    }

    @Bean
    Queue erroresQueue() {
        return QueueBuilder
            .durable(ERROR_QUEUE)
            .build();
    }

    @Bean
    Binding inscripcionesBinding(
        Queue inscripcionesQueue,
        DirectExchange cursosExchange
    ) {
        return BindingBuilder
            .bind(inscripcionesQueue)
            .to(cursosExchange)
            .with(INSCRIPCIONES_ROUTING_KEY);
    }

    @Bean
    Binding erroresBinding(
        Queue erroresQueue,
        DirectExchange erroresExchange
    ) {
        return BindingBuilder
            .bind(erroresQueue)
            .to(erroresExchange)
            .with(ERROR_ROUTING_KEY);
    }
}
