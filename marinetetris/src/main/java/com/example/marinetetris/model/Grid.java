package com.example.marinetetris.model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

import java.util.ArrayList;
import java.util.Arrays;

public class Grid extends GridPane {
    private final Integer ROWS = 20;
    private final Integer COLS = 10;
    private final Integer blockSize = Block.SIZE;

    //Board to keep track of where the tetrominoes are
    private Form[][] board = new Form[ROWS][COLS];

    //To keep track of which rows were just cleared
    private ArrayList<Integer> rowTracker = new ArrayList();

    public Grid() {
        //Set up the size of the game grid (units in pixels)
        setPrefSize(COLS * blockSize, ROWS * blockSize);

        //Set up row and column restraints
        for (int row = 0; row < ROWS; row++) {
            getRowConstraints().add(new RowConstraints(blockSize));
        }
        for (int col = 0; col < COLS; col++) {
            getColumnConstraints().add(new ColumnConstraints(blockSize));
        }
    }


    public void drawTetromino(Tetromino tetromino) {
        this.getChildren().clear();

        //Draw settled tetrominoes
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                Form settledForm = board[row][col];
                if (settledForm != null) {
                    Image image = new Image(getClass().getResourceAsStream("/images/" + settledForm.getImageName() + ".png"));
                    ImageView blockView = new ImageView(image);
                    blockView.setFitHeight(Block.SIZE);
                    blockView.setFitWidth(Block.SIZE);
                    GridPane.setRowIndex(blockView, row);
                    GridPane.setColumnIndex(blockView, col);
                    getChildren().add(blockView);
                }
            }
        }
        //Draw active tetromino
        Form form = tetromino.getForm();
        Image image = new Image(getClass().getResourceAsStream("/images/" + form.getImageName() + ".png"));
        for(Block block: tetromino.getAllBlocks()){
            int row = block.getY();
            int col = block.getX();
            ImageView blockView = new ImageView(image);
            blockView.setFitHeight(Block.SIZE);
            blockView.setFitWidth(Block.SIZE);
            GridPane.setRowIndex(blockView, row);
            GridPane.setColumnIndex(blockView, col);
            getChildren().add(blockView);
        }
    }

    //mine start here

    //while collide = false drop the tetromino

    //Updates board by drawing settled tetrominoes
    public void updateBoard(Tetromino tetromino) {
        Form form = tetromino.getForm();
        for(Block block: tetromino.getAllBlocks()){
            int col = block.getX();
            int row = block.getY();
            if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
                board[row][col] = form;
            }
        }
    }

    //Check if there is something in the cell
    //bondie: update to account for any cell around the tetromino
    public boolean isCellOccupied(int row, int col){
        return board[row][col] != null;
    }

    //clearline attempt babyyyy
    //call this after every block is settled
    //could make public int clearLine to return the number of lines cleared for determining score

    public int clearLine(){

        int linesCleared = 0;

        //loop over all 20 rows
        for (int i = 0; i < board.length; i++) {


            int cellsFilled = 0;
            //check to see how many cols in that row are filled
            for (int j = 0; j < board[i].length; j++) {

                if (board[i][j]!=null) {
                    cellsFilled++;

                }

            }

            if (cellsFilled == 10) {
                Arrays.fill(board[i],null);
                rowTracker.add(i); //i = the row that was cleared
                linesCleared++;

            }

        }

        //now need to move every block on the grid one down

        //do this to account for multiple cleared rows
        for (Integer i : rowTracker) {
            //this searches from bottom to top
            for (int r = board.length; r > 0; r--) {

                //select every row above the cleared row
                    if (r < i ) {
                        //move it one row down
                        for (int c = 0; c < board[i].length; c++) {
                            board[r+1][c] = board[r][c];


                        }

                    }

            }
        }
        rowTracker.clear();
        return linesCleared;
    }










    private ArrayList<Block> blocksArrayList;// = new ArrayList<Block>();
    public Grid(ArrayList<Block> blocksArrayList) {
        this.blocksArrayList = blocksArrayList;
    }

    public ArrayList<Block> getBlocksArrayList() {
        return blocksArrayList;
    }
    public Block getBlock(Integer r, Integer c){
        return blocksArrayList.get(getPosition(r,c));
    }
    public Integer getPosition(Integer r, Integer c){
        return (r*COLS)+c;
    }


}
