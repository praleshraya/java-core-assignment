package assignment1;

import java.sql.SQLOutput;
import java.util.Scanner;

//  4. Write a program to calculate Simple Interest input by the user. Simple Interest = P*T*R/100
public class SimpleInterest {

    public static void main(String[] args) {
        System.out.println("===================== PROGRAM TO CALCULATE SIMPLE INTEREST ======================");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter principle amount:");
        int principle = input.nextInt();
        System.out.println("Enter time range :");
        int time = input.nextInt();
        System.out.println("Enter rate:");
        int rate = input.nextInt();
        int simpleInterest = (principle*time*rate)/100;
        System.out.println("Your total simple interest is:" +simpleInterest);
        input.close();
    }
}
