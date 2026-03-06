//************************************************************
// PaintThings.java
//
// Computes the amount of paint needed to paint various
// things. Uses the amount method of the Paint class which
// takes any Shape as a parameter.
//************************************************************

import java.text.DecimalFormat;

public class PaintThings {

    //-----------------------------------------
    // Creates some shapes and a Paint object
    // and prints the amount of paint needed
    // to paint each shape.
    //-----------------------------------------
public static void main(String[] args) {

        final double COVERAGE = 350;
        Paint paint = new Paint(COVERAGE);

        // 1️⃣ Instantiate the three shapes
        Rectangle deck = new Rectangle("Deck", 20, 35);    // 20 x 35 feet
        Sphere bigBall = new Sphere("Big Ball", 15);        // radius 15
        Cylinder tank = new Cylinder("Tank", 10, 30);      // radius 10, height 30

        // 2️⃣ Compute the amount of paint needed for each shape
        double deckAmt = paint.amount(deck);
        double ballAmt = paint.amount(bigBall);
        double tankAmt = paint.amount(tank);

        // 3️⃣ Print the amount of paint for each
        DecimalFormat fmt = new DecimalFormat("0.#");
        System.out.println("\nNumber of gallons of paint needed...");
        System.out.println("Deck: " + fmt.format(deckAmt));
        System.out.println("Big Ball: " + fmt.format(ballAmt));
        System.out.println("Tank: " + fmt.format(tankAmt));
    }
}