package com.noahstudio.flappybird;

import java.util.Random;

public class Tube {

    //TUBE X = TUBE X - COORDINATE, TOPTUBEOFFSET Y = TOP TUBE BOTTOM EDGE COORDINATE
    //TUBO X = TUBO X - COORDANADA, TOPTUBEOFFSET Y = COORDINADA DEL BORDE INFERIOR DEL TUBO SUPERIOR

    private int tubeX, topTubeOffsetY;
    private Random random;
    private int tubeColor;

    public Tube (int tubeX , int topTubeOffsetY){

        this.tubeX = tubeX;
        this.topTubeOffsetY = topTubeOffsetY;
        random = new Random();

    }

    public void setTubeColor(){
        tubeColor = random.nextInt(2);
    }

    public int getTubeColor(){
        return tubeColor;
    }

    public int getTopTubeOffsetY (){
        return topTubeOffsetY;
    }

    public int getTubeX (){
        return tubeX;
    }

    public int getTopTubeY(){
        return topTubeOffsetY - AppConstants.getBitmapBank().getTubeHeight();
    }

    public int getBottomTubeY(){
        return topTubeOffsetY + AppConstants.gapBetweenTopAndBottomTubes;
    }

    public void setTubeX (int tubeX){
        this.tubeX = tubeX;
    }

    public void setTopTubeOffsetY(int topTubeOffsetY){
        this.topTubeOffsetY = topTubeOffsetY;
    }
}
