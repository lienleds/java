package com.javalearning.oop;

/**
 * 🎭 Person Class - Demonstrates Encapsulation
 * 
 * This class shows:
 * - Private fields (data hiding)
 * - Public getters and setters
 * - Constructors (default and parameterized)
 * - Method overriding (toString, equals, hashCode)
 * - Data validation
 */
public class Person {
    // Private fields (encapsulation)
    private String name;
    private int age;
    private String email;
    private String address;
    
    // Class variable (shared by all instances)
    private static int personCount = 0;
    
    // Constants
    public static final int MIN_AGE = 0;
    public static final int MAX_AGE = 150;
    
    // Default constructor
    public Person() {
        this("Unknown", 0, "no-email@example.com", "No address");
    }
    
    // Parameterized constructor
    public Person(String name, int age) {
        this(name, age, "no-email@example.com", "No address");
    }
    
    // Full constructor with validation
    public Person(String name, int age, String email, String address) {
        setName(name);
        setAge(age);
        setEmail(email);
        setAddress(address);
        personCount++; // Increment count when person is created
    }
    
    // Copy constructor
    public Person(Person other) {
        this(other.name, other.age, other.email, other.address);
    }
    
    // Getter methods (accessors)
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getAddress() {
        return address;
    }
    
    // Static method to get person count
    public static int getPersonCount() {
        return personCount;
    }
    
    // Setter methods (mutators) with validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name.trim();
    }
    
    public void setAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException(
                String.format("Age must be between %d and %d", MIN_AGE, MAX_AGE));
        }
        this.age = age;
    }
    
    public void setEmail(String email) {
        if (email == null || !isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }
    
    public void setAddress(String address) {
        this.address = (address != null) ? address : "No address";
    }
    
    // Business methods
    public boolean isAdult() {
        return age >= 18;
    }
    
    public boolean isMinor() {
        return age < 18;
    }
    
    public boolean isSenior() {
        return age >= 65;
    }
    
    public String getAgeCategory() {
        if (age < 13) return "Child";
        if (age < 20) return "Teenager";
        if (age < 65) return "Adult";
        return "Senior";
    }
    
    // Instance method that uses instance variables
    public void introduce() {
        System.out.printf("Hi, I'm %s, %d years old. Contact me at %s%n", 
                         name, age, email);
    }
    
    // Method with parameters
    public void celebrateBirthday() {
        age++;
        System.out.printf("%s is now %d years old! 🎉%n", name, age);
    }
    
    public void relocate(String newAddress) {
        String oldAddress = this.address;
        setAddress(newAddress);
        System.out.printf("%s moved from '%s' to '%s'%n", name, oldAddress, newAddress);
    }
    
    // Private helper method
    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
    
    // Override Object methods
    @Override
    public String toString() {
        return String.format("Person{name='%s', age=%d, email='%s', address='%s'}", 
                           name, age, email, address);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Person person = (Person) obj;
        return age == person.age &&
               name.equals(person.name) &&
               email.equals(person.email);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode() + age + email.hashCode();
    }
    
    // Static method (belongs to class, not instance)
    public static Person createChild(String name, int age) {
        if (age >= 18) {
            throw new IllegalArgumentException("Child must be under 18");
        }
        return new Person(name, age, "child@parent.email", "Parent's address");
    }
    
    public static Person createAdult(String name, int age, String email) {
        if (age < 18) {
            throw new IllegalArgumentException("Adult must be 18 or older");
        }
        return new Person(name, age, email, "TBD");
    }
}