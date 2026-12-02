package com.example.rvclase1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Persona> arrPersona = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        arrPersona.add(new Persona("Dani", "Madrid",50, R.mipmap.ic_launcher));
        arrPersona.add(new Persona("Pepe", "Barcelona",50,  R.mipmap.ic_launcher));
        arrPersona.add(new Persona("Maria", "Sevilla",50,  R.mipmap.ic_launcher));
        arrPersona.add(new Persona("Carlos", "Zamora",50,  R.mipmap.ic_launcher));
        arrPersona.add(new Persona("Ricardo", "Navarra",50,  R.mipmap.ic_launcher));
        arrPersona.add(new Persona("Roberto", "Granada",50,  R.mipmap.ic_launcher));




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}