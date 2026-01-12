package com.example.marinetetris.model;
// Probably don't need this class
public class Block {
    Integer x;
    Integer y;

    public static final int SIZE = 32;

    public Block(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //Getters
    public Integer getX() {return x;}
    public Integer getY() {return y;}

    //Setters
    public void setX(Integer x) {
        this.x = x;
        //updateI();
    }
    public void setY(Integer y) {
        this.y = y;
        //updateI();
    }

    public void moveRight() {
        this.x ++;
        //updateI();
    }
    public void moveLeft() {
        this.x--;
        //updateI();
    }

    public void moveDown() {
        this.y++;
        //updateI();
    }

    public void moveUp() {
        this.y--;
        //updateI();
    }

    /*private void updateI(){
        i = y*20+x;
    }

     */

}
