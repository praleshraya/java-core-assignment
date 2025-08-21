package assignment1;

import java.util.Scanner;

public class perimeterofRectangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("============================= PROGRAM TO FIND PERIMETER OF RECTANGLE ====================================");
        System.out.println("Enter length:");
        int length = input.nextInt();
        System.out.println("Enter width:");
        int width = input.nextInt();
        double totalPerimeterOfRectangle = 2*(length+width);
        System.out.println("Perimeter of Rectangle: "+totalPerimeterOfRectangle);
        input.close();
    }
}
