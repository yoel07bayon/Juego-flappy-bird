package com.noahstudio.flappybird;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

public class AppConstants {

    static BitmapBank bitmapBank;
    //BITMAP OBJECT REFERENCE
    //REFERENCIA DE OBJETOS BITMAP

    static int SCREEN_WIDTH , SCREEN_HEIGHT;
    static int gravity;
    static int VELOCITY_WHEN_JUMPED;
    static int gapBetweenTopAndBottomTubes;

    static int numberOfTubes;
    static int tubeVelocity;
    static int minTubeOffsetY;
    static int maxTubeOffsetY;
    static int distanceBetweenTubes;

    static GameEngine gameEngine;
    //GAMEENGINE OBJECT REFERENCE
    //REFERENCIA DE OBJETOS DE GAMEENGINE

    static SoundBank soundBank;

    static Context gameActivityContext;

    public static void initialization (Context context){
        setScreenSize(context);
        bitmapBank = new BitmapBank(context.getResources());
        setGameConstants();
        gameEngine = new GameEngine();
        soundBank = new SoundBank(context);
    }

    public static SoundBank getSoundBank(){
        return  soundBank;
    }

    public static void setGameConstants(){
        AppConstants.gravity = 3;
        AppConstants.VELOCITY_WHEN_JUMPED = -40;
        gapBetweenTopAndBottomTubes = 600;

        AppConstants.numberOfTubes = 2;
        AppConstants.tubeVelocity = 12;
        AppConstants.minTubeOffsetY = (int) (AppConstants.gapBetweenTopAndBottomTubes / 2.0);
        AppConstants.maxTubeOffsetY = AppConstants.SCREEN_HEIGHT - AppConstants.minTubeOffsetY -
                AppConstants.gapBetweenTopAndBottomTubes;

        AppConstants.distanceBetweenTubes = AppConstants.SCREEN_HEIGHT * 3/4;
    }


    //RETURN BITMAPRANK INSTANCE
    //DEVOLVER INSTANCIA DE BITMAPRANK
    public static BitmapBank getBitmapBank(){
        return bitmapBank;
    }

    //RETURN GAGEENGINE INSTANCE
    //RETURN GAMEENGINE INSTANCE
    public static GameEngine getGameEngine(){
        return gameEngine;
    }

    private static void setScreenSize (Context context){
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        Display display = wm.getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        int width = metrics.widthPixels;
        int height = metrics.heightPixels;

        AppConstants.SCREEN_WIDTH = width;
        AppConstants.SCREEN_HEIGHT = height;

    }
}
