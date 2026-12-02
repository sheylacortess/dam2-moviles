package com.example.sharedpreferencessaldo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etMovimiento, etSaldo;
    private Button btnConfirmar;

    private SharedPreferences sharedPreferences;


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

        etMovimiento = (EditText) findViewById(R.id.etMovimiento);
        etSaldo = (EditText) findViewById(R.id.etSaldo);
        btnConfirmar = (Button) findViewById(R.id.btnConfirmar);

        sharedPreferences = this.getSharedPreferences("datos", Context.MODE_PRIVATE);

        float movimiento = sharedPreferences.getFloat("saldo", 0);
        float saldo = sharedPreferences.getFloat("saldo", 100);


        btnConfirmar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                
            }
        });


    }
}
