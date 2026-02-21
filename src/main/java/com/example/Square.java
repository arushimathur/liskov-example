package com.example;

public class Square extends Rectangle {

    public Square(int side) {
        super(side, side);
    }

    @Override
    public void setWidth(int width) {
        super.setWidth(width);
        super.setHeight(width); // Violates LSP: changing width also changes height
    }

    @Override
    public void setHeight(int height) {
        super.setWidth(height); // Violates LSP: changing height also changes width
        super.setHeight(height);
    }
}