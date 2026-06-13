package org.example.exceptions;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CheckedExceptionExample {

    // Checked exception: IOException
    // Must be caught or declared in throws clause
    public static void readFile(String filePath) throws IOException {
        FileReader reader = new FileReader(new File(filePath));
        int character;
        while ((character = reader.read()) != -1) {
            System.out.print((char) character);
        }
        reader.close();
    }

    // Another checked exception example
    public static void parseNumber(String number) throws NumberFormatException {
        int num = Integer.parseInt(number);
        System.out.println("Parsed number: " + num);
    }

    public static void main(String[] args) {
        System.out.println("=== Checked Exception Examples ===\n");

        // Example 1: IOException - Checked exception
        System.out.println("--- IOException (Checked) ---");
        String filePath = "test.txt";
        try {
            readFile(filePath);
            System.out.println("File read successfully!");
        } catch (IOException e) {
            System.out.println("IOException caught: " + e.getMessage());
            System.out.println("Reason: File not found or cannot be read");
        }

        System.out.println("\n--- Multiple Checked Exceptions ---");
        try {
            String jsonData = readJSON("data.json");
            System.out.println("JSON read: " + jsonData);
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }

        System.out.println("\n--- Re-throwing Checked Exception ---");
        try {
            riskyOperation();
        } catch (IOException e) {
            System.out.println("Caught re-thrown exception: " + e.getMessage());
        }
    }

    // Re-throwing exception
    public static void riskyOperation() throws IOException {
        try {
            throw new IOException("Something went wrong!");
        } catch (IOException e) {
            System.out.println("Handling and re-throwing...");
            throw e;
        }
    }

    // Another checked exception
    public static String readJSON(String filePath) throws IOException {
        if (!filePath.endsWith(".json")) {
            throw new IOException("Invalid file format");
        }
        return "{ \"data\": \"value\" }";
    }

    /*
     * KEY POINTS ABOUT CHECKED EXCEPTIONS:
     * 1. Must be caught or declared with 'throws' keyword
     * 2. Inherits from java.lang.Exception (but not RuntimeException)
     * 3. Checked at compile time
     * 4. Examples: IOException, SQLException, ClassNotFoundException
     * 5. Forces programmer to handle or propagate exceptions
     * 6. Promotes robust error handling
     */
}
