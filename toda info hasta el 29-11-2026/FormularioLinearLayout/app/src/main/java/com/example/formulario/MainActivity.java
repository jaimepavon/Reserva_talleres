package com.example.formulario;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Primer Activity (RelativeLayout): recoge Nombre y Apellidos
 * y los guarda en SharedPreferences.
 */
public class MainActivity extends AppCompatActivity {

    public static final String PREFS_NAME = "datos_formulario";
    public static final String KEY_NOMBRE = "nombre";
    public static final String KEY_APELLIDOS = "apellidos";

    private EditText etNombre;
    private EditText etApellidos;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etApellidos = findViewById(R.id.etApellidos);
        Button btnSiguiente = findViewById(R.id.btnSiguiente);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Cargar datos guardados previamente (si existen)
        etNombre.setText(prefs.getString(KEY_NOMBRE, ""));
        etApellidos.setText(prefs.getString(KEY_APELLIDOS, ""));

        btnSiguiente.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String apellidos = etApellidos.getText().toString().trim();

            if (nombre.isEmpty() || apellidos.isEmpty()) {
                Toast.makeText(this, R.string.msg_campos_vacios, Toast.LENGTH_SHORT).show();
                return;
            }

            // Guardar en SharedPreferences
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(KEY_NOMBRE, nombre);
            editor.putString(KEY_APELLIDOS, apellidos);
            editor.apply();

            startActivity(new Intent(MainActivity.this, SegundaActivity.class));
        });
    }
}
