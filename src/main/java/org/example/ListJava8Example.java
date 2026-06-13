package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListJava8Example {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Filter and collect
        List<Integer> evenNumbers = numbers.stream()
                                           .filter(n -> n % 2 == 0)
                                           .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);


        List<Integer> num = numbers.stream().filter(n->n%2==0).collect(Collectors.toList());

        // Map and collect
        List<Integer> squared = numbers.stream()
                                       .map(n -> n * n)
                                       .collect(Collectors.toList());
        System.out.println("Squared numbers: " + squared);

        List<Integer> num1 = numbers.stream().map(n->n*n).collect(Collectors.toList());

        // Sort
        List<Integer> sorted = numbers.stream()
                                      .sorted()
                                      .collect(Collectors.toList());
        System.out.println("Sorted: " + sorted);

        List<Integer> sorteds1 = numbers.stream().sorted().collect(Collectors.toList());

        // Sorted in reverse
        List<Integer> reverseSorted = numbers.stream()
                                             .sorted((a, b) -> b - a)
                                             .collect(Collectors.toList());
        System.out.println("Reverse sorted: " + reverseSorted);
    }
}
