package com.example.sharedpreferencessaldo;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etMovimiento, etSaldo;
    private Button btnConfirmar;

    private SharedPreferences sharedPreferences;
    private float ultimoMovimiento, saldo;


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

        ultimoMovimiento = sharedPreferences.getFloat("saldo", 0);
        saldo = sharedPreferences.getFloat("saldo", 100);

        etSaldo.setText(String.valueOf(saldo));


        btnConfirmar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!etMovimiento.getText().toString().isEmpty()) {
                    float movimiento = Float.parseFloat(etMovimiento.getText().toString());
                    saldo += movimiento;
                    ultimoMovimiento = movimiento;

                    etSaldo.setText(String.valueOf(saldo));
                    etMovimiento.setText("");

                    //guardado
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putFloat("saldo", saldo);
                    editor.putFloat("ultimomovimiento", ultimoMovimiento);
                    editor.apply();
                    Toast.makeText(getApplicationContext(), "Saldo actualizado", Toast.LENGTH_LONG).show();
                }else {
                    new AlertDialog.Builder(MainActivity.this)
                            .setIcon(R.drawable.ic_launcher_foreground)
                            .setTitle("Error de transacción")
                            .setMessage("Debe introducir un movimineto")
                            .setPositiveButton("Ok", null)
                            .show();
                }

            }
        });


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        //return super.onCreateOptionsMenu(menu);
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu_aplicacion, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        //return super.onOptionsItemSelected(item);
        if (item.getItemId()== R.id.itemUltimoMovimiento) {
            AlertDialog dialog = new AlertDialog.Builder(MainActivity.this)
                    .setIcon(R.drawable.ic_launcher_foreground)
                    .setTitle("Ultimo movimiento")
                    .setMessage("Su ultimo movimiento ha sido: " + ultimoMovimiento + " €")
                    .setPositiveButton("Ok", null)

                    .show();
        }
        return true;
    }
}
