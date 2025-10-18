package methods;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

/**
 * Comprehensive demonstration of Java methods including:
 * - Method declaration and syntax
 * - Parameters and return types
 * - Method overloading
 * - Static vs instance methods
 * - Variable arguments (varargs)
 * - Recursion
 * - Method scope and visibility
 * - Best practices and design patterns
 * - Practical examples
 */
public class MethodsDemo {

    // Static variables for demonstration
    private static final String COMPANY_NAME = "Java Learning Corp";
    private static int staticCounter = 0;
    
    // Instance variables
    private String instanceName;
    private int instanceCounter = 0;

    // Constructor
    public MethodsDemo(String name) {
        this.instanceName = name;
        staticCounter++;
        System.out.println("Created MethodsDemo instance: " + name);
    }

    public static void main(String[] args) {
        System.out.println("=== Java Methods Comprehensive Demo ===");
        System.out.println();

        // Create instance for demonstration
        MethodsDemo demo = new MethodsDemo("MainDemo");
        
        // Demonstrate all method concepts
        demonstrateBasicMethods();
        System.out.println("=".repeat(50));
        System.out.println();

        demo.demonstrateInstanceMethods();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstrateMethodParameters();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstrateReturnTypes();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstrateMethodOverloading();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstrateVarArgs();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstrateRecursion();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstrateAccessModifiers();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstrateMethodScope();
        System.out.println("=".repeat(50));
        System.out.println();

        demonstratePracticalExamples();

        System.out.println();
        System.out.println("=== End of Methods Demo ===");
    }

    /**
     * Demonstrates basic method declaration and calling
     */
    private static void demonstrateBasicMethods() {
        System.out.println("--- Basic Method Declaration and Calling ---");
        
        // Basic method calls
        System.out.println("\n1. Simple Method Calls:");
        greetUser();
        displayMessage("Hello from a parameterized method!");
        
        // Method with return value
        System.out.println("\n2. Methods with Return Values:");
        int sum = addTwoNumbers(15, 25);
        System.out.println("Sum of 15 and 25: " + sum);
        
        String greeting = generateGreeting("Alice");
        System.out.println("Generated greeting: " + greeting);
        
        // Method composition
        System.out.println("\n3. Method Composition:");
        String formattedMessage = formatMessage(generateGreeting("Bob"), "Welcome to Java!");
        System.out.println("Formatted message: " + formattedMessage);
        
        System.out.println("\n4. Method Syntax:");
        System.out.println("Method syntax: [access_modifier] [static] return_type method_name(parameters) { ... }");
        System.out.println("• Access modifier: public, private, protected, package-private");
        System.out.println("• Static: optional keyword for class-level methods");
        System.out.println("• Return type: void for no return, or specific data type");
        System.out.println("• Method name: follows camelCase convention");
        System.out.println("• Parameters: input values (optional)");
    }

    /**
     * Demonstrates instance methods vs static methods
     */
    private void demonstrateInstanceMethods() {
        System.out.println("--- Instance Methods vs Static Methods ---");
        
        System.out.println("\n1. Instance Methods:");
        System.out.println("• Belong to object instances");
        System.out.println("• Can access instance variables and methods");
        System.out.println("• Must be called on an object");
        
        // Instance method calls
        this.incrementInstanceCounter();
        this.incrementInstanceCounter();
        System.out.println("Instance name: " + this.getInstanceName());
        System.out.println("Instance counter: " + this.getInstanceCounter());
        
        // Create another instance
        MethodsDemo demo2 = new MethodsDemo("SecondDemo");
        demo2.incrementInstanceCounter();
        demo2.incrementInstanceCounter();
        demo2.incrementInstanceCounter();
        System.out.println("Demo2 instance counter: " + demo2.getInstanceCounter());
        
        System.out.println("\n2. Static Methods:");
        System.out.println("• Belong to the class, not instances");
        System.out.println("• Cannot access instance variables directly");
        System.out.println("• Can be called without creating an object");
        System.out.println("• Shared across all instances");
        
        System.out.println("Static counter: " + getStaticCounter());
        System.out.println("Company name: " + getCompanyName());
        
        System.out.println("\n3. Key Differences:");
        System.out.println("Static method called on class: MethodsDemo.getCompanyName()");
        System.out.println("Instance method called on object: demo.getInstanceName()");
        System.out.println("Static counter (shared): " + staticCounter);
        System.out.println("Instance counters (separate): " + this.instanceCounter + ", " + demo2.instanceCounter);
    }

    /**
     * Demonstrates different types of method parameters
     */
    private static void demonstrateMethodParameters() {
        System.out.println("--- Method Parameters ---");
        
        System.out.println("\n1. Parameter Types:");
        
        // Primitive parameters (pass by value)
        System.out.println("Primitive Parameters (Pass by Value):");
        int originalInt = 10;
        System.out.println("Before method call: " + originalInt);
        modifyPrimitive(originalInt);
        System.out.println("After method call: " + originalInt + " (unchanged - pass by value)");
        
        // Object parameters (pass by reference)
        System.out.println("\nObject Parameters (Pass by Reference):");
        StringBuilder originalBuilder = new StringBuilder("Original");
        System.out.println("Before method call: " + originalBuilder);
        modifyObject(originalBuilder);
        System.out.println("After method call: " + originalBuilder + " (changed - pass by reference)");
        
        // Array parameters
        System.out.println("\nArray Parameters:");
        int[] originalArray = {1, 2, 3, 4, 5};
        System.out.println("Before method call: " + Arrays.toString(originalArray));
        modifyArray(originalArray);
        System.out.println("After method call: " + Arrays.toString(originalArray) + " (changed - arrays are objects)");
        
        // Multiple parameters
        System.out.println("\n2. Multiple Parameters:");
        String result = createPersonInfo("Alice", 25, true);
        System.out.println("Person info: " + result);
        
        // Default parameter simulation (method overloading)
        System.out.println("\n3. Default Parameters (Simulated with Overloading):");
        System.out.println(createAccount("John")); // Default values
        System.out.println(createAccount("Jane", 1000.0)); // Custom balance
        System.out.println(createAccount("Bob", 2000.0, "Premium")); // All custom
    }

    /**
     * Demonstrates different return types
     */
    private static void demonstrateReturnTypes() {
        System.out.println("--- Method Return Types ---");
        
        System.out.println("\n1. Primitive Return Types:");
        System.out.println("int: " + returnInt());
        System.out.println("double: " + returnDouble());
        System.out.println("boolean: " + returnBoolean());
        System.out.println("char: " + returnChar());
        
        System.out.println("\n2. Object Return Types:");
        System.out.println("String: " + returnString());
        System.out.println("Array: " + Arrays.toString(returnArray()));
        System.out.println("List: " + returnList());
        
        System.out.println("\n3. Void Methods:");
        System.out.println("Void methods don't return values:");
        performVoidOperation(); // No return value
        
        System.out.println("\n4. Early Returns:");
        System.out.println("Positive number check: " + checkPositive(5));
        System.out.println("Negative number check: " + checkPositive(-3));
        System.out.println("Zero check: " + checkPositive(0));
        
        System.out.println("\n5. Multiple Return Points:");
        System.out.println("Grade A: " + getLetterGrade(95));
        System.out.println("Grade B: " + getLetterGrade(85));
        System.out.println("Grade C: " + getLetterGrade(75));
        System.out.println("Grade F: " + getLetterGrade(55));
    }

    /**
     * Demonstrates method overloading
     */
    private static void demonstrateMethodOverloading() {
        System.out.println("--- Method Overloading ---");
        
        System.out.println("\n1. Same Method Name, Different Parameters:");
        
        // Overloaded calculate methods
        System.out.println("calculate(5, 3): " + calculate(5, 3));
        System.out.println("calculate(5.5, 3.2): " + calculate(5.5, 3.2));
        System.out.println("calculate(5, 3, 2): " + calculate(5, 3, 2));
        System.out.println("calculate(\"Hello\", \"World\"): " + calculate("Hello", "World"));
        
        // Overloaded print methods
        System.out.println("\n2. Different Parameter Types:");
        print(42);
        print(3.14159);
        print("Hello World");
        print(true);
        print(new int[]{1, 2, 3, 4, 5});
        
        // Constructor overloading example
        System.out.println("\n3. Constructor Overloading:");
        Person person1 = new Person("Alice");
        Person person2 = new Person("Bob", 30);
        Person person3 = new Person("Charlie", 25, "Engineer");
        
        System.out.println("Person 1: " + person1);
        System.out.println("Person 2: " + person2);
        System.out.println("Person 3: " + person3);
        
        System.out.println("\n4. Method Resolution:");
        System.out.println("Java chooses the most specific method based on parameter types");
        System.out.println("Exact match > Widening > Autoboxing > Varargs");
    }

    /**
     * Demonstrates variable arguments (varargs)
     */
    private static void demonstrateVarArgs() {
        System.out.println("--- Variable Arguments (Varargs) ---");
        
        System.out.println("\n1. Varargs Syntax: type... parameterName");
        System.out.println("• Must be the last parameter");
        System.out.println("• Can pass zero or more arguments");
        System.out.println("• Treated as an array inside the method");
        
        System.out.println("\n2. Varargs Examples:");
        
        // Sum with different number of arguments
        System.out.println("sum(): " + sum());
        System.out.println("sum(5): " + sum(5));
        System.out.println("sum(1, 2, 3): " + sum(1, 2, 3));
        System.out.println("sum(1, 2, 3, 4, 5, 6, 7, 8, 9, 10): " + sum(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        
        // String formatting with varargs
        System.out.println("\n3. Practical Use - String Formatting:");
        System.out.println(formatString("Hello %s!", "World"));
        System.out.println(formatString("Name: %s, Age: %d, Salary: %.2f", "Alice", 30, 75000.50));
        
        // Array vs varargs
        System.out.println("\n4. Array vs Varargs:");
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("With array: " + sum(numbers));
        System.out.println("With varargs: " + sum(1, 2, 3, 4, 5));
        
        // Mixed parameters
        System.out.println("\n5. Mixed Parameters:");
        System.out.println(createMessage("Error", "File not found", "Permission denied"));
        System.out.println(createMessage("Warning", "Low disk space"));
        System.out.println(createMessage("Info"));
    }

    /**
     * Demonstrates recursion
     */
    private static void demonstrateRecursion() {
        System.out.println("--- Recursion ---");
        
        System.out.println("\n1. What is Recursion:");
        System.out.println("• A method that calls itself");
        System.out.println("• Must have a base case to avoid infinite recursion");
        System.out.println("• Useful for problems that can be broken into smaller sub-problems");
        
        System.out.println("\n2. Classic Examples:");
        
        // Factorial
        System.out.println("Factorial Examples:");
        for (int i = 0; i <= 6; i++) {
            System.out.println(i + "! = " + factorial(i));
        }
        
        // Fibonacci sequence
        System.out.println("\nFibonacci Sequence:");
        System.out.print("First 10 Fibonacci numbers: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
        
        // Power calculation
        System.out.println("\nPower Calculation:");
        System.out.println("2^8 = " + power(2, 8));
        System.out.println("3^4 = " + power(3, 4));
        System.out.println("5^0 = " + power(5, 0));
        
        System.out.println("\n3. Tree Traversal Example:");
        System.out.println("Sum of digits in 12345: " + sumOfDigits(12345));
        System.out.println("Sum of digits in 987: " + sumOfDigits(987));
        
        System.out.println("\n4. String Reversal:");
        System.out.println("Reverse of 'Hello': " + reverseString("Hello"));
        System.out.println("Reverse of 'Java': " + reverseString("Java"));
        
        System.out.println("\n5. Binary Search (Recursive):");
        int[] sortedArray = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        System.out.println("Array: " + Arrays.toString(sortedArray));
        System.out.println("Search for 7: index " + binarySearchRecursive(sortedArray, 7, 0, sortedArray.length - 1));
        System.out.println("Search for 15: index " + binarySearchRecursive(sortedArray, 15, 0, sortedArray.length - 1));
        System.out.println("Search for 6: index " + binarySearchRecursive(sortedArray, 6, 0, sortedArray.length - 1));
        
        System.out.println("\n6. Performance Considerations:");
        System.out.println("• Recursion can be elegant but may have performance overhead");
        System.out.println("• Deep recursion can cause stack overflow");
        System.out.println("• Consider iterative solutions for better performance");
        
        // Performance comparison
        System.out.println("\nPerformance comparison for Fibonacci(35):");
        long startTime = System.currentTimeMillis();
        int recursiveResult = fibonacci(35);
        long recursiveTime = System.currentTimeMillis() - startTime;
        
        startTime = System.currentTimeMillis();
        int iterativeResult = fibonacciIterative(35);
        long iterativeTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Recursive: " + recursiveResult + " (" + recursiveTime + " ms)");
        System.out.println("Iterative: " + iterativeResult + " (" + iterativeTime + " ms)");
    }

    /**
     * Demonstrates access modifiers
     */
    private static void demonstrateAccessModifiers() {
        System.out.println("--- Access Modifiers ---");
        
        System.out.println("\n1. Access Modifier Types:");
        System.out.println("• public: Accessible from anywhere");
        System.out.println("• protected: Accessible within package and subclasses");
        System.out.println("• package-private (default): Accessible within same package");
        System.out.println("• private: Accessible only within same class");
        
        System.out.println("\n2. Method Visibility:");
        AccessModifierExample example = new AccessModifierExample();
        
        // Public method - accessible
        example.publicMethod();
        
        // Protected method - accessible (same package)
        example.protectedMethod();
        
        // Package-private method - accessible (same package)
        example.packagePrivateMethod();
        
        // Private method - not accessible (would cause compilation error)
        // example.privateMethod(); // Compilation error
        
        System.out.println("\n3. Best Practices:");
        System.out.println("• Use the most restrictive access modifier possible");
        System.out.println("• Make methods public only when they need to be part of the API");
        System.out.println("• Use private for internal helper methods");
        System.out.println("• Use protected for methods that subclasses might need");
        
        System.out.println("\n4. Getter and Setter Methods:");
        System.out.println("• Provide controlled access to private fields");
        System.out.println("• Allow validation and processing during access");
        
        example.setAge(25);
        System.out.println("Age set to: " + example.getAge());
        
        try {
            example.setAge(-5); // This should trigger validation
        } catch (IllegalArgumentException e) {
            System.out.println("Validation caught: " + e.getMessage());
        }
    }

    /**
     * Demonstrates method scope and variable visibility
     */
    private static void demonstrateMethodScope() {
        System.out.println("--- Method Scope and Variable Visibility ---");
        
        System.out.println("\n1. Local Variable Scope:");
        demonstrateLocalScope();
        
        System.out.println("\n2. Parameter Scope:");
        demonstrateParameterScope("Parameter value", 42);
        
        System.out.println("\n3. Block Scope:");
        demonstrateBlockScope();
        
        System.out.println("\n4. Variable Shadowing:");
        MethodsDemo demo = new MethodsDemo("ScopeDemo");
        demo.demonstrateShadowing();
        
        System.out.println("\n5. Static vs Instance Context:");
        // Static methods cannot access instance variables directly
        // System.out.println(instanceName); // Compilation error
        System.out.println("Static context can access: static variables and methods");
        System.out.println("Instance context can access: both static and instance variables/methods");
        
        System.out.println("\n6. Method Call Stack:");
        System.out.println("Demonstrating method call stack:");
        methodA();
    }

    /**
     * Demonstrates practical method examples and patterns
     */
    private static void demonstratePracticalExamples() {
        System.out.println("--- Practical Examples and Patterns ---");
        
        System.out.println("\n1. Utility Methods:");
        System.out.println("String utilities:");
        System.out.println("isValidEmail('test@example.com'): " + isValidEmail("test@example.com"));
        System.out.println("isValidEmail('invalid-email'): " + isValidEmail("invalid-email"));
        System.out.println("capitalizeWords('hello world java'): " + capitalizeWords("hello world java"));
        
        System.out.println("\n2. Mathematical Functions:");
        System.out.println("isPrime(17): " + isPrime(17));
        System.out.println("isPrime(18): " + isPrime(18));
        System.out.println("gcd(48, 18): " + gcd(48, 18));
        System.out.println("lcm(12, 18): " + lcm(12, 18));
        
        System.out.println("\n3. Data Processing:");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90, 5};
        System.out.println("Original array: " + Arrays.toString(numbers));
        
        int[] sorted = bubbleSort(numbers.clone());
        System.out.println("Bubble sorted: " + Arrays.toString(sorted));
        
        System.out.println("Maximum: " + findMax(numbers));
        System.out.println("Minimum: " + findMin(numbers));
        System.out.println("Average: " + String.format("%.2f", calculateAverage(numbers)));
        
        System.out.println("\n4. String Processing:");
        String text = "The quick brown fox jumps over the lazy dog";
        System.out.println("Original: " + text);
        System.out.println("Word count: " + countWords(text));
        System.out.println("Character count (no spaces): " + countCharacters(text, false));
        System.out.println("Character count (with spaces): " + countCharacters(text, true));
        System.out.println("Reversed: " + reverseWords(text));
        
        System.out.println("\n5. Design Patterns:");
        
        // Builder pattern simulation
        System.out.println("Builder Pattern Simulation:");
        String sql = buildSelectQuery("users", Arrays.asList("name", "email", "age"), "age > 18", "name");
        System.out.println("Generated SQL: " + sql);
        
        // Factory pattern simulation
        System.out.println("\nFactory Pattern Simulation:");
        Shape circle = createShape("circle", 5.0);
        Shape rectangle = createShape("rectangle", 4.0, 6.0);
        Shape triangle = createShape("triangle", 3.0, 4.0, 5.0);
        
        System.out.println("Circle area: " + String.format("%.2f", circle.calculateArea()));
        System.out.println("Rectangle area: " + String.format("%.2f", rectangle.calculateArea()));
        System.out.println("Triangle area: " + String.format("%.2f", triangle.calculateArea()));
        
        System.out.println("\n6. Method Chaining:");
        System.out.println("Method chaining example:");
        Calculator calc = new Calculator()
            .add(10)
            .multiply(2)
            .subtract(5)
            .divide(3);
        System.out.println("Result: " + calc.getResult());
        
        System.out.println("\n7. Best Practices:");
        System.out.println("• Keep methods small and focused (Single Responsibility Principle)");
        System.out.println("• Use descriptive method names");
        System.out.println("• Minimize parameters (prefer objects for multiple parameters)");
        System.out.println("• Avoid deep nesting");
        System.out.println("• Handle edge cases and validate inputs");
        System.out.println("• Document complex methods with JavaDoc");
        System.out.println("• Prefer composition over inheritance");
        System.out.println("• Use final for parameters that shouldn't change");
    }

    // Helper methods for basic demonstrations

    /**
     * Simple greeting method with no parameters or return value
     */
    private static void greetUser() {
        System.out.println("Hello! Welcome to Java Methods!");
    }

    /**
     * Method with a parameter but no return value
     */
    private static void displayMessage(String message) {
        System.out.println("Message: " + message);
    }

    /**
     * Method with parameters and return value
     */
    private static int addTwoNumbers(int a, int b) {
        return a + b;
    }

    /**
     * Method that returns a String
     */
    private static String generateGreeting(String name) {
        return "Hello, " + name + "! Nice to meet you.";
    }

    /**
     * Method that combines two method calls
     */
    private static String formatMessage(String greeting, String additional) {
        return "[" + greeting + "] " + additional;
    }

    // Instance methods for demonstration

    /**
     * Instance method to increment counter
     */
    public void incrementInstanceCounter() {
        this.instanceCounter++;
        System.out.println("Instance counter incremented to: " + this.instanceCounter);
    }

    /**
     * Getter for instance name
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * Getter for instance counter
     */
    public int getInstanceCounter() {
        return this.instanceCounter;
    }

    /**
     * Static getter for static counter
     */
    public static int getStaticCounter() {
        return staticCounter;
    }

    /**
     * Static getter for company name
     */
    public static String getCompanyName() {
        return COMPANY_NAME;
    }

    // Parameter demonstration methods

    /**
     * Attempts to modify a primitive parameter (won't work - pass by value)
     */
    private static void modifyPrimitive(int value) {
        value = 999;
        System.out.println("Inside method: " + value);
    }

    /**
     * Modifies an object parameter (will work - pass by reference)
     */
    private static void modifyObject(StringBuilder sb) {
        sb.append(" - Modified");
        System.out.println("Inside method: " + sb);
    }

    /**
     * Modifies an array parameter
     */
    private static void modifyArray(int[] array) {
        if (array.length > 0) {
            array[0] = 999;
        }
        System.out.println("Inside method: " + Arrays.toString(array));
    }

    /**
     * Method with multiple parameters
     */
    private static String createPersonInfo(String name, int age, boolean isActive) {
        return String.format("Name: %s, Age: %d, Active: %s", name, age, isActive);
    }

    // Overloaded methods for default parameters simulation

    /**
     * Create account with default values
     */
    private static String createAccount(String name) {
        return createAccount(name, 0.0, "Basic");
    }

    /**
     * Create account with custom balance
     */
    private static String createAccount(String name, double balance) {
        return createAccount(name, balance, "Basic");
    }

    /**
     * Create account with all custom values
     */
    private static String createAccount(String name, double balance, String type) {
        return String.format("Account[Name: %s, Balance: %.2f, Type: %s]", name, balance, type);
    }

    // Return type demonstration methods

    private static int returnInt() {
        return 42;
    }

    private static double returnDouble() {
        return 3.14159;
    }

    private static boolean returnBoolean() {
        return true;
    }

    private static char returnChar() {
        return 'A';
    }

    private static String returnString() {
        return "Hello, World!";
    }

    private static int[] returnArray() {
        return new int[]{1, 2, 3, 4, 5};
    }

    private static List<String> returnList() {
        return Arrays.asList("Apple", "Banana", "Cherry");
    }

    private static void performVoidOperation() {
        System.out.println("This method performs an operation but returns nothing.");
    }

    /**
     * Method with early return
     */
    private static String checkPositive(int number) {
        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    /**
     * Method with multiple return points
     */
    private static char getLetterGrade(int score) {
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        return 'F';
    }

    // Method overloading examples

    private static int calculate(int a, int b) {
        return a + b;
    }

    private static double calculate(double a, double b) {
        return a * b;
    }

    private static int calculate(int a, int b, int c) {
        return a + b + c;
    }

    private static String calculate(String a, String b) {
        return a + " " + b;
    }

    // Overloaded print methods
    private static void print(int value) {
        System.out.println("Integer: " + value);
    }

    private static void print(double value) {
        System.out.println("Double: " + value);
    }

    private static void print(String value) {
        System.out.println("String: " + value);
    }

    private static void print(boolean value) {
        System.out.println("Boolean: " + value);
    }

    private static void print(int[] array) {
        System.out.println("Array: " + Arrays.toString(array));
    }

    // Varargs methods

    /**
     * Sum method with varargs
     */
    private static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    /**
     * Format string with varargs
     */
    private static String formatString(String format, Object... args) {
        return String.format(format, args);
    }

    /**
     * Create message with mixed parameters
     */
    private static String createMessage(String type, String... messages) {
        StringBuilder sb = new StringBuilder();
        sb.append(type).append(": ");
        for (int i = 0; i < messages.length; i++) {
            sb.append(messages[i]);
            if (i < messages.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    // Recursive methods

    /**
     * Factorial using recursion
     */
    private static long factorial(int n) {
        if (n <= 1) {
            return 1; // Base case
        }
        return n * factorial(n - 1); // Recursive case
    }

    /**
     * Fibonacci using recursion
     */
    private static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Base case
        }
        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive case
    }

    /**
     * Fibonacci using iteration (more efficient)
     */
    private static int fibonacciIterative(int n) {
        if (n <= 1) return n;
        
        int prev1 = 0, prev2 = 1;
        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;
            prev1 = prev2;
            prev2 = current;
        }
        return prev2;
    }

    /**
     * Power calculation using recursion
     */
    private static long power(int base, int exponent) {
        if (exponent == 0) {
            return 1; // Base case
        }
        return base * power(base, exponent - 1); // Recursive case
    }

    /**
     * Sum of digits using recursion
     */
    private static int sumOfDigits(int number) {
        if (number == 0) {
            return 0; // Base case
        }
        return number % 10 + sumOfDigits(number / 10); // Recursive case
    }

    /**
     * String reversal using recursion
     */
    private static String reverseString(String str) {
        if (str.length() <= 1) {
            return str; // Base case
        }
        return reverseString(str.substring(1)) + str.charAt(0); // Recursive case
    }

    /**
     * Binary search using recursion
     */
    private static int binarySearchRecursive(int[] array, int target, int left, int right) {
        if (left > right) {
            return -1; // Base case - not found
        }
        
        int mid = left + (right - left) / 2;
        
        if (array[mid] == target) {
            return mid; // Base case - found
        } else if (array[mid] > target) {
            return binarySearchRecursive(array, target, left, mid - 1); // Search left
        } else {
            return binarySearchRecursive(array, target, mid + 1, right); // Search right
        }
    }

    // Scope demonstration methods

    private static void demonstrateLocalScope() {
        int localVariable = 100; // Local to this method
        System.out.println("Local variable in demonstrateLocalScope: " + localVariable);
        
        {
            int blockVariable = 200; // Local to this block
            System.out.println("Block variable: " + blockVariable);
            System.out.println("Can access local variable from block: " + localVariable);
        }
        
        // System.out.println(blockVariable); // Compilation error - out of scope
        System.out.println("Local variable still accessible: " + localVariable);
    }

    private static void demonstrateParameterScope(String param1, int param2) {
        System.out.println("Parameters are local to method: " + param1 + ", " + param2);
        
        // Parameters can be reassigned (but it won't affect the original)
        param1 = "Modified";
        param2 = 999;
        System.out.println("Modified parameters: " + param1 + ", " + param2);
    }

    private static void demonstrateBlockScope() {
        System.out.println("Block scope demonstration:");
        
        for (int i = 0; i < 3; i++) {
            System.out.println("Loop variable i: " + i);
            int loopLocal = i * 10;
            System.out.println("Loop-local variable: " + loopLocal);
        }
        
        // System.out.println(i); // Compilation error - i is out of scope
        // System.out.println(loopLocal); // Compilation error - out of scope
        
        if (true) {
            int ifLocal = 300;
            System.out.println("If-block local variable: " + ifLocal);
        }
        
        // System.out.println(ifLocal); // Compilation error - out of scope
    }

    private void demonstrateShadowing() {
        String instanceName = "Local instanceName"; // Shadows instance variable
        
        System.out.println("Local variable (shadows instance): " + instanceName);
        System.out.println("Instance variable (using this): " + this.instanceName);
        
        // Method parameter would also shadow instance variables
        demonstrateParameterShadowing(999);
    }

    private void demonstrateParameterShadowing(int instanceCounter) {
        System.out.println("Parameter (shadows instance): " + instanceCounter);
        System.out.println("Instance variable (using this): " + this.instanceCounter);
    }

    // Method call stack demonstration
    private static void methodA() {
        System.out.println("In methodA");
        methodB();
        System.out.println("Back in methodA");
    }

    private static void methodB() {
        System.out.println("In methodB");
        methodC();
        System.out.println("Back in methodB");
    }

    private static void methodC() {
        System.out.println("In methodC");
    }

    // Practical utility methods

    private static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private static String capitalizeWords(String str) {
        if (str == null || str.isEmpty()) return str;
        
        String[] words = str.split("\\s+");
        StringBuilder result = new StringBuilder();
        
        for (String word : words) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1).toLowerCase())
                      .append(" ");
            }
        }
        
        return result.toString().trim();
    }

    private static boolean isPrime(int number) {
        if (number <= 1) return false;
        if (number <= 3) return true;
        if (number % 2 == 0 || number % 3 == 0) return false;
        
        for (int i = 5; i * i <= number; i += 6) {
            if (number % i == 0 || number % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    private static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    private static int lcm(int a, int b) {
        return Math.abs(a * b) / gcd(a, b);
    }

    private static int[] bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        return array;
    }

    private static int findMax(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    private static int findMin(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    private static double calculateAverage(int[] array) {
        long sum = 0;
        for (int num : array) {
            sum += num;
        }
        return (double) sum / array.length;
    }

    private static int countWords(String text) {
        if (text == null || text.trim().isEmpty()) return 0;
        return text.trim().split("\\s+").length;
    }

    private static int countCharacters(String text, boolean includeSpaces) {
        if (text == null) return 0;
        return includeSpaces ? text.length() : text.replaceAll("\\s", "").length();
    }

    private static String reverseWords(String text) {
        String[] words = text.split("\\s+");
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) reversed.append(" ");
        }
        return reversed.toString();
    }

    // Design pattern examples

    private static String buildSelectQuery(String table, List<String> columns, String where, String orderBy) {
        StringBuilder sql = new StringBuilder("SELECT ");
        sql.append(String.join(", ", columns));
        sql.append(" FROM ").append(table);
        if (where != null && !where.isEmpty()) {
            sql.append(" WHERE ").append(where);
        }
        if (orderBy != null && !orderBy.isEmpty()) {
            sql.append(" ORDER BY ").append(orderBy);
        }
        return sql.toString();
    }

    private static Shape createShape(String type, double... dimensions) {
        return switch (type.toLowerCase()) {
            case "circle" -> new Circle(dimensions[0]);
            case "rectangle" -> new Rectangle(dimensions[0], dimensions[1]);
            case "triangle" -> new Triangle(dimensions[0], dimensions[1], dimensions[2]);
            default -> throw new IllegalArgumentException("Unknown shape type: " + type);
        };
    }

    // Helper classes for demonstrations

    /**
     * Person class for constructor overloading demonstration
     */
    private static class Person {
        private String name;
        private int age;
        private String occupation;

        public Person(String name) {
            this(name, 0, "Unknown");
        }

        public Person(String name, int age) {
            this(name, age, "Unknown");
        }

        public Person(String name, int age, String occupation) {
            this.name = name;
            this.age = age;
            this.occupation = occupation;
        }

        @Override
        public String toString() {
            return String.format("Person{name='%s', age=%d, occupation='%s'}", name, age, occupation);
        }
    }

    /**
     * Access modifier demonstration class
     */
    private static class AccessModifierExample {
        private int age;

        public void publicMethod() {
            System.out.println("Public method - accessible from anywhere");
        }

        protected void protectedMethod() {
            System.out.println("Protected method - accessible within package and subclasses");
        }

        void packagePrivateMethod() {
            System.out.println("Package-private method - accessible within same package");
        }

        private void privateMethod() {
            System.out.println("Private method - accessible only within same class");
        }

        public void setAge(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative");
            }
            this.age = age;
        }

        public int getAge() {
            return age;
        }
    }

    /**
     * Shape interface for factory pattern demonstration
     */
    private interface Shape {
        double calculateArea();
    }

    private static class Circle implements Shape {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }
    }

    private static class Rectangle implements Shape {
        private double width, height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public double calculateArea() {
            return width * height;
        }
    }

    private static class Triangle implements Shape {
        private double a, b, c;

        public Triangle(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        public double calculateArea() {
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }
    }

    /**
     * Calculator class for method chaining demonstration
     */
    private static class Calculator {
        private double result = 0;

        public Calculator add(double value) {
            result += value;
            return this;
        }

        public Calculator subtract(double value) {
            result -= value;
            return this;
        }

        public Calculator multiply(double value) {
            result *= value;
            return this;
        }

        public Calculator divide(double value) {
            if (value != 0) {
                result /= value;
            }
            return this;
        }

        public double getResult() {
            return result;
        }
    }
}