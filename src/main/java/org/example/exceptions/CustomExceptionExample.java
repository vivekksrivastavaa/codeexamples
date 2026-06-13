package org.example.exceptions;

public class CustomExceptionExample {

    // Custom Checked Exception
    static class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String message) {
            super(message);
        }

        public InsufficientBalanceException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    // Custom Unchecked Exception
    static class InvalidAgeException extends RuntimeException {
        public InvalidAgeException(String message) {
            super(message);
        }

        public InvalidAgeException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    // Custom Exception with additional fields
    static class BankAccountException extends Exception {
        private String accountNumber;
        private double amount;

        public BankAccountException(String message, String accountNumber, double amount) {
            super(message);
            this.accountNumber = accountNumber;
            this.amount = amount;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public double getAmount() {
            return amount;
        }

        @Override
        public String toString() {
            return super.toString() + " | Account: " + accountNumber + " | Amount: " + amount;
        }
    }

    // Bank Account class
    static class BankAccount {
        private String accountNumber;
        private double balance;

        public BankAccount(String accountNumber, double initialBalance) {
            this.accountNumber = accountNumber;
            this.balance = initialBalance;
        }

        // Throws custom checked exception
        public void withdraw(double amount) throws InsufficientBalanceException {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException(
                    "Insufficient balance. Available: " + balance + ", Requested: " + amount);
            }
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        }

        // Throws custom unchecked exception
        public void setAge(int age) {
            if (age < 0 || age > 150) {
                throw new InvalidAgeException("Age must be between 0 and 150, but got: " + age);
            }
            System.out.println("Age set to: " + age);
        }

        // Throws custom exception with additional info
        public void transferMoney(double amount) throws BankAccountException {
            if (amount > balance) {
                throw new BankAccountException(
                    "Transfer failed - insufficient funds",
                    accountNumber,
                    amount);
            }
            balance -= amount;
            System.out.println("Transfer successful. New balance: " + balance);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Custom Exception Examples ===\n");

        BankAccount account = new BankAccount("ACC123", 5000);

        // Example 1: Custom Checked Exception
        System.out.println("--- Custom Checked Exception (InsufficientBalanceException) ---");
        try {
            account.withdraw(10000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Valid withdrawal
        System.out.println();
        try {
            account.withdraw(1000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Example 2: Custom Unchecked Exception
        System.out.println("\n--- Custom Unchecked Exception (InvalidAgeException) ---");
        try {
            account.setAge(25);
            account.setAge(200); // Will throw unprepared
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Example 3: Custom Exception with additional fields
        System.out.println("\n--- Custom Exception with Additional Fields ---");
        try {
            account.transferMoney(10000);
        } catch (BankAccountException e) {
            System.out.println("Error: " + e.toString());
            System.out.println("Account: " + e.getAccountNumber());
            System.out.println("Amount: " + e.getAmount());
        }

        // Example 4: Exception chaining
        System.out.println("\n--- Exception Chaining ---");
        try {
            try {
                throw new InsufficientBalanceException("Original exception");
            } catch (InsufficientBalanceException e) {
                throw new InsufficientBalanceException("Wrapped exception", e);
            }
        } catch (InsufficientBalanceException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Caused by: " + e.getCause());
        }
    }

    /*
     * GUIDELINES FOR CUSTOM EXCEPTIONS:
     *
     * 1. For Checked Exceptions: Extend java.lang.Exception
     *    Use when: Error is recoverable and caller should handle it
     *    Example: InsufficientBalanceException
     *
     * 2. For Unchecked Exceptions: Extend java.lang.RuntimeException
     *    Use when: Programming error or recoverable but caller may not handle
     *    Example: InvalidAgeException
     *
     * 3. Best Practices:
     *    - Extend appropriate base class
     *    - Provide multiple constructors
     *    - Include meaningful error messages
     *    - Add custom fields for extra context
     *    - Override toString() for better debugging
     *    - Use exception chaining where appropriate
     *
     * 4. Naming Convention:
     *    - End with "Exception"
     *    - Example: UserNotFoundException, InvalidConfigurationException
     */
}
