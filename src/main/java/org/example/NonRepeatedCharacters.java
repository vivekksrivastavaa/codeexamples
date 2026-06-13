package org.example;

import java.util.Map;
import java.util.stream.Collectors;

public class NonRepeatedCharacters {
    public static void main(String[] args) {
        String str = "hello world";
        // Finding non-repeated characters using streams and groupingBy
        Map<Character, Long> charCount = str.replaceAll(" ", "")
                                             .chars()
                                             .mapToObj(c -> (char) c)
                                             .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        System.out.println("Non-repeated characters:");
        charCount.entrySet()
                 .stream()
                 .filter(entry -> entry.getValue() == 1)
                 .forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue() + " time"));
    }
}
