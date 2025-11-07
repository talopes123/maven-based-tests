package com.example;

/**
 * Scenario 4: Tests override - Child overrides parent's Java 17 to Java 21
 * Expected Language Level: 21 (not 17 from parent)
 */
public class Scenario4 {
    
    // Java 21 feature: Record patterns
    public record Config(String name, int value) {}
    
    public static String testFeature(Object obj) {
        // Pattern matching with records (Java 21)
        if (obj instanceof Config(String name, int value)) {
            return "Config: name=" + name + ", value=" + value;
        }
        return "Not a Config";
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 4: Child Override (Parent=17, Child overrides to 21)");
        System.out.println("Expected IDEA Language Level: 21 (NOT 17)");
        
        Config config = new Config("test", 42);
        System.out.println(testFeature(config));
    }
}
