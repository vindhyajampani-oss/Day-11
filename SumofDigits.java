package com.codegnan.controlstatements;
import java.util.Scanner;

public class SumofDigits {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int sum = 0;
        int temp = Math.abs(number); // handle negative numbers too

        while (temp > 0) {
            int digit = temp % 10;   // get last digit
            sum += digit;            // add digit to sum
            temp = temp / 10;        // remove last digit
        }

        System.out.println("Sum of digits of " + number + " = " + sum);
    }
}
