USE plataforma_cursos;

INSERT INTO cursos (
    titulo,
    descripcion,
    instructor_id,
    publicado,
    fecha_creacion
)
SELECT
    'Desarrollo Cloud Native',
    'Curso práctico de microservicios, RabbitMQ y servicios cloud',
    'instructor-demo',
    1,
    CURRENT_TIMESTAMP(6)
WHERE NOT EXISTS (
    SELECT 1
    FROM cursos
    WHERE titulo = 'Desarrollo Cloud Native'
      AND instructor_id = 'instructor-demo'
);
