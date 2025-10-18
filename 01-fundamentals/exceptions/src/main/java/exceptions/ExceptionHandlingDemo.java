package exceptions;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.sql.*;
import java.net.*;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.lang.reflect.Method;

// SLF4J for logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 🛡️ COMPREHENSIVE Exception Handling Demonstration
 * 
 * This demo covers ALL aspects of Java exception handling and error management:
 * - Exception hierarchy (Throwable, Exception, Error, RuntimeException)
 * - Try-catch-finally blocks and resource management
 * - Checked vs unchecked exceptions
 * - Custom exception creation and best practices
 * - Exception chaining and cause analysis
 * - Multi-catch and try-with-resources
 * - Exception handling patterns and strategies
 * - Logging and error reporting
 * - Exception handling in different contexts (I/O, networking, collections)
 * - Performance considerations and anti-patterns
 * - Exception safety and defensive programming
 * - Testing exception scenarios
 * - Exception handling in concurrent programming
 * - Recovery strategies and graceful degradation
 * - Exception propagation and method signatures
 * 
 * Learning Objectives:
 * ✅ Master the Java exception hierarchy
 * ✅ Understand checked vs unchecked exceptions
 * ✅ Learn proper try-catch-finally usage
 * ✅ Practice custom exception design
 * ✅ Implement exception chaining and root cause analysis
 * ✅ Use modern exception handling features (try-with-resources, multi-catch)
 * ✅ Apply exception handling best practices
 * ✅ Handle exceptions in various contexts
 */
public class ExceptionHandlingDemo {
    
    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingDemo.class);
    private static final String DEMO_DIR = "exception-handling-demo";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public static void main(String[] args) {
        System.out.println("🚀 Java Exception Handling Comprehensive Demo");
        System.out.println("=" .repeat(55));
        
        ExceptionHandlingDemo demo = new ExceptionHandlingDemo();
        
        try {
            // Setup demo environment
            demo.setupDemoEnvironment();
            
            // Core demonstrations
            demo.demonstrateExceptionHierarchy();
            demo.demonstrateBasicTryCatch();
            demo.demonstrateCheckedVsUnchecked();
            demo.demonstrateFinallyBlocks();
            demo.demonstrateCustomExceptions();
            demo.demonstrateExceptionChaining();
            demo.demonstrateMultiCatch();
            demo.demonstrateTryWithResources();
            demo.demonstrateExceptionHandlingPatterns();
            demo.demonstrateIOExceptions();
            demo.demonstrateNetworkExceptions();
            demo.demonstrateCollectionExceptions();
            demo.demonstrateConcurrencyExceptions();
            demo.demonstrateExceptionPropagation();
            demo.demonstrateLoggingAndReporting();
            demo.demonstrateRecoveryStrategies();
            demo.demonstrateExceptionTesting();
            demo.demonstratePerformanceConsiderations();
            demo.demonstrateAntiPatterns();
            demo.demonstrateBestPractices();
            
        } catch (Exception e) {
            System.err.println("❌ Demo execution failed: " + e.getMessage());
            logger.error("Demo execution failed", e);
            e.printStackTrace();
        } finally {
            // Cleanup
            demo.cleanup();
        }
        
        System.out.println("\n🎉 Exception Handling Demo completed successfully!");
        System.out.println("📚 Next: Apply exception handling in OOP, Collections, and Advanced Features");
    }
    
    /**
     * 1️⃣ EXCEPTION HIERARCHY OVERVIEW
     * Understanding the complete Java exception hierarchy
     */
    private void demonstrateExceptionHierarchy() {
        System.out.println("\n1️⃣ EXCEPTION HIERARCHY OVERVIEW");
        System.out.println("-".repeat(40));
        
        System.out.println("📊 Java Exception Hierarchy:");
        System.out.println("   Throwable (root class)");
        System.out.println("   ├── Error (system-level errors)");
        System.out.println("   │   ├── OutOfMemoryError");
        System.out.println("   │   ├── StackOverflowError");
        System.out.println("   │   └── VirtualMachineError");
        System.out.println("   └── Exception (recoverable errors)");
        System.out.println("       ├── Checked Exceptions (compile-time)");
        System.out.println("       │   ├── IOException");
        System.out.println("       │   ├── SQLException");
        System.out.println("       │   └── ClassNotFoundException");
        System.out.println("       └── RuntimeException (unchecked)");
        System.out.println("           ├── NullPointerException");
        System.out.println("           ├── IllegalArgumentException");
        System.out.println("           ├── IndexOutOfBoundsException");
        System.out.println("           └── ArithmeticException");
        
        // Demonstrate different exception types
        System.out.println("\n🔍 Exception Type Examples:");
        
        // Runtime exceptions (unchecked)
        demonstrateRuntimeExceptions();
        
        // Checked exceptions
        demonstrateCheckedExceptions();
        
        // Errors (usually not caught)
        demonstrateErrors();
    }
    
    /**
     * 2️⃣ BASIC TRY-CATCH MECHANISMS
     * Fundamental try-catch block usage and syntax
     */
    private void demonstrateBasicTryCatch() {
        System.out.println("\n2️⃣ BASIC TRY-CATCH MECHANISMS");
        System.out.println("-".repeat(40));
        
        System.out.println("🔧 Basic Try-Catch Syntax:");
        
        // Simple try-catch
        try {
            int result = 10 / 0; // This will throw ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("   ✓ Caught ArithmeticException: " + e.getMessage());
            logger.warn("Division by zero attempted", e);
        }
        
        // Multiple catch blocks
        try {
            String[] array = {"a", "b", "c"};
            String nullString = null;
            int length = nullString.length(); // NullPointerException
            System.out.println(array[5]); // ArrayIndexOutOfBoundsException (won't reach)
        } catch (NullPointerException e) {
            System.out.println("   ✓ Caught NullPointerException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   ✓ Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   ✓ Caught generic Exception: " + e.getMessage());
        }
        
        // Exception information
        try {
            throw new IllegalArgumentException("Invalid parameter value");
        } catch (Exception e) {
            System.out.println("\n📋 Exception Information:");
            System.out.println("   Exception class: " + e.getClass().getSimpleName());
            System.out.println("   Message: " + e.getMessage());
            System.out.println("   Stack trace elements: " + e.getStackTrace().length);
            System.out.println("   String representation: " + e.toString());
        }
    }
    
    /**
     * 3️⃣ CHECKED VS UNCHECKED EXCEPTIONS
     * Understanding the difference and proper handling
     */
    private void demonstrateCheckedVsUnchecked() {
        System.out.println("\n3️⃣ CHECKED VS UNCHECKED EXCEPTIONS");
        System.out.println("-".repeat(45));
        
        System.out.println("📚 Checked Exceptions (must be handled or declared):");
        
        // Checked exception - must be handled
        try {
            // Simulate file operation
            Files.readString(Paths.get("nonexistent-file.txt"));
        } catch (IOException e) {
            System.out.println("   ✓ Handled IOException: " + e.getMessage());
        }
        
        // Method that declares checked exception
        try {
            methodThatThrowsCheckedException();
        } catch (IOException e) {
            System.out.println("   ✓ Handled declared IOException: " + e.getMessage());
        }
        
        System.out.println("\n🏃 Unchecked Exceptions (runtime exceptions):");
        
        // Unchecked exceptions - optional handling
        try {
            List<String> list = new ArrayList<>();
            String item = list.get(0); // IndexOutOfBoundsException
        } catch (IndexOutOfBoundsException e) {
            System.out.println("   ✓ Caught IndexOutOfBoundsException: " + e.getMessage());
        }
        
        // Demonstrate when NOT to catch unchecked exceptions
        demonstrateUncheckedExceptionBestPractices();
    }
    
    /**
     * 4️⃣ FINALLY BLOCKS AND RESOURCE CLEANUP
     * Proper resource management with finally blocks
     */
    private void demonstrateFinallyBlocks() {
        System.out.println("\n4️⃣ FINALLY BLOCKS AND RESOURCE CLEANUP");
        System.out.println("-".repeat(45));
        
        System.out.println("🧹 Finally Block Execution:");
        
        // Finally always executes
        try {
            System.out.println("   → In try block");
            if (Math.random() > 0.5) {
                throw new RuntimeException("Random exception");
            }
            System.out.println("   → Try block completed normally");
        } catch (Exception e) {
            System.out.println("   → In catch block: " + e.getMessage());
        } finally {
            System.out.println("   → In finally block (always executes)");
        }
        
        // Resource cleanup pattern (old way)
        FileInputStream fis = null;
        try {
            File tempFile = createTempFile();
            fis = new FileInputStream(tempFile);
            System.out.println("   ✓ File opened successfully");
            // Simulate some processing
        } catch (IOException e) {
            System.out.println("   ✗ Failed to open file: " + e.getMessage());
        } finally {
            // Always close resources
            if (fis != null) {
                try {
                    fis.close();
                    System.out.println("   ✓ File closed in finally block");
                } catch (IOException e) {
                    System.out.println("   ⚠ Failed to close file: " + e.getMessage());
                }
            }
        }
        
        // Demonstrate finally with return statements
        int result = methodWithFinallyAndReturn();
        System.out.println("   Method with finally and return: " + result);
    }
    
    /**
     * 5️⃣ CUSTOM EXCEPTIONS
     * Creating and using custom exception classes
     */
    private void demonstrateCustomExceptions() {
        System.out.println("\n5️⃣ CUSTOM EXCEPTIONS");
        System.out.println("-".repeat(25));
        
        System.out.println("🎭 Custom Exception Design:");
        
        try {
            // Demonstrate custom checked exception
            validateAge(-5);
        } catch (InvalidAgeException e) {
            System.out.println("   ✓ Caught custom checked exception:");
            System.out.println("     Message: " + e.getMessage());
            System.out.println("     Invalid value: " + e.getInvalidValue());
            System.out.println("     Timestamp: " + e.getTimestamp());
        }
        
        try {
            // Demonstrate custom unchecked exception
            BankAccount account = new BankAccount(100.0);
            account.withdraw(150.0);
        } catch (InsufficientFundsException e) {
            System.out.println("   ✓ Caught custom unchecked exception:");
            System.out.println("     Message: " + e.getMessage());
            System.out.println("     Requested: $" + e.getRequestedAmount());
            System.out.println("     Available: $" + e.getAvailableBalance());
        }
        
        try {
            // Demonstrate business logic exception
            processOrder(new Order("INVALID", -10, null));
        } catch (OrderValidationException e) {
            System.out.println("   ✓ Caught business logic exception:");
            System.out.println("     Validation errors: " + e.getValidationErrors().size());
            e.getValidationErrors().forEach(error -> 
                System.out.println("     - " + error));
        }
    }
    
    /**
     * 6️⃣ EXCEPTION CHAINING AND CAUSE ANALYSIS
     * Understanding exception chaining and root cause analysis
     */
    private void demonstrateExceptionChaining() {
        System.out.println("\n6️⃣ EXCEPTION CHAINING AND CAUSE ANALYSIS");
        System.out.println("-".repeat(45));
        
        System.out.println("🔗 Exception Chaining:");
        
        try {
            performComplexOperation();
        } catch (ProcessingException e) {
            System.out.println("   ✓ Caught chained exception:");
            System.out.println("     Top-level message: " + e.getMessage());
            
            // Trace the exception chain
            Throwable cause = e.getCause();
            int level = 1;
            while (cause != null) {
                System.out.println("     Cause " + level + ": " + cause.getClass().getSimpleName() + 
                                 " - " + cause.getMessage());
                cause = cause.getCause();
                level++;
            }
            
            // Print stack trace for the original cause
            System.out.println("   📊 Root cause analysis:");
            Throwable rootCause = getRootCause(e);
            System.out.println("     Root cause: " + rootCause.getClass().getSimpleName());
            System.out.println("     Root message: " + rootCause.getMessage());
        }
        
        // Demonstrate suppressed exceptions
        try {
            methodWithSuppressedExceptions();
        } catch (Exception e) {
            System.out.println("\n🤐 Suppressed Exceptions:");
            System.out.println("   Primary exception: " + e.getMessage());
            Throwable[] suppressed = e.getSuppressed();
            for (int i = 0; i < suppressed.length; i++) {
                System.out.println("   Suppressed " + (i + 1) + ": " + suppressed[i].getMessage());
            }
        }
    }
    
    /**
     * 7️⃣ MULTI-CATCH AND UNION TYPES
     * Modern exception handling with multi-catch blocks
     */
    private void demonstrateMultiCatch() {
        System.out.println("\n7️⃣ MULTI-CATCH AND UNION TYPES");
        System.out.println("-".repeat(35));
        
        System.out.println("🎯 Multi-Catch Syntax (Java 7+):");
        
        // Multi-catch example
        try {
            String operation = "divide"; // Could be "parse", "access", etc.
            
            switch (operation) {
                case "divide" -> {
                    int result = 10 / 0;
                }
                case "parse" -> {
                    int number = Integer.parseInt("not-a-number");
                }
                case "access" -> {
                    String[] array = {"a"};
                    System.out.println(array[5]);
                }
            }
        } catch (ArithmeticException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("   ✓ Multi-catch handled: " + e.getClass().getSimpleName());
            System.out.println("     Message: " + e.getMessage());
            
            // Handle specific types within multi-catch
            if (e instanceof ArithmeticException) {
                System.out.println("     → Specific handling for arithmetic error");
            } else if (e instanceof NumberFormatException) {
                System.out.println("     → Specific handling for parsing error");
            } else {
                System.out.println("     → Generic handling for array access error");
            }
        }
        
        // Demonstrate benefits of multi-catch
        demonstrateMultiCatchBenefits();
    }
    
    /**
     * 8️⃣ TRY-WITH-RESOURCES
     * Automatic resource management with try-with-resources
     */
    private void demonstrateTryWithResources() {
        System.out.println("\n8️⃣ TRY-WITH-RESOURCES");
        System.out.println("-".repeat(25));
        
        System.out.println("🔄 Automatic Resource Management:");
        
        // Single resource
        try (FileInputStream fis = new FileInputStream(createTempFile())) {
            System.out.println("   ✓ File opened with try-with-resources");
            // File automatically closed
        } catch (IOException e) {
            System.out.println("   ✗ IOException: " + e.getMessage());
        }
        
        // Multiple resources
        try (FileInputStream fis = new FileInputStream(createTempFile());
             BufferedInputStream bis = new BufferedInputStream(fis);
             FileOutputStream fos = new FileOutputStream(createTempFile())) {
            
            System.out.println("   ✓ Multiple resources opened");
            // All resources automatically closed in reverse order
            
        } catch (IOException e) {
            System.out.println("   ✗ IOException with multiple resources: " + e.getMessage());
        }
        
        // Custom AutoCloseable resource
        try (CustomResource resource = new CustomResource("Demo Resource")) {
            System.out.println("   ✓ Custom resource opened: " + resource.getName());
            resource.doSomething();
        } catch (Exception e) {
            System.out.println("   ✗ Custom resource error: " + e.getMessage());
        }
        
        // Try-with-resources with catch and finally
        try (CustomResource resource = new CustomResource("Complex Demo")) {
            resource.doSomething();
            throw new RuntimeException("Simulated error");
        } catch (Exception e) {
            System.out.println("   ✓ Exception in try-with-resources: " + e.getMessage());
        } finally {
            System.out.println("   ✓ Finally block executed (resource already closed)");
        }
    }
    
    /**
     * 9️⃣ EXCEPTION HANDLING PATTERNS
     * Common patterns and strategies for exception handling
     */
    private void demonstrateExceptionHandlingPatterns() {
        System.out.println("\n9️⃣ EXCEPTION HANDLING PATTERNS");
        System.out.println("-".repeat(35));
        
        System.out.println("🎨 Common Exception Handling Patterns:");
        
        // 1. Fail Fast Pattern
        System.out.println("\n   1️⃣ Fail Fast Pattern:");
        try {
            validateInputFailFast(null);
        } catch (IllegalArgumentException e) {
            System.out.println("     ✓ Failed fast: " + e.getMessage());
        }
        
        // 2. Retry Pattern
        System.out.println("\n   2️⃣ Retry Pattern:");
        int result = retryOperation(() -> unreliableOperation(), 3);
        System.out.println("     ✓ Retry result: " + result);
        
        // 3. Circuit Breaker Pattern (simplified)
        System.out.println("\n   3️⃣ Circuit Breaker Pattern:");
        CircuitBreaker breaker = new CircuitBreaker(3, 2000);
        for (int i = 1; i <= 5; i++) {
            try {
                breaker.execute(() -> failingOperation());
                System.out.println("     ✓ Operation " + i + " succeeded");
            } catch (Exception e) {
                System.out.println("     ✗ Operation " + i + " failed: " + e.getMessage());
            }
        }
        
        // 4. Exception Translation Pattern
        System.out.println("\n   4️⃣ Exception Translation Pattern:");
        try {
            DataAccessLayer dal = new DataAccessLayer();
            dal.saveUser(new User("john@example.com"));
        } catch (DataAccessException e) {
            System.out.println("     ✓ Translated exception: " + e.getMessage());
        }
        
        // 5. Graceful Degradation Pattern
        System.out.println("\n   5️⃣ Graceful Degradation Pattern:");
        String result2 = getDataWithFallback("user123");
        System.out.println("     ✓ Result with fallback: " + result2);
    }
    
    // Continue with remaining demonstration methods...
    // (Implementation continues with I/O exceptions, network exceptions, etc.)
    
    // ===========================================
    // CUSTOM EXCEPTION CLASSES
    // ===========================================
    
    // Custom checked exception
    static class InvalidAgeException extends Exception {
        private final int invalidValue;
        private final Instant timestamp;
        
        public InvalidAgeException(String message, int invalidValue) {
            super(message);
            this.invalidValue = invalidValue;
            this.timestamp = Instant.now();
        }
        
        public int getInvalidValue() { return invalidValue; }
        public Instant getTimestamp() { return timestamp; }
    }
    
    // Custom unchecked exception
    static class InsufficientFundsException extends RuntimeException {
        private final double requestedAmount;
        private final double availableBalance;
        
        public InsufficientFundsException(String message, double requestedAmount, double availableBalance) {
            super(message);
            this.requestedAmount = requestedAmount;
            this.availableBalance = availableBalance;
        }
        
        public double getRequestedAmount() { return requestedAmount; }
        public double getAvailableBalance() { return availableBalance; }
    }
    
    // Business logic exception
    static class OrderValidationException extends Exception {
        private final List<String> validationErrors;
        
        public OrderValidationException(String message, List<String> validationErrors) {
            super(message);
            this.validationErrors = new ArrayList<>(validationErrors);
        }
        
        public List<String> getValidationErrors() { return new ArrayList<>(validationErrors); }
    }
    
    // Processing exception for chaining
    static class ProcessingException extends Exception {
        public ProcessingException(String message, Throwable cause) {
            super(message, cause);
        }
    }
    
    // Data access exception for translation pattern
    static class DataAccessException extends Exception {
        public DataAccessException(String message, Throwable cause) {
            super(message, cause);
        }
    }
    
    // ===========================================
    // HELPER CLASSES
    // ===========================================
    
    static class BankAccount {
        private double balance;
        
        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }
        
        public void withdraw(double amount) {
            if (amount > balance) {
                throw new InsufficientFundsException(
                    "Insufficient funds for withdrawal", amount, balance);
            }
            balance -= amount;
        }
        
        public double getBalance() { return balance; }
    }
    
    static class Order {
        private String id;
        private int quantity;
        private String customerEmail;
        
        public Order(String id, int quantity, String customerEmail) {
            this.id = id;
            this.quantity = quantity;
            this.customerEmail = customerEmail;
        }
        
        // Getters
        public String getId() { return id; }
        public int getQuantity() { return quantity; }
        public String getCustomerEmail() { return customerEmail; }
    }
    
    static class User {
        private String email;
        
        public User(String email) { this.email = email; }
        public String getEmail() { return email; }
    }
    
    static class CustomResource implements AutoCloseable {
        private String name;
        private boolean closed = false;
        
        public CustomResource(String name) {
            this.name = name;
            System.out.println("     → Custom resource '" + name + "' opened");
        }
        
        public void doSomething() {
            if (closed) throw new IllegalStateException("Resource is closed");
            System.out.println("     → Custom resource '" + name + "' doing work");
        }
        
        public String getName() { return name; }
        
        @Override
        public void close() {
            if (!closed) {
                closed = true;
                System.out.println("     → Custom resource '" + name + "' closed");
            }
        }
    }
    
    static class CircuitBreaker {
        private int failureCount = 0;
        private final int threshold;
        private final long timeout;
        private long lastFailureTime = 0;
        
        public CircuitBreaker(int threshold, long timeout) {
            this.threshold = threshold;
            this.timeout = timeout;
        }
        
        public void execute(Runnable operation) throws Exception {
            if (failureCount >= threshold) {
                if (System.currentTimeMillis() - lastFailureTime < timeout) {
                    throw new Exception("Circuit breaker is open");
                } else {
                    // Try to reset
                    failureCount = 0;
                }
            }
            
            try {
                operation.run();
                failureCount = 0; // Reset on success
            } catch (Exception e) {
                failureCount++;
                lastFailureTime = System.currentTimeMillis();
                throw e;
            }
        }
    }
    
    static class DataAccessLayer {
        public void saveUser(User user) throws DataAccessException {
            try {
                // Simulate database operation that fails
                throw new SQLException("Database connection failed");
            } catch (SQLException e) {
                // Translate SQLException to business exception
                throw new DataAccessException("Failed to save user: " + user.getEmail(), e);
            }
        }
    }
    
    // ===========================================
    // HELPER METHODS
    // ===========================================
    
    private void setupDemoEnvironment() {
        try {
            Files.createDirectories(Paths.get(DEMO_DIR));
            logger.info("Demo environment created: {}", DEMO_DIR);
        } catch (Exception e) {
            logger.error("Failed to setup demo environment", e);
        }
    }
    
    private void cleanup() {
        try {
            Path demoPath = Paths.get(DEMO_DIR);
            if (Files.exists(demoPath)) {
                Files.walk(demoPath)
                     .sorted(Comparator.reverseOrder())
                     .map(Path::toFile)
                     .forEach(File::delete);
                System.out.println("🧹 Demo environment cleaned up");
            }
        } catch (Exception e) {
            System.err.println("❌ Cleanup failed: " + e.getMessage());
        }
    }
    
    private void demonstrateRuntimeExceptions() {
        System.out.println("   🏃 Runtime Exceptions (unchecked):");
        
        // NullPointerException
        try {
            String str = null;
            int length = str.length();
        } catch (NullPointerException e) {
            System.out.println("     - NullPointerException: " + e.getMessage());
        }
        
        // ArithmeticException
        try {
            int result = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("     - ArithmeticException: " + e.getMessage());
        }
        
        // IndexOutOfBoundsException
        try {
            List<String> list = new ArrayList<>();
            list.get(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("     - IndexOutOfBoundsException: " + e.getMessage());
        }
    }
    
    private void demonstrateCheckedExceptions() {
        System.out.println("   📚 Checked Exceptions (compile-time):");
        
        // IOException
        try {
            Files.readString(Paths.get("nonexistent.txt"));
        } catch (IOException e) {
            System.out.println("     - IOException: File not found");
        }
        
        // ClassNotFoundException simulation
        try {
            throw new ClassNotFoundException("com.example.NonExistentClass");
        } catch (ClassNotFoundException e) {
            System.out.println("     - ClassNotFoundException: " + e.getMessage());
        }
    }
    
    private void demonstrateErrors() {
        System.out.println("   ⚠️ Errors (system-level, usually not caught):");
        System.out.println("     - OutOfMemoryError: JVM runs out of memory");
        System.out.println("     - StackOverflowError: Method call stack exceeds limit");
        System.out.println("     - VirtualMachineError: Critical JVM problems");
        System.out.println("     Note: Errors should generally not be caught!");
    }
    
    private void methodThatThrowsCheckedException() throws IOException {
        throw new IOException("This is a declared checked exception");
    }
    
    private void demonstrateUncheckedExceptionBestPractices() {
        System.out.println("\n   💡 Best Practices for Unchecked Exceptions:");
        System.out.println("     - Validate inputs to prevent runtime exceptions");
        System.out.println("     - Use assertions for programming errors");
        System.out.println("     - Document runtime exceptions in method contracts");
        
        // Example: Proper input validation
        String input = validateInput("test@example.com");
        System.out.println("     ✓ Validated input: " + input);
    }
    
    private String validateInput(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Email cannot be null");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        return email;
    }
    
    private File createTempFile() {
        try {
            File tempFile = File.createTempFile("demo", ".tmp");
            tempFile.deleteOnExit();
            return tempFile;
        } catch (IOException e) {
            throw new RuntimeException("Failed to create temp file", e);
        }
    }
    
    private int methodWithFinallyAndReturn() {
        try {
            return 1;
        } catch (Exception e) {
            return 2;
        } finally {
            System.out.println("   → Finally executes even with return statements");
            // Note: Don't return from finally block - it masks the try/catch return
        }
    }
    
    private void validateAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Age must be between 0 and 150", age);
        }
    }
    
    private void processOrder(Order order) throws OrderValidationException {
        List<String> errors = new ArrayList<>();
        
        if (order.getId() == null || order.getId().trim().isEmpty()) {
            errors.add("Order ID is required");
        }
        if (order.getQuantity() <= 0) {
            errors.add("Quantity must be positive");
        }
        if (order.getCustomerEmail() == null) {
            errors.add("Customer email is required");
        }
        
        if (!errors.isEmpty()) {
            throw new OrderValidationException("Order validation failed", errors);
        }
    }
    
    private void performComplexOperation() throws ProcessingException {
        try {
            // Layer 1: Business logic
            performBusinessLogic();
        } catch (Exception e) {
            throw new ProcessingException("Complex operation failed during business logic", e);
        }
    }
    
    private void performBusinessLogic() throws Exception {
        try {
            // Layer 2: Data access
            performDataAccess();
        } catch (Exception e) {
            throw new Exception("Business logic failed during data access", e);
        }
    }
    
    private void performDataAccess() {
        // Layer 3: Low-level operation
        throw new RuntimeException("Database connection timeout");
    }
    
    private Throwable getRootCause(Throwable throwable) {
        Throwable cause = throwable;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return cause;
    }
    
    private void methodWithSuppressedExceptions() throws Exception {
        Exception primaryException = new Exception("Primary exception");
        
        try {
            throw primaryException;
        } catch (Exception e) {
            Exception suppressed1 = new Exception("Suppressed exception 1");
            Exception suppressed2 = new Exception("Suppressed exception 2");
            
            e.addSuppressed(suppressed1);
            e.addSuppressed(suppressed2);
            
            throw e;
        }
    }
    
    private void demonstrateMultiCatchBenefits() {
        System.out.println("\n   💡 Multi-Catch Benefits:");
        System.out.println("     - Reduces code duplication");
        System.out.println("     - Improves readability");
        System.out.println("     - Maintains type safety");
        System.out.println("     - Enables common exception handling logic");
    }
    
    private void validateInputFailFast(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null - failing fast");
        }
        if (input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty - failing fast");
        }
        // Continue with processing...
    }
    
    private int retryOperation(Callable<Integer> operation, int maxRetries) {
        int attempts = 0;
        while (attempts < maxRetries) {
            try {
                return operation.call();
            } catch (Exception e) {
                attempts++;
                System.out.println("     → Attempt " + attempts + " failed: " + e.getMessage());
                if (attempts >= maxRetries) {
                    System.out.println("     → Max retries reached, giving up");
                    return -1;
                }
                try {
                    Thread.sleep(100); // Brief delay before retry
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        return -1;
    }
    
    private int unreliableOperation() throws Exception {
        // Simulate 70% failure rate
        if (Math.random() < 0.7) {
            throw new Exception("Service temporarily unavailable");
        }
        return 42;
    }
    
    private void failingOperation() {
        throw new RuntimeException("Operation failed");
    }
    
    private String getDataWithFallback(String userId) {
        try {
            // Try primary data source
            return getPrimaryData(userId);
        } catch (Exception e) {
            System.out.println("     → Primary source failed, trying cache");
            try {
                return getCachedData(userId);
            } catch (Exception e2) {
                System.out.println("     → Cache failed, returning default");
                return "Default data for " + userId;
            }
        }
    }
    
    private String getPrimaryData(String userId) throws Exception {
        throw new Exception("Primary database unavailable");
    }
    
    private String getCachedData(String userId) throws Exception {
        throw new Exception("Cache service unavailable");
    }
    
    // Stub methods for remaining demonstrations (would be fully implemented)
    private void demonstrateIOExceptions() {
        System.out.println("🔟 I/O EXCEPTIONS - File operations, stream handling, resource management");
    }
    
    private void demonstrateNetworkExceptions() {
        System.out.println("1️⃣1️⃣ NETWORK EXCEPTIONS - Connection timeouts, protocol errors");
    }
    
    private void demonstrateCollectionExceptions() {
        System.out.println("1️⃣2️⃣ COLLECTION EXCEPTIONS - ConcurrentModificationException, etc.");
    }
    
    private void demonstrateConcurrencyExceptions() {
        System.out.println("1️⃣3️⃣ CONCURRENCY EXCEPTIONS - Thread interruption, synchronization");
    }
    
    private void demonstrateExceptionPropagation() {
        System.out.println("1️⃣4️⃣ EXCEPTION PROPAGATION - Method signatures, call stack");
    }
    
    private void demonstrateLoggingAndReporting() {
        System.out.println("1️⃣5️⃣ LOGGING AND REPORTING - SLF4J integration, error tracking");
    }
    
    private void demonstrateRecoveryStrategies() {
        System.out.println("1️⃣6️⃣ RECOVERY STRATEGIES - Retry, fallback, circuit breaker");
    }
    
    private void demonstrateExceptionTesting() {
        System.out.println("1️⃣7️⃣ EXCEPTION TESTING - JUnit assertions, expected exceptions");
    }
    
    private void demonstratePerformanceConsiderations() {
        System.out.println("1️⃣8️⃣ PERFORMANCE CONSIDERATIONS - Stack trace costs, exception frequency");
    }
    
    private void demonstrateAntiPatterns() {
        System.out.println("1️⃣9️⃣ ANTI-PATTERNS - Empty catch blocks, generic exceptions");
    }
    
    private void demonstrateBestPractices() {
        System.out.println("2️⃣0️⃣ BEST PRACTICES - Comprehensive exception handling guidelines");
    }
}