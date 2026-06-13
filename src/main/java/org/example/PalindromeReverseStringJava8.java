package org.example;

import java.util.stream.Collectors;

public class PalindromeReverseStringJava8 {
    public static void main(String[] args) {
        // Test cases using Java 8 stream reverse
        testPalindromeByStreamReverse("racecar");
        testPalindromeByStreamReverse("hello");
        testPalindromeByStreamReverse("madam");
        testPalindromeByStreamReverse("radar");
        testPalindromeByStreamReverse("level");
        testPalindromeByStreamReverse("noon");
    }

    // Check if string is palindrome by reversing using Java 8 streams
    public static void testPalindromeByStreamReverse(String str) {
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        boolean isPalindrome = isPalindromeByStreamReverse(cleaned);
        System.out.println("\"" + str + "\" is " + (isPalindrome ? "a palindrome" : "not a palindrome"));
    }

    // Method 1: Using Java 8 streams to reverse
    public static boolean isPalindromeByStreamReverse(String str) {
        String reversed = str.chars()
                             .mapToObj(c -> (char) c)
                             .collect(StringBuilder::new,
                                     (sb, c) -> sb.insert(0, c),
                                     (sb1, sb2) -> {})
                             .toString();
        return str.equals(reversed);
    }

    // Method 2: Using stream with reduce to reverse
    public static boolean isPalindromeByStreamReduceReverse(String str) {
        String reversed = str.chars()
                             .mapToObj(c -> String.valueOf((char) c))
                             .reduce("", (s, c) -> c + s);
        return str.equals(reversed);
    }

    // Method 3: Using streams with sorted reverse order and collect
    public static boolean isPalindromeByStreamCollectorReverse(String str) {
        String reversed = str.chars()
                             .boxed()
                             .sorted((a, b) -> b - a)
                             .map(c -> (char) (int) c)
                             .map(String::valueOf)
                             .collect(Collectors.joining());
        return str.equals(reversed);
    }
}
