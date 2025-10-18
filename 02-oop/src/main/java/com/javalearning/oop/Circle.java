package com.javalearning.oop;

/**
 * ⭕ Circle Class - Demonstrates Concrete Implementation
 * 
 * This class shows:
 * - Extending abstract class
 * - Implementing abstract methods
 * - Method overriding
 * - Polymorphic behavior
 */
public class Circle extends Shape {
    private double radius;
    
    // Constants
    public static final double MIN_RADIUS = 0.1;
    
    // Constructors
    public Circle(double x, double y, double radius, String color) {
        super(x, y, color);
        setRadius(radius);
    }
    
    public Circle(double radius) {
        super();
        setRadius(radius);
    }
    
    public Circle(double x, double y, double radius) {
        this(x, y, radius, DEFAULT_COLOR);
    }
    
    // Getter and Setter
    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double radius) {
        if (radius < MIN_RADIUS) {
            throw new IllegalArgumentException(
                String.format("Radius must be at least %.1f", MIN_RADIUS));
        }
        this.radius = radius;
    }
    
    // Implement abstract methods from Shape
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    
    @Override
    public String getShapeType() {
        return "Circle";
    }
    
    // Implement interface method
    @Override
    public void resize(int newSize) {
        double oldRadius = this.radius;
        setRadius(newSize);
        System.out.printf("Circle resized: radius %.1f → %.1f%n", oldRadius, radius);
    }
    
    // Override draw method with circle-specific behavior
    @Override
    public void draw(String color) {
        System.out.printf("🔵 Drawing %s circle with radius %.1f at (%.1f, %.1f) using %s color%n", 
                         isFilled() ? "filled" : "outline", radius, getX(), getY(), color);
        
        // ASCII art representation for small circles
        if (radius <= 3) {
            drawAsciiCircle();
        }
    }
    
    // Circle-specific methods
    public double getDiameter() {
        return 2 * radius;
    }
    
    public double getCircumference() {
        return getPerimeter(); // Same as perimeter for circle
    }
    
    public boolean containsPoint(double px, double py) {
        double distance = Math.sqrt(Math.pow(px - getX(), 2) + Math.pow(py - getY(), 2));
        return distance <= radius;
    }
    
    public Circle scale(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("Scale factor must be positive");
        }
        
        Circle scaledCircle = new Circle(getX(), getY(), radius * factor, getColor());
        scaledCircle.setFilled(isFilled());
        
        System.out.printf("Created scaled circle: radius %.1f → %.1f (factor: %.2f)%n", 
                         radius, radius * factor, factor);
        
        return scaledCircle;
    }
    
    // Private helper method for ASCII art
    private void drawAsciiCircle() {
        int size = (int) (radius * 2 + 1);
        int center = size / 2;
        
        System.out.println("ASCII representation:");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                double distance = Math.sqrt(Math.pow(i - center, 2) + Math.pow(j - center, 2));
                
                if (isFilled()) {
                    System.out.print(distance <= radius ? "●" : " ");
                } else {
                    System.out.print(Math.abs(distance - radius) <= 0.5 ? "○" : " ");
                }
            }
            System.out.println();
        }
    }
    
    @Override
    public String toString() {
        return String.format("Circle[%s, radius=%.1f]", 
                           super.toString().replace("Circle[", "").replace("]", ""),
                           radius);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Circle circle = (Circle) obj;
        return Double.compare(circle.radius, radius) == 0 &&
               Double.compare(circle.getX(), getX()) == 0 &&
               Double.compare(circle.getY(), getY()) == 0;
    }
    
    @Override
    public int hashCode() {
        return (int) (radius * 1000 + getX() * 100 + getY() * 10);
    }
    
    // Static factory methods
    public static Circle createUnitCircle() {
        return new Circle(0, 0, 1.0, "BLUE");
    }
    
    public static Circle createCircleFromDiameter(double diameter) {
        return new Circle(diameter / 2);
    }
    
    public static Circle createCircleFromArea(double area) {
        double radius = Math.sqrt(area / Math.PI);
        return new Circle(radius);
    }
}