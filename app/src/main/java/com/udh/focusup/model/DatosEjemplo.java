package com.udh.focusup.model;

import java.util.ArrayList;
import java.util.List;

public class DatosEjemplo {

    // lista de tareas de ejemplo (todavia sin base de datos)
    public static List<Tarea> getTareas() {
        List<Tarea> datos = new ArrayList<>();
        datos.add(new Tarea("Estudiar para el parcial", "Cálculo II", "Alta", 4));
        datos.add(new Tarea("Informe de laboratorio", "Física II", "Media", 3));
        datos.add(new Tarea("Diagramas UML", "Ingeniería de Software", "Alta", 2));
        datos.add(new Tarea("Leer el capítulo 5", "Base de Datos", "Baja", 2));
        datos.add(new Tarea("Hito 1 de la app", "Aplicaciones Móviles", "Alta", 6));
        return datos;
    }
}
