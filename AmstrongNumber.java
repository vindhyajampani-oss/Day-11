package com.codegnan.controlstatements;
import java.util.Scanner;
public class AmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long n = sc.nextLong();
        sc.close();

        if (isArmstrong(n)) {
            System.out.println(n + " is an Armstrong number.");
        } else {
            System.out.println(n + " is NOT an Armstrong number.");
        }
    }

    static boolean isArmstrong(long n) {
        if (n < 0) return false; // by convention, negative numbers aren't Armstrong
        int digits = String.valueOf(n).length();
        long sum = 0, temp = n;
        while (temp > 0) {
            long d = temp % 10;
            sum += pow(d, digits);
            // early exit if sum already exceeds n
            if (sum > n) return false;
            temp /= 10;
        }
        return sum == n;
    }

    // fast integer power for small exponents
    static long pow(long base, int exp) {
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) result *= base;
            base *= base;
            exp >>= 1;
        }
        return result;
    }

	}


