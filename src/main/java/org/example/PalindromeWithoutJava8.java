package org.example;

public class PalindromeWithoutJava8 {
    public static void main(String[] args) {
        // Test cases
        testPalindrome("racecar");
        testPalindrome("hello");
        testPalindrome("madam");
        testPalindrome("radar");
        testPalindrome("level");
        testPalindrome("noon");
        testPalindrome("abcba");
        testPalindrome("12321");
    }

    // Test palindrome
    public static void testPalindrome(String str) {
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        boolean isPalindrome = isPalindromeReverse(cleaned);
        System.out.println("\"" + str + "\" is " + (isPalindrome ? "a palindrome" : "not a palindrome"));
    }

    // Method 1: Using StringBuilder reverse
    public static boolean isPalindromeReverse(String str) {
        StringBuilder sb = new StringBuilder(str);
        String reversed = sb.reverse().toString();
        return str.equals(reversed);
    }

    // Method 2: Using StringBuffer reverse
    public static boolean isPalindromeReverseStringBuffer(String str) {
        StringBuffer sb = new StringBuffer(str);
        String reversed = sb.reverse().toString();
        return str.equals(reversed);
    }

    // Method 3: Manual character reversal with loop
    public static boolean isPalindromeManualReverse(String str) {
        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        return str.equals(reversed.toString());
    }

    // Method 4: Using char array reverse
    public static boolean isPalindromeCharArray(String str) {
        char[] chars = str.toCharArray();
        char[] reversed = new char[chars.length];
        for (int i = 0; i < chars.length; i++) {
            reversed[i] = chars[chars.length - 1 - i];
        }
        return str.equals(new String(reversed));
    }

    // Method 5: Two pointer approach
    public static boolean isPalindromeTwoPointer(String str) {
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

    // Method 6: Recursion approach
    public static boolean isPalindromeRecursion(String str) {
        return isPalindromeRecursionHelper(str, 0, str.length() - 1);
    }

    private static boolean isPalindromeRecursionHelper(String str, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        return isPalindromeRecursionHelper(str, left + 1, right - 1);
    }
}
