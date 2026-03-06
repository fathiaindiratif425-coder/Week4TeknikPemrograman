//******************************************************
// Rectangle.java
//
// Represents a rectangle.
//******************************************************

public class Rectangle extends Shape {

    private double length;
    private double width;

    //----------------------------------
    // Constructor: Sets up the rectangle.
    //----------------------------------
    public Rectangle(String name, double length, double width) {
        super(name); // memanggil constructor Shape
        this.length = length;
        this.width = width;
    }

    //----------------------------------
    // Returns the area of the rectangle.
    //----------------------------------
    @Override
    public double area() {
        return length * width;
    }

    //----------------------------------
    // Returns the rectangle as a String.
    //----------------------------------
    @Override
    public String toString() {
        return super.toString() + " (Rectangle: " + length + " x " + width + ")";
    }
}