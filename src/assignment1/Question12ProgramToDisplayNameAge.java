package assignment1;

import java.util.Scanner;

//Write a program to accept the age, name, and nationality of the person and display those values
// in good format.
public class Question12ProgramToDisplayNameAge
{
       public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name;
        String national;
        int age;

        System.out.println("Enter name, Age and National:");
        name = input.nextLine();
        national = input.nextLine();
        age = input.nextInt();

        System.out.println("==========================  Your Information ===============================");
           System.out.println("Hello,I am "+name+" I am from "+national+"."+" and I am "+age+" years old.");
           input.close();
    }


}
