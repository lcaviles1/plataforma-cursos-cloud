package cl.duoc.cursos.cursos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "inscripciones",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_inscripcion_estudiante_curso",
            columnNames = {"estudiante_id", "curso_id"}
        )
    }
)
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "estudiante_id", nullable = false, length = 100)
    private String estudianteId;

    @Column(name = "curso_id", nullable = false)
    private Long cursoId;

    @Column(nullable = false, length = 30)
    private String estado;

    @Column(name = "fecha_inscripcion", nullable = false)
    private LocalDateTime fechaInscripcion;

    protected Inscripcion() {
    }

    public Inscripcion(String estudianteId, Long cursoId) {
        this.estudianteId = estudianteId;
        this.cursoId = cursoId;
        this.estado = "ACTIVA";
        this.fechaInscripcion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getEstudianteId() {
        return estudianteId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }
}
