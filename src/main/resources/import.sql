-- Datos de ejemplo para la entidad Tarea

INSERT INTO tarea (titulo, descripcion, vencimiento, prioridad, estado)
VALUES
    ('Implementar API de tareas', 'Crear los endpoints CRUD con validaciones', '2025-11-01', 'HIGH', 'EN_PROGRESO'),
    ('Diseñar base de datos', 'Definir entidades y relaciones en PostgreSQL', '2025-10-15', 'MEDIUM', 'PENDIENTE'),
    ('Configurar Swagger', 'Activar documentación y probar en /swagger-ui.html', '2025-10-10', 'LOW', 'HECHA'),
    ('Agregar excepciones globales', 'Manejar errores con GlobalExceptionHandler', '2025-10-20', 'HIGH', 'EN_PROGRESO'),
    ('Probar integración con pgAdmin', 'Verificar conexión y creación de tablas', '2025-10-05', 'MEDIUM', 'HECHA');
