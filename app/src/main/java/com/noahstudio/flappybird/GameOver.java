package com.noahstudio.flappybird;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GameOver extends AppCompatActivity {

    ImageView JugarOtraVez;
    TextView Puntaje, MejorPuntaje;
    Button Btn_Salir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        this.getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        setContentView(R.layout.activity_game_over);

        // Interceptar el botón "Atrás" correctamente
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // No hacer nada al presionar "Atrás"
            }
        });

        JugarOtraVez = findViewById(R.id.JugarOtraVez);
        Puntaje = findViewById(R.id.Puntaje);
        MejorPuntaje = findViewById(R.id.MejorPuntaje);
        Btn_Salir = findViewById(R.id.Btn_Salir);

        int puntaje = getIntent().getExtras().getInt("Puntaje");
        SharedPreferences sharedPreferences = getSharedPreferences("Preference", 0);
        int puntajeSP = sharedPreferences.getInt("puntajeSP", 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (puntaje > puntajeSP){
            puntajeSP = puntaje;
            editor.putInt("puntajeSP", puntajeSP);
            editor.commit();
        }

        Puntaje.setText(""+ puntaje);
        MejorPuntaje.setText(""+ puntajeSP);

        JugarOtraVez.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GameOver.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        Btn_Salir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //SALIR COMPLETAMENTE DEL JUEGO
                finishAffinity();
            }
        });

    }
}