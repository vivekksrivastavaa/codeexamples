package org.example.exceptions;

public class ExceptionHandlingBestPractices {

    public static void main(String[] args) {
        System.out.println("=== Exception Handling Best Practices ===\n");

        // Correct way 1: Catch specific exceptions
        System.out.println("--- 1. Catch Specific Exceptions ---");
        try {
            String number = "abc";
            int num = Integer.parseInt(number);
        } catch (NumberFormatException e) {
            System.out.println("GOOD: Caught specific NumberFormatException");
        }

        // Avoid: Generic catch
        try {
            String number = "xyz";
            int num = Integer.parseInt(number);
        } catch (Exception e) { // Avoid this generic catch
            System.out.println("BAD: Caught generic Exception");
        }

        // Correct way 2: Meaningful error messages
        System.out.println("\n--- 2. Meaningful Error Messages ---");
        try {
            parseAge("invalid");
        } catch (NumberFormatException e) {
            System.out.println("GOOD: Clear error message explains the problem");
        }

        // Correct way 3: Log exceptions properly
        System.out.println("\n--- 3. Log Exceptions ---");
        try {
            int result = divide(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("GOOD: Logging error with stack trace info");
            System.out.println("Exception type: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
        }

        // Correct way 4: Cleanup resources in finally or try-with-resources
        System.out.println("\n--- 4. Resource Cleanup ---");
        System.out.println("GOOD: Using try-with-resources for automatic cleanup");
        try (ResourceExample resource = new ResourceExample()) {
            resource.use();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Correct way 5: Exception chaining
        System.out.println("\n--- 5. Exception Chaining ---");
        try {
            performOperation();
        } catch (RuntimeException e) {
            System.out.println("GOOD: Exception chain preserved with cause");
            Throwable cause = e.getCause();
            if (cause != null) {
                System.out.println("Root cause: " + cause.getMessage());
            }
        }

        // Correct way 6: Fail-fast approach
        System.out.println("\n--- 6. Fail-Fast Approach ---");
        try {
            validateInput(null);
        } catch (IllegalArgumentException e) {
            System.out.println("GOOD: Invalid input rejected immediately");
        }

        // Avoid: Swallowing exceptions
        System.out.println("\n--- 7. Never Swallow Exceptions ---");
        System.out.println("BAD: Silent failure (avoid this)");
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            // Empty catch - BAD PRACTICE
            // System.out.println("Silent failure - no logging!");
        }
        System.out.println("GOOD: At least log the error");
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Helper methods
    static class ResourceExample implements AutoCloseable {
        @Override
        public void close() {
            System.out.println("Resource closed automatically");
        }

        public void use() {
            System.out.println("Using resource...");
        }
    }

    static int parseAge(String ageStr) {
        try {
            return Integer.parseInt(ageStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Age must be a valid number, received: " + ageStr, e);
        }
    }

    static int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return a / b;
    }

    static void validateInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty");
        }
    }

    static void performOperation() {
        try {
            throw new RuntimeException("Operation failed");
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to perform operation", e);
        }
    }

    /*
     * ===== JAVA EXCEPTION HIERARCHY =====
     *
     * Throwable
     *   ├── Exception (Checked)
     *   │    ├── IOException
     *   │    ├── SQLException
     *   │    ├── ClassNotFoundException
     *   │    └── (Custom exceptions)
     *   │
     *   ├── RuntimeException (Unchecked)
     *   │    ├── NullPointerException
     *   │    ├── ArithmeticException
     *   │    ├── ArrayIndexOutOfBoundsException
     *   │    ├── ClassCastException
     *   │    └── (Custom unchecked exceptions)
     *   │
     *   └── Error (Usually not caught)
     *        ├── OutOfMemoryError
     *        ├── StackOverflowError
     *        └── VirtualMachineError
     *
     * ===== BEST PRACTICES =====
     *
     * 1. SPECIFICITY:
     *    DON'T: catch (Exception e) { ... }
     *    DO:    catch (NumberFormatException e) { ... }
     *
     * 2. MEANINGFUL MESSAGES:
     *    DON'T: throw new Exception("Error");
     *    DO:    throw new Exception("Invalid age format: " + input);
     *
     * 3. LOGGING:
     *    DO: Log exceptions with appropriate level (INFO, WARN, ERROR)
     *    Include stack trace for debugging
     *
     * 4. CLEANUP:
     *    Use try-with-resources: try (Resource r = new Resource()) { ... }
     *    Or use finally block for manual cleanup
     *
     * 5. EXCEPTION CHAINING:
     *    DO: throw new CustomException("Message", originalException);
     *    Preserves original exception for debugging
     *
     * 6. FAIL-FAST:
     *    Check preconditions early
     *    Throw exceptions immediately for invalid states
     *
     * 7. NEVER SWALLOW EXCEPTIONS:
     *    DON'T: catch (Exception e) { } // Silent failure
     *    DO: At least log: System.err.println("Error: " + e.getMessage());
     *
     * 8. CHECKED VS UNCHECKED:
     *    Use checked: For recoverable, expected errors
     *    Use unchecked: For programming errors, unexpected failures
     *
     * 9. CUSTOM EXCEPTIONS:
     *    - For checked: extends Exception
     *    - For unchecked: extends RuntimeException
     *    - Always provide meaningful messages
     *
     * 10. THROWS VS CATCH:
     *     Use throws: Let caller decide how to handle
     *     Use catch: When you can meaningfully handle the error
     */
}
