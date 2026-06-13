package org.example;

import java.util.stream.IntStream;

public class PalindromeCheckerJava8 {
    public static void main(String[] args) {
        // Test cases using Java 8
        testPalindromeJava8("racecar");
        testPalindromeJava8("hello");
        testPalindromeJava8("madam");
        testPalindromeJava8("radar");
        testPalindromeJava8("12321");
    }

    // Check if string is palindrome using Java 8 streams
    public static void testPalindromeJava8(String str) {
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        boolean isPalindrome = isPalindromeStream(cleaned);
        System.out.println("\"" + str + "\" is " + (isPalindrome ? "a palindrome" : "not a palindrome"));
    }

    // Using Java 8 IntStream for palindrome check
    public static boolean isPalindromeStream(String str) {
        int len = str.length();
        return IntStream.range(0, len / 2)
                        .allMatch(i -> str.charAt(i) == str.charAt(len - 1 - i));
    }

    // Using Character stream
    public static boolean isPalindromeCharStream(String str) {
        String reversed = str.chars()
                             .mapToObj(c -> (char) c)
                             .reduce("", (s, c) -> c + s, (s1, s2) -> s1 + s2);
        return str.equals(reversed);
    }
}
