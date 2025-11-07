package com.noahstudio.flappybird;

public class Bird {

    private int birdX, birdY, currentFrame, velocity;
    public static int maxFrame;

    public Bird (){

        birdX = AppConstants.SCREEN_WIDTH/2 - AppConstants.getBitmapBank().getBirdWidth()/2;
        birdY = AppConstants.SCREEN_HEIGHT/2 - AppConstants.getBitmapBank().getBirdHeight()/2;
        currentFrame = 0;
        maxFrame = 3;
        velocity = 0;
    }

    //GETTER METHOD FOR VELOCITY
    //OBTENER MÉTODO PARA LA VELOCIDAD
    public int getVelocity(){
        return velocity;
    }

    //SETTER METHOD FOR VELOCITY
    //MÉTODO SETTER PARA LA VELOCIDAD
    public void setVelocity(int velocity){
        this.velocity = velocity;
    }

    //GETTER METHOD FOR CURRENT FRAME
    //OBTENER MÉTODO PARA EL MARCO ACTUAL
    public int getCurrentFrame(){
        return currentFrame;
    }

    //SETTER METHOD FOR CURRENT FRAME
    //ESTABLECER MÉTODO PARA EL MARCO ACTUAL
    public void setCurrentFrame(int currentFrame){
        this.currentFrame = currentFrame;
    }

    //GET METHOD FOR GETTING X - COORDINATE OF THE BIRD
    //METHOD FOR GETTING X - COORDINATE OF THE BIRD
    public int getX (){
        return birdX;
    }

    //GET METHOD FOR GETTING Y - COORDINATE OF THE BIRD
    //METHOD FOR GETTING Y - COORDINATE OF THE BIRD
    public int getY(){
        return birdY;
    }

    //SET METHOD FOR SETTING THE X- COORDINATE
    //ESTABLECER EL MÉTODO PARA ESTABLECER LA COORDENADA X
    public void setX(int birdX){
        this.birdX = birdX;
    }

    //SET METHOD FOR SETTING THE Y- COORDINATE
    //ESTABLECER EL MÉTODO PARA ESTABLECER LA COORDENADA Y
    public void setY(int birdY){
        this.birdY = birdY;
    }
}
