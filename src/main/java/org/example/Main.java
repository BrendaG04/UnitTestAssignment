package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        int n = 100;

        int result = sumPrimeWithFive(n);

        System.out.println("Sum = " + result);


    }


    // Method to check if number is prime
    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Method to find sum of prime numbers containing digit 5
    public static int sumPrimeWithFive(int n) {
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            if (isPrime(i) && String.valueOf(i).contains("5")) {
                sum += i;
            }
        }
        return sum;
    }
}
