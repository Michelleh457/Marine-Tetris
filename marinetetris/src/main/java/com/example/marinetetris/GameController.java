package com.example.marinetetris;

import com.example.marinetetris.model.*;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class GameController {
    @FXML
    private Label scoreLabel;
    @FXML
    private Label levelLabel;
    @FXML
    private Label linesLabel;
    @FXML
    private Button startButton;


    @FXML //StackPane that contains the Controls Visual
    private StackPane controlsStackPane;
    @FXML //StackPane that contains the HowToPlay Visual
    private StackPane howToPlayStackPane;
    @FXML
    private StackPane pauseStackPlane;
    @FXML
    private StackPane gameOverStackPane;

    //private HashMap<Block,Button> blockButtons = new HashMap<>();

    @FXML //Displays the Controls visual when the user clicks on the Controls Button
    protected void handleControlsClick() {
        if (!gamestarted){controlsStackPane.setVisible(true);}
    }

    @FXML //Hides the Controls visual when the user presses the back button
    protected void handleControlsBackClick() {
        controlsStackPane.setVisible(false);
    }

    @FXML //Displays the HowToPlay visual when the user clicks on the HowToPlay Button
    protected void handleHowToPlayClick() {
        howToPlayStackPane.setVisible(true);
    }

    @FXML //Hides the HowToPlay visual when the user clicks the Back button
    protected void handleHowToPlayBackClick() {
        howToPlayStackPane.setVisible(false);
    }

    @FXML
    private StackPane gridStackPane;
    private Grid gameGrid;

    @FXML
    private GridPane previewTetromino;
    private PreviewTetromino previewMino;
    private Tetromino activeTetromino;
    private Tetromino nextTetromino;

    private Timeline timeline;
    private boolean minoLanded;
    private boolean gamestarted= false;
    private boolean paused = false;
    private int level = 1;

    //Maybe not needed
    private final int FPS = 60;
    private int autoDropCounter = 0;
    private int lineNumber;
    private int totalScore;

    private int hardDropScore;
    private boolean didSoftDrop;
    private boolean didHardDrop;



    //scoring system

    // gameGrid.clearLine() returns the number of lines cleared (1 to 4!)
    //
    //1 line: 100 x levelNumber
    //2 line: 300 x levelNumber
    //3 line: 500 x levelNumber
    //Tetris (4 line): 800 x levelNumber
    //maybe include combo? 50 x combo count x level
    //Soft drop: 1 x cell
    //Hard drop: 2 x cell


    //two grids? one that updates w the falling tetromino and another w all tetrominoes?
    //clear lines only apply to the grid with all tetrominoes


    //stacking works fine until a duplicate tetromino shows up


    //Handles play button on the first start screen
    //Gameloop starts on play button press
    @FXML
    protected void handlePlayButton() {
        controlsStackPane.setVisible(false);
        pauseStackPlane.setVisible(false);
        gameOverStackPane.setVisible(false);
        howToPlayStackPane.setVisible(false);

        //initialize score / level / lines
        startButton.setDisable(true);
        gamestarted = true;
        paused = false;
        lineNumber = 0;
        totalScore = 0;
        //---------- PREVIEW GRID ---------------
        previewMino = new PreviewTetromino(); //Create preview grid

        //Clear the preview GridPane and spawn the tetromino in the preview panel
        previewTetromino.getChildren().clear();
        previewTetromino.add(previewMino, 0, 0);

        //---------- GAME GRID -------------

        gameGrid = new Grid();
        gridStackPane.setVisible(true); //Display the empty game grid
        gridStackPane.getChildren().add(gameGrid);

        //Generate the next tetromino
        nextTetromino = getRandomTetromino();

        //make first tetromino

        activeTetromino = getRandomTetromino();

        //for testing the rotate
       // activeTetromino = new Tetromino(Form.s);

        // code for setting the preview tetromino to next:
        //activeTetromino = new Tetromino(nextTetromino.getForm());

        previewMino.showNextTetromino(nextTetromino);
        //gameGrid.showTetromino(activeTetromino);

        //Spawn the first tetromino on the grid
        setCurrentMinoCoor();
        gameGrid.drawTetromino(activeTetromino);

        updateLevel();
        updateLines();
        updateScore();


        //Creating the game loop
        //Reference: activeTetromino should move down one row every 700ms
        timeline = new Timeline(
                new javafx.animation.KeyFrame(Duration.millis(700-(level*5)), e -> {
                    autoDropTetromino();
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        //switch case for game loop interval depending on level

    }

    //Method to generate a random tetromino
    private Tetromino getRandomTetromino() {
        Random random = new Random();
        Form[] forms = Form.values();
        int randomIndex = random.nextInt(forms.length);
        Form chosenMino = forms[randomIndex];
        return new Tetromino(chosenMino);
    }

    //Method to check whether the tetromino has hit the bottom of the grid or collides with another tetromino settled at the bottom
    private boolean minoHitBottom() {
        for (Block block: activeTetromino.getAllBlocks()) {
            int row = block.getY() + 1;    //Check the upcoming y-coordinate

            int col = block.getX();    //Check the x-coordinate

            //Scenario One - Tetromino hits bottom of the grid
            if (row >= 20) {
                return true;
            }

            //Scenario Two - Tetromino hits other settled tetrominoes
            if (row >= 0 && gameGrid.isCellOccupied(row, col)) {
                return true;
            }
        }
        return false;
    }



    private boolean minoHitLeft() {
        for (Block block : activeTetromino.getAllBlocks()) {
            int row = block.getY();
            int col = block.getX()-1 ;    //Check the x to the left
            if (col < 0) {
                //Boolean flag becomes true once mino hits first col (index = 0)
                return true;
            }

            //Scenario Two - Tetromino hits other settled tetrominoes
            if (row >= 0 && gameGrid.isCellOccupied(row, col)) {
                return true;
            }
        }
        return false;

    }

    private boolean minoHitRight() {
        for (Block block : activeTetromino.getAllBlocks()) {
            int row = block.getY();

            int col = block.getX()+1;    //Check the upcoming x-coordinate
            if (col > 9) {
                //Boolean flag becomes true once mino hits last col (index = 9)
                return true;
            }
            if (row >= 0 && gameGrid.isCellOccupied(row, col)) {
                return true;
            }
        }
        return false;

    }


    //set the active tetromino's coordinates to the top of the grid
    protected void setCurrentMinoCoor() {
        for (Block block : activeTetromino.getAllBlocks()) {
            block.setY(block.getY() + activeTetromino.getRow());
            block.setX(block.getX() + activeTetromino.getCol());
        }
    }

    private void spawnNextTetromino() {
        //Make tetromino from preview panel the active tetromino
        activeTetromino = new Tetromino(nextTetromino.getForm());

        //Get new tetromino for preview panel and show it
        nextTetromino = getRandomTetromino();
        previewMino.showNextTetromino(nextTetromino);
//



        //adjust coordinates to the grid
        setCurrentMinoCoor();
        gameGrid.drawTetromino(activeTetromino);

        minoLanded = false;
    }




    protected void autoDropTetromino() {
        //If tetromino hits the bottom, then lock the tetromino
        if (minoHitBottom()) {

            gameGrid.updateBoard(activeTetromino);
            updateLines();
            updateLevel();
            updateScore();
            //if u want to confirm linenumber is updating correctly:
            System.out.println("Lines: " + lineNumber);

            if (activeTetromino.getA().getY()==0){
                gameEnd();

            }
            else{spawnNextTetromino();}

        } else {
            //Drop normally if there's no collision
            activeTetromino.moveDown();
        }
        gameGrid.drawTetromino(activeTetromino);
    }
    protected void updateLines(){
        int linesCleared = gameGrid.clearLine();
        lineNumber = lineNumber + linesCleared;
        System.out.println("numlines" + linesCleared);
        switch (linesCleared){
            case 1:
                totalScore = totalScore + 100 * level;
                break;
            case 2:
                totalScore = totalScore + 300 * level;
                break;
            case 3:
                totalScore = totalScore + 500 * level;
                break;
            case 4:
                totalScore = totalScore + 800 * level;
                break;
        }
        linesLabel.setText(Integer.toString(lineNumber));
    }

    protected void updateLevel() {
        level = lineNumber / 2;
        levelLabel.setText(Integer.toString(level));
    }

    protected void updateScore(){

        scoreLabel.setText(Integer.toString(totalScore));

    }

    private void gameEnd(){
        System.out.println("game end");
        timeline.pause();
        gameOverStackPane.setVisible(true);
    }

    //handles player input
    @FXML
    protected void onKeyPressed(KeyEvent event) {

        System.out.println(String.format("key pressed: [ %s ]",event.getCode()));

        KeyCode keyCode = event.getCode();
        switch (keyCode) {
            case SPACE:
                break;
            case A:
                moveLeft();
                break;
            case D:
                moveRight();
                break;
            case S:
                softDrop();
                break;
            case F:
                hardDrop();
                break;
            case W:
                rotate();
                break;
            case P:
                if(gamestarted && !paused) {
                    pause();
                }
                break;

            case Q:
                if(paused) {
                    homeButton();
                }
                break;


            case K:
                if(paused){
                    continueButton();
                }
                break;
        }

    }

    @FXML
    protected void pause() {
        timeline.pause();
        System.out.println("pause");
        pauseStackPlane.setVisible(true);
        paused = true;

    }
    @FXML void restart(){
        gameGrid.getChildren().clear();
        handlePlayButton();


    }
    @FXML void homeButton(){
        System.out.println("home");
        gameGrid.getChildren().clear();
        previewTetromino.getChildren().clear();
        timeline = new Timeline(
                new javafx.animation.KeyFrame(Duration.millis(700-(level*5)), e -> {
                    autoDropTetromino();
                })
        );
        startButton.setDisable(false);
        gridStackPane.setVisible(false);
        pauseStackPlane.setVisible(false);
        gameOverStackPane.setVisible(false);
        paused = false;
        gamestarted = false;

    }
    @FXML
    protected void continueButton(){
        System.out.println("continue");
        timeline.play();
        pauseStackPlane.setVisible(false);
        paused = false;
    }

    //move tetromino right one block
    protected void moveRight() {
        //lock at bottom
        if (minoLanded) {
            return;
        }

        if (minoHitBottom()) {
            minoLanded = true;
            return; //Prevent the tetromino from dropping any further
        }


        //If the tetromino isn't at the side, let movement
        if (!minoHitRight()) {
            activeTetromino.moveRight();

            gameGrid.drawTetromino(activeTetromino);

        }


    }

    //move tetromino left one block
    protected void moveLeft() {
        //stop tetromino from hitting sides
        //If the tetromino isn't at the side, update block coordiantes and grid
        if (!minoHitLeft()) {
            activeTetromino.moveLeft();

            gameGrid.drawTetromino(activeTetromino);
        }


    }

    //move tetromino down one block
    protected void softDrop() {
        //Check if tetromino hit the bottom
        if (minoHitBottom()) {
            gameGrid.updateBoard(activeTetromino);
        }else{
            activeTetromino.moveDown();
        }

        gameGrid.drawTetromino(activeTetromino);


    }


    //move tetromino to the bottom
    protected void hardDrop() {
        int numCells = 0;

        if (minoHitBottom()) {

            gameGrid.updateBoard(activeTetromino);
        } else {
            do {
                activeTetromino.moveDown();
                numCells++; //increment for every cell moved down
            } while (!minoHitBottom());
        }

        System.out.println("Number cells: " + numCells);

        totalScore = totalScore + 2*numCells;

        gameGrid.drawTetromino(activeTetromino);




        //to do tbh


    }

    protected void rotate() {

        if (minoLanded) {
            return;
        }

        //If the tetromino is at the bottom, then stop any movement
        if (minoHitBottom()) {
            minoLanded = true;
            return; //Prevent the tetromino from dropping any further
        }


        switch (activeTetromino.getForm().getImageName()) {
            case "square": //u cant rotate this
                break;
            case "line":
                if (activeTetromino.getA().getY() >1 && activeTetromino.getA().getY() < 18  && activeTetromino.getA().getX() <9&& activeTetromino.getA().getX()  >0) {

                    for (Block block: activeTetromino.getAllBlocks()) {
                        if (!block.equals(activeTetromino.getA())) {
                            int xDiff = block.getX() - activeTetromino.getA().getX();
                            int yDiff = block.getY() - activeTetromino.getA().getY();

                            if (xDiff == 0)
                                block.setX(activeTetromino.getA().getX()+ yDiff * -1);
                            else
                                block.setX(activeTetromino.getA().getX()+ yDiff);

                            block.setY(activeTetromino.getA().getY() - xDiff);

                        }
                    }



                    }

                break;

            case "left": //left and right share same rotate logic
            case "right":
                //starfish {0,0},{-1,0},{1,0},{-1,1}
                if (activeTetromino.getA().getY()  >0 && activeTetromino.getA().getY()  < 18  && activeTetromino.getA().getX()  <9&& activeTetromino.getA().getX()  >0 ) {

                    for (Block block: activeTetromino.getAllBlocks()) {
                        if (!block.equals(activeTetromino.getA())) {
                            int xDiff = block.getX() - activeTetromino.getA().getX();
                            int yDiff = block.getY() - activeTetromino.getA().getY();

                            if (xDiff == 0)
                                block.setX(activeTetromino.getA().getX()+ yDiff * -1);
                            else
                                block.setX(activeTetromino.getA().getX()+ yDiff);

                            block.setY(activeTetromino.getA().getY() - xDiff);

                        }
                    }


                }
                break;
            case "s":

            case "z":
                if (activeTetromino.getA().getY()  >0 && activeTetromino.getA().getY()  < 18  && activeTetromino.getA().getX()  <9&&activeTetromino.getA().getX()  >0 ) {




                    for (Block block: activeTetromino.getAllBlocks()) {
                        if (!block.equals(activeTetromino.getA())) {
                            int xDiff = block.getX() - activeTetromino.getA().getX();
                            int yDiff = block.getY() - activeTetromino.getA().getY();

                            block.setX(activeTetromino.getA().getX()+ yDiff * -1);
                            block.setY(activeTetromino.getA().getY() + xDiff);









                        }
                    }

                }
                break;
            case "t":
                //shimp {0,0},{-1,0},{1,0},{0,1}
                if (activeTetromino.getA().getY()  >0 && activeTetromino.getA().getY()  < 18  && activeTetromino.getA().getX()  <8&&activeTetromino.getA().getX()  >0 ) {

                    for (Block block: activeTetromino.getAllBlocks()) {
                        if (!block.equals(activeTetromino.getA())) {
                            int xDiff = block.getX() - activeTetromino.getA().getX();
                            int yDiff = block.getY() - activeTetromino.getA().getY();

                            if (xDiff == 0){
                                block.setX(activeTetromino.getA().getX()+ yDiff * -1);
                                block.setY(activeTetromino.getA().getY() - xDiff);
                            }


                            else{
                                block.setX(activeTetromino.getA().getX()+ yDiff);

                                block.setY(activeTetromino.getA().getY() - xDiff*-1);


                            }


                        }
                    }


                }
                break;
        }

        gameGrid.drawTetromino(activeTetromino);
    }

    private void updateHighScores(){


        // read Highscores.txt to get highscore values
        // (make reading a separate method bc needs to be called @ start screen too)-> readHighScores()

        // loop highest -> lowest highscores and compare to player's score
        // if higher than a score -> player score goes @ that rank + all lower scores move one down / get deleted if past 5

        // write new highscores to file only if player score made it on leaderboard



    }








}