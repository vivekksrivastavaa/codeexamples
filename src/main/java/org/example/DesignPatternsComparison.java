package org.example;

public class DesignPatternsComparison {
    
    public static void main(String[] args) {
        System.out.println("===== JAVA DESIGN PATTERNS COMPARISON =====\n");
        
        System.out.println("1. FACTORY PATTERN");
        System.out.println("   - Creates objects without specifying exact classes");
        System.out.println("   - Example: ShapeFactory.createShape(\"CIRCLE\")");
        System.out.println("   - Use when: Object creation logic is complex");
        System.out.println("");
        
        System.out.println("2. ABSTRACT FACTORY PATTERN");
        System.out.println("   - Creates families of related objects");
        System.out.println("   - Example: WindowsFactory creates WindowsButton & WindowsCheckBox");
        System.out.println("   - Use when: Need to create multiple related objects together");
        System.out.println("");
        
        System.out.println("3. SINGLETON PATTERN");
        System.out.println("   - Ensures only one instance of a class exists");
        System.out.println("   - Example: DatabaseConnection.getInstance()");
        System.out.println("   - Use when: Only one object needed (Logger, Database connection)");
        System.out.println("   - Methods: Eager, Lazy, Synchronized, Double-checked lock");
        System.out.println("");
        
        System.out.println("4. FACADE PATTERN");
        System.out.println("   - Provides simplified interface to complex subsystems");
        System.out.println("   - Example: SmartHomeFacade.movieMode() controls multiple devices");
        System.out.println("   - Use when: Need to hide complex subsystem details");
        System.out.println("");
        
        System.out.println("===== SUMMARY TABLE =====\n");
        
        String[] patterns = {"Factory", "Abstract Factory", "Singleton", "Facade"};
        String[] types = {"Creational", "Creational", "Creational", "Structural"};
        String[] purpose = {
            "Object creation",
            "Family of objects",
            "Single instance",
            "Simplified interface"
        };
        
        System.out.println("Pattern\t\t\tType\t\t\tPurpose");
        System.out.println("--------\t\t\t--------\t\t\t------------------");
        for (int i = 0; i < patterns.length; i++) {
            System.out.println(patterns[i] + "\t\t\t" + types[i] + "\t\t\t" + purpose[i]);
        }
        
        System.out.println("\n===== USAGE RECOMMENDATIONS =====\n");
        
        System.out.println("Use Factory Pattern when:");
        System.out.println("  - Object creation depends on runtime data");
        System.out.println("  - You want to decouple object creation from usage");
        System.out.println("");
        
        System.out.println("Use Abstract Factory Pattern when:");
        System.out.println("  - System needs to work with multiple product families");
        System.out.println("  - Products are always used together");
        System.out.println("");
        
        System.out.println("Use Singleton Pattern when:");
        System.out.println("  - Only one instance should exist (Database, Logger)");
        System.out.println("  - Need global point of access to object");
        System.out.println("");
        
        System.out.println("Use Facade Pattern when:");
        System.out.println("  - Complex subsystem needs simplified interface");
        System.out.println("  - Want to isolate clients from subsystem components");
    }
}
