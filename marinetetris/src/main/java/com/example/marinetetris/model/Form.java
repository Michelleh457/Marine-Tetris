package com.example.marinetetris.model;

public enum Form {
    line ("line", new int[][]{{0,0},{-1,0},{1,0},{2,0}}), //Squid tetromino
    square("square", new int[][]{{0,0},{1,0},{0,1},{1,1}}), //Seashell tetromino
    left("left", new int[][]{{0,0},{-1,0},{1,0},{1,1}}), //Fish tetromino
    right("right", new int[][]{{0,0},{-1,0},{1,0},{-1,1}}), //Starfish tetromino
    s("s", new int[][]{{0,0},{-1,1},{0,1},{1,0}}), //Turtle tetromino
    z("z", new int[][]{{0,0},{-1,0},{0,1},{1,1}}), //Jellyfish tetromino
    t("t", new int[][]{{0,0},{-1,0},{1,0},{0,1}}),; //Shrimp tetromino

    //"imageName"- the image that will appear on EACH block of a tetromino
    //imageName is the name of the png in the Images Directory (under Resources)
    private final String imageName;

    //"blockCoordinates"- the coordinates of each block on a tetromino with reference to the center most block
    private final int[][] blockCoordinates;

    //Constructor
    Form(String imageName, int[][] blockCoordinates) {
        this.imageName = imageName;
        this.blockCoordinates = blockCoordinates;}

    //Getters - for imageName and blockCoordinates
    public String getImageName() { return imageName; }
    public int[][] getBlockCoordinates() { return blockCoordinates; }
}