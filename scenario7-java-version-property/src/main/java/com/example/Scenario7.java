package com.example;

/**
 * Scenario 7: Tests property indirection ${java.version}
 * Expected Language Level: 17
 */
public class Scenario7 {
    
    public static String testFeature() {
        // Using text blocks (Java 15+) which should work in 17
        String message = """
                Scenario 7: Java Version Property
                Expected Java Version: 17
                Uses ${java.version} from parent
                """;
        
        return message;
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 7: Java Version Property (${java.version})");
        System.out.println("Expected IDEA Language Level: 17");
        System.out.println(testFeature());
    }
}
