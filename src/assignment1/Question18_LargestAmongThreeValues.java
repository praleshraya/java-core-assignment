package assignment1;

import java.util.Scanner;

public class Question18_LargestAmongThreeValues {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number:");
        int first_num = input.nextInt();
        System.out.println("Enter second number:");
        int second_num = input.nextInt();
        System.out.println("Enter third number:");
        int third_num = input.nextInt();
        if(first_num>second_num)
        {
            if(first_num>third_num)
            {
                System.out.println(first_num+" is greater than "+second_num+" and "+third_num);
            }
            else {
                System.out.println(third_num+" is greater than "+first_num+" and "+second_num);
            }
        }
        if(second_num>third_num)
        {
            System.out.println(second_num+" is greater than "+first_num+" and "+third_num);
        }
        else {
            System.out.println(third_num+" is greater than "+first_num+" and "+second_num);
        }
    }
}
