package com.example.comparacaoactivities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNome;
    private TextView tvRespostaSecond;
    private TextView tvRespostaThird;

    private final ActivityResultLauncher<Intent> thirdActivityLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            String cor = result.getData().getStringExtra("COR_FAVORITA");
                            if (cor != null && !cor.trim().isEmpty()) {
                                tvRespostaThird.setText("Cor favorita (Third): " + cor);
                            } else {
                                tvRespostaThird.setText("Cor favorita (Third): Nenhuma cor informada");
                            }
                        } else if (result.getResultCode() == RESULT_CANCELED) {
                            tvRespostaThird.setText("Nenhuma cor escolhida");
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNome = findViewById(R.id.etNome);
        Button btnAbrirSecond = findViewById(R.id.btnAbrirSecond);
        Button btnAbrirThird = findViewById(R.id.btnAbrirThird);
        tvRespostaSecond = findViewById(R.id.tvRespostaSecond);
        tvRespostaThird = findViewById(R.id.tvRespostaThird);

        Intent intentRecebida = getIntent();
        if (intentRecebida != null && intentRecebida.hasExtra("CIDADE")) {
            String cidade = intentRecebida.getStringExtra("CIDADE");
            if (cidade != null && !cidade.trim().isEmpty()) {
                tvRespostaSecond.setText("Cidade (Second): " + cidade);
            } else {
                tvRespostaSecond.setText("Cidade (Second): Nenhuma cidade informada");
            }
        }

        btnAbrirSecond.setOnClickListener(v -> {
            String nome = etNome.getText().toString().trim();
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("NOME", nome);
            startActivity(intent);
        });

        btnAbrirThird.setOnClickListener(v -> {
            String nome = etNome.getText().toString().trim();
            Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
            intent.putExtra("NOME", nome);
            thirdActivityLauncher.launch(intent);
        });
    }
}