# FocusUp - Hito 1

Aplicación Android para organizar el tiempo de estudio con la técnica Pomodoro.

- **Curso:** Desarrollo de Aplicaciones Móviles - Universidad de Huánuco
- **Docente:** Mg. Omar Sulca Correa
- **Estudiante:** Solorzano Moya, Crilmer Juan

En este hito están las pantallas, los formularios, una lista de ejemplo con RecyclerView y la navegación entre activities. Todavía no tiene base de datos.

## Activities

| Activity | Descripción |
|---|---|
| LoginActivity | Pantalla de inicio. Pide usuario y contraseña y envía el usuario a MainActivity con putExtra |
| RegistroActivity | Formulario de registro (EditText, Spinner, RadioButton, CheckBox y Button) |
| MainActivity | Pantalla principal con Toolbar y menú de opciones |
| TareasActivity | Lista de tareas con RecyclerView (5 tareas de ejemplo) |
| DetalleTareaActivity | Muestra los datos de la tarea seleccionada |
| NuevaTareaActivity | Formulario de nueva tarea (EditText, Spinner, RadioButton, Switch y Button) |

## Navegación

- Login → Registro (botón Crear cuenta)
- Login → Inicio (botón Ingresar, envía el usuario con putExtra)
- Inicio → Mis tareas / Nueva tarea (botones y menú)
- Mis tareas → Detalle (al tocar una tarea, envía los datos con putExtra)
- Menú → Cerrar sesión vuelve al Login

El menú está en `res/menu/menu_principal.xml`.

## Estructura MVC

- **model:** Tarea.java y DatosEjemplo.java (lista de ejemplo)
- **view:** TareaAdapter.java y los layouts XML de `res/layout`
- **controller:** las Activities

## Capturas

| Login | Validación | Registro |
|---|---|---|
| ![](evidencias/capturas/01_login.png) | ![](evidencias/capturas/02_login_validacion.png) | ![](evidencias/capturas/03_registro.png) |

| Registro enviado | Inicio | Menú |
|---|---|---|
| ![](evidencias/capturas/04_registro_enviado.png) | ![](evidencias/capturas/05_inicio.png) | ![](evidencias/capturas/06_menu.png) |

| RecyclerView | Detalle | Validación nueva tarea |
|---|---|---|
| ![](evidencias/capturas/07_lista_tareas.png) | ![](evidencias/capturas/08_detalle_tarea.png) | ![](evidencias/capturas/09_nueva_tarea_validacion.png) |

| Nueva tarea | Tarea guardada |
|---|---|
| ![](evidencias/capturas/10_nueva_tarea.png) | ![](evidencias/capturas/11_nueva_tarea_enviada.png) |
