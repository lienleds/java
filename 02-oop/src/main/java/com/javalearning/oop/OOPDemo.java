package com.javalearning.oop;

/**
 * 🏛️ OOP Demo - Comprehensive Object-Oriented Programming Examples
 * 
 * This class demonstrates all major OOP concepts:
 * - Encapsulation (data hiding)
 * - Inheritance (extending classes)
 * - Polymorphism (method overriding and overloading)
 * - Abstraction (abstract classes and interfaces)
 * - Composition and Association
 * - Static vs Instance members
 * 
 * @author Java Learning Repository
 * @version 1.0
 */
public class OOPDemo {
    
    public static void main(String[] args) {
        System.out.println("🏛️ OBJECT-ORIENTED PROGRAMMING DEMO");
        System.out.println("=".repeat(60));
        
        demonstrateEncapsulation();
        demonstrateInheritance();
        demonstratePolymorphism();
        demonstrateAbstraction();
        demonstrateInterfaces();
        demonstrateComposition();
        demonstrateStaticVsInstance();
        
        System.out.println("\n✅ OOP Demo Completed!");
        System.out.println("🚀 Ready to explore Collections and Advanced Features!");
    }
    
    /**
     * 🔒 Demonstrates Encapsulation - Data Hiding and Access Control
     */
    public static void demonstrateEncapsulation() {
        System.out.println("\n🔒 ENCAPSULATION DEMO");
        System.out.println("-".repeat(25));
        
        System.out.println("📝 Creating Person objects with encapsulated data:");
        
        // Creating objects using different constructors
        Person person1 = new Person();
        System.out.println("Default person: " + person1);
        
        Person person2 = new Person("Alice Johnson", 28, 
                                   "alice.johnson@email.com", "123 Main St");
        System.out.println("Parameterized person: " + person2);
        
        // Demonstrate getter and setter methods
        System.out.println("\n🔄 Using Getters and Setters:");
        System.out.printf("Name: %s, Age: %d, Email: %s%n", 
                         person2.getName(), person2.getAge(), person2.getEmail());
        
        // Data validation through setters
        System.out.println("\n✅ Data Validation:");
        try {
            person2.setAge(30);
            System.out.printf("Age updated successfully: %d%n", person2.getAge());
            
            person2.setEmail("alice.updated@newemail.com");
            System.out.printf("Email updated successfully: %s%n", person2.getEmail());
            
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Validation error: " + e.getMessage());
        }
        
        // Test invalid data
        System.out.println("\n❌ Testing Invalid Data:");
        try {
            person2.setAge(-5); // This should fail
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
        
        try {
            person2.setEmail("invalid-email"); // This should fail
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
        
        // Demonstrate business methods
        System.out.println("\n🎯 Business Logic Methods:");
        person2.introduce();
        System.out.printf("Is adult: %b%n", person2.isAdult());
        System.out.printf("Age category: %s%n", person2.getAgeCategory());
        
        person2.celebrateBirthday();
        person2.relocate("456 Oak Avenue");
        
        // Static methods and fields
        System.out.println("\n📊 Static Members:");
        System.out.printf("Total persons created: %d%n", Person.getPersonCount());
        
        Person child = Person.createChild("Tommy", 10);
        Person adult = Person.createAdult("Dr. Smith", 45, "dr.smith@hospital.com");
        System.out.printf("Total persons after factory methods: %d%n", Person.getPersonCount());
    }
    
    /**
     * 🧬 Demonstrates Inheritance - Code Reuse and Extension
     */
    public static void demonstrateInheritance() {
        System.out.println("\n🧬 INHERITANCE DEMO");
        System.out.println("-".repeat(20));
        
        System.out.println("👨‍🎓 Creating Student objects (inherits from Person):");
        
        // Create students using different constructors
        Student student1 = new Student();
        student1.setMajor("Computer Science");
        System.out.println("Default student: " + student1);
        
        Student student2 = new Student("Bob Wilson", 20, "bob.wilson@university.edu", "Engineering");
        System.out.println("Parameterized student: " + student2);
        
        // Demonstrate inherited methods
        System.out.println("\n🔄 Inherited Methods from Person:");
        student2.introduce(); // This calls the overridden version
        
        // Demonstrate new Student-specific methods
        System.out.println("\n🎓 Student-Specific Methods:");
        student2.enrollInCourse("Data Structures", 3);
        student2.enrollInCourse("Algorithms", 3);
        student2.enrollInCourse("Database Systems", 3);
        
        student2.updateGpa(3.7);
        
        System.out.printf("Academic Level: %s%n", student2.getAcademicLevel());
        System.out.printf("Credits Completed: %d%n", student2.getCreditsCompleted());
        System.out.printf("Credits Needed for Graduation: %d%n", student2.getCreditsNeededForGraduation());
        System.out.printf("Eligible for Graduation: %b%n", student2.isEligibleForGraduation());
        System.out.printf("On Dean's List: %b%n", student2.isOnDeansList());
        
        // Method overloading in Student class
        System.out.println("\n🔄 Method Overloading:");
        student2.introduce(false); // Parent version
        System.out.println();
        student2.introduce(true);  // Student version with academic info
        
        // Constructor chaining and super() calls
        System.out.println("\n🔗 Constructor Chaining:");
        Student transferStudent = Student.createTransferStudent("Sarah Chen", 21, 
                                                               "Mathematics", 3.8, 45);
        
        // Method overriding demonstration
        System.out.println("\n🔄 Method Overriding:");
        transferStudent.celebrateBirthday(); // Calls both parent and child versions
        
        // Polymorphism preview - Student IS-A Person
        System.out.println("\n🎭 IS-A Relationship (Polymorphism Preview):");
        Person polymorphicStudent = new Student("Charlie Davis", 19, 
                                               "charlie@university.edu", "Physics");
        
        System.out.println("Treating Student as Person:");
        polymorphicStudent.introduce(); // Calls Student's overridden method!
        System.out.printf("Type: %s%n", polymorphicStudent.getClass().getSimpleName());
        
        // Graduation scenario
        System.out.println("\n🎓 Graduation Scenario:");
        Student graduatingStudent = Student.createFreshman("Emma Thompson", 18, "Business");
        
        // Simulate completing courses
        graduatingStudent.setCreditsCompleted(120);
        graduatingStudent.setGpa(3.5);
        graduatingStudent.graduate();
    }
    
    /**
     * 🎭 Demonstrates Polymorphism - One Interface, Multiple Forms
     */
    public static void demonstratePolymorphism() {
        System.out.println("\n🎭 POLYMORPHISM DEMO");
        System.out.println("-".repeat(22));
        
        System.out.println("🔄 Runtime Polymorphism (Method Overriding):");
        
        // Create array of Person references pointing to different objects
        Person[] people = {
            new Person("John Doe", 35, "john@email.com", "123 Main St"),
            new Student("Jane Smith", 20, "jane@university.edu", "Computer Science"),
            new Student("Mike Johnson", 22, "mike@university.edu", "Mathematics")
        };
        
        // Polymorphic method calls - same method, different behavior
        System.out.println("\nPolymorphic method calls:");
        for (int i = 0; i < people.length; i++) {
            System.out.printf("\nPerson %d (%s):%n", i + 1, people[i].getClass().getSimpleName());
            people[i].introduce(); // Different behavior based on actual object type
            
            // Runtime type checking
            if (people[i] instanceof Student) {
                Student student = (Student) people[i]; // Downcasting
                System.out.printf("  Student ID: %s, Major: %s, GPA: %.2f%n", 
                                 student.getStudentId(), student.getMajor(), student.getGpa());
            }
        }
        
        // Method overloading (Compile-time polymorphism)
        System.out.println("\n🔄 Compile-time Polymorphism (Method Overloading):");
        
        PolymorphismExample poly = new PolymorphismExample();
        
        System.out.println("Same method name, different parameters:");
        poly.display("Hello World");
        poly.display(42);
        poly.display(3.14159);
        poly.display("Java", "Programming");
        poly.display(new String[]{"Array", "of", "Strings"});
        
        // Dynamic method dispatch
        System.out.println("\n🚀 Dynamic Method Dispatch:");
        
        Person dynamicPerson;
        
        // Same reference, different objects
        dynamicPerson = new Person("Alice", 30, "alice@email.com", "Address 1");
        System.out.print("Person object: ");
        dynamicPerson.introduce();
        
        dynamicPerson = new Student("Bob", 21, "bob@uni.edu", "Physics");
        System.out.print("Student object: ");
        dynamicPerson.introduce(); // Calls Student's version!
        
        // instanceof operator for type checking
        System.out.println("\n🔍 Runtime Type Checking:");
        for (Person person : people) {
            System.out.printf("%s is:%n", person.getName());
            System.out.printf("  Person: %b%n", person instanceof Person);
            System.out.printf("  Student: %b%n", person instanceof Student);
            System.out.printf("  Object: %b%n", person instanceof Object);
        }
    }
    
    /**
     * 🎨 Demonstrates Abstraction - Abstract Classes
     */
    public static void demonstrateAbstraction() {
        System.out.println("\n🎨 ABSTRACTION DEMO");
        System.out.println("-".repeat(20));
        
        System.out.println("🔹 Abstract Classes and Methods:");
        
        // Cannot instantiate abstract class
        // Shape shape = new Shape(); // This would cause compilation error
        
        // But can create concrete subclasses
        Circle circle1 = new Circle(0, 0, 5.0, "RED");
        Circle circle2 = new Circle(3.0);
        
        System.out.println("\n📊 Shape Information:");
        circle1.displayCompleteInfo();
        
        System.out.println("\n🎯 Abstract Method Implementation:");
        System.out.printf("Circle 1 - Area: %.2f, Perimeter: %.2f%n", 
                         circle1.getArea(), circle1.getPerimeter());
        System.out.printf("Circle 2 - Area: %.2f, Perimeter: %.2f%n", 
                         circle2.getArea(), circle2.getPerimeter());
        
        System.out.println("\n🔄 Inherited Concrete Methods:");
        circle1.move(10, 15);
        circle1.setColor("BLUE");
        circle1.setFilled(true);
        
        System.out.println("\n🎨 Drawing Shapes:");
        circle1.draw();
        circle1.drawWithBorder(); // From interface default method
        
        // Polymorphism with abstract class
        System.out.println("\n🎭 Polymorphism with Abstract Class:");
        Shape[] shapes = {
            new Circle(2, 3, 4.0, "GREEN"),
            new Circle(0, 0, 2.5, "YELLOW"),
            Circle.createUnitCircle()
        };
        
        System.out.println("Polymorphic operations on shapes:");
        for (int i = 0; i < shapes.length; i++) {
            System.out.printf("\nShape %d (%s):%n", i + 1, shapes[i].getShapeType());
            shapes[i].printInfo();
            shapes[i].draw();
        }
        
        // Template method pattern
        System.out.println("\n📋 Template Method Pattern:");
        System.out.println("displayCompleteInfo() defines the algorithm,");
        System.out.println("subclasses provide specific implementations:");
        
        for (Shape shape : shapes) {
            shape.displayCompleteInfo();
        }
    }
    
    /**
     * 🏛️ Demonstrates Interfaces - Contracts and Multiple Inheritance
     */
    public static void demonstrateInterfaces() {
        System.out.println("\n🏛️ INTERFACES DEMO");
        System.out.println("-".repeat(19));
        
        System.out.println("📋 Interface Implementation:");
        
        // Interface reference pointing to implementing class
        Drawable drawable1 = new Circle(1, 1, 3.0, "PURPLE");
        Drawable drawable2 = Circle.createCircleFromArea(50.0);
        
        System.out.println("\n🎨 Interface Methods:");
        drawable1.draw();
        drawable1.draw("ORANGE");
        drawable1.resize(8);
        
        System.out.printf("Area: %s%n", Drawable.formatArea(drawable1.getArea()));
        
        System.out.println("\n🔧 Default Methods:");
        drawable1.drawWithBorder();
        drawable1.printInfo();
        
        System.out.println("\n⚡ Static Interface Methods:");
        Drawable.printDrawingInstructions();
        
        // Interface constants
        System.out.println("\n📏 Interface Constants:");
        System.out.printf("Default color: %s%n", Drawable.DEFAULT_COLOR);
        System.out.printf("Default size: %d%n", Drawable.DEFAULT_SIZE);
        
        // Multiple interface implementation simulation
        System.out.println("\n🔗 Multiple Interface Implementation:");
        System.out.println("Circle implements Drawable interface");
        System.out.println("Could also implement Comparable, Serializable, etc.");
        
        // Interface polymorphism
        System.out.println("\n🎭 Interface Polymorphism:");
        Drawable[] drawables = {
            new Circle(0, 0, 2.0, "RED"),
            new Circle(5, 5, 1.5, "BLUE"),
            Circle.createUnitCircle()
        };
        
        System.out.println("Drawing all shapes through interface reference:");
        for (Drawable d : drawables) {
            d.draw();
            System.out.printf("  Area: %s%n", Drawable.formatArea(d.getArea()));
        }
        
        // Functional interface preview (for lambda expressions later)
        System.out.println("\n⚡ Interface Evolution:");
        System.out.println("• Java 8+: Default and static methods in interfaces");
        System.out.println("• Functional interfaces enable lambda expressions");
        System.out.println("• Interfaces can have private methods (Java 9+)");
    }
    
    /**
     * 🔗 Demonstrates Composition and Association
     */
    public static void demonstrateComposition() {
        System.out.println("\n🔗 COMPOSITION AND ASSOCIATION DEMO");
        System.out.println("-".repeat(40));
        
        // Create a simple University class to demonstrate composition
        University university = new University("Tech University");
        
        // Add students (association - university HAS students)
        Student student1 = Student.createFreshman("Alice Cooper", 18, "Computer Science");
        Student student2 = Student.createFreshman("Bob Dylan", 19, "Mathematics");
        Student student3 = Student.createTransferStudent("Carol King", 21, "Physics", 3.5, 30);
        
        university.addStudent(student1);
        university.addStudent(student2);
        university.addStudent(student3);
        
        System.out.println("\n🏫 University Information:");
        university.displayInfo();
        
        System.out.println("\n📊 University Statistics:");
        university.displayStatistics();
        
        // Demonstrate relationship types
        System.out.println("\n🔗 Relationship Types:");
        System.out.println("• Composition (HAS-A): University HAS Students");
        System.out.println("• Association: Students are associated with University");
        System.out.println("• Aggregation: Students can exist without University");
        System.out.println("• Inheritance (IS-A): Student IS-A Person");
    }
    
    /**
     * ⚡ Demonstrates Static vs Instance Members
     */
    public static void demonstrateStaticVsInstance() {
        System.out.println("\n⚡ STATIC VS INSTANCE MEMBERS DEMO");
        System.out.println("-".repeat(40));
        
        System.out.println("📊 Static Members (Class-level):");
        
        // Static variables are shared by all instances
        System.out.printf("Initial person count: %d%n", Person.getPersonCount());
        System.out.printf("Initial shape count: %d%n", Shape.getShapeCount());
        
        // Create some objects
        Person p1 = new Person("Person 1", 25, "p1@email.com", "Address 1");
        Person p2 = new Person("Person 2", 30, "p2@email.com", "Address 2");
        Circle c1 = new Circle(1.0);
        Circle c2 = new Circle(2.0);
        
        System.out.printf("After creating objects - Person count: %d, Shape count: %d%n", 
                         Person.getPersonCount(), Shape.getShapeCount());
        
        System.out.println("\n🏭 Static Factory Methods:");
        Circle unitCircle = Circle.createUnitCircle();
        Circle areaCircle = Circle.createCircleFromArea(100);
        Person child = Person.createChild("Little Johnny", 8);
        
        System.out.printf("Final counts - Person: %d, Shape: %d%n", 
                         Person.getPersonCount(), Shape.getShapeCount());
        
        System.out.println("\n🔍 Instance vs Static Access:");
        System.out.println("Instance variables: unique per object");
        System.out.printf("p1 name: %s, p2 name: %s%n", p1.getName(), p2.getName());
        
        System.out.println("Static variables: shared by all objects");
        System.out.printf("Person.getPersonCount(): %d%n", Person.getPersonCount());
        // Could also access via instance: p1.getPersonCount() (not recommended)
        
        System.out.println("\n📏 Constants:");
        System.out.printf("Person.MIN_AGE: %d, Person.MAX_AGE: %d%n", 
                         Person.MIN_AGE, Person.MAX_AGE);
        System.out.printf("Drawable.DEFAULT_COLOR: %s%n", Drawable.DEFAULT_COLOR);
        System.out.printf("Circle.MIN_RADIUS: %.1f%n", Circle.MIN_RADIUS);
    }
    
    // ========================================
    // HELPER CLASSES FOR DEMONSTRATIONS
    // ========================================
    
    /**
     * Helper class to demonstrate method overloading
     */
    static class PolymorphismExample {
        
        public void display(String message) {
            System.out.printf("String: %s%n", message);
        }
        
        public void display(int number) {
            System.out.printf("Integer: %d%n", number);
        }
        
        public void display(double number) {
            System.out.printf("Double: %.3f%n", number);
        }
        
        public void display(String first, String second) {
            System.out.printf("Two Strings: %s + %s = %s%n", first, second, first + second);
        }
        
        public void display(String[] array) {
            System.out.printf("String Array: [%s]%n", String.join(", ", array));
        }
    }
    
    /**
     * Helper class to demonstrate composition
     */
    static class University {
        private String name;
        private java.util.List<Student> students;
        
        public University(String name) {
            this.name = name;
            this.students = new java.util.ArrayList<>();
        }
        
        public void addStudent(Student student) {
            students.add(student);
            System.out.printf("Student %s enrolled in %s%n", student.getName(), name);
        }
        
        public void displayInfo() {
            System.out.printf("University: %s%n", name);
            System.out.printf("Total Students: %d%n", students.size());
            
            for (int i = 0; i < students.size(); i++) {
                System.out.printf("  %d. %s (%s) - %s%n", 
                                 i + 1, students.get(i).getName(), 
                                 students.get(i).getStudentId(),
                                 students.get(i).getMajor());
            }
        }
        
        public void displayStatistics() {
            if (students.isEmpty()) {
                System.out.println("No students enrolled.");
                return;
            }
            
            double totalGpa = 0;
            int totalCredits = 0;
            
            for (Student student : students) {
                totalGpa += student.getGpa();
                totalCredits += student.getCreditsCompleted();
            }
            
            System.out.printf("Average GPA: %.2f%n", totalGpa / students.size());
            System.out.printf("Average Credits: %.1f%n", (double) totalCredits / students.size());
        }
    }
}