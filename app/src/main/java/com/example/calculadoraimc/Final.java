package com.example.calculadoraimc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Final extends AppCompatActivity {

    private TextView tv_titulo_imc;
    private TextView tv_altura_valor;
    private TextView tv_peso_valor;
    private TextView tv_imc_valor;
    private TextView tv_recomendaciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_final);

        tv_titulo_imc = findViewById(R.id.txt_titulo);
        tv_altura_valor = findViewById(R.id.tv_altura_valor);
        tv_peso_valor = findViewById(R.id.tv_peso_valor);
        tv_imc_valor = findViewById(R.id.tv_imc_valor);
        tv_recomendaciones = findViewById(R.id.tv_recomendaciones);

        Intent intent = getIntent();
        double altura = intent.getDoubleExtra("altura", 0);
        double peso = intent.getDoubleExtra("peso", 0);
        double imc = intent.getDoubleExtra("imc", 0);
        String categoria = intent.getStringExtra("categoria");

        mostrarDatos(altura, peso, imc, categoria);
    }

    private void mostrarDatos(double altura, double peso, double imc, String categoria) {
        tv_altura_valor.setText(String.format("%.2f m", altura));
        tv_peso_valor.setText(String.format("%.1f kg", peso));
        tv_imc_valor.setText(String.format("%.2f", imc));

        String recomendaciones = obtenerRecomendaciones(categoria, imc);
        tv_recomendaciones.setText(recomendaciones);
    }

    private String obtenerRecomendaciones(String categoria, double imc) {
        String recomendaciones = "";

        switch (categoria) {
            case "Peso bajo":
                recomendaciones = "💪 RECOMENDACIONES PARA PESO BAJO:\n\n" +
                        "🥩 Aumenta tu consumo de proteínas\n" +
                        "🍌 Come frutas y carbohidratos saludables\n" +
                        "🏋️‍♀️ Realiza ejercicios de fuerza\n" +
                        "😴 Descansa adecuadamente\n" +
                        "👨‍⚕️ Consulta con un nutricionista";
                break;

            case "Peso Normal":
                recomendaciones = "✅ ¡FELICIDADES! PESO IDEAL:\n\n" +
                        "🥗 Mantén una dieta balanceada\n" +
                        "🚶‍♀️ Realiza actividad física regular\n" +
                        "💧 Bebe suficiente agua\n" +
                        "😊 Mantén un estilo de vida saludable\n";
                break;

            case "Sobrepeso":
                recomendaciones = "⚠️ RECOMENDACIONES PARA SOBREPESO:\n\n" +
                        "🥙 Reduce las porciones de comida\n" +
                        "🚴‍♀️ Aumenta la actividad física\n" +
                        "🚫 Evita alimentos procesados\n" +
                        "🥬 Come más verduras y fibra\n" +
                        "⏰ Establece horarios de comida";
                break;

            case "Obesidad":
                recomendaciones = "🚨 RECOMENDACIONES IMPORTANTES:\n\n" +
                        "👨‍⚕️ Consulta con un médico urgente\n" +
                        "🍎 Plan alimenticio supervisado\n" +
                        "🏃‍♀️ Ejercicio progresivo y controlado\n" +
                        "📱 Monitoreo constante\n" +
                        "💪 ¡Tú puedes lograr el cambio!";
                break;

            default:
                recomendaciones = "Consulta con un profesional de la salud para obtener recomendaciones personalizadas.";
        }

        return recomendaciones;
    }

    public void volverAlInicio(View view) {
        Intent intent = new Intent(Final.this, Loging.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    public void nuevoCalculo(View view) {
        Intent intent = new Intent(Final.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}