package syntax;

/**
 * Java Syntax Fundamentals Demo
 * 
 * This class demonstrates basic Java syntax rules including:
 * - Class structure and naming conventions
 * - Method declarations
 * - Comments (single-line, multi-line, Javadoc)
 * - Code blocks and braces
 * - Statement termination with semicolons
 * - Package declarations and imports
 */
public class JavaSyntaxDemo {
    
    // Class-level field (instance variable)
    private String message = "Hello, Java Syntax!";
    
    // Static field (class variable)
    public static final String COMPANY_NAME = "Learning Java Inc.";
    
    /**
     * Main method - entry point of Java application
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Java Syntax Fundamentals ===");
        
        // Create instance of the class
        JavaSyntaxDemo demo = new JavaSyntaxDemo();
        
        // Call instance methods
        demo.demonstrateBasicSyntax();
        demo.demonstrateNamingConventions();
        demo.demonstrateComments();
        demo.demonstrateCodeBlocks();
        
        System.out.println("\n=== End of Java Syntax Demo ===");
    }
    
    /**
     * Demonstrates basic Java syntax rules
     */
    private void demonstrateBasicSyntax() {
        System.out.println("\n--- Basic Syntax Rules ---");
        
        // Variable declaration and initialization
        int number = 42;
        String text = "Java is awesome!";
        boolean isTrue = true;
        
        // Method call with parameters
        printMessage("Every statement ends with semicolon");
        
        // Accessing class fields
        System.out.println("Instance field: " + this.message);
        System.out.println("Static field: " + COMPANY_NAME);
        
        // Mathematical expression
        int result = (10 + 5) * 2;
        System.out.println("Expression result: " + result);
    }
    
    /**
     * Demonstrates Java naming conventions
     */
    private void demonstrateNamingConventions() {
        System.out.println("\n--- Naming Conventions ---");
        
        // camelCase for variables and methods
        String firstName = "John";
        int studentAge = 25;
        
        // PascalCase for classes (already demonstrated in class name)
        System.out.println("Class name: JavaSyntaxDemo (PascalCase)");
        
        // ALL_CAPS for constants (already demonstrated with COMPANY_NAME)
        final int MAX_RETRY_COUNT = 3;
        
        // Package names in lowercase (demonstrated in package declaration)
        System.out.println("Package name: syntax (lowercase)");
        
        System.out.println("Variable examples: " + firstName + ", age: " + studentAge);
        System.out.println("Constant example: MAX_RETRY_COUNT = " + MAX_RETRY_COUNT);
    }
    
    /**
     * Demonstrates different types of comments in Java
     */
    private void demonstrateComments() {
        System.out.println("\n--- Comment Types ---");
        
        // This is a single-line comment
        System.out.println("Single-line comments start with //");
        
        /* This is a 
           multi-line comment
           that spans multiple lines */
        System.out.println("Multi-line comments use /* */");
        
        /**
         * This is a Javadoc comment
         * Used for generating documentation
         */
        System.out.println("Javadoc comments use /** */ and generate documentation");
    }
    
    /**
     * Demonstrates code blocks and brace usage
     */
    private void demonstrateCodeBlocks() {
        System.out.println("\n--- Code Blocks and Braces ---");
        
        // If-else block
        boolean condition = true;
        if (condition) {
            System.out.println("Code blocks are defined by curly braces { }");
        } else {
            System.out.println("This won't execute");
        }
        
        // For loop block
        System.out.print("Loop example: ");
        for (int i = 1; i <= 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Nested blocks
        {
            String localVariable = "I'm in a nested block";
            System.out.println("Nested block: " + localVariable);
            // localVariable is only accessible within this block
        }
        
        System.out.println("Proper indentation makes code readable!");
    }
    
    /**
     * Helper method to print a message
     * 
     * @param msg the message to print
     */
    private void printMessage(String msg) {
        System.out.println("Message: " + msg);
    }
}