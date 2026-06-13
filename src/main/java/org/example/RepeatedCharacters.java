package org.example;

import java.util.Map;
import java.util.stream.Collectors;

public class RepeatedCharacters {
    public static void main(String[] args) {
        String str = "hello world";
        // Finding repeated characters using streams and groupingBy
        Map<Character, Long> charCount = str.replaceAll(" ", "")
                                             .chars()
                                             .mapToObj(c -> (char) c)
                                             .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        System.out.println("Repeated characters:");
        charCount.entrySet()
                 .stream()
                 .filter(entry -> entry.getValue() > 1)
                 .forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue() + " times"));
    }
}
