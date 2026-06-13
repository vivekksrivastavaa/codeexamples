package org.example;

import java.util.Arrays;
import java.util.List;

public class ReduceExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // Using reduce to sum all numbers
        int sum = numbers.stream()
                         .reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);


        List<Integer> numbers1 = Arrays.asList(1,2,3,4,5);
        int sum1 = numbers1.stream().reduce(0, Integer::sum);
        System.out.println(sum1);
    }


}
