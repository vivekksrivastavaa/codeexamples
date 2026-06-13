package org.example.testtt;

public class CheckPalindrome {

    public static void main(String[] args) {

        String str = "radar";

        boolean isPal = str.equals(new StringBuilder(str).reverse().toString());

        System.out.println(isPal);

    }

}
