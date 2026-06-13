package org.example;

public class SimplePalindromeChecker {
    public static void main(String[] args) {
        // Simple examples
        String[] testStrings = {"racecar", "hello", "madam", "radar", "level", "12321"};

        System.out.println("=== Palindrome Checker Without Java 8 ===\n");

        for (int i = 0; i < testStrings.length; i++) {
            String str = testStrings[i];
            boolean result = checkPalindrome(str);
            System.out.println("\"" + str + "\" -> " + (result ? "Palindrome" : "Not a Palindrome"));
        }
    }

    // Simple palindrome check by reversing string
    public static boolean checkPalindrome(String str) {
        String cleaned = str.toLowerCase();

        // Reverse the string
        String reversed = "";
        for (int i = cleaned.length() - 1; i >= 0; i--) {
            reversed = reversed + cleaned.charAt(i);
        }

        // Compare original and reversed
        return cleaned.equals(reversed);
    }

    // Alternative: Two pointer approach
    public static boolean checkPalindromeOptimized(String str) {
        String cleaned = str.toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Alternative: Using StringBuilder
    public static boolean checkPalindromeStringBuilder(String str) {
        String cleaned = str.toLowerCase();
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversed);
    }
}
