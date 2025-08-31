package com.example.snake.Objects;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

import java.util.Random;
import java.lang.Math;

public class Apple extends Rectangle {
    private Pane container;
    private Vector position;

    public Apple(Pane parent){
        super(20,20);
        this.setFill(Paint.valueOf("0xf00"));

        this.container = parent;

        parent.getChildren().add(this);
    }

    public Vector generatePosition(){
        Random random = new Random();

        int x = random.nextInt((int)container.getPrefWidth()+1);
        int y = random.nextInt((int)container.getPrefHeight()+1);

        double xCoordinate = (double) x/20;
        double yCoordinate = (double) y/20;

        this.position = new Vector(Math.floor(xCoordinate)*20,Math.floor(yCoordinate)*20);

        return this.position;
    }

    public void drawApple(){
        this.setX(position.getLengthX());
        this.setY(position.getLengthY());
    }
}
