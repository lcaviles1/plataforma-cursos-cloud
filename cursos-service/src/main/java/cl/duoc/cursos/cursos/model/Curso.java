package cl.duoc.cursos.cursos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String titulo;

    @Column(nullable = false, length = 500)
    private String descripcion;

    @Column(name = "instructor_id", nullable = false, length = 100)
    private String instructorId;

    @Column(nullable = false)
    private boolean publicado;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    protected Curso() {
    }

    public Curso(String titulo, String descripcion, String instructorId) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.instructorId = instructorId;
        this.publicado = false;
        this.fechaCreacion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public boolean isPublicado() {
        return publicado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void actualizar(String titulo, String descripcion, boolean publicado) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.publicado = publicado;
    }
}
