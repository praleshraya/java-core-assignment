package assignment1;

import java.util.Scanner;

public class perimeterOfCircle {
    public static void main(String[] args) {
        double pi=3.14;
        Scanner input = new Scanner(System.in);
        System.out.println("============================= PROGRAM TO FIND PERIMETER OF CIRCLE ====================================");
        System.out.println("Enter radius:");
        int radius = input.nextInt();
        double circlePerimeter = 2*pi*radius;
        System.out.println("Perimeter of circle: "+circlePerimeter);
        input.close();
    }
}
