package assignment1;

import java.util.Scanner;

public class Farhenheit2Celcius {
    public static void main(String[] args) {
        double pi=3.14;
        Scanner input = new Scanner(System.in);
        System.out.println("============================= PROGRAM TO FIND FARHENHEIT TO CELCIUS ====================================");
        System.out.println("Enter farhenheit temperature:");
        double farheneheit = input.nextDouble();
        double celcius = (5*(farheneheit-32))/9 ;
        System.out.println("Celcius degree is: "+celcius);
        input.close();
    }
}
