package org.example.exceptions;

public class CheckedVsUncheckedExceptions {

    public static void main(String[] args) {
        System.out.println("===== CHECKED VS UNCHECKED EXCEPTIONS =====\n");

        printComparison();

        System.out.println("\n===== PRACTICAL EXAMPLES =====\n");

        // Checked exception example
        System.out.println("--- CHECKED EXCEPTION EXAMPLE ---");
        System.out.println("Declaring checked exception in method signature:");
        System.out.println("public static void readFile(String path) throws IOException { ... }");
        System.out.println("Caller MUST handle or declare it:\n");
        try {
            readFileExample("test.txt");
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Unchecked exception example
        System.out.println("\n--- UNCHECKED EXCEPTION EXAMPLE ---");
        System.out.println("No declaration needed in method signature:");
        System.out.println("public static int divide(int a, int b) { return a / b; }");
        System.out.println("Caller can optionally handle:\n");
        try {
            int result = divideExample(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n===== WHEN TO USE WHICH =====\n");

        System.out.println("USE CHECKED EXCEPTIONS WHEN:");
        System.out.println("  ✓ Error is recoverable");
        System.out.println("  ✓ Client can reasonably handle the error");
        System.out.println("  ✓ Example: File not found, Database connection failed");
        System.out.println("  ✓ Forces caller to think about error handling");

        System.out.println("\nUSE UNCHECKED EXCEPTIONS WHEN:");
        System.out.println("  ✓ Error indicates programming bug");
        System.out.println("  ✓ Client typically cannot handle it");
        System.out.println("  ✓ Example: Null pointer, Array index out of bounds");
        System.out.println("  ✓ Less boilerplate code");

        System.out.println("\n===== EXCEPTION HIERARCHY =====\n");

        printExceptionHierarchy();
    }

    static void readFileExample(String path) throws java.io.IOException {
        java.io.File file = new java.io.File(path);
        if (!file.exists()) {
            throw new java.io.IOException("File not found: " + path);
        }
    }

    static int divideExample(int a, int b) {
        return a / b;
    }

    static void printComparison() {
        String[] features = {
            "Inheritance",
            "Checked at",
            "Declaration",
            "Handling",
            "Common uses",
            "Examples"
        };

        String[] checked = {
            "extends Exception",
            "Compile time",
            "Must declare with throws",
            "Must catch or declare",
            "Recoverable errors",
            "IOException, SQLException"
        };

        String[] unchecked = {
            "extends RuntimeException",
            "Runtime",
            "No need to declare",
            "Optional to catch",
            "Programming errors",
            "NullPointerException, ArithmeticException"
        };

        System.out.println(String.format("%-25s | %-30s | %-30s", "Feature", "CHECKED", "UNCHECKED"));
        System.out.println(String.format("%-25s | %-30s | %-30s", "-".repeat(25), "-".repeat(30), "-".repeat(30)));

        for (int i = 0; i < features.length; i++) {
            System.out.println(String.format("%-25s | %-30s | %-30s",
                features[i], checked[i], unchecked[i]));
        }
    }

    static void printExceptionHierarchy() {
        System.out.println("Throwable (Master class for all exceptions)\n");
        System.out.println("├─ Error (Not typically caught)");
        System.out.println("│  ├─ OutOfMemoryError");
        System.out.println("│  └─ StackOverflowError\n");
        System.out.println("├─ Exception (Base for all checkable exceptions)");
        System.out.println("│  ├─ IOException (CHECKED)");
        System.out.println("│  ├─ SQLException (CHECKED)");
        System.out.println("│  ├─ ClassNotFoundException (CHECKED)");
        System.out.println("│  └─ ... (other checked exceptions)\n");
        System.out.println("└─ RuntimeException (Base for all unchecked exceptions)");
        System.out.println("   ├─ NullPointerException (UNCHECKED)");
        System.out.println("   ├─ ArithmeticException (UNCHECKED)");
        System.out.println("   ├─ ArrayIndexOutOfBoundsException (UNCHECKED)");
        System.out.println("   ├─ ClassCastException (UNCHECKED)");
        System.out.println("   └─ ... (other unchecked exceptions)");
    }

    /*
     * ===== KEY DIFFERENCES =====
     *
     * CHECKED EXCEPTIONS:
     * 1. Must be caught or declared in throws clause
     * 2. Checked by compiler - compile error if not handled
     * 3. Extends: java.lang.Exception (but not RuntimeException)
     * 4. Force defensive programming
     * 5. Used for recoverable conditions
     *
     * UNCHECKED EXCEPTIONS:
     * 1. Don't need to be caught or declared
     * 2. Checked only at runtime
     * 3. Extends: java.lang.RuntimeException
     * 4. Less boilerplate code
     * 5. Used for programming errors
     *
     * ===== DECISION TREE =====
     *
     * "Is the caller expected to handle and recover from this error?"
     *   YES  → Use CHECKED exception
     *   NO   → Use UNCHECKED exception
     *
     * Examples:
     * - File not found? → IOException (CHECKED) - can retry or use default
     * - Invalid array index? → ArrayIndexOutOfBoundsException (UNCHECKED) - fix the code
     * - Database connection failure? → SQLException (CHECKED) - can retry
     * - Null pointer? → NullPointerException (UNCHECKED) - fix the code
     *
     * ===== JAVA 7+ TRY-WITH-RESOURCES =====
     *
     * Automatically closes resources implementing AutoCloseable:
     *
     * try (FileReader reader = new FileReader("file.txt")) {
     *     // Use reader
     * } catch (IOException e) {
     *     // Handle exception
     * }
     * // Reader is automatically closed
     */
}
