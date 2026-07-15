package cl.duoc.cursos.cursos.repository;

import cl.duoc.cursos.cursos.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    boolean existsByEstudianteIdAndCursoId(String estudianteId, Long cursoId);
    List<Inscripcion> findByEstudianteId(String estudianteId);
}
