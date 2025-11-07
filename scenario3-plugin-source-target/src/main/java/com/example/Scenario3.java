package com.example;

/**
 * Scenario 3: Tests Java 11 features
 * Expected Language Level: 11
 */
public class Scenario3 {
    
    // Java 11 feature: var in lambda parameters
    public static String testFeature() {
        // Using var with lambda (Java 11)
        java.util.function.Function<String, String> processor = (var input) -> {
            return "Processed: " + input.toUpperCase();
        };
        
        return processor.apply("scenario 3");
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 3: Plugin with Source=11, Target=11");
        System.out.println("Expected IDEA Language Level: 11");
        System.out.println(testFeature());
    }
}
