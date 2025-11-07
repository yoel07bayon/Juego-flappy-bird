package com.noahstudio.flappybird;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public class BitmapBank {

    Bitmap background_game;

    Bitmap [] bird;

    Bitmap tubeTop , tubeBottom;
    Bitmap redTubeTop, redTubeBottom;

    public BitmapBank (Resources resources){

        background_game = BitmapFactory.decodeResource(resources, R.drawable.background_game);
        background_game = scaleImage(background_game);

        bird = new Bitmap [4];
        bird [0] = BitmapFactory.decodeResource(resources, R.drawable.bird_frame1);
        bird [1] = BitmapFactory.decodeResource(resources, R.drawable.bird_frame2);
        bird [2] = BitmapFactory.decodeResource(resources, R.drawable.bird_frame3);
        bird [3] = BitmapFactory.decodeResource(resources, R.drawable.bird_frame4);

        tubeTop = BitmapFactory.decodeResource(resources, R.drawable.tube_top);
        tubeBottom = BitmapFactory.decodeResource(resources, R.drawable.tube_bottom);


        redTubeTop = BitmapFactory.decodeResource(resources,R.drawable.red_tube_top);
        redTubeBottom = BitmapFactory.decodeResource(resources, R.drawable.red_tube_bottom);
    }

    //RETURN RED TUBE-TOP BITMAP
    //REGRESAMOS BITMAP RED TUBE-TOP
    public Bitmap getRedTubeTop(){
        return redTubeTop;
    }

    //RETURN RED TUBE-BOTTOM BITMAP
    //VOLVER TUBO ROJO-INFERIOR BITMAP
    public Bitmap getRedTubeBottom(){
        return redTubeBottom;
    }

    //RETURN TUBE - TOP BITMAP
    //TUBO DE RETORNO - MAPA DE BIT SUPERIOR
    public Bitmap getTubeTop(){
        return tubeTop;
    }

    //RETURN TUBE - BOTTOM BITMAP
    //TUBO DE RETORNO - BITMAP INFERIOR
    public Bitmap getTubeBottom(){
        return tubeBottom;
    }

    //RETURN TUBE - WIDTH
    //TUBO DE RETORNO - ANCHO
    public int getTubeWidth(){
        return tubeTop.getWidth();
    }

    //RETURN TUBE - HEIGHT
    //TUBO DE RETORNO - ALTURA
    public int getTubeHeight (){
        return tubeTop.getHeight();
    }

    //RETURN BIRD BITMAP OF FRAME
    //REGRESAR BIRD BITMAP DEL MARCO
    public Bitmap getBird (int frame){
        return bird [frame];
    }

    public int getBirdWidth(){
        return bird [0].getWidth();
    }

    public int getBirdHeight(){
        return bird [0].getHeight();
    }

    //return background bitmap
    public Bitmap getBackground_game(){
        return background_game;
    }

    //return background width
    public int getBackgroundWidth(){
        return background_game.getWidth();
    }

    //return background height
    public int getBackgroundHeight(){
        return background_game.getHeight();
    }

    public Bitmap scaleImage(Bitmap bitmap){
        float widthHeightRatio = getBackgroundWidth() / getBackgroundHeight();
        //Then call createScaledBitmap() to create a new bitmap , scaled from an existing bitmap, when possible

        //Luego llame a createScaledBitmap () para crear un nuevo mapa de bits, escalado a partir de un mapa de bits
        // existente, cuando sea posible
        int backgroundScaleWidth = (int) widthHeightRatio * AppConstants.SCREEN_HEIGHT;
        return Bitmap.createScaledBitmap(bitmap, backgroundScaleWidth,AppConstants.SCREEN_HEIGHT,false);

    }
}
