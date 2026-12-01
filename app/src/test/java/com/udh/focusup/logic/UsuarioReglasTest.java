package com.udh.focusup.logic;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class UsuarioReglasTest {

    private String registrar(String nombre, String correo, String password) {
        return UsuarioReglas.validarRegistro(nombre, correo, password,
                "Ingeniería de Sistemas", "Mañana", true);
    }

    @Test
    public void registroCorrectoPasa() {
        assertNull(registrar("Juan Pérez", "juan@udh.edu.pe", "clave123"));
    }

    @Test
    public void nombreVacioNoPasa() {
        assertNotNull(registrar("  ", "juan@udh.edu.pe", "clave123"));
    }

    @Test
    public void correoSinArrobaNoPasa() {
        assertEquals("El correo no tiene un formato válido",
                registrar("Juan Pérez", "juan.udh.edu.pe", "clave123"));
    }

    @Test
    public void passwordCortaNoPasa() {
        assertNotNull(registrar("Juan Pérez", "juan@udh.edu.pe", "123"));
    }

    @Test
    public void sinCarreraNoPasa() {
        assertEquals("Selecciona tu carrera", UsuarioReglas.validarRegistro("Juan Pérez",
                "juan@udh.edu.pe", "clave123", "", "Mañana", true));
    }

    @Test
    public void sinAceptarTerminosNoPasa() {
        assertEquals("Debes aceptar los términos y condiciones", UsuarioReglas.validarRegistro(
                "Juan Pérez", "juan@udh.edu.pe", "clave123", "Derecho", "Noche", false));
    }

    @Test
    public void ingresoConCamposVaciosNoPasa() {
        assertEquals("Completa todos los campos", UsuarioReglas.validarIngreso("", ""));
    }

    @Test
    public void correoSeGuardaEnMinusculas() {
        assertEquals("juan@udh.edu.pe", UsuarioReglas.normalizarCorreo("  Juan@UDH.edu.pe "));
    }

    @Test
    public void cifradoNoGuardaLaClaveEnTexto() {
        String hash = UsuarioReglas.cifrar("clave123");
        assertNotEquals("clave123", hash);
        assertEquals(64, hash.length());
        assertEquals(hash, UsuarioReglas.cifrar("clave123"));
    }
}
