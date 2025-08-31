package com.example.snake.Objects;

public class Vector {
    private double xCoordinate;
    private double yCoordinate;

    public Vector(double x, double y){
        this.xCoordinate = x;
        this.yCoordinate = y;
    }

    public double getLengthX(){
        return this.xCoordinate;
    }

    public double getLengthY(){
        return this.yCoordinate;
    }
}
