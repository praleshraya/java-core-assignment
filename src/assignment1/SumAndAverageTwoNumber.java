package assignment1;

import java.util.Scanner;
// Write a program to find the sum and average of two numbers input by User (using Scanner class).
public class SumAndAverageTwoNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int first = sc.nextInt();
        System.out.println("Enter second number:");
        int second = sc.nextInt();
        int sum = first+second;
        int average= (first+second)/2;
        System.out.println("The Sum of "+first+ " and "+second+" is:"+sum);
        System.out.println("The average of "+first+ " and "+second+" is:"+average);
    }
}
