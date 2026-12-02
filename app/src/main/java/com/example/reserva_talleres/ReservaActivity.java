package com.example.reserva_talleres;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Locale;

/**
 * Activity 2: Configuración de la reserva.
 * El usuario elige taller, modalidad, servicios, plazas, fecha y hora y acepta las condiciones.
 * Al pulsar "Revisar reserva" se valida, se guarda en SharedPreferences y se abre el resumen.
 */
public class ReservaActivity extends AppCompatActivity {

    private Spinner spTaller;
    private RadioGroup rgModalidad;
    private RadioButton rbPresencial, rbOnline;
    private CheckBox cbMaterial, cbCertificado, cbCondiciones;
    private EditText etPlazas;
    private DatePicker dpFecha;
    private TimePicker tpHora;
    private Button btnAnterior, btnRevisar, btnLimpiar;

    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_reserva);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.svReserva), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        prefs = getSharedPreferences(Claves.PREFS, MODE_PRIVATE);

        spTaller = findViewById(R.id.spTaller);
        rgModalidad = findViewById(R.id.rgModalidad);
        rbPresencial = findViewById(R.id.rbPresencial);
        rbOnline = findViewById(R.id.rbOnline);
        cbMaterial = findViewById(R.id.cbMaterial);
        cbCertificado = findViewById(R.id.cbCertificado);
        cbCondiciones = findViewById(R.id.cbCondiciones);
        etPlazas = findViewById(R.id.etPlazas);
        dpFecha = findViewById(R.id.dpFecha);
        tpHora = findViewById(R.id.tpHora);
        btnAnterior = findViewById(R.id.btnAnterior);
        btnRevisar = findViewById(R.id.btnRevisar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        // El TimePicker debe usar formato de 24 horas
        tpHora.setIs24HourView(true);
        // Mejora opcional: no se pueden elegir fechas anteriores a hoy
        dpFecha.setMinDate(System.currentTimeMillis() - 1000);

        cargarDatos();

        btnRevisar.setOnClickListener(v -> revisar());
        btnLimpiar.setOnClickListener(v -> limpiar());
        btnAnterior.setOnClickListener(v -> volverAnterior());

        // El botón/gesto "atrás" del sistema hace lo mismo que el botón Anterior
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                volverAnterior();
            }
        });
    }

    /** Recupera de SharedPreferences la reserva guardada (si existe) y la muestra. */
    private void cargarDatos() {
        spTaller.setSelection(prefs.getInt(Claves.TALLER_POSICION, 0));

        String modalidad = prefs.getString(Claves.MODALIDAD, "");
        if (modalidad.equals(rbPresencial.getText().toString())) {
            rbPresencial.setChecked(true);
        } else if (modalidad.equals(rbOnline.getText().toString())) {
            rbOnline.setChecked(true);
        } else {
            rgModalidad.clearCheck();
        }

        cbMaterial.setChecked(prefs.getBoolean(Claves.MATERIAL, false));
        cbCertificado.setChecked(prefs.getBoolean(Claves.CERTIFICADO, false));
        cbCondiciones.setChecked(prefs.getBoolean(Claves.CONDICIONES, false));
        etPlazas.setText(prefs.getString(Claves.PLAZAS, ""));

        Calendar hoy = Calendar.getInstance();
        if (prefs.contains(Claves.ANIO)) {
            dpFecha.updateDate(prefs.getInt(Claves.ANIO, hoy.get(Calendar.YEAR)),
                    prefs.getInt(Claves.MES, hoy.get(Calendar.MONTH)),
                    prefs.getInt(Claves.DIA, hoy.get(Calendar.DAY_OF_MONTH)));
            tpHora.setHour(prefs.getInt(Claves.HORA, hoy.get(Calendar.HOUR_OF_DAY)));
            tpHora.setMinute(prefs.getInt(Claves.MINUTO, hoy.get(Calendar.MINUTE)));
        } else {
            ponerFechaHoraActual();
        }
    }

    /** Valida y, si todo es correcto, guarda y abre la Activity 3. */
    private void revisar() {
        if (!validar()) {
            return;
        }
        guardarDatos();
        startActivity(new Intent(this, ResumenActivity.class));
    }

    /**
     * Comprobaciones del enunciado:
     * 1. taller seleccionado, 2. modalidad seleccionada,
     * 3. plazas entre 1 y 10, 4. condiciones aceptadas.
     */
    private boolean validar() {
        // 1. La primera opción del Spinner ("Selecciona un taller") no es válida
        if (spTaller.getSelectedItemPosition() == 0) {
            mostrarError("Debes seleccionar un taller");
            return false;
        }

        // 2. getCheckedRadioButtonId() devuelve -1 si no hay ningún RadioButton marcado
        if (rgModalidad.getCheckedRadioButtonId() == -1) {
            mostrarError("Debes seleccionar una modalidad");
            return false;
        }

        // 3. Número de plazas entre 1 y 10
        String textoPlazas = etPlazas.getText().toString().trim();
        int plazas;
        try {
            plazas = Integer.parseInt(textoPlazas);
        } catch (NumberFormatException e) {
            plazas = -1; // campo vacío o valor no numérico
        }
        if (plazas < 1 || plazas > 10) {
            etPlazas.setError("Entre 1 y 10");
            etPlazas.requestFocus();
            mostrarError("El número de plazas debe estar entre 1 y 10");
            return false;
        }

        // 4. Condiciones aceptadas
        if (!cbCondiciones.isChecked()) {
            mostrarError("Debes aceptar las condiciones de inscripción");
            return false;
        }
        return true;
    }

    private void mostrarError(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }

    /** Guarda en SharedPreferences todos los datos de la reserva. */
    private void guardarDatos() {
        int posicion = spTaller.getSelectedItemPosition();
        String taller = posicion > 0 ? spTaller.getSelectedItem().toString() : "";

        int idModalidad = rgModalidad.getCheckedRadioButtonId();
        String modalidad = "";
        if (idModalidad != -1) {
            RadioButton rbMarcado = findViewById(idModalidad);
            modalidad = rbMarcado.getText().toString();
        }

        int dia = dpFecha.getDayOfMonth();
        int mes = dpFecha.getMonth();      // OJO: enero = 0
        int anio = dpFecha.getYear();
        int hora = tpHora.getHour();
        int minuto = tpHora.getMinute();

        String fecha = String.format(Locale.getDefault(), "%02d/%02d/%d", dia, mes + 1, anio);
        String horaTexto = String.format(Locale.getDefault(), "%02d:%02d", hora, minuto);

        prefs.edit()
                .putInt(Claves.TALLER_POSICION, posicion)
                .putString(Claves.TALLER, taller)
                .putString(Claves.MODALIDAD, modalidad)
                .putBoolean(Claves.MATERIAL, cbMaterial.isChecked())
                .putBoolean(Claves.CERTIFICADO, cbCertificado.isChecked())
                .putString(Claves.PLAZAS, etPlazas.getText().toString().trim())
                .putInt(Claves.DIA, dia)
                .putInt(Claves.MES, mes)
                .putInt(Claves.ANIO, anio)
                .putString(Claves.FECHA, fecha)
                .putInt(Claves.HORA, hora)
                .putInt(Claves.MINUTO, minuto)
                .putString(Claves.HORA_TEXTO, horaTexto)
                .putBoolean(Claves.CONDICIONES, cbCondiciones.isChecked())
                .apply();
    }

    /**
     * Botón Anterior: guarda lo que haya en pantalla (para no perderlo) y cierra esta
     * actividad. La Activity 1 sigue en la pila, así que aparece con sus datos intactos.
     */
    private void volverAnterior() {
        guardarDatos();
        finish();
    }

    /** Botón Limpiar: deja las opciones de la reserva en sus valores iniciales. */
    private void limpiar() {
        spTaller.setSelection(0);
        rgModalidad.clearCheck();
        cbMaterial.setChecked(false);
        cbCertificado.setChecked(false);
        cbCondiciones.setChecked(false);
        etPlazas.setText("");
        etPlazas.setError(null);
        ponerFechaHoraActual();
        Toast.makeText(this, "Opciones de reserva restablecidas", Toast.LENGTH_SHORT).show();
    }

    private void ponerFechaHoraActual() {
        Calendar ahora = Calendar.getInstance();
        dpFecha.updateDate(ahora.get(Calendar.YEAR), ahora.get(Calendar.MONTH),
                ahora.get(Calendar.DAY_OF_MONTH));
        tpHora.setHour(ahora.get(Calendar.HOUR_OF_DAY));
        tpHora.setMinute(ahora.get(Calendar.MINUTE));
    }
}
