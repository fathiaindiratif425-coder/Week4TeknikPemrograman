public class Paint {

    private double coverage; // square feet per gallon

    //-----------------------------------------
    // Constructor
    //-----------------------------------------
    public Paint(double c) {
        coverage = c;
    }

    //---------------------------------------------------
    // Returns the amount of paint needed
    //---------------------------------------------------
    public double amount(Shape s)
    {
        System.out.println("Computing amount for " + s);
        double amt = s.area() / coverage;
        return amt;
    }
}