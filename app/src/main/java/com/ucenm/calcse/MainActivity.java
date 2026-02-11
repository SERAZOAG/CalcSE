package com.ucenm.calcse;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn_suma, btn_resta, btn_division, btn_multiplicacion;
    private EditText edit_numero_uno, edit_numero_dos, edit_respuesta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edit_respuesta = findViewById(R.id.etResultado);
        edit_numero_uno = findViewById(R.id.etPNumero);
        edit_numero_dos = findViewById(R.id.etSNumero);

        btn_suma = findViewById(R.id.btnSuma);
        btn_suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validarCampos()) {
                    double res = suma(Integer.parseInt(edit_numero_uno.getText().toString()),
                            Integer.parseInt(edit_numero_dos.getText().toString()));
                    edit_respuesta.setText(String.valueOf(res));
                }
            }
        });

        btn_division = findViewById(R.id.btnDivision);
        btn_division.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validarCampos()) {
                    double res = division(Integer.parseInt(edit_numero_uno.getText().toString()),
                            Integer.parseInt(edit_numero_dos.getText().toString()));
                    edit_respuesta.setText(String.valueOf(res));
                }
            }
        });

        btn_multiplicacion = findViewById(R.id.btnMultiplicacion);
        btn_multiplicacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validarCampos()) {
                    double res = multiplicacion(Integer.parseInt(edit_numero_uno.getText().toString()),
                            Integer.parseInt(edit_numero_dos.getText().toString()));
                    edit_respuesta.setText(String.valueOf(res));
                }
            }
        });

        btn_resta = findViewById(R.id.btnResta);
        btn_resta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validarCampos()) {
                    double res = resta(Integer.parseInt(edit_numero_uno.getText().toString()),
                            Integer.parseInt(edit_numero_dos.getText().toString()));
                    edit_respuesta.setText(String.valueOf(res));
                }
            }
        });
    }

    // --- Aqui valido los campos que este llenos ---
    private boolean validarCampos() {
        if (edit_numero_uno.getText().toString().trim().isEmpty()) {
            edit_numero_uno.setError("Ingrese el primer número");
            edit_numero_uno.requestFocus(); // Pone el foco aquí
            return false;
        }
        if (edit_numero_dos.getText().toString().trim().isEmpty()) {
            edit_numero_dos.setError("Ingrese el segundo número");
            edit_numero_dos.requestFocus(); // Pone el foco aquí
            return false;
        }
        return true;
    }

    public double suma(int a, int b) { return a + b; }
    public double resta(int a, int b) { return a - b; }
    public double multiplicacion(int a, int b) { return a * b; }

    public double division(int a, int b) {
        if (b != 0) {
            return (double) a / b;
        } else {
            Toast.makeText(this, "No se puede dividir por cero", Toast.LENGTH_SHORT).show();
            return 0;
        }
    }
}