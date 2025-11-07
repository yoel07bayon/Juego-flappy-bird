package com.noahstudio.flappybird;

import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.Log;
import android.view.SurfaceHolder;

public class GameThread extends Thread {

    SurfaceHolder surfaceHolder;
    //EN: Surfaceholder object reference
    //ES: Referencia al objeto Surfaceholder

    boolean isRunning;
    //EN: Flag to detect whether the thread is running or not
    //ES: Marca para detectar si el hilo se está ejecutando o no

    long startTime, loopTime;
    //EN: Loop start time and loop duration
    //ES: Hora de inicio del bucle y duración del bucle

    long DELAY = 33;
    //EN: Delay in milliseconds between screen refreshes
    //ES: Retraso en milisegundos entre actualizaciones de pantalla

    public GameThread (SurfaceHolder surfaceHolder){
        this.surfaceHolder = surfaceHolder;
        isRunning = true;

    }

    @Override
    public void run() {
        //EN: looping until the boolean is false
        //ES: bucle hasta que el booleano sea falso
        while (isRunning){
            startTime = SystemClock.uptimeMillis();
            //EN: LOCKING THE CANVAS
            //ES: BLOQUEO DEL LIENZO
            Canvas canvas = surfaceHolder.lockCanvas(null);
            if (canvas != null){
                synchronized (surfaceHolder){
                    AppConstants.getGameEngine().updateAndDrawableBackgroundImage(canvas);
                    AppConstants.getGameEngine().updateAndDrawBird(canvas);
                    AppConstants.getGameEngine().updateAndDrawTubes(canvas);
                    //EN: UNLOCKING THE CANVAS
                    //ES: DESBLOQUEO DEL LIENZO
                    surfaceHolder.unlockCanvasAndPost(canvas);
                }
            }
            //EN: LOOP TIME
            //ES: TIEMPO DE BUCLE
            loopTime = SystemClock.uptimeMillis() - startTime;
            //EN: PAUSING HERE TO MAKE SURE VE UPDATE TH RIGHT AMOUNT PER SECOND
            //ES: HACER UNA PAUSA AQUÍ PARA ASEGURARSE DE ACTUALIZAR LA CANTIDAD CORRECTA POR SEGUNDO
            if (loopTime < DELAY){
                try{
                    Thread.sleep(DELAY - loopTime);
                }catch (InterruptedException e){
                    Log.e("Interrumped", "Interrumped while sleeping");
                }
            }
        }
    }

    //RETURN WHETHER THE THREAD IS RUNNING
    //REGRESAR SI EL HILO ESTÁ CORRIENDO
    public boolean isRunning(){
        return isRunning;
    }

    //SETS THE THREAD STATE, FALSE = STOPPED, TRUE = RUNNING
    //CONFIGURA EL ESTADO DEL HILO, FALSO = DETENIDO, VERDADERO = EN EJECUCIÓN
    public void setRunning(boolean state){
        isRunning = state;
    }
}
