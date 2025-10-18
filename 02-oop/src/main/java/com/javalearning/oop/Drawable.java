package com.javalearning.oop;

/**
 * 🏛️ Drawable Interface - Demonstrates Interface Definition
 * 
 * This interface shows:
 * - Abstract method declarations
 * - Default methods (Java 8+)
 * - Static methods in interfaces (Java 8+)
 * - Constants in interfaces
 */
public interface Drawable {
    // Constants (implicitly public, static, final)
    String DEFAULT_COLOR = "BLACK";
    int DEFAULT_SIZE = 10;
    
    // Abstract methods (implicitly public and abstract)
    void draw();
    void draw(String color);
    void resize(int newSize);
    double getArea();
    
    // Default method (Java 8+)
    default void drawWithBorder() {
        System.out.println("Drawing border around the shape...");
        draw(); // Call the abstract method
        System.out.println("Border complete.");
    }
    
    // Default method with implementation
    default void printInfo() {
        System.out.printf("Shape: %s, Area: %.2f, Color: %s%n", 
                         getClass().getSimpleName(), getArea(), DEFAULT_COLOR);
    }
    
    // Static method in interface (Java 8+)
    static void printDrawingInstructions() {
        System.out.println("📋 Drawing Instructions:");
        System.out.println("1. Call draw() method to render the shape");
        System.out.println("2. Use draw(color) to specify a color");
        System.out.println("3. Use resize(size) to change dimensions");
        System.out.println("4. Call getArea() to calculate area");
    }
    
    // Static utility method
    static String formatArea(double area) {
        return String.format("%.2f square units", area);
    }
}