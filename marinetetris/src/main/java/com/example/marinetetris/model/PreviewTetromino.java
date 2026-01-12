package com.example.marinetetris.model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;


public class PreviewTetromino extends GridPane {
    //Size of the blocks of the preview panel should be same as actual game board
    private final int blockSize = Block.SIZE;

    /* Fix for IllegalArgumentException- since GridPane does not allow negative row or column numbers
    which exist due to the (0,0) centering system when building the tetrominoes, I decided to offset
    all the blocks; thus placing the center block at (1,1) on the board.
    - This should not be an issue when spawning the tetromino on the actual board because the negative
    coordinates for each tetromino will not be close to the grid edge.
     */
    private static final int OFFSET_ROW = 3;
    private static final int OFFSET_COL = 1;

    //Constructor- fixes the error where all tetrominoes are placed half a box too high
    //Reference- https://docs.oracle.com/javase/8/javafx/api/javafx/scene/layout/GridPane.html
    public PreviewTetromino() {
        //Sets GridPane width and height to 4 blocks * 4 blocks
        setPrefSize(blockSize*4, blockSize*4);
        for (int i = 0; i < 5; i++) {
            //Makes each column exactly blockSize wide
            getColumnConstraints().add(new ColumnConstraints(blockSize));
            //Makes each row exactly blockSize tall
            getRowConstraints().add(new RowConstraints(blockSize));
        }
    }



    //showNextTetromino() method displays tetromino on the preview grid
    public void showNextTetromino(Tetromino selectedTetromino) {
        //Clear the GridPane
        this.getChildren().clear();

        //Get the corresponding animal and coordinates of the blocks for the tetromino
        String imageName = selectedTetromino.getForm().getImageName();
        int[][] blockCoordinates = selectedTetromino.getBlockCoordinates();

        //Get the corresponding base block image for the selected tetromino
        Image blockImage = new Image(getClass().getResourceAsStream("/images/" + imageName + ".png"));

        //Fix for IllegalArgumentException continued - altering all coordinates so there are no negatives
        for (int[]  coordinate : blockCoordinates) {
            int gridCol = OFFSET_COL + coordinate[0];
            int gridRow = OFFSET_ROW + coordinate[1];

            //Displays the block at the appropriate row and column of GridPane
            ImageView blockView = new ImageView(blockImage);
            blockView.setFitWidth(blockSize);
            blockView.setFitHeight(blockSize);
            GridPane.setColumnIndex(blockView, gridCol);
            GridPane.setRowIndex(blockView, gridRow);
            this.getChildren().add(blockView);
        }
    }


}
