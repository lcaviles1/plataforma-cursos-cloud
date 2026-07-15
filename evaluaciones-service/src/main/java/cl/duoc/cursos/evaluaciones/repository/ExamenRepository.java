package cl.duoc.cursos.evaluaciones.repository;

import cl.duoc.cursos.evaluaciones.model.Examen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamenRepository extends JpaRepository<Examen, Long> {
    List<Examen> findByCursoId(Long cursoId);
    List<Examen> findByPublicadoTrue();
}
