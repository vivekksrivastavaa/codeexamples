package org.example;

public class CombinedDefaultAndStaticExample {
    
    // Interface with both default and static methods
    interface Payment {
        // Abstract method
        void processPayment(double amount);
        
        // Default method
        default void printReceipt(String orderId, double amount) {
            System.out.println("=== Receipt ===");
            System.out.println("Order ID: " + orderId);
            System.out.println("Amount: $" + amount);
            System.out.println("Payment Date: " + getPaymentDate());
            System.out.println("==================");
        }
        
        // Default method
        default double getDiscountedPrice(double originalPrice, double discountPercent) {
            return originalPrice - (originalPrice * discountPercent / 100);
        }
        
        // Static method
        static String getPaymentDate() {
            return java.time.LocalDate.now().toString();
        }
        
        // Static method
        static double calculateTax(double amount) {
            return amount * 0.10; // 10% tax
        }
        
        // Static method
        static double getFinalAmount(double amount) {
            return amount + calculateTax(amount);
        }
    }
    
    // Credit Card Payment
    static class CreditCardPayment implements Payment {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing Credit Card Payment: $" + amount);
        }
        
        // Override default method
        @Override
        public void printReceipt(String orderId, double amount) {
            System.out.println("=== Credit Card Receipt ===");
            System.out.println("Order ID: " + orderId);
            System.out.println("Original Amount: $" + amount);
            System.out.println("Tax: $" + Payment.calculateTax(amount));
            System.out.println("Final Amount: $" + Payment.getFinalAmount(amount));
            System.out.println("Payment Date: " + Payment.getPaymentDate());
            System.out.println("========================");
        }
    }
    
    // PayPal Payment
    static class PayPalPayment implements Payment {
        @Override
        public void processPayment(double amount) {
            System.out.println("Processing PayPal Payment: $" + amount);
        }
        // Uses default printReceipt() from interface
    }
    
    public static void main(String[] args) {
        System.out.println("=== Java 8 Default and Static Methods Combined ===\n");
        
        // Credit Card Payment
        System.out.println("--- Credit Card Payment ---");
        Payment ccPayment = new CreditCardPayment();
        ccPayment.processPayment(100);
        ccPayment.printReceipt("CC001", 100);
        
        System.out.println();
        
        // PayPal Payment
        System.out.println("--- PayPal Payment ---");
        Payment ppPayment = new PayPalPayment();
        ppPayment.processPayment(150);
        ppPayment.printReceipt("PP001", 150);
        
        System.out.println();
        
        // Static method calls
        System.out.println("--- Static Method Examples ---");
        System.out.println("Original Price: $200");
        System.out.println("Tax (10%): $" + Payment.calculateTax(200));
        System.out.println("Final Price with Tax: $" + Payment.getFinalAmount(200));
        System.out.println("Discounted Price (20% off): $" + ppPayment.getDiscountedPrice(200, 20));
        System.out.println("Payment Date: " + Payment.getPaymentDate());
    }
}
