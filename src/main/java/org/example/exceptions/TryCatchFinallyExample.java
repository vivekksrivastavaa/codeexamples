package org.example.exceptions;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TryCatchFinallyExample {

    public static void main(String[] args) {
        System.out.println("=== Try-Catch-Finally Examples ===\n");

        // Example 1: Simple try-catch
        System.out.println("--- Example 1: Simple Try-Catch ---");
        try {
            int result = 10 / 2;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
        }

        // Example 2: Try-catch with Finally
        System.out.println("\n--- Example 2: Try-Catch-Finally ---");
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block - Always executes!");
        }

        // Example 3: Multiple catch blocks
        System.out.println("\n--- Example 3: Multiple Catch Blocks ---");
        try {
            String str = null;
            int length = str.length(); // NullPointerException
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Cannot use null reference");
        } catch (Exception e) {
            System.out.println("Generic Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }

        // Example 4: Multi-catch (Java 7+)
        System.out.println("\n--- Example 4: Multi-Catch (Java 7+) ---");
        try {
            int[] arr = {1, 2, 3};
            int element = arr[5]; // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            System.out.println("Error - Array or Null issue: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }

        // Example 5: Try with resources (Java 7+)
        System.out.println("\n--- Example 5: Try-With-Resources ---");
        try (FileReader reader = new FileReader(new File("test.txt"))) {
            // Resource is automatically closed
            int character = reader.read();
            System.out.println("File read successfully");
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }

        // Example 6: Exception in catch block
        System.out.println("\n--- Example 6: Exception in Catch Block ---");
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            try {
                throw new RuntimeException("Nested exception", e);
            } catch (RuntimeException re) {
                System.out.println("Caught nested exception: " + re.getMessage());
            }
        }

        // Example 7: Finally execution with return
        System.out.println("\n--- Example 7: Finally with Return ---");
        int value = getValue();
        System.out.println("Returned value: " + value);

        // Example 8: Resource management
        System.out.println("\n--- Example 8: Resource Management ---");
        manageResource();
    }

    // Example with system.exit in finally
    public static int getValue() {
        try {
            return 5;
        } finally {
            System.out.println("Finally executes even with return statement");
        }
    }

    // Example of resource management and cleanup
    public static void manageResource() {
        System.out.println("Acquiring resource...");
        try {
            System.out.println("Using resource...");
            throw new RuntimeException("Something went wrong!");
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Releasing resource in finally block");
            System.out.println("Resource cleanup complete");
        }
    }

    /*
     * TRY-CATCH-FINALLY FLOW:
     *
     * 1. TRY BLOCK:
     *    - Contains code that might throw exception
     *    - If exception occurs, jumps to catch block
     *    - If no exception, finally block executes, then continues
     *
     * 2. CATCH BLOCK:
     *    - Executes if exception matches the type
     *    - Multiple catch blocks allowed (specific to general)
     *    - Java 7+: Multi-catch with | (pipe) operator
     *
     * 3. FINALLY BLOCK:
     *    - ALWAYS executes (unless System.exit() called)
     *    - Executes regardless of exception
     *    - Executes even if return statement in try/catch
     *    - Best for resource cleanup (file close, DB connection close, etc.)
     *
     * 4. TRY-WITH-RESOURCES (Java 7+):
     *    - Automatically closes resources implementing AutoCloseable
     *    - Better than finally for resource management
     *    - Format: try (Resource r = new Resource()) { ... }
     *
     * 5. EXECUTION ORDER:
     *    Case 1 (No exception):
     *      try → finally → rest of code
     *
     *    Case 2 (Exception, caught):
     *      try → catch → finally → rest of code
     *
     *    Case 3 (Exception, not caught):
     *      try → finally → exception thrown to caller
     *
     * 6. BEST PRACTICES:
     *    - Catch specific exceptions first
     *    - Use finally for resource cleanup
     *    - Prefer try-with-resources when available
     *    - Don't catch generic Exception unless necessary
     *    - Provide meaningful error messages
     *    - Avoid silent failures (always log or rethrow)
     */
}
