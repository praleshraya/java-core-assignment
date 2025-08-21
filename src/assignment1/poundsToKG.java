package assignment1;

import java.util.Scanner;

public class poundsToKG {
    public static void main(String[] args) {
        System.out.println("================================ PROGRAM TO CONVERT POUNDS TO KG =========================================");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter pounds:");
        double pound = input.nextDouble();
        double kg = pound*0.454;
        System.out.println("Pounds ("+pound+")"+ ": KG ("+kg+")");

    }
}
