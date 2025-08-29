package assignment1;

import java.util.Scanner;

public class Question11_Swap_variables {

    public static void swapWithTemp(double num1, double num2)
    {
        double c;
        c= num1;
        num1=num2;
        num2=c;
        System.out.println("With Temp variable:- fist number: "+num1+" and second number: "+num2);
    }

    public static void swapWithoutTemp(double num1, double num2)
    {
        num1 = num1+num2;
        num2= num1-num2;
        num1=num1-num2;
        System.out.println("Without Temp variable:- fist number: "+num1+" and second number: "+num2);
    }

    public static void main(String[] args)
    {
        double number1, number2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1 and number 2 :");
        number1 =sc.nextInt();
        number2 =sc.nextInt();
        swapWithTemp(number1,number2);
        swapWithoutTemp(number1,number2);
        sc.close();
    }
}
