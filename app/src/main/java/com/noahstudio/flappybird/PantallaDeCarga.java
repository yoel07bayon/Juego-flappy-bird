package com.noahstudio.flappybird;

import android.os.Bundle;
import android.os.Handler;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class PantallaDeCarga extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_de_carga);

        //TIEMPO DE SEGUNDOS, 2 SEGUNDOS Y MEDIO
        final int DURACION_CARGA = 2500;

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                //EJECUTAR PASADO EL TIEMPO
                Intent intent = new Intent(PantallaDeCarga.this, MainActivity.class);
                startActivity(intent);
                //NOS DIRIGE AL MAINACTIVITY
            }
        }, DURACION_CARGA);
    }

}