package com.example.snake.Objects;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class BodyPart extends Rectangle {

    private Vector velocity;

    public static final double WIDTH = 20;
    public static final double HEIGHT = 20;

    public BodyPart(double xPos, double yPos){
        super(xPos,yPos,BodyPart.WIDTH,BodyPart.HEIGHT);
        this.setFill(Paint.valueOf("0x333"));

        this.velocity = new Vector(BodyPart.WIDTH,BodyPart.HEIGHT);
    }

    public void move(Direction direction){
        if (this.velocity != null){
            switch (direction){
                case UP -> this.setY(this.getY()-velocity.getLengthY());
                case DOWN -> this.setY(this.getY()+velocity.getLengthY());
                case LEFT -> this.setX(this.getX()-velocity.getLengthX());
                case RIGHT -> this.setX(this.getX()+velocity.getLengthX());
            }
        }
    }
}
