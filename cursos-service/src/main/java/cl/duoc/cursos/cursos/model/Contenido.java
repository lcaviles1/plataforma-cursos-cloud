package cl.duoc.cursos.cursos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "contenidos")
public class Contenido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "curso_id", nullable = false)
    private Long cursoId;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(name = "archivo_url", nullable = false, length = 600)
    private String archivoUrl;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    protected Contenido() {
    }

    public Contenido(Long cursoId, String titulo, String archivoUrl) {
        this.cursoId = cursoId;
        this.titulo = titulo;
        this.archivoUrl = archivoUrl;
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

    public String getArchivoUrl() {
        return archivoUrl;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
}
