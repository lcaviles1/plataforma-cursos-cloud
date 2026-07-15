package cl.duoc.cursos.cursos.repository;

import cl.duoc.cursos.cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByPublicadoTrue();
}
