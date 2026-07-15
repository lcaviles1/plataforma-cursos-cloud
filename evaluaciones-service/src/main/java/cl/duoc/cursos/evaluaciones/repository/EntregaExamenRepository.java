package cl.duoc.cursos.evaluaciones.repository;

import cl.duoc.cursos.evaluaciones.model.EntregaExamen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntregaExamenRepository
    extends JpaRepository<EntregaExamen, Long> {

    boolean existsByEstudianteIdAndExamenId(
        String estudianteId,
        Long examenId
    );

    List<EntregaExamen> findByEstudianteId(
        String estudianteId
    );

    List<EntregaExamen> findByExamenId(
        Long examenId
    );
}
