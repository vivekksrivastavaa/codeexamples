package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByExample {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        // Grouping by first letter
        Map<Character, List<String>> grouped = words.stream()
                                                     .collect(Collectors.groupingBy(s -> s.charAt(0)));
        System.out.println(grouped);
    }
}
