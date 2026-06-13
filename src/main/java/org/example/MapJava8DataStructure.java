package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapJava8DataStructure {
    public static void main(String[] args) {
        Map<String, Integer> fruits = new HashMap<>();
        fruits.put("apple", 5);
        fruits.put("banana", 3);
        fruits.put("cherry", 8);
        fruits.put("date", 2);

        System.out.println("Original map: " + fruits);

        // Filter map by value
        Map<String, Integer> filteredMap = fruits.entrySet()
                                                  .stream()
                                                  .filter(entry -> entry.getValue() > 3)
                                                  .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        System.out.println("Fruits with count > 3: " + filteredMap);

        // Map keys to uppercase
        Map<String, Integer> upperCaseMap = fruits.entrySet()
                                                   .stream()
                                                   .collect(Collectors.toMap(entry -> entry.getKey().toUpperCase(),
                                                                             Map.Entry::getValue));
        System.out.println("Upper case keys: " + upperCaseMap);

        // Convert list to map
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        Map<String, Integer> wordMap = words.stream()
                                            .collect(Collectors.toMap(w -> w, String::length));
        System.out.println("Word length map: " + wordMap);

        // Iterate using forEach
        System.out.println("\nIterating using forEach:");
        fruits.forEach((key, value) -> System.out.println(key + " -> " + value));
    }
}
