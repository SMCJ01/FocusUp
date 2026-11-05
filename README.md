# FocusUp - Hito 1

Aplicación Android para organizar el tiempo de estudio con la técnica Pomodoro.

- **Curso:** Desarrollo de Aplicaciones Móviles - Universidad de Huánuco
- **Docente:** Mg. Omar Sulca Correa
- **Estudiante:** Solorzano Moya, Crilmer Juan

En este hito están las pantallas, los formularios, una lista de ejemplo con RecyclerView y la navegación entre activities. Todavía **no** tiene base de datos.

## Pantallas (Activities)

| Activity | Qué hace |
|---|---|
| LoginActivity | Pantalla de inicio de la app. Formulario de correo y contraseña. Envía el nombre a MainActivity con `putExtra` |
| RegistroActivity | Formulario de registro (EditText, Spinner, RadioButton, CheckBox, Button) con validación |
| MainActivity | Pantalla principal con botones y menú de opciones |
| TareasActivity | Lista de tareas con RecyclerView (6 tareas de ejemplo) |
| DetalleTareaActivity | Muestra el detalle de la tarea que se tocó en la lista (recibe datos con `putExtra`) |
| NuevaTareaActivity | Formulario de nueva tarea (EditText, Spinner, RadioButton, Switch, Button) con validación |

## Navegación

```
LoginActivity --> RegistroActivity
      |
      v
MainActivity --(botones y menú)--> TareasActivity --> DetalleTareaActivity
      |
      +--(botones y menú)--> NuevaTareaActivity
      |
      +--(menú: Cerrar sesión)--> LoginActivity
```

El menú está en `res/menu/menu_principal.xml` y tiene 3 opciones: Mis tareas, Nueva tarea y Cerrar sesión.

## Estructura MVC

```
app/src/main/java/com/udh/focusup/
├── model/        Tarea.java, DatosEjemplo.java (lista de ejemplo)
├── view/         TareaAdapter.java (Adapter y ViewHolder)
└── controller/   LoginActivity, RegistroActivity, MainActivity,
                  TareasActivity, DetalleTareaActivity, NuevaTareaActivity
```

Los layouts XML están en `res/layout` y todos los textos en `res/values/strings.xml`.

## Capturas

| Login | Validación login | Registro |
|---|---|---|
| ![](evidencias/capturas/01_login.png) | ![](evidencias/capturas/02_login_validacion.png) | ![](evidencias/capturas/03_registro.png) |

| Registro enviado | Inicio | Menú |
|---|---|---|
| ![](evidencias/capturas/04_registro_enviado.png) | ![](evidencias/capturas/05_inicio.png) | ![](evidencias/capturas/06_menu.png) |

| Lista (RecyclerView) | Detalle | Validación nueva tarea |
|---|---|---|
| ![](evidencias/capturas/07_lista_tareas.png) | ![](evidencias/capturas/08_detalle_tarea.png) | ![](evidencias/capturas/09_nueva_tarea_validacion.png) |

| Nueva tarea | Nueva tarea enviada |
|---|---|
| ![](evidencias/capturas/10_nueva_tarea.png) | ![](evidencias/capturas/11_nueva_tarea_enviada.png) |

## Cómo ejecutar

1. Abrir la carpeta del proyecto en Android Studio.
2. Esperar que sincronice Gradle.
3. Ejecutar en un emulador o celular con Android 8.0 (API 26) o superior.

Para entrar se puede escribir cualquier correo y contraseña (todavía no se valida con base de datos).
