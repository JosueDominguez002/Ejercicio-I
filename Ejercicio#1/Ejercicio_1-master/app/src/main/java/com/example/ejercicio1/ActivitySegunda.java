package com.example.ejercicio1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivitySegunda extends AppCompatActivity {
    TextView lbresultado;
    Button btnvolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_segunda);

        lbresultado = (TextView) findViewById(R.id.textView);
        btnvolver = (Button) findViewById(R.id.btnvolver);

        String numero1 = getIntent().getStringExtra("numero1");
        int n1 = Integer.parseInt(numero1);
        String numero2 = getIntent().getStringExtra("numero2");
        int n2 = Integer.parseInt(numero2);
        String operacion = getIntent().getStringExtra("operacion");
        double resultado = 0;
        switch (operacion) {
            case "suma":
                resultado = n1 + n2;
                break;
            case "resta":
                resultado = n1 - n2;
                break;
            case "multiplicacion":
                resultado = n1 * n2;
                break;
            case "division":
                if (n2 != 0) {
                    resultado = (double) n1/n2;
                } else {
                    lbresultado.setText("No se puede dividir entre cero");
                    return;
                }
                break;

        }
        lbresultado.setText("Resultado: " + resultado);

        btnvolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivitySegunda.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }
}