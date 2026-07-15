package cl.duoc.cursos.evaluaciones.service;

import cl.duoc.cursos.evaluaciones.dto.*;
import cl.duoc.cursos.evaluaciones.model.*;
import cl.duoc.cursos.evaluaciones.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class EvaluacionService {

    private final ExamenRepository examenRepository;
    private final EntregaExamenRepository entregaRepository;

    public EvaluacionService(
        ExamenRepository examenRepository,
        EntregaExamenRepository entregaRepository
    ) {
        this.examenRepository = examenRepository;
        this.entregaRepository = entregaRepository;
    }

    public Examen crearExamen(CrearExamenRequest request) {
        return examenRepository.save(
            new Examen(
                request.cursoId(),
                request.titulo(),
                request.pregunta(),
                request.puntajeMaximo()
            )
        );
    }

    @Transactional(readOnly = true)
    public List<Examen> listarExamenes() {
        return examenRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Examen> listarExamenesPublicados() {
        return examenRepository.findByPublicadoTrue();
    }

    @Transactional(readOnly = true)
    public List<Examen> listarExamenesPorCurso(Long cursoId) {
        return examenRepository.findByCursoId(cursoId);
    }

    @Transactional(readOnly = true)
    public Examen buscarExamen(Long id) {
        return examenRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException(
                "No existe el examen con id " + id
            ));
    }

    public Examen actualizarExamen(
        Long id,
        ActualizarExamenRequest request
    ) {
        Examen examen = buscarExamen(id);

        examen.actualizar(
            request.titulo(),
            request.pregunta(),
            request.puntajeMaximo(),
            request.publicado()
        );

        return examenRepository.save(examen);
    }

    public EntregaExamen entregarExamen(
        Long examenId,
        CrearEntregaRequest request
    ) {
        Examen examen = buscarExamen(examenId);

        if (!examen.isPublicado()) {
            throw new IllegalStateException(
                "El examen todavía no está publicado"
            );
        }

        boolean entregaExistente =
            entregaRepository.existsByEstudianteIdAndExamenId(
                request.estudianteId(),
                examenId
            );

        if (entregaExistente) {
            throw new IllegalStateException(
                "El estudiante ya respondió este examen"
            );
        }

        return entregaRepository.save(
            new EntregaExamen(
                examenId,
                request.estudianteId(),
                request.respuesta()
            )
        );
    }

    public EntregaExamen calificarEntrega(
        Long entregaId,
        CalificarEntregaRequest request
    ) {
        EntregaExamen entrega = entregaRepository.findById(entregaId)
            .orElseThrow(() -> new NoSuchElementException(
                "No existe la entrega con id " + entregaId
            ));

        Examen examen = buscarExamen(entrega.getExamenId());

        if (request.calificacion() > examen.getPuntajeMaximo()) {
            throw new IllegalStateException(
                "La calificación no puede superar el puntaje máximo"
            );
        }

        entrega.calificar(
            request.calificacion(),
            request.retroalimentacion()
        );

        return entregaRepository.save(entrega);
    }

    @Transactional(readOnly = true)
    public List<EntregaExamen> listarEntregasPorExamen(
        Long examenId
    ) {
        buscarExamen(examenId);
        return entregaRepository.findByExamenId(examenId);
    }

    @Transactional(readOnly = true)
    public List<EntregaExamen> listarCalificacionesEstudiante(
        String estudianteId
    ) {
        return entregaRepository.findByEstudianteId(estudianteId);
    }
}
