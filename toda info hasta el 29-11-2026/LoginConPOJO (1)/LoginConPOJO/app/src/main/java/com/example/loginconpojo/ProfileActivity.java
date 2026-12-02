package com.example.loginconpojo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    private EditText etNombrePr, etCorreoPr;
    private Button btnEditar, btnGuardar;

    private String nombrePr, correoPr;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        etNombrePr = findViewById(R.id.etNombrePr);
        etCorreoPr = findViewById(R.id.etCorreoPr);

        btnEditar = findViewById(R.id.btnEditar);
        btnGuardar = findViewById(R.id.btnGuardar);

        Bundle extras = getIntent().getExtras();
        if(extras!=null){
            nombrePr = extras.getString("nombrePr");
            correoPr = extras.getString("correoPr");
        }
        etNombrePr.setText(nombrePr);
        etCorreoPr.setText(correoPr);

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnEditar.setEnabled(false);
                btnGuardar.setEnabled(true);
                etNombrePr.setEnabled(true);
                etCorreoPr.setEnabled(true);
            }
        });

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnGuardar.setEnabled(false);
                btnEditar.setEnabled(true);
                etNombrePr.setEnabled(false);
                etCorreoPr.setEnabled(false);

                String correoFinal = etCorreoPr.getText().toString().trim();
                String nombreFinal = etNombrePr.getText().toString().trim();
            }
        });





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}