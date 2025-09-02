package com.example.calculadoraimc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Loging extends AppCompatActivity {

    private EditText et_usuario;
    private EditText et_contrasena;
    private Button btn_ingresar;

    private static final String USUARIO_CORRECTO = "Admin";
    private static final String CONTRASENA_CORRECTA = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loging);

        et_usuario = findViewById(R.id.et_usuario);
        et_contrasena = findViewById(R.id.et_contrasena);
        btn_ingresar = findViewById(R.id.btn_ingresar);
    }

    public void validarLogin(View view) {
        String usuario = et_usuario.getText().toString().trim();
        String contrasena = et_contrasena.getText().toString().trim();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (usuario.equals(USUARIO_CORRECTO) && contrasena.equals(CONTRASENA_CORRECTA)) {
            Toast.makeText(this, "✅ Login exitoso", Toast.LENGTH_SHORT).show();

            // Ir directamente a la calculadora después del login exitoso
            Intent intent = new Intent(Loging.this, MainActivity.class);
            startActivity(intent);
        } else {
            Toast.makeText(this, "❌ Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
        }
    }
}