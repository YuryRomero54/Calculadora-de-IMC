package com.example.calculadoraimc;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText et_altura;
    private EditText et_peso;
    private TextView tv_resultado;
    private Button btn_calcular;
    private Button btn_ver_datos;
    private MediaPlayer mediaPlayer;

    private double ultimaAltura = 0;
    private double ultimoPeso = 0;
    private double ultimoIMC = 0;
    private String ultimaCategoria = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et_altura = findViewById(R.id.txt_altura);
        et_peso = findViewById(R.id.txt_peso);
        tv_resultado = findViewById(R.id.txt_resultado);
        btn_calcular = findViewById(R.id.btn_calcular);
        btn_ver_datos = findViewById(R.id.btn_ver_datos);

        iniciarMusicaFondo();
    }

    private void iniciarMusicaFondo() {
        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.fondo_piano);

            if (mediaPlayer != null) {
                mediaPlayer.setLooping(true);
                mediaPlayer.setVolume(0.25f, 0.25f);
                mediaPlayer.start();
                Toast.makeText(this, "🎵 Música activada", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo cargar la música de fondo", Toast.LENGTH_SHORT).show();
        }
    }

    public void CalcularIMC(View view) {
        if (et_altura.getText().toString().isEmpty() || et_peso.getText().toString().isEmpty()) {
            Toast.makeText(this, "Por favor ingresa altura y peso", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double altura = Double.parseDouble(et_altura.getText().toString());
            double peso = Double.parseDouble(et_peso.getText().toString());

            double imc = peso / (altura * altura);
            String imcFormateado = String.format("%.2f", imc);

            ultimaAltura = altura;
            ultimoPeso = peso;
            ultimoIMC = imc;

            if (imc < 18.5) {
                ultimaCategoria = "Peso bajo";
                tv_resultado.setText("💪 " + imcFormateado + " - Peso bajo");
            } else if (imc >= 18.5 && imc < 24.9) {
                ultimaCategoria = "Peso Normal";
                tv_resultado.setText("✅ " + imcFormateado + " - Peso Normal");
            } else if (imc >= 25 && imc < 29.9) {
                ultimaCategoria = "Sobrepeso";
                tv_resultado.setText("⚠️ " + imcFormateado + " - Sobrepeso!");
            } else {
                ultimaCategoria = "Obesidad";
                tv_resultado.setText("🚨 " + imcFormateado + " - Obesidad!");
            }

            Toast.makeText(this, "IMC calculado: " + imcFormateado, Toast.LENGTH_LONG).show();

            btn_ver_datos.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato inválido. Usa números decimales.", Toast.LENGTH_SHORT).show();
        }
    }

    public void verDatosDetallados(View view) {
        if (ultimoIMC == 0) {
            Toast.makeText(this, "Primero calcula tu IMC", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(MainActivity.this, Final.class);
        intent.putExtra("altura", ultimaAltura);
        intent.putExtra("peso", ultimoPeso);
        intent.putExtra("imc", ultimoIMC);
        intent.putExtra("categoria", ultimaCategoria);
        startActivity(intent);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    public void toggleMusica(View view) {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                Toast.makeText(this, "🔇 Música pausada", Toast.LENGTH_SHORT).show();
            } else {
                mediaPlayer.start();
                Toast.makeText(this, "🎵 Música reanudada", Toast.LENGTH_SHORT).show();
            }
        }
    }
}