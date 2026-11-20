# Bitácora de desarrollo - Hito 3

Continuación de `BITACORA.docx` (entradas del Hito 1 y Hito 2).

## Entrada 1 - 17/11/2026: Room en el proyecto

**Trabajo realizado:** agregué Room 2.7.2 en `libs.versions.toml` y en `app/build.gradle.kts`, y convertí la clase `Tarea` en una entidad con `@Entity(tableName = "tareas")` y `@PrimaryKey(autoGenerate = true)`.

**Problema:** Room pedía que los campos de texto no fueran nulos para crear bien la tabla, y la clase no tenía `id`.

**Solución:** agregué el campo `id` autoincremental, puse `@NonNull` en los campos de texto y agregué el campo `completada`.

## Entrada 2 - 17/11/2026: DAO y base de datos

**Trabajo realizado:** creé `TareaDao` con insertar, actualizar, eliminar, listar y buscar por id, y `FocusUpDatabase` como singleton.

**Problema:** si se crea una instancia de la base en cada pantalla se abren varias conexiones a la misma base.

**Solución:** `getInstancia()` con `synchronized` para que solo exista una instancia en toda la app.

## Entrada 3 - 17/11/2026: Reglas de negocio y repositorio

**Trabajo realizado:** saqué las validaciones de `NuevaTareaActivity` y las puse en `logic/TareaReglas`, que devuelve un `ResultadoValidacion` con el error de cada campo. Creé `TareaRepositorio` para que las pantallas no llamen al DAO.

**Problema:** al llamar al DAO desde la Activity la app se cerraba con *Cannot access database on the main thread*.

**Solución:** el repositorio ejecuta las consultas en un `ExecutorService` y devuelve el resultado al hilo principal con un `Handler` y un `Callback` (onExito / onError).

## Entrada 4 - 17/11/2026: Guardar y listar desde la base

**Trabajo realizado:** el formulario guarda las tareas en Room y la lista las lee de la base. Agregué la regla de no repetir el nombre de una tarea en la misma asignatura, un `ProgressBar` mientras carga y un mensaje cuando no hay tareas. Eliminé `DatosEjemplo.java`.

**Problema:** al volver del formulario la lista no mostraba la tarea nueva.

**Solución:** cargo la lista en `onResume()` en vez de `onCreate()`.

## Entrada 5 - 17/11/2026: Pruebas unitarias

**Trabajo realizado:** escribí 15 pruebas JUnit para `TareaReglas` (nombre, pomodoros, fecha, asignatura y prioridad).

**Problema:** la regla de la fecha depende del día actual, así que la prueba podía fallar otro día.

**Solución:** `validar()` recibe la fecha de hoy como parámetro y en la prueba uso una fecha fija (17/11/2026).

## Entrada 6 - 19/11/2026: Editar y eliminar

**Trabajo realizado:** agregué al repositorio buscar, actualizar y eliminar. El detalle ahora carga la tarea desde la base con su id y tiene los botones Editar y Eliminar (con confirmación). La edición usa el mismo formulario y las mismas reglas que al crear.

**Problema:** el detalle recibía los datos con `putExtra`, así que después de editar seguía mostrando los datos viejos.

**Solución:** solo envío el `id` y el detalle consulta la tarea a la base en `onResume()`. Al actualizar, la regla de nombre repetido excluye el `id` de la misma tarea para que se pueda guardar sin cambiar el nombre.

## Entrada 7 - 19/11/2026: Documentación

**Trabajo realizado:** documenté el modelo de datos (`docs/modelo-datos.md`), la arquitectura y el diagrama de secuencia (`docs/arquitectura.md`) y esta bitácora.

---

## Pruebas manuales

Hechas en el emulador. Marcar cada prueba al verificarla.

| N.º | Prueba | Pasos | Resultado esperado | ¿Pasó? |
|---|---|---|---|---|
| 1 | Crear tarea | Nueva tarea → llenar todo → Guardar | Toast "Tarea guardada" y aparece en la lista | ☐ |
| 2 | Leer tareas | Abrir Mis tareas | Se ven las tareas guardadas en la base | ☐ |
| 3 | Lista vacía | Abrir Mis tareas sin tareas | Mensaje "Todavía no tienes tareas" | ☐ |
| 4 | Ver detalle | Tocar una tarea | Muestra los datos de la tarea | ☐ |
| 5 | Editar tarea | Detalle → Editar → cambiar pomodoros → Guardar | Toast "Tarea actualizada" y el detalle muestra el cambio | ☐ |
| 6 | Eliminar tarea | Detalle → Eliminar → confirmar | Toast "Tarea eliminada" y ya no está en la lista | ☐ |
| 7 | Cancelar eliminación | Detalle → Eliminar → Cancelar | La tarea sigue igual | ☐ |
| 8 | Regla: campos vacíos | Guardar con el formulario vacío | Errores en los campos, no se guarda | ☐ |
| 9 | Regla: pomodoros fuera de rango | Poner 0 o 13 pomodoros | "Ingresa entre 1 y 12 pomodoros", no se guarda | ☐ |
| 10 | Regla: nombre repetido | Crear otra tarea con el mismo nombre y asignatura | "Ya tienes una tarea con ese nombre en esta asignatura", no se guarda | ☐ |
| 11 | Persistencia | Crear una tarea, cerrar la app y volver a abrir | La tarea sigue en la lista | ☐ |
| 12 | App Inspection | Crear, editar y eliminar mientras se mira la tabla `tareas` en App Inspection | La tabla cambia igual que la app | ☐ |
