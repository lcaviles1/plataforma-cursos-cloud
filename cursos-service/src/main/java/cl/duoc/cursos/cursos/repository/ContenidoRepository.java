package cl.duoc.cursos.cursos.repository;

import cl.duoc.cursos.cursos.model.Contenido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContenidoRepository extends JpaRepository<Contenido, Long> {
    List<Contenido> findByCursoId(Long cursoId);
}
