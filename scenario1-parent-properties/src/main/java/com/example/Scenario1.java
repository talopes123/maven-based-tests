package com.example;

/**
 * Scenario 1: Tests Java 17 features
 * Expected Language Level: 17
 */
public class Scenario1 {
    
    // Java 17 feature: Pattern matching for switch (preview in 17)
    public static String testFeature(Object obj) {
        // Using text blocks (Java 15+) which should work in 17
        String message = """
                Scenario 1: Parent Properties
                Expected Java Version: 17
                Feature: Text blocks (Java 15+)
                """;
        
        return message + " - Object type: " + obj.getClass().getSimpleName();
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 1: Parent Properties (maven.compiler.release=17)");
        System.out.println("Expected IDEA Language Level: 17");
        System.out.println(testFeature("test"));
    }
}
