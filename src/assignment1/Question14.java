package assignment1;

import java.util.Scanner;

public class Question14 {
// WAP to produce asci code based on values.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter any value between (0-127): ");
        int ascii_value = input.nextInt();
        if(ascii_value<0 && ascii_value>127)
        {
            System.out.println("Invalid input. Please try again.");
        }
        else {
//            char value = (char) ascii_value;
            System.out.println("ASCII value of "+ascii_value+" is :"+(char)ascii_value);
        }
    }
}
