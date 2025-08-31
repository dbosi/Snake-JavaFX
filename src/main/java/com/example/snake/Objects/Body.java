package com.example.snake.Objects;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;

import java.util.ArrayList;

public class Body {
    private Pane container;
    private ArrayList<BodyPart> body;
    private Apple apple;
    private Vector lastDirection;

    private boolean gameOver;

    public Body(Pane parent,Apple apple){
        this.gameOver = false;

        this.container = parent;

        this.body = new ArrayList<>();
        this.apple = apple;

        BodyPart part = new BodyPart(container.getPrefWidth()/2,container.getPrefHeight()/2);
        part.setFill(Paint.valueOf("0x000"));

        this.body.add(part);

        addBodyPart(body.get(0));

        drawNewApple();
    }

    public void addPart(){
        int length = this.body.size();

        this.body.add(new BodyPart(lastDirection.getLengthX(),lastDirection.getLengthY()));

        addBodyPart(this.body.get(length));
    }

    public void checkIfEatenApple(){
        if (body.get(0).getX()==apple.getX() && body.get(0).getY()==apple.getY()){
            addPart();
            drawNewApple();
        }
    }

    private void drawNewApple(){
        Vector applePosition;

        boolean invalidPosition = true;

        while (invalidPosition){
            applePosition = apple.generatePosition();
            invalidPosition = false;

            for (BodyPart part:body) {
                if((part.getX()==applePosition.getLengthX() && part.getY()==applePosition.getLengthY()) ||
                        (applePosition.getLengthX()>container.getPrefWidth() && applePosition.getLengthY()>container.getPrefHeight()))
                    invalidPosition = true;
            }
        }

        apple.drawApple();
    }

    public boolean checkValidMovement(Direction direction){
        boolean valid = true;

        if(body.size()>1) {
            switch (direction) {
                case UP:
                    if (body.get(0).getY() - BodyPart.HEIGHT == body.get(1).getY())
                        valid = false;
                    break;
                case DOWN:
                    if(body.get(0).getY() + BodyPart.HEIGHT == body.get(1).getY())
                        valid = false;
                    break;
                case LEFT:
                    if(body.get(0).getX() - BodyPart.WIDTH == body.get(1).getX())
                        valid = false;
                    break;
                case RIGHT:
                    if(body.get(0).getX() + BodyPart.WIDTH == body.get(1).getX())
                        valid = false;
                    break;
            }
        }
        else
            return true;

        return valid;
    }

    public void moveSnake(Direction direction){
        double lastX = -1;
        double lastY = -1;

        for (BodyPart part: body) {
            if (lastX!=-1 && lastY!=-1){
                if(part.getY()-BodyPart.HEIGHT == lastY)
                    direction = Direction.UP;
                else if(part.getY()+BodyPart.HEIGHT == lastY)
                    direction = Direction.DOWN;
                else if(part.getX()-BodyPart.WIDTH == lastX)
                    direction = Direction.LEFT;
                else if(part.getX()+BodyPart.WIDTH == lastX)
                    direction = Direction.RIGHT;
            }

            lastX = part.getX();
            lastY = part.getY();

            part.move(direction);
        }

        lastDirection = new Vector(lastX,lastY);

        checkWallCollision();
        checkTailCollision();
    }

    public void checkWallCollision(){
        if (0>body.get(0).getX()){
            gameOver = true;
            container.getChildren().remove(body.get(0));
        }
        else if(container.getPrefWidth()<body.get(0).getX()){
            gameOver = true;
            container.getChildren().remove(body.get(0));
        }
        else if(0>body.get(0).getY()){
            gameOver = true;
            container.getChildren().remove(body.get(0));
        }
        else if(container.getPrefHeight()<body.get(0).getY()){
            gameOver = true;
            container.getChildren().remove(body.get(0));
        }
    }

    public void checkTailCollision(){
        BodyPart head = body.get(0);

        for (BodyPart part:body.subList(1,body.size())) {
            if(head.getX()==part.getX() && head.getY()==part.getY()){
                gameOver = true;
                container.getChildren().remove(head);
            }
        }
    }

    public boolean gameIsOver() {
        return gameOver;
    }

    private void addBodyPart(BodyPart bodyPart){
        this.container.getChildren().add(bodyPart);
    }

    public int getSize() {
        return body.size();
    }
}
