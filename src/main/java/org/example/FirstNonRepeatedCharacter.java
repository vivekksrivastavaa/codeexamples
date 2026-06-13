package org.example;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String str = "hello world";
        // Finding character count
        Map<Character, Long> charCount = str.replaceAll(" ", "")
                                             .chars()
                                             .mapToObj(c -> (char) c)
                                             .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        // Finding first non-repeated character
        Optional<Character> firstNonRepeated = str.replaceAll(" ", "")
                                                  .chars()
                                                  .mapToObj(c -> (char) c)
                                                  .filter(c -> charCount.get(c) == 1)
                                                  .findFirst();

        if (firstNonRepeated.isPresent()) {
            System.out.println("First non-repeated character: " + firstNonRepeated.get());
        } else {
            System.out.println("No non-repeated character found");
        }
    }
}
