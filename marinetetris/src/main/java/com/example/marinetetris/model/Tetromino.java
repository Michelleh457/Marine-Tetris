package com.example.marinetetris.model;

public class Tetromino {
    private Form form;
    private int[][] blockCoordinates;
    private Block a;
    private Block b;
    private Block c;
    private Block d;
    private Integer orientation = 1;

    public Block[] getAllBlocks() {
        return allBlocks;
    }



    private Block[] allBlocks;

    public int[][] getBlockCoordinates() {
        return blockCoordinates;
    }



    //Row and col tracks where the tetromino is
    //At this point they're stuck at the upper middle of the board
    private int row;
    private int col;


    public Tetromino(Form form) {
        this.form = form;
        //this.blockCoordinates = form.getBlockCoordinates();
        this.row = 0; //Top row
        this.col = 4; //Middle column
        this.blockCoordinates = form.getBlockCoordinates();

        this.a = new Block(blockCoordinates[0][0],blockCoordinates[0][1]);
        this.b = new Block(blockCoordinates[1][0],blockCoordinates[1][1]);
        this.c = new Block(blockCoordinates[2][0],blockCoordinates[2][1]);
        this.d = new Block(blockCoordinates[3][0],blockCoordinates[3][1]);
        allBlocks = new Block[] {this.a,this.b,this.c,this.d};


    }


    //Getters
    public Form getForm() {return form;}
    public int getRow(){return row;}
    public int getCol(){return col;}






    public void rotate(String direction){
        if (direction.equals( "CW")){
            if (orientation != 4)
                orientation++;
            else {orientation = 1;}
        }else{
            if (orientation != 1)
                orientation--;
            else {orientation = 4;}
        }

    }

    public Block getA() {
        return a;
    }

    public Block getB() {
        return b;
    }

    public Block getC() {
        return c;
    }

    public Block getD() {
        return d;
    }

    public void moveDown(){
        for (Block block : allBlocks){
            block.moveDown();
        }
    }
    public void moveRight(){
        for (Block block : allBlocks){
            block.moveRight();
        }
    }
    public void moveLeft(){
        for (Block block : allBlocks){
            block.moveLeft();
        }
    }
    public void hardDrop(Tetromino current){
        Block [] blocks = {current.a, current.b, current.c, current.d};
//        Integer lowestY = 0;
//
//        for (Block block : blocks){
//            if (block.getY() > 0){lowestY = block.getY();}
//        }
        //TODO: make a for loop that uses the existing position of blocks in grid to know how far do move the blocks down.
        for (Block block : blocks){
            block.moveDown();
        }
    }


}

