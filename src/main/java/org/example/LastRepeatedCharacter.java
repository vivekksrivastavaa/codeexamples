package org.example;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class LastRepeatedCharacter {
    public static void main(String[] args) {
        String str = "hello world";
        // Finding character count
        Map<Character, Long> charCount = str.replaceAll(" ", "")
                                             .chars()
                                             .mapToObj(c -> (char) c)
                                             .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        // Finding last repeated character
        Optional<Character> lastRepeated = str.replaceAll(" ", "")
                                              .chars()
                                              .mapToObj(c -> (char) c)
                                              .filter(c -> charCount.get(c) > 1)
                                              .reduce((first, second) -> second);

        if (lastRepeated.isPresent()) {
            System.out.println("Last repeated character: " + lastRepeated.get());
        } else {
            System.out.println("No repeated character found");
        }
    }
}
