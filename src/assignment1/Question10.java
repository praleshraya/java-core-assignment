package assignment1;
//Write a Program for the following Mathematical Function.
//
//
//


import java.util.Scanner;

public class Question10 {
    static Scanner input = new Scanner(System.in);

    public static double findDistance(){
        double accerlartion, initialVelocity, time;
        System.out.println("Enter accerlation, initial_velocity and time:");
        accerlartion = input.nextDouble();
        initialVelocity = input.nextDouble();
        time = input.nextDouble();
        double distance=0;
        distance = (accerlartion*initialVelocity)+(0.5*(accerlartion*time*time));
        return distance;
    }

    public static double findAreaofTriangle(){
        double semi_perimeter, side_A, side_B,side_C;
        double areaOfTriangle;
        System.out.println("Enter sides: A B and C together for triangle:");
        side_A = input.nextDouble();
        side_B= input.nextDouble();
        side_C = input.nextDouble();
        semi_perimeter = (side_A+side_B+side_C)/2;
        areaOfTriangle = Math.sqrt((semi_perimeter*(semi_perimeter-side_A)*(semi_perimeter-side_B)*(semi_perimeter-side_C)));
        return areaOfTriangle;
    }

    public static double findRootofQuadraticEquation()
    {
        double b,a,c,x_root1,x_root2,discriminant;
        System.out.println("Enter value of a,b,c for quadratic equation:");
        a =input.nextDouble();
        b=input.nextDouble();
        c=input.nextDouble();
        discriminant = Math.sqrt((Math.pow(b,2)-(4*a*c)));
        x_root1 = (-b + discriminant)/(2*a);
        return x_root1;

    }


    public static void main(String[] args) {

//
        System.out.println("Total distance coverd:"+findDistance());
        System.out.println("Area of triangle :"+findAreaofTriangle());
        System.out.println("Roots of exquation:"+findRootofQuadraticEquation());
        input.close();

    }

}
