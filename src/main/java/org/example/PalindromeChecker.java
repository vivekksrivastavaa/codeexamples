package org.example;

public class PalindromeChecker {
    public static void main(String[] args) {
        // Test cases
        testPalindrome("racecar");
        testPalindrome("hello");
        testPalindrome("madam");
        testPalindrome("A man a plan a canal Panama");
        testPalindrome("12321");
        testPalindrome("12345");
    }

    // Check if string is palindrome (ignoring spaces and case)
    public static void testPalindrome(String str) {
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        boolean isPalindrome = isPalindrome(cleaned);
        System.out.println("\"" + str + "\" is " + (isPalindrome ? "a palindrome" : "not a palindrome"));
    }

    // Method 1: Two pointer approach
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Method 2: Using StringBuilder reverse
    public static boolean isPalindromeUsingReverse(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }

    // Method 3: Using recursion
    public static boolean isPalindromeRecursive(String str) {
        return isPalindromeRecursiveHelper(str, 0, str.length() - 1);
    }

    private static boolean isPalindromeRecursiveHelper(String str, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        return isPalindromeRecursiveHelper(str, left + 1, right - 1);
    }
}
