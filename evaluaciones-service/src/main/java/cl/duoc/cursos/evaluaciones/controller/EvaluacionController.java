package cl.duoc.cursos.evaluaciones.controller;

import cl.duoc.cursos.evaluaciones.dto.*;
import cl.duoc.cursos.evaluaciones.model.*;
import cl.duoc.cursos.evaluaciones.service.EvaluacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(
        EvaluacionService evaluacionService
    ) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "servicio", "evaluaciones-service",
            "estado", "UP"
        );
    }

    @PostMapping("/examenes")
    @ResponseStatus(HttpStatus.CREATED)
    public Examen crearExamen(
        @Valid @RequestBody CrearExamenRequest request
    ) {
        return evaluacionService.crearExamen(request);
    }

    @GetMapping("/examenes")
    public List<Examen> listarExamenes() {
        return evaluacionService.listarExamenes();
    }

    @GetMapping("/examenes/publicados")
    public List<Examen> listarExamenesPublicados() {
        return evaluacionService.listarExamenesPublicados();
    }

    @GetMapping("/cursos/{cursoId}/examenes")
    public List<Examen> listarExamenesPorCurso(
        @PathVariable Long cursoId
    ) {
        return evaluacionService.listarExamenesPorCurso(cursoId);
    }

    @GetMapping("/examenes/{id}")
    public Examen buscarExamen(@PathVariable Long id) {
        return evaluacionService.buscarExamen(id);
    }

    @PutMapping("/examenes/{id}")
    public Examen actualizarExamen(
        @PathVariable Long id,
        @Valid @RequestBody ActualizarExamenRequest request
    ) {
        return evaluacionService.actualizarExamen(id, request);
    }

    @PostMapping("/examenes/{examenId}/entregas")
    @ResponseStatus(HttpStatus.CREATED)
    public EntregaExamen entregarExamen(
        @PathVariable Long examenId,
        @Valid @RequestBody CrearEntregaRequest request
    ) {
        return evaluacionService.entregarExamen(
            examenId,
            request
        );
    }

    @GetMapping("/examenes/{examenId}/entregas")
    public List<EntregaExamen> listarEntregas(
        @PathVariable Long examenId
    ) {
        return evaluacionService
            .listarEntregasPorExamen(examenId);
    }

    @PutMapping("/entregas/{entregaId}/calificacion")
    public EntregaExamen calificarEntrega(
        @PathVariable Long entregaId,
        @Valid @RequestBody CalificarEntregaRequest request
    ) {
        return evaluacionService.calificarEntrega(
            entregaId,
            request
        );
    }

    @GetMapping("/estudiantes/{estudianteId}/calificaciones")
    public List<EntregaExamen> listarCalificaciones(
        @PathVariable String estudianteId
    ) {
        return evaluacionService
            .listarCalificacionesEstudiante(estudianteId);
    }
}
