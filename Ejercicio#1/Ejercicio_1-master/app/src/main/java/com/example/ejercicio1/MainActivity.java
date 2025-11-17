package com.example.ejercicio1;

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

public class MainActivity extends AppCompatActivity {
    EditText numero1, numero2;

    Button btnsuma,btnresta,btnmultiplicacion,btndivision;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        numero1 = (EditText) findViewById(R.id.numero1);
        numero2 = (EditText) findViewById(R.id.numero2);

        btnsuma = (Button) findViewById(R.id.btnsuma);
        btnresta = (Button) findViewById(R.id.btnresta);
        btnmultiplicacion = (Button) findViewById(R.id.btnmultiplicacion);
        btndivision = (Button) findViewById(R.id.btndivision);

        btnsuma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivitySegunda.class);

                intent.putExtra("numero1", numero1.getText().toString());
                intent.putExtra("numero2", numero2.getText().toString());
                intent.putExtra("operacion", "suma");

                startActivity(intent);
            }
        });
        btnresta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivitySegunda.class);

                intent.putExtra("numero1", numero1.getText().toString());
                intent.putExtra("numero2", numero2.getText().toString());
                intent.putExtra("operacion", "resta");

                startActivity(intent);
            }
        });
        btndivision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivitySegunda.class);

                intent.putExtra("numero1", numero1.getText().toString());
                intent.putExtra("numero2", numero2.getText().toString());
                intent.putExtra("operacion", "division");

                startActivity(intent);
            }
        });
        btnmultiplicacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivitySegunda.class);

                intent.putExtra("numero1", numero1.getText().toString());
                intent.putExtra("numero2", numero2.getText().toString());
                intent.putExtra("operacion", "multiplicacion");

                startActivity(intent);
            }
        });
    }
}