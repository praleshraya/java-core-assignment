package assignment1;

import java.util.Scanner;

public class VolumeOfCylinder {

    public static void main(String[] args) {
        double pi =3.14;
        Scanner input = new Scanner(System.in);
        System.out.println("============================= PROGRAM TO FIND VOLUME OF CYLINDER ====================================");
        System.out.println("Enter height:");
        double height = input.nextDouble();
        System.out.println("Enter radius:");
        double radius = input.nextDouble();
        double volumeOfCylinder = pi*radius*radius*height;
        System.out.println("Volume of Cylinder: "+volumeOfCylinder);
        input.close();
    }
}
