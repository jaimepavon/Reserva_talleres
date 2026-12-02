package com.example.loginconpojo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {
    private EditText etPasswordRegisterConf, etCorreoRegister, etPasswordRegister, etNombre, etTlf;
    private Button btnRegistro;
    private String nombre, correo, contrasenia, contrasenia2;
    private int tlf;

    private Usuario user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        /*bloque conexión XML*/
        etPasswordRegisterConf = findViewById(R.id.etPasswordRegisterConf);
        etCorreoRegister = findViewById(R.id.etCorreoRegister);
        etPasswordRegister = findViewById(R.id.etPasswordRegister);
        etNombre = findViewById(R.id.etNombre);
        etTlf = findViewById(R.id.etTlf);
        btnRegistro = findViewById(R.id.btnRegistro);

/*OnClickListener*/
        btnRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nombre = etNombre.getText().toString().trim();
                correo = etCorreoRegister.getText().toString().trim();
                contrasenia = etPasswordRegister.getText().toString().trim();
                contrasenia2 = etPasswordRegisterConf.getText().toString().trim();

                tlf = Integer.parseInt(etTlf.getText().toString().trim());

                if(contrasenia.equals(contrasenia2)){
                    user = new Usuario(nombre, contrasenia, correo, tlf);
                    Intent i = new Intent(RegisterActivity.this, LoginActivity.class);
                    i.putExtra("nombre", user.getNombre());
                    i.putExtra("correo", user.getCorreo());
                    i.putExtra("contra", user.getPassword());
                    startActivity(i);

                }

                //FIXME
                //TODO Nos hemos quedado en recibir el putExtra detro de LogIn y conseguir que valide el registro y el inicio de sesión

            }
        });










        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}