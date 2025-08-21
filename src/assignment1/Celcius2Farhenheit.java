package assignment1;

import java.util.Scanner;

public class Celcius2Farhenheit {
    public static void main(String[] args) {
        double pi=3.14;
        Scanner input = new Scanner(System.in);
        System.out.println("============================= PROGRAM TO FIND CELCIUS TO FARHENHEIT====================================");
        System.out.println("Enter Celcius temperature:");
        double celcius = input.nextDouble();
        double farheneheit = ((9*celcius)/5)+32;
        System.out.println("Farhenheit degree is: "+farheneheit);
        input.close();
    }
}
