package com.example.reserva_talleres;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Activity 1: Datos personales.
 * Pantalla de inicio. Recoge nombre, correo, teléfono y preferencias de comunicación,
 * los valida y los guarda en SharedPreferences antes de abrir la segunda actividad.
 */
public class MainActivity extends AppCompatActivity {

    private EditText etNombre, etCorreo, etTelefono;
    private Switch swNotificaciones;
    private CheckBox cbInformacion;
    private Button btnContinuar, btnLimpiar;

    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        // Evita que el contenido quede debajo de la barra de estado / navegación
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svPrincipal), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        prefs = getSharedPreferences(Claves.PREFS, MODE_PRIVATE);

        // Referencias a los controles del layout
        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        cbInformacion = findViewById(R.id.cbInformacion);
        btnContinuar = findViewById(R.id.btnContinuar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        // Si ya había datos guardados (por ejemplo, tras cerrar la app) se recuperan
        cargarDatos();

        btnContinuar.setOnClickListener(v -> continuar());
        btnLimpiar.setOnClickListener(v -> limpiar());
    }

    /** Rellena los controles con lo almacenado en SharedPreferences. */
    private void cargarDatos() {
        etNombre.setText(prefs.getString(Claves.NOMBRE, ""));
        etCorreo.setText(prefs.getString(Claves.CORREO, ""));
        etTelefono.setText(prefs.getString(Claves.TELEFONO, ""));
        swNotificaciones.setChecked(prefs.getBoolean(Claves.NOTIFICACIONES, false));
        cbInformacion.setChecked(prefs.getBoolean(Claves.INFORMACION, false));
    }

    /** Valida los campos obligatorios; si todo es correcto guarda y abre la Activity 2. */
    private void continuar() {
        if (!validar()) {
            return;
        }
        guardarDatos();
        startActivity(new Intent(this, ReservaActivity.class));
    }

    /**
     * Comprueba los requisitos del enunciado:
     * 1. nombre no vacío, 2. correo con formato válido, 3. teléfono informado.
     */
    private boolean validar() {
        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();

        if (nombre.isEmpty()) {
            mostrarError(etNombre, "El nombre no puede estar vacío");
            return false;
        }
        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            mostrarError(etCorreo, "Introduce un correo electrónico válido");
            return false;
        }
        if (telefono.isEmpty()) {
            mostrarError(etTelefono, "El teléfono es obligatorio");
            return false;
        }
        return true;
    }

    /** Marca el campo con el error, le da el foco y muestra además un Toast. */
    private void mostrarError(EditText campo, String mensaje) {
        campo.setError(mensaje);
        campo.requestFocus();
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }

    /** Guarda los datos personales y las preferencias de comunicación. */
    private void guardarDatos() {
        prefs.edit()
                .putString(Claves.NOMBRE, etNombre.getText().toString().trim())
                .putString(Claves.CORREO, etCorreo.getText().toString().trim())
                .putString(Claves.TELEFONO, etTelefono.getText().toString().trim())
                .putBoolean(Claves.NOTIFICACIONES, swNotificaciones.isChecked())
                .putBoolean(Claves.INFORMACION, cbInformacion.isChecked())
                .apply();
    }

    /** Botón Limpiar: restablece los campos personales y las preferencias. */
    private void limpiar() {
        etNombre.setText("");
        etCorreo.setText("");
        etTelefono.setText("");
        etNombre.setError(null);
        etCorreo.setError(null);
        etTelefono.setError(null);
        swNotificaciones.setChecked(false);
        cbInformacion.setChecked(false);
        etNombre.requestFocus();
        Toast.makeText(this, "Datos personales restablecidos", Toast.LENGTH_SHORT).show();
    }
}
