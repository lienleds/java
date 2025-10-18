package variables;

/**
 * Java Variables Comprehensive Demo
 * 
 * This class demonstrates different types of variables in Java:
 * - Local variables
 * - Instance variables (fields)
 * - Static variables (class variables)
 * - Final variables (constants)
 * - Variable scope and lifetime
 * - Variable initialization
 */
public class VariablesDemo {
    
    // Instance variables (belong to object instances)
    private String instanceName = "Instance Variable";
    protected int instanceAge;
    public boolean instanceActive = true;
    
    // Static variables (belong to the class, shared by all instances)
    public static String className = "VariablesDemo";
    private static int instanceCount = 0;
    public static final String COMPANY = "Java Learning Corp"; // Static final constant
    
    // Final instance variable (must be initialized)
    private final String finalId;
    
    // Static block for static variable initialization
    static {
        System.out.println("Static block executed - initializing static variables");
        instanceCount = 0;
    }
    
    // Instance block (runs before constructor)
    {
        instanceCount++;
        System.out.println("Instance block executed - instance #" + instanceCount);
    }
    
    // Constructor
    public VariablesDemo(String id) {
        this.finalId = id; // Final variable must be initialized
        this.instanceAge = 0;
        System.out.println("Constructor executed for: " + id);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Java Variables Comprehensive Demo ===");
        
        // Create instances to demonstrate instance variables
        VariablesDemo demo1 = new VariablesDemo("DEMO-001");
        VariablesDemo demo2 = new VariablesDemo("DEMO-002");
        
        demo1.demonstrateLocalVariables();
        demo1.demonstrateInstanceVariables();
        VariablesDemo.demonstrateStaticVariables();
        demo1.demonstrateVariableScope();
        demo1.demonstrateFinalVariables();
        demo1.demonstrateVariableLifetime();
        
        System.out.println("\n=== End of Variables Demo ===");
    }
    
    /**
     * Demonstrates local variables
     */
    private void demonstrateLocalVariables() {
        System.out.println("\n--- Local Variables ---");
        
        // Local variables - declared inside methods, blocks, or constructors
        int localInt = 42;                    // Must be initialized before use
        String localString = "Local variable";
        boolean localBoolean = false;
        
        System.out.println("Local variables (method scope):");
        System.out.println("  localInt: " + localInt);
        System.out.println("  localString: " + localString);
        System.out.println("  localBoolean: " + localBoolean);
        
        // Block scope local variables
        {
            int blockVariable = 100;          // Only accessible within this block
            String blockString = "Block scope";
            System.out.println("Block scope variables:");
            System.out.println("  blockVariable: " + blockVariable);
            System.out.println("  blockString: " + blockString);
            
            // Can access method-level local variables
            System.out.println("  Can access method local: " + localInt);
        }
        
        // blockVariable is not accessible here
        // System.out.println(blockVariable); // Would cause compilation error
        
        // Loop variables
        System.out.println("Loop variables:");
        for (int i = 0; i < 3; i++) {         // 'i' is local to this for loop
            int loopLocal = i * 10;           // Local to each iteration
            System.out.println("  Loop iteration " + i + ", loopLocal: " + loopLocal);
        }
        
        // 'i' and 'loopLocal' are not accessible here
        
        // Enhanced for loop variable
        int[] numbers = {10, 20, 30};
        for (int number : numbers) {          // 'number' is local to the loop
            System.out.println("  Enhanced for loop number: " + number);
        }
    }
    
    /**
     * Demonstrates instance variables
     */
    private void demonstrateInstanceVariables() {
        System.out.println("\n--- Instance Variables ---");
        
        System.out.println("Instance variables for this object:");
        System.out.println("  instanceName: " + this.instanceName);
        System.out.println("  instanceAge: " + this.instanceAge);
        System.out.println("  instanceActive: " + this.instanceActive);
        System.out.println("  finalId: " + this.finalId);
        
        // Modify instance variables
        this.instanceName = "Modified Instance Name";
        this.instanceAge = 25;
        this.instanceActive = false;
        
        System.out.println("After modification:");
        System.out.println("  instanceName: " + this.instanceName);
        System.out.println("  instanceAge: " + this.instanceAge);
        System.out.println("  instanceActive: " + this.instanceActive);
        
        // Different access modifiers
        System.out.println("Access modifiers:");
        System.out.println("  private instanceName: accessible within class");
        System.out.println("  protected instanceAge: accessible within package and subclasses");
        System.out.println("  public instanceActive: accessible from anywhere");
        
        // Default values for instance variables
        VariablesDemo newDemo = new VariablesDemo("DEFAULT-TEST");
        System.out.println("Default values for new instance:");
        System.out.println("  Default int (instanceAge): " + newDemo.instanceAge);
        System.out.println("  Default boolean: " + newDemo.instanceActive);
        System.out.println("  Initialized String: " + newDemo.instanceName);
    }
    
    /**
     * Demonstrates static variables
     */
    private static void demonstrateStaticVariables() {
        System.out.println("\n--- Static Variables ---");
        
        System.out.println("Static variables (belong to class):");
        System.out.println("  className: " + className);
        System.out.println("  instanceCount: " + instanceCount);
        System.out.println("  COMPANY (final): " + COMPANY);
        
        // Modify static variables
        className = "ModifiedVariablesDemo";
        instanceCount = 999;
        
        System.out.println("After modification:");
        System.out.println("  className: " + className);
        System.out.println("  instanceCount: " + instanceCount);
        
        // Static variables are shared among all instances
        System.out.println("Static variables shared by all instances:");
        VariablesDemo temp1 = new VariablesDemo("TEMP-001");
        VariablesDemo temp2 = new VariablesDemo("TEMP-002");
        
        System.out.println("  instanceCount after creating 2 more instances: " + instanceCount);
        
        // Access static variables through class or instance
        System.out.println("  Access via class: " + VariablesDemo.className);
        System.out.println("  Access via instance: " + temp1.className);
        
        // Final static variable cannot be changed
        // COMPANY = "New Company"; // Would cause compilation error
    }
    
    /**
     * Demonstrates variable scope and shadowing
     */
    private void demonstrateVariableScope() {
        System.out.println("\n--- Variable Scope and Shadowing ---");
        
        // Local variable with same name as instance variable (shadowing)
        String instanceName = "Local instanceName"; // Shadows the instance variable
        
        System.out.println("Variable shadowing:");
        System.out.println("  Local instanceName: " + instanceName);
        System.out.println("  Instance instanceName: " + this.instanceName);
        
        // Parameter shadowing
        demonstrateParameterShadowing(100);
        
        // Nested scope
        int outerVariable = 50;
        {
            int innerVariable = 25;
            // Can access outer variable
            System.out.println("Nested scope - outer: " + outerVariable + ", inner: " + innerVariable);
            
            // Shadow outer variable
            int outerVariable_shadow = 75; // Different name to avoid confusion
            System.out.println("  Shadow variable: " + outerVariable_shadow);
        }
        
        // innerVariable not accessible here
        System.out.println("Outside nested scope - outer: " + outerVariable);
    }
    
    /**
     * Demonstrates parameter variable shadowing
     */
    private void demonstrateParameterShadowing(int instanceAge) {
        System.out.println("Parameter shadowing:");
        System.out.println("  Parameter instanceAge: " + instanceAge);
        System.out.println("  Instance instanceAge: " + this.instanceAge);
    }
    
    /**
     * Demonstrates final variables (constants)
     */
    private void demonstrateFinalVariables() {
        System.out.println("\n--- Final Variables (Constants) ---");
        
        // Local final variable
        final int LOCAL_CONSTANT = 100;
        final String FINAL_MESSAGE = "Cannot be changed";
        
        System.out.println("Final local variables:");
        System.out.println("  LOCAL_CONSTANT: " + LOCAL_CONSTANT);
        System.out.println("  FINAL_MESSAGE: " + FINAL_MESSAGE);
        
        // Cannot reassign final variables
        // LOCAL_CONSTANT = 200; // Would cause compilation error
        // FINAL_MESSAGE = "New message"; // Would cause compilation error
        
        // Final reference variable
        final StringBuilder finalBuilder = new StringBuilder("Initial");
        System.out.println("Final reference variable:");
        System.out.println("  Before modification: " + finalBuilder.toString());
        
        // Can modify the object, but cannot reassign the reference
        finalBuilder.append(" - Modified");
        System.out.println("  After modification: " + finalBuilder.toString());
        
        // Cannot reassign the reference
        // finalBuilder = new StringBuilder("New"); // Would cause compilation error
        
        // Instance final variable
        System.out.println("Instance final variable:");
        System.out.println("  finalId: " + this.finalId + " (set in constructor, cannot change)");
        
        // Static final variable
        System.out.println("Static final variable:");
        System.out.println("  COMPANY: " + COMPANY + " (class constant)");
    }
    
    /**
     * Demonstrates variable lifetime and garbage collection
     */
    private void demonstrateVariableLifetime() {
        System.out.println("\n--- Variable Lifetime ---");
        
        System.out.println("Variable lifetimes:");
        System.out.println("  Local variables: Created when method is called, destroyed when method ends");
        System.out.println("  Instance variables: Created with object, destroyed when object is garbage collected");
        System.out.println("  Static variables: Created when class is loaded, destroyed when JVM terminates");
        
        // Demonstrate local variable lifetime
        createTemporaryVariables();
        
        // Force garbage collection (for demonstration only - not recommended in production)
        System.gc();
        System.out.println("  Suggested garbage collection (variables in createTemporaryVariables() are eligible for GC)");
        
        // Instance variable lifetime
        VariablesDemo temp = new VariablesDemo("TEMP-LIFETIME");
        temp = null; // Remove reference
        System.out.println("  Temporary object reference set to null (eligible for GC)");
        
        // Static variable lifetime
        System.out.println("  Static variables remain in memory: instanceCount = " + instanceCount);
        
        // Memory usage demonstration
        System.out.println("\nMemory considerations:");
        System.out.println("  Local variables: Stored on the stack");
        System.out.println("  Instance variables: Stored on the heap with the object");
        System.out.println("  Static variables: Stored in the method area (metaspace in modern JVMs)");
    }
    
    /**
     * Helper method to demonstrate temporary variable creation
     */
    private void createTemporaryVariables() {
        int tempInt = 42;
        String tempString = "Temporary";
        Object tempObject = new Object();
        
        System.out.println("  Created temporary variables in method scope");
        System.out.println("    tempInt: " + tempInt);
        System.out.println("    tempString: " + tempString);
        System.out.println("    tempObject: " + tempObject.toString());
        
        // These variables will be destroyed when method ends
    }
}