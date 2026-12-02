package com.example.reserva_talleres;

/**
 * Nombre del fichero de SharedPreferences y claves con las que se guarda cada dato.
 * Al tenerlas en un único sitio, las tres actividades usan exactamente las mismas claves.
 */
public final class Claves {

    public static final String PREFS = "reserva_talleres_prefs";

    // Activity 1: datos personales y preferencias de comunicación
    public static final String NOMBRE = "nombre";
    public static final String CORREO = "correo";
    public static final String TELEFONO = "telefono";
    public static final String NOTIFICACIONES = "notificaciones";
    public static final String INFORMACION = "informacion";

    // Activity 2: datos de la reserva
    public static final String TALLER_POSICION = "taller_posicion"; // para restaurar el Spinner
    public static final String TALLER = "taller";                   // texto para el resumen
    public static final String MODALIDAD = "modalidad";
    public static final String MATERIAL = "material";
    public static final String CERTIFICADO = "certificado";
    public static final String PLAZAS = "plazas";
    public static final String DIA = "dia";
    public static final String MES = "mes";       // 0-11, como lo devuelve el DatePicker
    public static final String ANIO = "anio";
    public static final String FECHA = "fecha";   // texto dd/MM/yyyy para el resumen
    public static final String HORA = "hora";
    public static final String MINUTO = "minuto";
    public static final String HORA_TEXTO = "hora_texto"; // texto HH:mm para el resumen
    public static final String CONDICIONES = "condiciones";

    private Claves() {
        // Clase de constantes: no se instancia
    }
}
