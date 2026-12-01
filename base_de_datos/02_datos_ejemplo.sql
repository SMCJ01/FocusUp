-- FocusUp - Datos de ejemplo
-- Usuarios de prueba (la contrasena se guarda cifrada con SHA-256):
--   demo@udh.edu.pe   / focus123
--   maria@udh.edu.pe  / maria2026

INSERT INTO `usuarios` (`nombre`, `correo`, `passwordHash`, `carrera`, `turno`) VALUES
('Usuario Demo', 'demo@udh.edu.pe', '41e12c189b0d50e85fd0bf326e84ce015d8b06424fc2b2512dd7996d85c436e1', 'Ingeniería de Sistemas', 'Noche'),
('María Torres', 'maria@udh.edu.pe', '6f4329e1b74e849e7170f243aa6840e0aea718dc98a8cc5da3497a3123d2c832', 'Administración', 'Mañana');

INSERT INTO `tareas` (`usuarioId`, `nombre`, `asignatura`, `prioridad`, `pomodoros`, `pomodorosRealizados`, `fechaLimite`, `completada`) VALUES
((SELECT id FROM usuarios WHERE correo = 'demo@udh.edu.pe'), 'Resolver la práctica de integrales', 'Cálculo II', 'Alta', 4, 1, '15/12/2026', 0),
((SELECT id FROM usuarios WHERE correo = 'demo@udh.edu.pe'), 'Informe de laboratorio de óptica', 'Física II', 'Media', 3, 0, '18/12/2026', 0),
((SELECT id FROM usuarios WHERE correo = 'demo@udh.edu.pe'), 'Diagrama de clases del proyecto', 'Ingeniería de Software', 'Alta', 2, 2, '10/12/2026', 1),
((SELECT id FROM usuarios WHERE correo = 'demo@udh.edu.pe'), 'Normalizar el modelo de la biblioteca', 'Base de Datos', 'Baja', 2, 0, '20/12/2026', 0),
((SELECT id FROM usuarios WHERE correo = 'maria@udh.edu.pe'), 'Repasar para el examen final', 'Aplicaciones Móviles', 'Alta', 5, 0, '16/12/2026', 0);
