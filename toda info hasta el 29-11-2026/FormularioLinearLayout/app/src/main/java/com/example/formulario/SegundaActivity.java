package com.example.formulario;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Segundo Activity (LinearLayout vertical + horizontal): recoge Correo y Teléfono
 * y los guarda en SharedPreferences.
 */
public class SegundaActivity extends AppCompatActivity {

    public static final String KEY_CORREO = "correo";
    public static final String KEY_TELEFONO = "telefono";

    private EditText etCorreo;
    private EditText etTelefono;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segunda);

        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnVolver = findViewById(R.id.btnVolver);

        prefs = getSharedPreferences(MainActivity.PREFS_NAME, MODE_PRIVATE);

        // Cargar datos guardados previamente (si existen)
        etCorreo.setText(prefs.getString(KEY_CORREO, ""));
        etTelefono.setText(prefs.getString(KEY_TELEFONO, ""));

        btnGuardar.setOnClickListener(v -> {
            String correo = etCorreo.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();

            if (correo.isEmpty() || telefono.isEmpty()) {
                Toast.makeText(this, R.string.msg_campos_vacios, Toast.LENGTH_SHORT).show();
                return;
            }

            // Guardar en SharedPreferences
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(KEY_CORREO, correo);
            editor.putString(KEY_TELEFONO, telefono);
            editor.apply();

            String nombre = prefs.getString(MainActivity.KEY_NOMBRE, "");
            String apellidos = prefs.getString(MainActivity.KEY_APELLIDOS, "");
            Toast.makeText(this,
                    getString(R.string.msg_guardado) + ": " + nombre + " " + apellidos,
                    Toast.LENGTH_LONG).show();
        });

        btnVolver.setOnClickListener(v -> finish());
    }
}
