package com.example.p2b;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText; // Asegúrate de importar EditText
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnSaludo;
    TextView tvSaludo;
    EditText editTextSaludo; // <--- Agrega la declaración para el EditText

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // --- Obtener referencias a todas las vistas ---
        btnSaludo = findViewById(R.id.btnSaludo);
        tvSaludo = findViewById(R.id.tvSaludo);
        editTextSaludo = findViewById(R.id.editTextSaludo); // <--- Obtén la referencia al EditText

        // --- Configurar el OnClickListener para el botón ---
        btnSaludo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Leer el texto del EditText
                String nombreIngresado = editTextSaludo.getText().toString();

                // Verificar si se ingresó algún texto
                if (nombreIngresado.trim().isEmpty()) {
                    // Si está vacío, mostrar un mensaje pidiendo que se ingrese texto
                    Toast.makeText(MainActivity.this, "Por favor, ingresa un nombre", Toast.LENGTH_SHORT).show();
                    tvSaludo.setText("Esperando un nombre..."); // Puedes actualizar el TextView también
                } else {
                    // Si hay texto, mostrarlo en el Toast
                    String mensajeToast = "Hola, " + nombreIngresado + "!";
                    Toast.makeText(MainActivity.this, mensajeToast, Toast.LENGTH_LONG).show();

                    // Y también actualizar el TextView
                    String mensajeTextView = "¡Bienvenido, " + nombreIngresado + "!";
                    tvSaludo.setText(mensajeTextView);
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
