package com.noahstudio.flappybird;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView playBtn;
    Button AcercaDeMenu;
    Button SalirMenu;

    Dialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Interceptar el botón "Atrás" correctamente (bloqueado)
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // No hacer nada al presionar "Atrás"
            }
        });

        AppConstants.initialization(this.getApplicationContext());

        playBtn = findViewById(R.id.playBtn);
        AcercaDeMenu = findViewById(R.id.AcercaDeMenu);
        SalirMenu = findViewById(R.id.SalirMenu);

        dialog = new Dialog(MainActivity.this);

        playBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(MainActivity.this, "Play!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, GameActivity.class);
                startActivity(intent);
            }
        });

        AcercaDeMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AcercaDe();
            }
        });

        SalirMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //SALIR DEL JUEGO
                finishAffinity();
            }
        });
    }

    /*MOSTRAR CUADRO DE DIÁLOGO*/
    private void AcercaDe() {

        Button Cerrar;

        dialog.setContentView(R.layout.acerca_de);

        Cerrar = dialog.findViewById(R.id.Cerrar);

        Cerrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.setCanceledOnTouchOutside(false);

    }

    //@Override
    //public void onBackPressed() {
        //DEJAMOS VACIO PARA NO RETROCEDER
    //}
}