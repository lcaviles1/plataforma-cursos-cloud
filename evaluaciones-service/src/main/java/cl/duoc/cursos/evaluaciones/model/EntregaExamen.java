package cl.duoc.cursos.evaluaciones.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "entregas_examen",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_entrega_estudiante_examen",
            columnNames = {"estudiante_id", "examen_id"}
        )
    }
)
public class EntregaExamen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "examen_id", nullable = false)
    private Long examenId;

    @Column(name = "estudiante_id", nullable = false, length = 100)
    private String estudianteId;

    @Column(nullable = false, length = 3000)
    private String respuesta;

    @Column
    private Double calificacion;

    @Column(name = "retroalimentacion", length = 1000)
    private String retroalimentacion;

    @Column(nullable = false, length = 30)
    private String estado;

    @Column(name = "fecha_entrega", nullable = false)
    private LocalDateTime fechaEntrega;

    @Column(name = "fecha_calificacion")
    private LocalDateTime fechaCalificacion;

    protected EntregaExamen() {
    }

    public EntregaExamen(
        Long examenId,
        String estudianteId,
        String respuesta
    ) {
        this.examenId = examenId;
        this.estudianteId = estudianteId;
        this.respuesta = respuesta;
        this.estado = "PENDIENTE";
        this.fechaEntrega = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getExamenId() {
        return examenId;
    }

    public String getEstudianteId() {
        return estudianteId;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public Double getCalificacion() {
        return calificacion;
    }

    public String getRetroalimentacion() {
        return retroalimentacion;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaEntrega() {
        return fechaEntrega;
    }

    public LocalDateTime getFechaCalificacion() {
        return fechaCalificacion;
    }

    public void calificar(
        Double calificacion,
        String retroalimentacion
    ) {
        this.calificacion = calificacion;
        this.retroalimentacion = retroalimentacion;
        this.estado = "CALIFICADA";
        this.fechaCalificacion = LocalDateTime.now();
    }
}
