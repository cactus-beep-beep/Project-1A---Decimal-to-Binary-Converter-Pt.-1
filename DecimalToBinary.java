/*
AP CS A
Name: Cameron Bakhtiari
Date: 9/1/2025
Teacher: Ms. Gee
Assignment: 1A - Decimal to Binary Converter Pt. 1
Description: Goal: Converting decimal to binaries. Use the Scanner class, return void, and don't use for loops or while loops.
*/

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {

        System.out.println("Please enter in a number between 0 and 255:"); // Label for running the program
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        System.out.print("Binary:"); // Label for "Binary:" before the binary is displayed

        // binary calculations
        int remainder1 = number % 2;
        number = number / 2;
        int remainder2 = number % 2;
        number = number / 2;
        int remainder3 = number % 2;
        number = number / 2;
        int remainder4 = number % 2;
        number = number / 2;
        int remainder5 = number % 2;
        number = number / 2;
        int remainder6 = number % 2;
        number = number / 2;
        int remainder7 = number % 2;
        number = number / 2;
        int remainder8 = number % 2;
        number = number / 2;

        // Prints the binary conversion
        System.out.print(remainder8);
        System.out.print(remainder7);
        System.out.print(remainder6);
        System.out.print(remainder5);
        System.out.print(remainder4);
        System.out.print(remainder3);
        System.out.print(remainder2);
        System.out.print(remainder1);

    }
}






