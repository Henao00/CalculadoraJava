package com.example.calculadorajava;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText txtNum1, txtNum2;
    TextView txtResultado;
    Button btnSumar, btnRestar, btnMultiplicar, btnDividir, btnLimpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias a los elementos del layout
        txtNum1 = findViewById(R.id.txtNum1);
        txtNum2 = findViewById(R.id.txtNum2);
        txtResultado = findViewById(R.id.txtResultado);

        btnSumar = findViewById(R.id.btnSumar);
        btnRestar = findViewById(R.id.btnRestar);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        // Evento Sumar
        btnSumar.setOnClickListener(v -> {
            if (validarCampos()) {
                double n1 = Double.parseDouble(txtNum1.getText().toString());
                double n2 = Double.parseDouble(txtNum2.getText().toString());
                double res = n1 + n2;
                txtResultado.setText("Resultado: " + res);
            }
        });

        // Evento Restar
        btnRestar.setOnClickListener(v -> {
            if (validarCampos()) {
                double n1 = Double.parseDouble(txtNum1.getText().toString());
                double n2 = Double.parseDouble(txtNum2.getText().toString());
                double res = n1 - n2;
                txtResultado.setText("Resultado: " + res);
            }
        });

        // Evento Multiplicar
        btnMultiplicar.setOnClickListener(v -> {
            if (validarCampos()) {
                double n1 = Double.parseDouble(txtNum1.getText().toString());
                double n2 = Double.parseDouble(txtNum2.getText().toString());
                double res = n1 * n2;
                txtResultado.setText("Resultado: " + res);
            }
        });

        // Evento Dividir (con validación de división por cero)
        btnDividir.setOnClickListener(v -> {
            if (validarCampos()) {
                double n1 = Double.parseDouble(txtNum1.getText().toString());
                double n2 = Double.parseDouble(txtNum2.getText().toString());

                if (n2 == 0) {
                    Toast.makeText(this, "Error: No se puede dividir por cero", Toast.LENGTH_SHORT).show();
                } else {
                    double res = n1 / n2;
                    txtResultado.setText("Resultado: " + res);
                }
            }
        });

        // Evento Limpiar
        btnLimpiar.setOnClickListener(v -> {
            txtNum1.setText("");
            txtNum2.setText("");
            txtResultado.setText("Resultado:");
            txtNum1.requestFocus();
        });
    }

    // Método para validar que los campos no estén vacíos
    private boolean validarCampos() {
        if (txtNum1.getText().toString().isEmpty() || txtNum2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Por favor, ingrese ambos números", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}

