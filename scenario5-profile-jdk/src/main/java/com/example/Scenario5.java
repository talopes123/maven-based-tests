package com.example;

/**
 * Scenario 5: Tests profile activation
 * Expected Language Level: 21 (when profile active), 17 (when profile inactive)
 */
public class Scenario5 {
    
    // Java 21 feature: Record patterns (only works if profile is active)
    public record Data(String key, int value) {}
    
    public static String testFeature(Object obj) {
        // Pattern matching with records (Java 21)
        if (obj instanceof Data(String key, int value)) {
            return "Data: key=" + key + ", value=" + value;
        }
        return "Not Data";
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 5: Profile JDK Activated");
        System.out.println("Expected IDEA Language Level: 21 (if profile active) or 17 (if inactive)");
        System.out.println("To test: Toggle 'java21-profile' in Maven tool window");
        
        Data data = new Data("test", 100);
        System.out.println(testFeature(data));
    }
}
