package cl.duoc.cursos.bff.controller;

import cl.duoc.cursos.bff.dto.*;
import cl.duoc.cursos.bff.service.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bff")
public class BffController {

    private final InscripcionProductorService productorService;
    private final InscripcionConsumidorService consumidorService;

    public BffController(
        InscripcionProductorService productorService,
        InscripcionConsumidorService consumidorService
    ) {
        this.productorService = productorService;
        this.consumidorService = consumidorService;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "servicio", "bff-service",
            "estado", "UP"
        );
    }

    @PostMapping("/inscripciones")
    public ResponseEntity<Map<String, Object>> publicarInscripcion(
        @Valid
        @RequestBody
        CrearInscripcionBffRequest request
    ) {
        InscripcionMensaje mensaje =
            productorService.publicar(request);

        Map<String, Object> respuesta =
            new LinkedHashMap<>();

        respuesta.put(
            "estado",
            "EN_COLA"
        );

        respuesta.put(
            "mensaje",
            mensaje
        );

        return ResponseEntity
            .status(HttpStatus.ACCEPTED)
            .body(respuesta);
    }

    @PostMapping("/inscripciones/procesar-siguiente")
    public ResponseEntity<?> procesarSiguiente() {
        return consumidorService
            .procesarSiguiente()
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() ->
                ResponseEntity
                    .noContent()
                    .build()
            );
    }
}
