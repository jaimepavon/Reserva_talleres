package com.example.reserva_talleres;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Activity 3: Resumen y envío.
 * Recupera de SharedPreferences todo lo introducido en las dos pantallas anteriores
 * y lo muestra en dos bloques. "Enviar reserva" simula el envío con un Toast.
 */
public class ResumenActivity extends AppCompatActivity {

    private TextView tvNombre, tvCorreo, tvTelefono, tvNotificaciones, tvInformacion;
    private TextView tvTaller, tvModalidad, tvPlazas, tvMaterial, tvCertificado, tvFecha, tvHora;
    private Button btnVolver, btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_resumen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svResumen), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        tvNombre = findViewById(R.id.tvNombre);
        tvCorreo = findViewById(R.id.tvCorreo);
        tvTelefono = findViewById(R.id.tvTelefono);
        tvNotificaciones = findViewById(R.id.tvNotificaciones);
        tvInformacion = findViewById(R.id.tvInformacion);
        tvTaller = findViewById(R.id.tvTaller);
        tvModalidad = findViewById(R.id.tvModalidad);
        tvPlazas = findViewById(R.id.tvPlazas);
        tvMaterial = findViewById(R.id.tvMaterial);
        tvCertificado = findViewById(R.id.tvCertificado);
        tvFecha = findViewById(R.id.tvFecha);
        tvHora = findViewById(R.id.tvHora);
        btnVolver = findViewById(R.id.btnVolver);
        btnEnviar = findViewById(R.id.btnEnviar);

        mostrarDatos();

        // Volver: cierra el resumen y regresa a la Activity 2, que conserva sus datos
        btnVolver.setOnClickListener(v -> finish());

        // Enviar: simulación del envío (sin Internet ni base de datos)
        btnEnviar.setOnClickListener(v ->
                Toast.makeText(this, "Reserva enviada correctamente", Toast.LENGTH_LONG).show());
    }

    /** Lee todos los datos guardados y los coloca en los TextView del resumen. */
    private void mostrarDatos() {
        SharedPreferences prefs = getSharedPreferences(Claves.PREFS, MODE_PRIVATE);

        // Bloque DATOS PERSONALES
        tvNombre.setText(prefs.getString(Claves.NOMBRE, ""));
        tvCorreo.setText(prefs.getString(Claves.CORREO, ""));
        tvTelefono.setText(prefs.getString(Claves.TELEFONO, ""));
        tvNotificaciones.setText(prefs.getBoolean(Claves.NOTIFICACIONES, false)
                ? "Activadas" : "Desactivadas");
        tvInformacion.setText(siNo(prefs.getBoolean(Claves.INFORMACION, false)));

        // Bloque DATOS DE LA RESERVA
        tvTaller.setText(prefs.getString(Claves.TALLER, ""));
        tvModalidad.setText(prefs.getString(Claves.MODALIDAD, ""));
        tvPlazas.setText(prefs.getString(Claves.PLAZAS, ""));
        tvMaterial.setText(siNo(prefs.getBoolean(Claves.MATERIAL, false)));
        tvCertificado.setText(siNo(prefs.getBoolean(Claves.CERTIFICADO, false)));
        tvFecha.setText(prefs.getString(Claves.FECHA, ""));
        tvHora.setText(prefs.getString(Claves.HORA_TEXTO, ""));
    }

    private String siNo(boolean valor) {
        return valor ? "Sí" : "No";
    }
}
