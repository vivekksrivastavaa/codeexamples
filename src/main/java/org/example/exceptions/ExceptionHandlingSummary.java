package org.example.exceptions;

public class ExceptionHandlingSummary {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║          JAVA EXCEPTION HANDLING - COMPLETE GUIDE                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\n");

        displayExceptionFiles();

        System.out.println("\n╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    QUICK REFERENCE GUIDE                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\n");

        displayQuickReference();
    }

    static void displayExceptionFiles() {
        System.out.println("FILES IN THIS PACKAGE:\n");

        System.out.println("1. CheckedExceptionExample.java");
        System.out.println("   ├─ IOException handling");
        System.out.println("   ├─ File operations");
        System.out.println("   ├─ throws clause usage");
        System.out.println("   └─ Re-throwing exceptions\n");

        System.out.println("2. UncheckedExceptionExample.java");
        System.out.println("   ├─ ArithmeticException (division by zero)");
        System.out.println("   ├─ NullPointerException");
        System.out.println("   ├─ ArrayIndexOutOfBoundsException");
        System.out.println("   ├─ ClassCastException");
        System.out.println("   ├─ NumberFormatException");
        System.out.println("   └─ StringIndexOutOfBoundsException\n");

        System.out.println("3. CustomExceptionExample.java");
        System.out.println("   ├─ Creating custom checked exceptions");
        System.out.println("   ├─ Creating custom unchecked exceptions");
        System.out.println("   ├─ Exceptions with additional fields");
        System.out.println("   └─ Exception chaining\n");

        System.out.println("4. TryCatchFinallyExample.java");
        System.out.println("   ├─ Simple try-catch");
        System.out.println("   ├─ Try-catch-finally");
        System.out.println("   ├─ Multiple catch blocks");
        System.out.println("   ├─ Multi-catch (Java 7+)");
        System.out.println("   ├─ Try-with-resources");
        System.out.println("   └─ Exception handling flow\n");

        System.out.println("5. ExceptionHandlingBestPractices.java");
        System.out.println("   ├─ Catch specific exceptions");
        System.out.println("   ├─ Meaningful error messages");
        System.out.println("   ├─ Exception logging");
        System.out.println("   ├─ Resource cleanup");
        System.out.println("   ├─ Exception chaining");
        System.out.println("   ├─ Fail-fast approach");
        System.out.println("   └─ Never swallow exceptions\n");

        System.out.println("6. CheckedVsUncheckedExceptions.java");
        System.out.println("   ├─ Comparison table");
        System.out.println("   ├─ Practical examples");
        System.out.println("   ├─ Exception hierarchy");
        System.out.println("   ├─ Decision tree");
        System.out.println("   └─ Java 7+ try-with-resources");
    }

    static void displayQuickReference() {

        System.out.println("EXCEPTION HIERARCHY:");
        System.out.println("┌─ Throwable");
        System.out.println("│  ├─ Error (OutOfMemoryError, StackOverflowError)");
        System.out.println("│  ├─ Exception");
        System.out.println("│  │  └─ ... (CHECKED exceptions)");
        System.out.println("│  └─ RuntimeException");
        System.out.println("│     └─ ... (UNCHECKED exceptions)");
        System.out.println();

        System.out.println("CHECKED vs UNCHECKED:");
        System.out.println("┌─ CHECKED");
        System.out.println("│  ├─ extends Exception");
        System.out.println("│  ├─ Must catch or declare in throws");
        System.out.println("│  ├─ Checked at COMPILE time");
        System.out.println("│  ├─ Examples: IOException, SQLException");
        System.out.println("│  └─ Use for: Recoverable errors");
        System.out.println();
        System.out.println("└─ UNCHECKED");
        System.out.println("   ├─ extends RuntimeException");
        System.out.println("   ├─ Optional to catch/declare");
        System.out.println("   ├─ Checked at RUNTIME");
        System.out.println("   ├─ Examples: NullPointerException, ArithmeticException");
        System.out.println("   └─ Use for: Programming errors");
        System.out.println();

        System.out.println("TRY-CATCH FLOW:");
        System.out.println("┌─ NO EXCEPTION:");
        System.out.println("│  try → finally → continue");
        System.out.println();
        System.out.println("├─ EXCEPTION CAUGHT:");
        System.out.println("│  try → catch → finally → continue");
        System.out.println();
        System.out.println("└─ EXCEPTION NOT CAUGHT:");
        System.out.println("   try → finally → throw to caller");
        System.out.println();

        System.out.println("BEST PRACTICES:");
        System.out.println("✓ Catch specific exceptions first");
        System.out.println("✓ Provide meaningful error messages");
        System.out.println("✓ Use try-with-resources for resource cleanup");
        System.out.println("✓ Chain exceptions to preserve original cause");
        System.out.println("✓ Never swallow exceptions silently");
        System.out.println("✓ Fail-fast: validate early");
        System.out.println("✓ Log exceptions appropriately");
        System.out.println();

        System.out.println("COMMON EXCEPTIONS:");
        System.out.println("CHECKED:");
        System.out.println("  • IOException - File operations");
        System.out.println("  • SQLException - Database errors");
        System.out.println("  • ClassNotFoundException - Class loading");
        System.out.println();
        System.out.println("UNCHECKED:");
        System.out.println("  • NullPointerException - null reference");
        System.out.println("  • ArithmeticException - math errors (div by 0)");
        System.out.println("  • ArrayIndexOutOfBoundsException - array bounds");
        System.out.println("  • ClassCastException - invalid type cast");
        System.out.println("  • NumberFormatException - invalid number");
        System.out.println("  • IllegalArgumentException - invalid argument");
    }
}
