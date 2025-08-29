package assignment1;

import java.util.Scanner;

public class Question15_EvenOrOdd {

    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        System.out.println("Enter number to find if even or odd:");
        int number = input.nextInt();
        if(number%2==0)
        {
            System.out.println("Number "+number+" is even.");
        }
        else {
            System.out.println("Number "+number+" is odd.");
        }
    }
}
