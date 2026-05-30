package Liskov_Substitution_Principle;

import java.util.*;

public class Rectangle {
    protected double width;
    protected double height;

    public Rectangle(double w, double h) {
        width = w;
        height = h;
    }

    public double area() {
        return width * height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double w) {
        width = w;
    }

    public void setHeight(double h) {
        height = h;
    }
}

// Rectangle Class: This is the base class that has properties for width and height. It has methods for calculating the area and for setting width and height.
