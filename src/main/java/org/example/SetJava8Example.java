package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class SetJava8Example {
    public static void main(String[] args) {
        // Create a Set
        Set<Integer> numbers = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5, 3, 2, 1));

        System.out.println("Original set: " + numbers);

        // Filter set
        Set<Integer> evenNumbers = numbers.stream()
                                          .filter(n -> n % 2 == 0)
                                          .collect(Collectors.toSet());
        System.out.println("Even numbers: " + evenNumbers);

        // Map set
        Set<Integer> squared = numbers.stream()
                                      .map(n -> n * n)
                                      .collect(Collectors.toSet());
        System.out.println("Squared numbers: " + squared);

        // Convert list to set (remove duplicates)
        Set<Integer> uniqueNumbers = Arrays.asList(1, 2, 3, 4, 5, 3, 2, 1)
                                           .stream()
                                           .collect(Collectors.toSet());
        System.out.println("Unique numbers: " + uniqueNumbers);

        // Sorted set
        Set<Integer> sortedSet = numbers.stream()
                                        .sorted()
                                        .collect(Collectors.toCollection(HashSet::new));
        System.out.println("Sorted set: " + sortedSet);
    }
}
