package com.example.loginconpojo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private Button btnIniciarSesion;
    private TextView tvRegistro;
    private EditText etCorreo;
    private EditText etPassword;

    private String correo, contrasenia;

    private String nombreR, correoR, contraR;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Bundle extras = getIntent().getExtras();
        if(extras!=null){
            nombreR = extras.getString("nombre");
            correoR = extras.getString("correo");
            contraR = extras.getString("contra");
        }
        Toast.makeText(this, nombreR+" "+correoR, Toast.LENGTH_LONG).show();
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        tvRegistro = findViewById(R.id.tvRegistro);
        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);

        etCorreo.setText(correoR);

        //btnIniciarSesion.setEnabled(false);
        tvRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(LoginActivity.this,RegisterActivity.class);
                startActivity(i);
            }
        });

        btnIniciarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                correo = etCorreo.getText().toString().trim();
                contrasenia = etPassword.getText().toString().trim();
                if (contrasenia.equals(contraR)){
                    Intent i = new Intent(LoginActivity.this,ProfileActivity.class);
                    i.putExtra("correoPr", correoR);
                    i.putExtra("nombrePr", nombreR);
                    startActivity(i);
                }else{
                    etPassword.setText("");
                    Toast.makeText(LoginActivity.this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show();
                }
            }
        });













        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}