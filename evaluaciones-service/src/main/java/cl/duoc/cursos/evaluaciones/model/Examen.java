package cl.duoc.cursos.evaluaciones.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "examenes")
public class Examen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "curso_id", nullable = false)
    private Long cursoId;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(nullable = false, length = 1000)
    private String pregunta;

    @Column(name = "puntaje_maximo", nullable = false)
    private Double puntajeMaximo;

    @Column(nullable = false)
    private boolean publicado;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    protected Examen() {
    }

    public Examen(
        Long cursoId,
        String titulo,
        String pregunta,
        Double puntajeMaximo
    ) {
        this.cursoId = cursoId;
        this.titulo = titulo;
        this.pregunta = pregunta;
        this.puntajeMaximo = puntajeMaximo;
        this.publicado = false;
        this.fechaCreacion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPregunta() {
        return pregunta;
    }

    public Double getPuntajeMaximo() {
        return puntajeMaximo;
    }

    public boolean isPublicado() {
        return publicado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void actualizar(
        String titulo,
        String pregunta,
        Double puntajeMaximo,
        boolean publicado
    ) {
        this.titulo = titulo;
        this.pregunta = pregunta;
        this.puntajeMaximo = puntajeMaximo;
        this.publicado = publicado;
    }
}
