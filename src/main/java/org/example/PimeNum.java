package org.example;

public class PimeNum {
    public static void main(String[] args) {
        int num = 13;
        boolean isPrime = checkPrimeNum(num);
        if (isPrime) {
            System.out.println(num + " is a prime number");
        } else {
            System.out.println(num + " is not a prime number");
        }
    }


    public static boolean checkPrimeNum(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    }

