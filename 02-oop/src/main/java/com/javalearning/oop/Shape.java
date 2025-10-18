package com.javalearning.oop;

/**
 * 🎨 Shape Abstract Class - Demonstrates Abstract Classes
 * 
 * This abstract class shows:
 * - Abstract methods (must be implemented by subclasses)
 * - Concrete methods (inherited by subclasses)
 * - Abstract class cannot be instantiated
 * - Can have constructors, fields, and concrete methods
 */
public abstract class Shape implements Drawable {
    // Protected fields (accessible to subclasses)
    protected String color;
    protected double x, y; // Position coordinates
    protected boolean filled;
    
    // Static counter for all shapes
    private static int shapeCount = 0;
    private final int shapeId;
    
    // Constructor
    public Shape(double x, double y, String color) {
        this.x = x;
        this.y = y;
        this.color = color != null ? color : DEFAULT_COLOR;
        this.filled = false;
        this.shapeId = ++shapeCount;
        
        System.out.printf("Shape #%d created at (%.1f, %.1f) with color %s%n", 
                         shapeId, x, y, this.color);
    }
    
    // Default constructor
    public Shape() {
        this(0, 0, DEFAULT_COLOR);
    }
    
    // Concrete methods (inherited by all subclasses)
    public void move(double newX, double newY) {
        System.out.printf("Moving shape from (%.1f, %.1f) to (%.1f, %.1f)%n", 
                         x, y, newX, newY);
        this.x = newX;
        this.y = newY;
    }
    
    public void setColor(String color) {
        String oldColor = this.color;
        this.color = color != null ? color : DEFAULT_COLOR;
        System.out.printf("Shape color changed from %s to %s%n", oldColor, this.color);
    }
    
    public void setFilled(boolean filled) {
        this.filled = filled;
        System.out.printf("Shape is now %s%n", filled ? "filled" : "outline only");
    }
    
    // Getters
    public String getColor() { return color; }
    public double getX() { return x; }
    public double getY() { return y; }
    public boolean isFilled() { return filled; }
    public int getShapeId() { return shapeId; }
    public static int getShapeCount() { return shapeCount; }
    
    // Abstract methods (must be implemented by concrete subclasses)
    public abstract double getPerimeter();
    public abstract String getShapeType();
    
    // Implement some interface methods with default behavior
    @Override
    public void draw() {
        draw(this.color);
    }
    
    @Override
    public void draw(String color) {
        System.out.printf("🎨 Drawing %s %s at (%.1f, %.1f) with color %s%n", 
                         filled ? "filled" : "outline", 
                         getShapeType(), x, y, color);
    }
    
    // Override the default interface method
    @Override
    public void printInfo() {
        System.out.printf("Shape ID: %d, Type: %s, Position: (%.1f, %.1f), " +
                         "Color: %s, Filled: %b, Area: %s, Perimeter: %.2f%n",
                         shapeId, getShapeType(), x, y, color, filled, 
                         Drawable.formatArea(getArea()), getPerimeter());
    }
    
    // Template method pattern - defines algorithm, subclasses implement steps
    public final void displayCompleteInfo() {
        System.out.println("=".repeat(50));
        System.out.printf("📊 %s Information%n", getShapeType().toUpperCase());
        System.out.println("-".repeat(50));
        printInfo();
        System.out.printf("Mathematical properties:%n");
        System.out.printf("  Area: %s%n", Drawable.formatArea(getArea()));
        System.out.printf("  Perimeter: %.2f units%n", getPerimeter());
        System.out.println("=".repeat(50));
    }
    
    @Override
    public String toString() {
        return String.format("%s[id=%d, pos=(%.1f,%.1f), color=%s, filled=%b]", 
                           getShapeType(), shapeId, x, y, color, filled);
    }
}