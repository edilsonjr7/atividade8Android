package com.example.aula08;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RadioGroup pergunta1;
    private RadioGroup pergunta2;
    private RadioGroup pergunta3;

     Button enviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        pergunta1 = findViewById(R.id.textView);
        pergunta2 = findViewById(R.id.textView2);
        pergunta3 = findViewById(R.id.textView3);
        enviar = findViewById(R.id.button);

        enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int resposta1 = pergunta1.getCheckedRadioButtonId();
                RadioButton respostaPergunta1 = findViewById(idtextView);
                String respostaPergunta1str = respostaPergunta1.getTag().toString();
                if(respostaPergunta1str.equalsIgnoreCase("Russia"));

            }
        });

    }
}