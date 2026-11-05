# Bitácora de desarrollo - FocusUp (Hito 1)

## Entrada 1 - 05/11/2026

**Qué se avanzó:** Creé el proyecto en Android Studio con Java, los paquetes model, view y controller, y la pantalla de login con validación de campos vacíos.

**Dificultad:** Al compilar por primera vez salió el error `Could not resolve androidx.activity:activity:1.8.0` (No cached version available for offline mode).

**Cómo se resolvió:** Gradle estaba en modo offline y esa librería no estaba descargada. Lo compilé con internet para que descargue las dependencias y ya funcionó.

## Entrada 2 - 05/11/2026

**Qué se avanzó:** Hice el formulario de registro (EditText, Spinner, RadioButton y CheckBox) y el formulario de nueva tarea (con Switch). También la lista de tareas con RecyclerView, el Adapter y la pantalla de detalle.

**Dificultad:** En el Spinner la primera opción siempre está seleccionada, entonces la validación no detectaba cuando el usuario no elegía nada. Además, al tocar una tarea no sabía cómo pasar el clic del Adapter a la Activity.

**Cómo se resolvió:** Puse "-- Seleccione --" como primer elemento del arreglo y valido que `getSelectedItemPosition()` no sea 0. Para el clic creé una interface `OnItemClickListener` en el Adapter y la Activity abre el detalle con `putExtra`.

## Entrada 3 - 05/11/2026

**Qué se avanzó:** Agregué el menú de opciones en la pantalla principal (Mis tareas, Nueva tarea y Cerrar sesión), la flecha de regresar en las pantallas y tomé las capturas en el emulador.

**Dificultad:** Al revisar las capturas vi que en la lista decía "1 pomodoros" y que los RadioButton y CheckBox salían de color verde, que no combinaba con el rojo de la app.

**Cómo se resolvió:** Cambié el texto a "Pomodoros: 1" en strings.xml y en themes.xml cambié `colorSecondary` a rojo para que todos los controles tengan el mismo color.
