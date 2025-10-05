package com.example.apptomarfotos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    private Button btnHacerFoto, btnAceptar, btnBackMain;
    private ImageView imageViewFoto;
    private EditText ETNombreFoto;
    private String StNombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnHacerFoto = findViewById(R.id.btnHacerFoto);
        btnAceptar = findViewById(R.id.BTAceptar);
        btnBackMain = findViewById(R.id.btnBackMain);
        imageViewFoto = findViewById(R.id.imageViewFoto);
        ETNombreFoto = findViewById(R.id.ETNombreFoto);

        btnAceptar.setOnClickListener(view -> {
            StNombre = ETNombreFoto.getText().toString();

        });

        btnBackMain.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity2.this, MainActivity.class);
            startActivity(intent);
        });
    }
}