-- FocusUp - Estructura de la base de datos (SQLite / Room)
-- Base de datos: focusup.db (version 4)
-- La aplicacion crea estas tablas automaticamente la primera vez que se abre.
-- Si se crea la base a mano con este script, la version debe quedar en 4.

PRAGMA user_version = 4;

CREATE TABLE IF NOT EXISTS `usuarios` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `nombre` TEXT NOT NULL,
    `correo` TEXT NOT NULL,
    `passwordHash` TEXT NOT NULL,
    `carrera` TEXT NOT NULL,
    `turno` TEXT NOT NULL
);

CREATE UNIQUE INDEX IF NOT EXISTS `index_usuarios_correo` ON `usuarios` (`correo`);

CREATE TABLE IF NOT EXISTS `tareas` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `usuarioId` INTEGER NOT NULL,
    `nombre` TEXT NOT NULL,
    `asignatura` TEXT NOT NULL,
    `prioridad` TEXT NOT NULL,
    `pomodoros` INTEGER NOT NULL,
    `pomodorosRealizados` INTEGER NOT NULL,
    `fechaLimite` TEXT NOT NULL,
    `completada` INTEGER NOT NULL,
    FOREIGN KEY(`usuarioId`) REFERENCES `usuarios`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS `index_tareas_usuarioId` ON `tareas` (`usuarioId`);
