package org.example;

import java.util.function.Function;

public class FunctionExample {
    public static void main(String[] args) {
        Function<String, Integer> stringLength = String::length;
        String word = "Hello";
        int length = stringLength.apply(word);
        System.out.println("Length of '" + word + "' is " + length);

        Function<Integer, Integer> square = x -> x * x;
        int number = 5;
        System.out.println("Square of " + number + " is " + square.apply(number));
    }
}
