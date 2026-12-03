package com.example.comparacaoactivities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        TextView tvSaudacaoThird = findViewById(R.id.tvSaudacaoThird);
        EditText etCor = findViewById(R.id.etCor);
        Button btnDevolverCor = findViewById(R.id.btnDevolverCor);

        Intent intent = getIntent();
        String nome = (intent != null) ? intent.getStringExtra("NOME") : null;
        if (nome == null || nome.trim().isEmpty()) {
            nome = "Visitante";
        }
        tvSaudacaoThird.setText("Olá, " + nome + "!");

        btnDevolverCor.setOnClickListener(v -> {
            String cor = etCor.getText().toString().trim();

            Intent resultadoIntent = new Intent();
            resultadoIntent.putExtra("COR_FAVORITA", cor);
            setResult(RESULT_OK, resultadoIntent);
            finish();
        });
    }
}