package com.noahstudio.flappybird;

public class BackgroundImage {

    private int backgroundImageX, backgroundImageY, getBackgroundVelocity;

    public BackgroundImage(){

        backgroundImageX = 0;
        backgroundImageY = 0;
        getBackgroundVelocity = 3;

    }

    //EN: method for getting the x-coordinate
    //ES: método para obtener la coordenada x
    public int getX (){
        return backgroundImageX;
    }

    //EN: method for getting the y-coordinate
    //ES: método para obtener la coordenada y
    public int getY(){
        return backgroundImageY;
    }

    //EN: METHOD FOR SETTING THE X - COORDINATE
    //ES: MÉTODO PARA CONFIGURAR LA COORDENADA X
    public void setX (int backgroundImageX){
        this.backgroundImageX = backgroundImageX;
    }

    //EN: METHOD FOR SETTING THE Y - COORDINATE
    //ES: MÉTODO PARA CONFIGURAR LA COORDENADA Y
    public void setY (int backgroundImageY){
        this.backgroundImageY = backgroundImageY;
    }

    //EN: METHOD FOR GETTING THE VELOCITY
    //ES: MÉTODO PARA OBTENER LA VELOCIDAD
    public int getVelocity(){
        return getBackgroundVelocity;
    }
}
