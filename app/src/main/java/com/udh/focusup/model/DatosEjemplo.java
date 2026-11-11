package com.udh.focusup.model;

import java.util.ArrayList;
import java.util.List;

public class DatosEjemplo {

    public static List<Tarea> getTareas() {
        List<Tarea> datos = new ArrayList<>();
        datos.add(new Tarea("Estudiar para el parcial", "Cálculo II", "Alta", 4, "14/11/2026"));
        datos.add(new Tarea("Informe de laboratorio", "Física II", "Media", 3, "17/11/2026"));
        datos.add(new Tarea("Diagramas UML", "Ingeniería de Software", "Alta", 2, "12/11/2026"));
        datos.add(new Tarea("Leer el capítulo 5", "Base de Datos", "Baja", 2, "20/11/2026"));
        datos.add(new Tarea("Hito 1 de la app", "Aplicaciones Móviles", "Alta", 6, "05/11/2026"));
        datos.add(new Tarea("Resolver práctica 3", "Cálculo II", "Media", 3, "19/11/2026"));
        return datos;
    }
}