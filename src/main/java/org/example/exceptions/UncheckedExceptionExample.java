package org.example.exceptions;

public class UncheckedExceptionExample {

    // Unchecked exception: ArithmeticException
    // No need to catch or declare
    public static int divide(int a, int b) {
        return a / b; // Throws ArithmeticException if b == 0
    }

    // Unchecked exception: NullPointerException
    public static String getString() {
        String str = null;
        return str.toUpperCase(); // Throws NullPointerException
    }

    // Unchecked exception: ArrayIndexOutOfBoundsException
    public static int getArrayElement(int[] arr, int index) {
        return arr[index]; // Throws ArrayIndexOutOfBoundsException if index out of range
    }

    // Unchecked exception: ClassCastException
    public static void castExample(Object obj) {
        String str = (String) obj; // Throws ClassCastException if obj is not String
        System.out.println(str);
    }

    public static void main(String[] args) {
        System.out.println("=== Unchecked Exception Examples ===\n");

        // Example 1: ArithmeticException
        System.out.println("--- ArithmeticException (Unchecked) ---");
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: " + e.getMessage());
            System.out.println("Reason: Division by zero");
        }

        // Example 2: NullPointerException
        System.out.println("\n--- NullPointerException (Unchecked) ---");
        try {
            String result = getString();
            System.out.println(result);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught: " + e.getMessage());
            System.out.println("Reason: Calling method on null object");
        }

        // Example 3: ArrayIndexOutOfBoundsException
        System.out.println("\n--- ArrayIndexOutOfBoundsException (Unchecked) ---");
        try {
            int[] arr = {1, 2, 3};
            int element = getArrayElement(arr, 5);
            System.out.println("Element: " + element);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught: " + e.getMessage());
            System.out.println("Reason: Index out of array bounds");
        }

        // Example 4: ClassCastException
        System.out.println("\n--- ClassCastException (Unchecked) ---");
        try {
            Object obj = 123; // Integer
            castExample(obj);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException caught: " + e.getMessage());
            System.out.println("Reason: Cannot cast Integer to String");
        }

        // Example 5: NumberFormatException (Unchecked)
        System.out.println("\n--- NumberFormatException (Unchecked) ---");
        try {
            int num = Integer.parseInt("abc123");
            System.out.println("Number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException caught: " + e.getMessage());
            System.out.println("Reason: Invalid number format");
        }

        // Example 6: StringIndexOutOfBoundsException
        System.out.println("\n--- StringIndexOutOfBoundsException (Unchecked) ---");
        try {
            String str = "Hello";
            char c = str.charAt(10);
            System.out.println(c);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException caught: " + e.getMessage());
            System.out.println("Reason: String index out of range");
        }
    }

    /*
     * KEY POINTS ABOUT UNCHECKED EXCEPTIONS:
     * 1. Does NOT need to be caught or declared
     * 2. Inherits from java.lang.RuntimeException
     * 3. Checked at runtime, not compile time
     * 4. Examples: NullPointerException, ArithmeticException, ArrayIndexOutOfBoundsException
     * 5. Programmer's responsibility to avoid them
     * 6. Usually indicate programming errors
     *
     * Common Unchecked Exceptions:
     * - NullPointerException: Accessing members of null object
     * - ArithmeticException: Math operations like division by zero
     * - ArrayIndexOutOfBoundsException: Accessing invalid array index
     * - ClassCastException: Invalid type casting
     * - IllegalArgumentException: Method called with invalid argument
     * - NumberFormatException: Invalid number parsing
     * - StringIndexOutOfBoundsException: Invalid string index
     */
}
