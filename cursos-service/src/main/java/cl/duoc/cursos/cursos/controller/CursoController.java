package cl.duoc.cursos.cursos.controller;

import cl.duoc.cursos.cursos.dto.*;
import cl.duoc.cursos.cursos.model.*;
import cl.duoc.cursos.cursos.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "servicio", "cursos-service",
            "estado", "UP"
        );
    }

    @PostMapping("/cursos")
    @ResponseStatus(HttpStatus.CREATED)
    public Curso crearCurso(
        @Valid @RequestBody CrearCursoRequest request
    ) {
        return cursoService.crearCurso(request);
    }

    @GetMapping("/cursos")
    public List<Curso> listarCursos() {
        return cursoService.listarCursos();
    }

    @GetMapping("/cursos/publicados")
    public List<Curso> listarCursosPublicados() {
        return cursoService.listarCursosPublicados();
    }

    @GetMapping("/cursos/{id}")
    public Curso buscarCurso(@PathVariable Long id) {
        return cursoService.buscarCurso(id);
    }

    @PutMapping("/cursos/{id}")
    public Curso actualizarCurso(
        @PathVariable Long id,
        @Valid @RequestBody ActualizarCursoRequest request
    ) {
        return cursoService.actualizarCurso(id, request);
    }

    @PostMapping("/cursos/{cursoId}/contenidos")
    @ResponseStatus(HttpStatus.CREATED)
    public Contenido agregarContenido(
        @PathVariable Long cursoId,
        @Valid @RequestBody CrearContenidoRequest request
    ) {
        return cursoService.agregarContenido(cursoId, request);
    }

    @GetMapping("/cursos/{cursoId}/contenidos")
    public List<Contenido> listarContenidos(
        @PathVariable Long cursoId
    ) {
        return cursoService.listarContenidos(cursoId);
    }

    @PostMapping("/inscripciones")
    @ResponseStatus(HttpStatus.CREATED)
    public Inscripcion inscribir(
        @Valid @RequestBody CrearInscripcionRequest request
    ) {
        return cursoService.inscribir(request);
    }

    @GetMapping("/estudiantes/{estudianteId}/inscripciones")
    public List<Inscripcion> listarInscripciones(
        @PathVariable String estudianteId
    ) {
        return cursoService.listarInscripciones(estudianteId);
    }
}
