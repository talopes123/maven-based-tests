package com.example;

/**
 * Scenario 6: Tests pluginManagement inheritance
 * Expected Language Level: 17
 */
public class Scenario6 {
    
    public static String testFeature() {
        // Using text blocks (Java 15+) which should work in 17
        String message = """
                Scenario 6: Plugin Management
                Expected Java Version: 17
                Inherits from parent's pluginManagement
                """;
        
        return message;
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 6: Plugin Management");
        System.out.println("Expected IDEA Language Level: 17");
        System.out.println(testFeature());
    }
}
