package com.udh.focusup.model;

import java.util.ArrayList;

// lista de tareas de prueba (todavia no hay base de datos)
public class DatosEjemplo {

    public static ArrayList<Tarea> getTareas() {
        ArrayList<Tarea> lista = new ArrayList<>();
        lista.add(new Tarea("Estudiar para el parcial", "Cálculo II", "Alta", 4, "10/11/2026",
                "Repasar integrales dobles y resolver la práctica 3"));
        lista.add(new Tarea("Informe de laboratorio", "Física II", "Media", 3, "12/11/2026",
                "Redactar el informe del laboratorio de circuitos"));
        lista.add(new Tarea("Diagramas UML", "Ingeniería de Software", "Alta", 2, "08/11/2026",
                "Terminar el diagrama de clases y de secuencia"));
        lista.add(new Tarea("Leer capítulo 5", "Base de Datos", "Baja", 2, "15/11/2026",
                "Leer el tema de normalización y hacer un resumen"));
        lista.add(new Tarea("Hito 1 de la app", "Aplicaciones Móviles", "Alta", 6, "05/11/2026",
                "Interfaces, formularios, RecyclerView y navegación"));
        lista.add(new Tarea("Ejercicios de inglés", "Inglés IV", "Media", 1, "09/11/2026",
                "Unidad 7, ejercicios de la página 80"));
        return lista;
    }
}
