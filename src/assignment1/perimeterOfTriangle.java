package assignment1;

import java.util.Scanner;

public class perimeterOfTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("============================= PROGRAM TO FIND PERIMETER OF TRIANGLE ====================================");
        System.out.println("Enter first side:");
        int firstside = input.nextInt();
        System.out.println("Enter second side:");
        int secondside = input.nextInt();
        System.out.println("Enter third side:");
        int thirdside = input.nextInt();
        double totalPerimeterOfTriangle = firstside+secondside+thirdside;
        System.out.println("Perimeter of triangle: "+totalPerimeterOfTriangle);
        input.close();
    }
}
