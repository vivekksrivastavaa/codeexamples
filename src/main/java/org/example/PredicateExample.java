package org.example;

import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {
        Predicate<String> isLongWord = s -> s.length() > 5;
        String word = "HelloWorld";
        boolean result = isLongWord.test(word);
        System.out.println("'" + word + "' is a long word: " + result);
    }
}
