package com.example;

/**
 * Scenario 2: Tests Java 21 features
 * Expected Language Level: 21
 */
public class Scenario2 {
    
    // Java 21 feature: Record patterns (JEP 440)
    public record Point(int x, int y) {}
    
    public static String testFeature(Object obj) {
        // Pattern matching with records (Java 21)
        if (obj instanceof Point(int x, int y)) {
            return "Point coordinates: x=" + x + ", y=" + y;
        }
        return "Not a Point";
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 2: Plugin with Release=21");
        System.out.println("Expected IDEA Language Level: 21");
        
        Point p = new Point(10, 20);
        System.out.println(testFeature(p));
    }
}
