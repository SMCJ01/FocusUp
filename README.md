# FocusUp

Aplicación Android para organizar las tareas de estudio y trabajar en ellas con la técnica Pomodoro.

- **Curso:** Desarrollo de Aplicaciones Móviles - Universidad de Huánuco
- **Docente:** Mg. Omar Sulca Correa
- **Estudiante:** Solorzano Moya, Crilmer Juan

## Módulos

| Módulo | Qué hace |
|---|---|
| Usuarios | Registro de cuenta, inicio de sesión con contraseña cifrada (SHA-256), sesión recordada y cierre de sesión |
| Tareas | Registrar, listar, ver detalle, editar y eliminar tareas. Cada usuario ve solo las suyas |
| Seguimiento | Marcar una tarea como completada o devolverla a pendiente |
| Temporizador | Pomodoros de 25, 15 o 5 minutos con pausa, descansos automáticos y conteo de pomodoros realizados |

## Tecnologías

- Java, Android Studio 2026.1.4, minSdk 26 (Android 8.0), compileSdk 37
- Room 2.7.2 sobre SQLite
- Arquitectura MVC con los paquetes `model`, `view`, `controller`, `logic` (reglas de negocio) y `data` (acceso a datos)
- JUnit 4 (30 pruebas unitarias)

## Cómo ejecutar

1. Clonar el repositorio y abrirlo en Android Studio.
2. Esperar la sincronización de Gradle.
3. Elegir un emulador o teléfono con Android 8.0 o superior y pulsar **Run**.

También se puede instalar el APK publicado en la versión [FocusUp v1.0](https://github.com/SMCJ01/FocusUp/releases/tag/v1.0).

## Base de datos

Los scripts están en `base_de_datos/`:

- `01_estructura.sql`: tablas `usuarios` y `tareas`
- `02_datos_ejemplo.sql`: usuarios y tareas de prueba

Usuarios de prueba:

| Correo | Contraseña |
|---|---|
| demo@udh.edu.pe | focus123 |
| maria@udh.edu.pe | maria2026 |

Los pasos para cargar los scripts en el emulador están en el Manual de Instalación y Uso.

## Pruebas

```
gradlew testDebugUnitTest
```

## Documentación

En la carpeta `documentacion/`:

- Análisis y Diseño reformulado
- Informe de Desarrollo y Pruebas
- Manual de Instalación y Uso
- `diagramas/`: diagramas UML (fuente `.puml` e imagen `.png`)
- `hitos-anteriores/`: documentos y bitácoras de los hitos 2 y 3

## Capturas

| Inicio de sesión | Mis tareas | Detalle |
|---|---|---|
| ![](evidencias/capturas/hito-final/01_login.png) | ![](evidencias/capturas/hito-final/04_lista.png) | ![](evidencias/capturas/hito-final/05_detalle.png) |

| Nueva tarea | Temporizador | Descanso |
|---|---|---|
| ![](evidencias/capturas/hito-final/14_tarea_llena.png) | ![](evidencias/capturas/hito-final/07_temporizador_corriendo.png) | ![](evidencias/capturas/hito-final/10_descanso.png) |
