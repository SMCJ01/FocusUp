# Bitácora de desarrollo - FocusUp (Hito 1)

## Entrada 1 - 05/11/2026

**Qué se avanzó:** Creé el proyecto en Android Studio con los paquetes model, view y controller, y la pantalla de login.

**Dificultad:** Al compilar salió el error `Could not resolve androidx.activity:activity:1.8.0` (No cached version available for offline mode).

**Cómo se resolvió:** Gradle estaba en modo offline y faltaba descargar esa librería. Compilé con internet y se descargó.

## Entrada 2 - 05/11/2026

**Qué se avanzó:** Hice los formularios de registro y nueva tarea, el RecyclerView con su Adapter y la pantalla de detalle.

**Dificultad:** En el Spinner siempre queda seleccionada la primera opción, entonces no podía saber si el usuario eligió algo. También no sabía cómo hacer clic en un elemento del RecyclerView.

**Cómo se resolvió:** Puse "Seleccione" como primera opción y valido que la posición no sea 0. Para el clic hice la interfaz OnItemClickListener en el Adapter como en la clase de RecyclerView.

## Entrada 3 - 05/11/2026

**Qué se avanzó:** Agregué el menú de opciones y tomé las capturas en el emulador.

**Dificultad:** Usaba el tema con ActionBar y otras cosas que no vimos en clase.

**Cómo se resolvió:** Cambié el tema a NoActionBar y puse una Toolbar con setSupportActionBar() como en la clase de Menús y Action Bar. Los botones los dejé con setOnClickListener(new View.OnClickListener()).
