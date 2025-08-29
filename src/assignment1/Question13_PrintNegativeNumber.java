package assignment1;

import java.util.Scanner;

public class Question13_PrintNegativeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Number:");
        int num = input.nextInt();

        if(num<1) {
            System.out.println("You entered number:"+num);
        }
        input.close();
    }
}
