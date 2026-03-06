//******************************************************
// Cylinder.java
//
// Represents a cylinder.
//******************************************************

public class Cylinder extends Shape {

    private double radius;
    private double height;

    //----------------------------------
    // Constructor: Sets up the cylinder.
    //----------------------------------
    public Cylinder(String name, double radius, double height) {
        super(name); // memanggil constructor Shape
        this.radius = radius;
        this.height = height;
    }

    //----------------------------------
    // Returns the surface area of the cylinder.
    //----------------------------------
    @Override
    public double area() {
        return Math.PI * radius * radius * height;
    }

    //----------------------------------
    // Returns the cylinder as a String.
    //----------------------------------
    @Override
    public String toString() {
        return super.toString() + " (Cylinder: radius " + radius + ", height " + height + ")";
    }
}