# Arquitectura - FocusUp

## Capas de la aplicación

```mermaid
flowchart TD
    subgraph Vista["Vista (view + layouts)"]
        L[Layouts XML]
        A[TareaAdapter]
    end
    subgraph Controlador["Controlador (controller)"]
        T[TareasActivity]
        D[DetalleTareaActivity]
        N[NuevaTareaActivity]
    end
    subgraph Logica["Lógica de negocio (logic)"]
        R[TareaReglas]
        V[ResultadoValidacion]
    end
    subgraph Datos["Datos (data)"]
        REP[TareaRepositorio]
        DAO[TareaDao]
        DB[(FocusUpDatabase<br/>focusup.db)]
    end
    M[model/Tarea]

    L --> T & D & N
    A --> T
    N -->|valida| R
    R --> V
    T & D & N -->|callbacks| REP
    REP -->|hilo secundario| DAO
    DAO --> DB
    M -.-> REP & DAO & A
```

| Capa | Paquete | Qué hace |
|---|---|---|
| Vista | `view`, `res/layout` | Muestra los datos (RecyclerView, formularios, detalle) |
| Controlador | `controller` | Las Activities: leen lo que escribe el usuario y muestran los resultados |
| Lógica de negocio | `logic` | Reglas de las tareas, sin código de Android, por eso se pueden probar con JUnit |
| Datos | `data` | Repositorio, DAO y base de datos Room |
| Modelo | `model` | La entidad `Tarea` |

Las pantallas no llaman a la base directamente: todo pasa por `TareaRepositorio`, que ejecuta las consultas en un `ExecutorService` (Room no permite consultas en el hilo principal) y devuelve el resultado al hilo principal con un `Handler`.

## Reglas de negocio

| Regla | Dónde está |
|---|---|
| El nombre es obligatorio y tiene entre 3 y 50 caracteres | `TareaReglas.validar` |
| Hay que elegir asignatura y prioridad (Alta, Media o Baja) | `TareaReglas.validar` |
| Los pomodoros van de 1 a 12 | `TareaReglas.validar` |
| La fecha límite tiene formato dd/mm/aaaa y no puede ser anterior a hoy | `TareaReglas.validar` |
| No se puede repetir el nombre de una tarea en la misma asignatura | `TareaRepositorio.guardar` / `actualizar` con `TareaDao.contarRepetidas` |

## Diagrama de secuencia: crear una tarea

```mermaid
sequenceDiagram
    actor U as Usuario
    participant N as NuevaTareaActivity
    participant R as TareaReglas
    participant REP as TareaRepositorio
    participant DAO as TareaDao
    participant DB as focusup.db

    U->>N: Llena el formulario y toca Guardar
    N->>R: validar(nombre, asignatura, prioridad, pomodoros, fecha, hoy)
    R-->>N: ResultadoValidacion
    alt Hay errores
        N-->>U: Muestra setError / Toast en los campos
    else Datos válidos
        N->>REP: guardar(tarea, callback)
        REP->>DAO: contarRepetidas(nombre, asignatura, id)
        DAO->>DB: SELECT COUNT(*)
        DB-->>DAO: cantidad
        alt Ya existe
            REP-->>N: onError("Ya tienes una tarea con ese nombre...")
            N-->>U: Toast con el error
        else No existe
            REP->>DAO: insertar(tarea)
            DAO->>DB: INSERT INTO tareas
            DB-->>DAO: id nuevo
            REP-->>N: onExito(id)
            N-->>U: Toast "Tarea guardada" y vuelve a la lista
        end
    end
```
