package com.udh.focusup.logic;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

public class UsuarioReglas {

    public static final int MIN_NOMBRE = 3;
    public static final int MAX_NOMBRE = 60;
    public static final int MIN_PASSWORD = 6;

    private static final Pattern FORMATO_CORREO =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private UsuarioReglas() {
    }

    public static String validarRegistro(String nombre, String correo, String password,
                                         String carrera, String turno, boolean aceptoTerminos) {
        String n = nombre == null ? "" : nombre.trim();
        if (n.isEmpty()) {
            return "Ingresa tu nombre";
        }
        if (n.length() < MIN_NOMBRE || n.length() > MAX_NOMBRE) {
            return "El nombre debe tener entre " + MIN_NOMBRE + " y " + MAX_NOMBRE + " caracteres";
        }
        String error = validarCorreo(correo);
        if (error != null) {
            return error;
        }
        if (password == null || password.length() < MIN_PASSWORD) {
            return "La contraseña debe tener al menos " + MIN_PASSWORD + " caracteres";
        }
        if (carrera == null || carrera.trim().isEmpty()) {
            return "Selecciona tu carrera";
        }
        if (turno == null || turno.trim().isEmpty()) {
            return "Selecciona tu turno";
        }
        if (!aceptoTerminos) {
            return "Debes aceptar los términos y condiciones";
        }
        return null;
    }

    public static String validarIngreso(String correo, String password) {
        if (correo == null || correo.trim().isEmpty() || password == null || password.isEmpty()) {
            return "Completa todos los campos";
        }
        return validarCorreo(correo);
    }

    private static String validarCorreo(String correo) {
        String c = correo == null ? "" : correo.trim();
        if (c.isEmpty()) {
            return "Ingresa tu correo";
        }
        if (!FORMATO_CORREO.matcher(c).matches()) {
            return "El correo no tiene un formato válido";
        }
        return null;
    }

    public static String normalizarCorreo(String correo) {
        return correo == null ? "" : correo.trim().toLowerCase();
    }

    public static String cifrar(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
