package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText peso, altura;
    Button calcular;
    TextView resultado, classificacao;
    ImageView imagem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        peso = findViewById(R.id.editPeso);
        altura = findViewById(R.id.editAltura);
        calcular = findViewById(R.id.btnCalcular);
        resultado = findViewById(R.id.textResultado);
        classificacao = findViewById(R.id.textClassificacao);
        imagem = findViewById(R.id.imagem);

        calcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String pTexto = peso.getText().toString();
                String aTexto = altura.getText().toString();

                if (pTexto.isEmpty() || aTexto.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                double p = Double.parseDouble(pTexto);
                double a = Double.parseDouble(aTexto);

                double imc = p / (a * a);

                resultado.setText("IMC: " + String.format("%.2f", imc));

                if (imc < 18.5) {
                    classificacao.setText("Abaixo do peso");
                    imagem.setImageResource(R.drawable.normal);

                } else if (imc < 25) {
                    classificacao.setText("Peso normal");
                    imagem.setImageResource(R.drawable.normal);

                } else if (imc < 30) {
                    classificacao.setText("Sobrepeso");
                    imagem.setImageResource(R.drawable.sobrepeso);

                } else if (imc < 35) {
                    classificacao.setText("Obesidade grau 1");
                    imagem.setImageResource(R.drawable.obesidade1);

                } else if (imc < 40) {
                    classificacao.setText("Obesidade grau 2");
                    imagem.setImageResource(R.drawable.obesidade2);

                } else {
                    classificacao.setText("Obesidade grau 3");
                    imagem.setImageResource(R.drawable.obesidade3);
                }
            }
        });
    }
}