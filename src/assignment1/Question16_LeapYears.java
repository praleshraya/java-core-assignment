package assignment1;

import java.util.Scanner;

public class Question16_LeapYears {
    public static void main(String[] args) {
        int years;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter year:");
        years= input.nextInt();
        if(years%4==0) {
            if (years % 100 == 0) {
                if (years % 400 == 0) {
                    System.out.println(years + " is a leap year.");
                } else {
                    System.out.println(years + " is not a leap year.");
                }
            } else {
                System.out.println(years + " is a leap year.");
            }
        }
        else{
            System.out.println(years+" is not a leap year.");
            }
        }
    }

