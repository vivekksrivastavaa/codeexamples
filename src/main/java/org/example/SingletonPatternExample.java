package org.example;

public class SingletonPatternExample {

    // Method 1: Eager initialization
    static class DatabaseConnection1 {
        private static DatabaseConnection1 instance = new DatabaseConnection1();

        private DatabaseConnection1() {
            System.out.println("DatabaseConnection1 instance created (Eager)");
        }

        public static DatabaseConnection1 getInstance() {
            return instance;
        }

        public void connect() {
            System.out.println("Connected to Database");
        }
    }

    // Method 2: Lazy initialization (not thread-safe)
    static class DatabaseConnection2 {
        private static DatabaseConnection2 instance;

        private DatabaseConnection2() {
            System.out.println("DatabaseConnection2 instance created (Lazy)");
        }

        public static DatabaseConnection2 getInstance() {
            if (instance == null) {
                instance = new DatabaseConnection2();
            }
            return instance;
        }

        public void connect() {
            System.out.println("Connected to Database");
        }
    }

    // Method 3: Synchronized lazy initialization (thread-safe)
    static class DatabaseConnection3 {
        private static DatabaseConnection3 instance;

        private DatabaseConnection3() {
            System.out.println("DatabaseConnection3 instance created (Synchronized)");
        }

        public static synchronized DatabaseConnection3 getInstance() {
            if (instance == null) {
                instance = new DatabaseConnection3();
            }
            return instance;
        }

        public void connect() {
            System.out.println("Connected to Database");
        }
    }

    // Method 4: Double-checked locking
    static class DatabaseConnection4 {
        private static volatile DatabaseConnection4 instance;

        private DatabaseConnection4() {
            System.out.println("DatabaseConnection4 instance created (Double-checked locking)");
        }

        public static DatabaseConnection4 getInstance() {
            if (instance == null) {
                synchronized (DatabaseConnection4.class) {
                    if (instance == null) {
                        instance = new DatabaseConnection4();
                    }
                }
            }
            return instance;
        }

        public void connect() {
            System.out.println("Connected to Database");
        }
    }

    // Method 5: Eager initialization with static block
    static class Logger {
        private static Logger instance;

        static {
            instance = new Logger();
        }

        private Logger() {
            System.out.println("Logger instance created (Static block)");
        }

        public static Logger getInstance() {
            return instance;
        }

        public void log(String message) {
            System.out.println("LOG: " + message);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Singleton Pattern Example ===\n");

        // Method 1: Eager initialization
        System.out.println("--- Method 1: Eager Initialization ---");
        DatabaseConnection1 db1 = DatabaseConnection1.getInstance();
        DatabaseConnection1 db1_same = DatabaseConnection1.getInstance();
        System.out.println("Same instance: " + (db1 == db1_same));

        System.out.println();

        // Method 2: Lazy initialization
        System.out.println("--- Method 2: Lazy Initialization ---");
        DatabaseConnection2 db2 = DatabaseConnection2.getInstance();
        DatabaseConnection2 db2_same = DatabaseConnection2.getInstance();
        System.out.println("Same instance: " + (db2 == db2_same));

        System.out.println();

        // Method 3: Synchronized
        System.out.println("--- Method 3: Synchronized ---");
        DatabaseConnection3 db3 = DatabaseConnection3.getInstance();
        DatabaseConnection3 db3_same = DatabaseConnection3.getInstance();
        System.out.println("Same instance: " + (db3 == db3_same));

        System.out.println();

        // Method 4: Double-checked locking
        System.out.println("--- Method 4: Double-checked Locking ---");
        DatabaseConnection4 db4 = DatabaseConnection4.getInstance();
        DatabaseConnection4 db4_same = DatabaseConnection4.getInstance();
        System.out.println("Same instance: " + (db4 == db4_same));

        System.out.println();

        // Method 5: Static block
        System.out.println("--- Method 5: Static Block ---");
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        logger1.log("Application started");
        System.out.println("Same instance: " + (logger1 == logger2));
    }
}
