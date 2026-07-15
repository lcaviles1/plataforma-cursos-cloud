package cl.duoc.cursos.evaluaciones.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> manejarNoEncontrado(
        NoSuchElementException exception
    ) {
        return respuesta(
            HttpStatus.NOT_FOUND,
            exception.getMessage()
        );
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> manejarConflicto(
        IllegalStateException exception
    ) {
        return respuesta(
            HttpStatus.CONFLICT,
            exception.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> manejarValidacion(
        MethodArgumentNotValidException exception
    ) {
        String mensaje = exception.getBindingResult()
            .getFieldErrors()
            .stream()
            .findFirst()
            .map(error ->
                error.getField() + ": " + error.getDefaultMessage()
            )
            .orElse("Solicitud inválida");

        return respuesta(
            HttpStatus.BAD_REQUEST,
            mensaje
        );
    }

    private Map<String, Object> respuesta(
        HttpStatus estado,
        String mensaje
    ) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("estado", estado.value());
        body.put("error", estado.getReasonPhrase());
        body.put("mensaje", mensaje);
        return body;
    }
}
