package com.example.comparacaoactivities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvSaudacaoSecond = findViewById(R.id.tvSaudacaoSecond);
        EditText etCidade = findViewById(R.id.etCidade);
        Button btnDevolverCidade = findViewById(R.id.btnDevolverCidade);

        Intent intent = getIntent();
        String nome = (intent != null) ? intent.getStringExtra("NOME") : null;
        if (nome == null || nome.trim().isEmpty()) {
            nome = "Visitante";
        }
        tvSaudacaoSecond.setText("Olá, " + nome + "!");

        btnDevolverCidade.setOnClickListener(v -> {
            String cidade = etCidade.getText().toString().trim();

            Intent voltarHomeIntent = new Intent(SecondActivity.this, MainActivity.class);
            voltarHomeIntent.putExtra("CIDADE", cidade);
            startActivity(voltarHomeIntent);
        });
    }
}