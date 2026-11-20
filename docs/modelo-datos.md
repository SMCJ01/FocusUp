# Modelo de datos - FocusUp

La aplicación guarda los datos de forma local con **Room 2.7.2** (SQLite). La base se llama `focusup.db` y tiene una entidad principal: `Tarea`.

## Diagrama entidad-relación

```mermaid
erDiagram
    TAREAS {
        INTEGER id PK "autoincremental"
        TEXT nombre "NOT NULL, 3 a 50 caracteres"
        TEXT asignatura "NOT NULL"
        TEXT prioridad "NOT NULL: Alta, Media o Baja"
        INTEGER pomodoros "1 a 12"
        TEXT fechaLimite "NOT NULL, dd/mm/aaaa"
        INTEGER completada "0 = no, 1 = sí"
    }
```

## Tabla `tareas`

| Atributo | Tipo en Java | Tipo en SQLite | Restricciones |
|---|---|---|---|
| id | int | INTEGER | Clave primaria, autoincremental |
| nombre | String | TEXT | No nulo. Entre 3 y 50 caracteres |
| asignatura | String | TEXT | No nulo. Una de las asignaturas del Spinner |
| prioridad | String | TEXT | No nulo. Alta, Media o Baja |
| pomodoros | int | INTEGER | Entre 1 y 12 |
| fechaLimite | String | TEXT | No nulo. Formato dd/mm/aaaa, no anterior a hoy |
| completada | boolean | INTEGER | 0 o 1. Por defecto 0 |

No puede haber dos tareas con el mismo nombre (sin importar mayúsculas) en la misma asignatura.

## Relaciones

Por ahora la aplicación tiene una sola entidad, así que no hay relaciones entre tablas.

## Archivos donde está implementado

- `model/Tarea.java`: la entidad con `@Entity(tableName = "tareas")`
- `data/TareaDao.java`: las consultas (insertar, actualizar, eliminar, listar, buscarPorId, contarRepetidas)
- `data/FocusUpDatabase.java`: la base de datos de Room
