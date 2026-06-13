package org.example;

public class StaticMethodExample {

    // Interface with static method
    interface MathOperations {
        // Static method in interface
        static int add(int a, int b) {
            return a + b;
        }

        static int subtract(int a, int b) {
            return a - b;
        }

        static int multiply(int a, int b) {
            return a * b;
        }

        static double divide(int a, int b) {
            if (b == 0) {
                System.out.println("Cannot divide by zero!");
                return 0;
            }
            return (double) a / b;
        }

        // Abstract method
        void calculateAverage(int[] numbers);
    }

    // Implementation class
    static class Calculator implements MathOperations {
        @Override
        public void calculateAverage(int[] numbers) {
            int sum = 0;
            for (int i = 0; i < numbers.length; i++) {
                sum += numbers[i];
            }
            double average = (double) sum / numbers.length;
            System.out.println("Average: " + average);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Java 8 Static Methods in Interface ===\n");

        // Call static methods directly from interface
        System.out.println("Addition (5 + 3): " + MathOperations.add(5, 3));
        System.out.println("Subtraction (10 - 4): " + MathOperations.subtract(10, 4));
        System.out.println("Multiplication (6 * 7): " + MathOperations.multiply(6, 7));
        System.out.println("Division (20 / 4): " + MathOperations.divide(20, 4));

        System.out.println();

        // Instance method
        Calculator calculator = new Calculator();
        int[] numbers = {10, 20, 30, 40, 50};
        calculator.calculateAverage(numbers);
    }
}
