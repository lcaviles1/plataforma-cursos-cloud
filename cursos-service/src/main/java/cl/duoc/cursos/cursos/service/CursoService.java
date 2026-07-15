package cl.duoc.cursos.cursos.service;

import cl.duoc.cursos.cursos.dto.*;
import cl.duoc.cursos.cursos.model.*;
import cl.duoc.cursos.cursos.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class CursoService {

    private final CursoRepository cursoRepository;
    private final ContenidoRepository contenidoRepository;
    private final InscripcionRepository inscripcionRepository;
    private final AlmacenamientoS3Service almacenamientoS3Service;

    public CursoService(
        CursoRepository cursoRepository,
        ContenidoRepository contenidoRepository,
        InscripcionRepository inscripcionRepository,
        AlmacenamientoS3Service almacenamientoS3Service
    ) {
        this.cursoRepository = cursoRepository;
        this.contenidoRepository = contenidoRepository;
        this.inscripcionRepository = inscripcionRepository;
        this.almacenamientoS3Service = almacenamientoS3Service;
    }

    public Curso crearCurso(CrearCursoRequest request) {
        Curso curso = new Curso(
            request.titulo(),
            request.descripcion(),
            request.instructorId()
        );

        return cursoRepository.save(curso);
    }

    @Transactional(readOnly = true)
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Curso> listarCursosPublicados() {
        return cursoRepository.findByPublicadoTrue();
    }

    @Transactional(readOnly = true)
    public Curso buscarCurso(Long id) {
        return cursoRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException(
                "No existe el curso con id " + id
            ));
    }

    public Curso actualizarCurso(
        Long id,
        ActualizarCursoRequest request
    ) {
        Curso curso = buscarCurso(id);

        curso.actualizar(
            request.titulo(),
            request.descripcion(),
            request.publicado()
        );

        return cursoRepository.save(curso);
    }

    public Contenido agregarContenido(
        Long cursoId,
        CrearContenidoRequest request
    ) {
        buscarCurso(cursoId);

        Contenido contenido = new Contenido(
            cursoId,
            request.titulo(),
            request.archivoUrl()
        );

        return contenidoRepository.save(contenido);
    }

    public Contenido subirContenido(
        Long cursoId,
        String titulo,
        MultipartFile archivo
    ) {
        buscarCurso(cursoId);

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException(
                "El título del contenido es obligatorio"
            );
        }

        String archivoUrl = almacenamientoS3Service.subir(
            cursoId,
            archivo
        );

        Contenido contenido = new Contenido(
            cursoId,
            titulo.trim(),
            archivoUrl
        );

        return contenidoRepository.save(contenido);
    }

    @Transactional(readOnly = true)
    public List<Contenido> listarContenidos(Long cursoId) {
        buscarCurso(cursoId);
        return contenidoRepository.findByCursoId(cursoId);
    }

    @Transactional(readOnly = true)
    public Contenido buscarContenido(Long contenidoId) {
        return contenidoRepository.findById(contenidoId)
            .orElseThrow(() -> new NoSuchElementException(
                "No existe el contenido con id " + contenidoId
            ));
    }

    @Transactional(readOnly = true)
    public ArchivoS3Descargado descargarContenido(Long contenidoId) {
        Contenido contenido = buscarContenido(contenidoId);

        return almacenamientoS3Service.descargar(
            contenido.getArchivoUrl()
        );
    }

    public Inscripcion inscribir(CrearInscripcionRequest request) {
        buscarCurso(request.cursoId());

        boolean yaExiste =
            inscripcionRepository.existsByEstudianteIdAndCursoId(
                request.estudianteId(),
                request.cursoId()
            );

        if (yaExiste) {
            throw new IllegalStateException(
                "El estudiante ya está inscrito en este curso"
            );
        }

        return inscripcionRepository.save(
            new Inscripcion(
                request.estudianteId(),
                request.cursoId()
            )
        );
    }

    @Transactional(readOnly = true)
    public List<Inscripcion> listarInscripciones(
        String estudianteId
    ) {
        return inscripcionRepository.findByEstudianteId(
            estudianteId
        );
    }
}
