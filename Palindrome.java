package com.codegnan.controlstatements;
import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int originalNumber = number;
        int reversedNumber = 0;

        while (number > 0) {
            int digit = number % 10;       // get last digit
            reversedNumber = reversedNumber * 10 + digit; // build reversed number
            number = number / 10;          // remove last digit
        }

        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " is a Palindrome.");
        } else {
            System.out.println(originalNumber + " is NOT a Palindrome.");
        }
    }
}
