package org.example;

public class PalindromeReverseString {
    public static void main(String[] args) {
        // Test cases
        testPalindromeByReverse("racecar");
        testPalindromeByReverse("hello");
        testPalindromeByReverse("madam");
        testPalindromeByReverse("radar");
        testPalindromeByReverse("noon");
        testPalindromeByReverse("12321");
        testPalindromeByReverse("abcba");
    }

    // Check if string is palindrome by reversing
    public static void testPalindromeByReverse(String str) {
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        boolean isPalindrome = isPalindromeByReversingStringBuilder(cleaned);
        System.out.println("\"" + str + "\" is " + (isPalindrome ? "a palindrome" : "not a palindrome"));
    }

    // Method 1: Using StringBuilder.reverse()
    public static boolean isPalindromeByReversingStringBuilder(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }

    // Method 2: Using StringBuffer.reverse()
    public static boolean isPalindromeByReversingStringBuffer(String str) {
        String reversed = new StringBuffer(str).reverse().toString();
        return str.equals(reversed);
    }

    // Method 3: Manual character reversal
    public static boolean isPalindromeByManualReverse(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return str.equals(reversed);
    }

    // Method 4: Using char array reversal
    public static boolean isPalindromeByCharArrayReverse(String str) {
        char[] chars = str.toCharArray();
        char[] reversed = new char[chars.length];
        for (int i = 0; i < chars.length; i++) {
            reversed[i] = chars[chars.length - 1 - i];
        }
        return str.equals(new String(reversed));
    }
}
