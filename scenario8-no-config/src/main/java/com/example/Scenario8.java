package com.example;

/**
 * Scenario 8: Tests no explicit Java version configuration
 * Expected Language Level: Whatever IDEA's project SDK or Maven default is
 */
public class Scenario8 {
    
    public static String testFeature() {
        // Using basic features that work in most Java versions
        return "Scenario 8: No explicit Java configuration - using system default";
    }
    
    public static void main(String[] args) {
        System.out.println("Scenario 8: No Config");
        System.out.println("Expected IDEA Language Level: System default (project SDK)");
        System.out.println("Actual runtime: " + System.getProperty("java.version"));
        System.out.println(testFeature());
    }
}
