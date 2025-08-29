package assignment1;

import java.util.Scanner;

public class Question14_RelateRelational {
    public static void main(String[] args) {
        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age number:");
        age = sc.nextInt();
        if (age >= 18 && age < 80) {
            System.out.println("You are only eligible to vote.");
        }
        if (age >= 80) {
            System.out.println("You are eligibe to vote and get retirement pension.");
        }
        if (age > 0 && age <= 18) {
            System.out.println("You are still child. Please wait some more years.");
        }
        if (age < 0) {
            System.out.println("Invalid age. Please enter again !");
        }
        sc.close();
    }
}
