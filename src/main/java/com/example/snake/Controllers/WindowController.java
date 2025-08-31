package com.example.snake.Controllers;

import com.example.snake.Objects.Apple;
import com.example.snake.Objects.Body;
import com.example.snake.Objects.Direction;
import javafx.animation.AnimationTimer;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

import java.util.concurrent.TimeUnit;

public class WindowController {

    @FXML
    private Pane gamePane;
    @FXML
    private Label scoreLabel;

    private Body body;

    private GameAnimation animation;

    private boolean started;

    private GameController controller;

    public void initialize(){
        Apple apple = new Apple(gamePane);
        body = new Body(gamePane, apple);
        controller = new GameController();

        animation = new GameAnimation();
    }

    @FXML
    public void start(){
        if(started){
            animation.stop();
            started = false;
        }
        else{
            Scene scene = gamePane.getScene();

            animation.start();

            scene.setOnKeyPressed(controller);

            started = true;
        }
    }

    private void move(){
        if (controller.isMoveUp())
            body.moveSnake(Direction.UP);
        else if(controller.isMoveDown())
            body.moveSnake(Direction.DOWN);
        else if(controller.isMoveLeft())
            body.moveSnake(Direction.LEFT);
        else if(controller.isMoveRight())
            body.moveSnake(Direction.RIGHT);
    }

    private void updateScore(int score) {
        scoreLabel.setText("Score: " + score);
    }

    private void gameOver() {
        animation.stop();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Game Over!");
        alert.setHeaderText("Score: " + body.getSize());
        alert.setContentText("Game over, you died! Press start to play again!");

        alert.show();

        gamePane.getChildren().clear();
        updateScore(0);

        initialize();
    }

    private class GameAnimation extends AnimationTimer{
        private long lastUpdate = 0;
        @Override
        public void handle(long now) {
            if(now-lastUpdate >= TimeUnit.MILLISECONDS.toNanos(100)){

                updateScore(body.getSize());

                if(!body.gameIsOver()) {
                    move();
                    body.checkIfEatenApple();
                }
                else gameOver();

                lastUpdate = now;
            }
        }
    }

    private class GameController implements EventHandler<KeyEvent>{
        private boolean moveUp;
        private boolean moveDown;
        private boolean moveLeft;
        private boolean moveRight;

        public GameController(){
            moveUp = true;
            moveDown = false;
            moveLeft = false;
            moveRight = false;
        }

        @Override
        public void handle(KeyEvent event) {
            switch (event.getCode()){
                case W -> moveDirection(Direction.UP);
                case S -> moveDirection(Direction.DOWN);
                case A -> moveDirection(Direction.LEFT);
                case D -> moveDirection(Direction.RIGHT);
            }
        }

        public boolean isMoveUp() {
            return moveUp;
        }

        public boolean isMoveDown() {
            return moveDown;
        }

        public boolean isMoveLeft() {
            return moveLeft;
        }

        public boolean isMoveRight() {
            return moveRight;
        }

        private void moveDirection(Direction direction){
            switch (direction){
                case UP:
                    if(body.checkValidMovement(Direction.UP)) {
                        moveUp = true;
                        moveDown = false;
                        moveLeft = false;
                        moveRight = false;
                    }
                    break;
                case DOWN:
                    if (body.checkValidMovement(Direction.DOWN)) {
                        moveUp = false;
                        moveDown = true;
                        moveLeft = false;
                        moveRight = false;
                    }
                    break;
                case LEFT:
                    if(body.checkValidMovement(Direction.LEFT)) {
                        moveUp = false;
                        moveDown = false;
                        moveLeft = true;
                        moveRight = false;
                    }
                    break;
                case RIGHT:
                    if(body.checkValidMovement(Direction.RIGHT)) {
                        moveUp = false;
                        moveDown = false;
                        moveLeft = false;
                        moveRight = true;
                    }
                    break;
            }
        }
    }
}