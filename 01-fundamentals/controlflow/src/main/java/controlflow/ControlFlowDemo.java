package controlflow;

import java.util.Scanner;

/**
 * Java Control Flow Comprehensive Demo
 * 
 * This class demonstrates all control flow statements in Java:
 * - If-else statements
 * - Switch statements (traditional and enhanced)
 * - For loops (traditional and enhanced)
 * - While and do-while loops
 * - Break and continue statements
 * - Nested control structures
 * - Exception control flow
 */
public class ControlFlowDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Java Control Flow Comprehensive Demo ===");
        
        ControlFlowDemo demo = new ControlFlowDemo();
        
        demo.demonstrateIfElseStatements();
        demo.demonstrateSwitchStatements();
        demo.demonstrateForLoops();
        demo.demonstrateWhileLoops();
        demo.demonstrateBreakAndContinue();
        demo.demonstrateNestedStructures();
        demo.demonstrateExceptionControlFlow();
        demo.demonstratePracticalExamples();
        
        System.out.println("\n=== End of Control Flow Demo ===");
    }
    
    /**
     * Demonstrates if-else statements and variations
     */
    private void demonstrateIfElseStatements() {
        System.out.println("\n--- If-Else Statements ---");
        
        int score = 85;
        int age = 20;
        boolean hasLicense = true;
        
        // Simple if statement
        if (score >= 90) {
            System.out.println("Excellent grade!");
        }
        
        // If-else statement
        if (score >= 60) {
            System.out.println("Score " + score + ": Passing grade");
        } else {
            System.out.println("Score " + score + ": Failing grade");
        }
        
        // If-else-if ladder
        String grade;
        if (score >= 90) {
            grade = "A";
        } else if (score >= 80) {
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        } else if (score >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("Grade for score " + score + ": " + grade);
        
        // Nested if statements
        if (age >= 18) {
            System.out.println("Adult: " + age + " years old");
            if (hasLicense) {
                System.out.println("  Can drive legally");
                if (age >= 21) {
                    System.out.println("  Can drink alcohol (in US)");
                }
            } else {
                System.out.println("  Cannot drive (no license)");
            }
        } else {
            System.out.println("Minor: " + age + " years old");
        }
        
        // Complex conditions
        if (age >= 16 && hasLicense && score >= 70) {
            System.out.println("Eligible for student driver program");
        }
        
        // Short-circuit evaluation
        String name = null;
        if (name != null && name.length() > 0) {
            System.out.println("Valid name: " + name);
        } else {
            System.out.println("Invalid or null name");
        }
        
        // Ternary operator as alternative
        String eligibility = (age >= 18) ? "Eligible to vote" : "Not eligible to vote";
        System.out.println(eligibility);
    }
    
    /**
     * Demonstrates switch statements (traditional and enhanced)
     */
    private void demonstrateSwitchStatements() {
        System.out.println("\n--- Switch Statements ---");
        
        int dayOfWeek = 3;
        char grade = 'B';
        String month = "March";
        
        // Traditional switch statement
        System.out.println("Traditional switch (day " + dayOfWeek + "):");
        switch (dayOfWeek) {
            case 1:
                System.out.println("  Monday - Back to work!");
                break;
            case 2:
                System.out.println("  Tuesday - Getting into the groove");
                break;
            case 3:
                System.out.println("  Wednesday - Hump day!");
                break;
            case 4:
                System.out.println("  Thursday - Almost there");
                break;
            case 5:
                System.out.println("  Friday - TGIF!");
                break;
            case 6:
            case 7:
                System.out.println("  Weekend - Relax time!");
                break;
            default:
                System.out.println("  Invalid day");
        }
        
        // Switch with fallthrough (intentional)
        System.out.println("Grade " + grade + " characteristics:");
        switch (grade) {
            case 'A':
                System.out.println("  Excellent performance");
            case 'B':
                System.out.println("  Good performance");
            case 'C':
                System.out.println("  Average performance");
                System.out.println("  Passing grade");
                break;
            case 'D':
                System.out.println("  Below average");
                System.out.println("  Passing grade");
                break;
            case 'F':
                System.out.println("  Failing grade");
                break;
            default:
                System.out.println("  Invalid grade");
        }
        
        // Enhanced switch (Java 14+) - Switch expressions
        String seasonDescription = switch (month) {
            case "December", "January", "February" -> "Winter - Cold season";
            case "March", "April", "May" -> "Spring - Flowers bloom";
            case "June", "July", "August" -> "Summer - Hot season";
            case "September", "October", "November" -> "Autumn - Leaves fall";
            default -> "Unknown month";
        };
        System.out.println("Month " + month + ": " + seasonDescription);
        
        // Enhanced switch with yield (for complex logic)
        int daysInMonth = switch (month) {
            case "January", "March", "May", "July", "August", "October", "December" -> 31;
            case "April", "June", "September", "November" -> 30;
            case "February" -> {
                // Complex logic with yield
                boolean isLeapYear = false; // Simplified
                yield isLeapYear ? 29 : 28;
            }
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
        System.out.println(month + " has " + daysInMonth + " days");
        
        // Switch with enum
        demonstrateSwitchWithEnum();
    }
    
    /**
     * Helper method to demonstrate switch with enum
     */
    private void demonstrateSwitchWithEnum() {
        enum Status { PENDING, APPROVED, REJECTED, CANCELLED }
        
        Status currentStatus = Status.APPROVED;
        
        String message = switch (currentStatus) {
            case PENDING -> "Application is under review";
            case APPROVED -> "Application has been approved";
            case REJECTED -> "Application has been rejected";
            case CANCELLED -> "Application has been cancelled";
        };
        
        System.out.println("Status: " + message);
    }
    
    /**
     * Demonstrates for loops (traditional and enhanced)
     */
    private void demonstrateForLoops() {
        System.out.println("\n--- For Loops ---");
        
        // Basic for loop
        System.out.print("Basic for loop (1 to 5): ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Counting backwards
        System.out.print("Countdown: ");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("Blast off!");
        
        // Step by 2
        System.out.print("Even numbers (0-10): ");
        for (int i = 0; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Multiple variables in for loop
        System.out.print("Multiple variables: ");
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.print("(" + i + "," + j + ") ");
        }
        System.out.println();
        
        // Infinite loop (with break)
        System.out.print("Controlled infinite loop: ");
        int counter = 0;
        for (;;) {
            System.out.print(counter + " ");
            counter++;
            if (counter > 5) break;
        }
        System.out.println();
        
        // Enhanced for loop (for-each)
        String[] fruits = {"Apple", "Banana", "Cherry", "Date"};
        System.out.print("Enhanced for loop: ");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.println();
        
        // Enhanced for with arrays
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("2D array with enhanced for:");
        for (int[] row : matrix) {
            System.out.print("  ");
            for (int element : row) {
                System.out.printf("%3d", element);
            }
            System.out.println();
        }
        
        // Nested for loops - multiplication table
        System.out.println("Multiplication table (1-5):");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
    
    /**
     * Demonstrates while and do-while loops
     */
    private void demonstrateWhileLoops() {
        System.out.println("\n--- While and Do-While Loops ---");
        
        // Basic while loop
        int count = 1;
        System.out.print("While loop (1-5): ");
        while (count <= 5) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
        
        // While loop with complex condition
        int number = 1000;
        int digits = 0;
        int temp = number;
        while (temp > 0) {
            temp /= 10;
            digits++;
        }
        System.out.println("Number of digits in " + number + ": " + digits);
        
        // Do-while loop (executes at least once)
        count = 6;
        System.out.print("Do-while loop (starting from 6): ");
        do {
            System.out.print(count + " ");
            count++;
        } while (count <= 5);  // Condition is false, but executes once
        System.out.println();
        
        // Practical example: input validation
        System.out.println("Simulated input validation:");
        int attempt = 0;
        boolean validInput = false;
        
        do {
            attempt++;
            // Simulate user input (in real scenario, you'd use Scanner)
            int userInput = (attempt == 1) ? 15 : (attempt == 2) ? -5 : 8;
            System.out.println("  Attempt " + attempt + ": input = " + userInput);
            
            if (userInput >= 1 && userInput <= 10) {
                validInput = true;
                System.out.println("  Valid input received!");
            } else {
                System.out.println("  Invalid input. Please enter 1-10.");
            }
        } while (!validInput && attempt < 3);
        
        if (!validInput) {
            System.out.println("  Maximum attempts exceeded.");
        }
        
        // Finding factorial using while
        int n = 5;
        int factorial = 1;
        int i = 1;
        while (i <= n) {
            factorial *= i;
            i++;
        }
        System.out.println("Factorial of " + n + ": " + factorial);
        
        // Fibonacci sequence
        System.out.print("Fibonacci sequence (first 10): ");
        int a = 0, b = 1;
        count = 0;
        while (count < 10) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
            count++;
        }
        System.out.println();
    }
    
    /**
     * Demonstrates break and continue statements
     */
    private void demonstrateBreakAndContinue() {
        System.out.println("\n--- Break and Continue Statements ---");
        
        // Break statement
        System.out.print("Break example (stop at 7): ");
        for (int i = 1; i <= 10; i++) {
            if (i == 7) {
                break;  // Exit the loop
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Continue statement
        System.out.print("Continue example (skip even numbers): ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;  // Skip rest of iteration
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Labeled break (for nested loops)
        System.out.println("Labeled break example:");
        outer: for (int i = 1; i <= 3; i++) {
            System.out.println("  Outer loop i = " + i);
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("    Breaking outer loop at i=2, j=2");
                    break outer;  // Break out of outer loop
                }
                System.out.println("    Inner loop j = " + j);
            }
        }
        
        // Labeled continue
        System.out.println("Labeled continue example:");
        outer: for (int i = 1; i <= 3; i++) {
            System.out.println("  Outer loop i = " + i);
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    System.out.println("    Continuing outer loop at j=2");
                    continue outer;  // Continue outer loop
                }
                System.out.println("    Inner loop j = " + j);
            }
            System.out.println("  End of outer loop iteration " + i);
        }
        
        // Practical example: finding prime numbers
        System.out.print("Prime numbers between 1 and 20: ");
        for (int num = 2; num <= 20; num++) {
            boolean isPrime = true;
            for (int divisor = 2; divisor <= Math.sqrt(num); divisor++) {
                if (num % divisor == 0) {
                    isPrime = false;
                    break;  // No need to check further
                }
            }
            if (isPrime) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
    
    /**
     * Demonstrates nested control structures
     */
    private void demonstrateNestedStructures() {
        System.out.println("\n--- Nested Control Structures ---");
        
        // Nested if-else with loops
        System.out.println("Grade analysis:");
        int[][] studentGrades = {
            {85, 92, 78, 96},  // Student 1
            {76, 84, 88, 72},  // Student 2
            {95, 89, 91, 87}   // Student 3
        };
        
        for (int student = 0; student < studentGrades.length; student++) {
            System.out.println("Student " + (student + 1) + ":");
            
            int total = 0;
            int highestGrade = 0;
            int lowestGrade = 100;
            
            for (int grade : studentGrades[student]) {
                total += grade;
                
                // Nested if for finding highest and lowest
                if (grade > highestGrade) {
                    highestGrade = grade;
                }
                if (grade < lowestGrade) {
                    lowestGrade = grade;
                }
                
                // Nested if-else for grade category
                String category;
                if (grade >= 90) {
                    category = "Excellent";
                } else if (grade >= 80) {
                    category = "Good";
                } else if (grade >= 70) {
                    category = "Satisfactory";
                } else {
                    category = "Needs Improvement";
                }
                System.out.println("  Grade: " + grade + " (" + category + ")");
            }
            
            double average = total / (double) studentGrades[student].length;
            System.out.printf("  Average: %.1f, Highest: %d, Lowest: %d%n", 
                            average, highestGrade, lowestGrade);
            System.out.println();
        }
        
        // Complex nested structure: number pattern
        System.out.println("Number pattern:");
        for (int i = 1; i <= 5; i++) {
            // Nested loop for spaces
            for (int spaces = 5 - i; spaces > 0; spaces--) {
                System.out.print(" ");
            }
            
            // Nested loop for numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                
                // Nested if for spacing
                if (j < i) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Demonstrates exception control flow
     */
    private void demonstrateExceptionControlFlow() {
        System.out.println("\n--- Exception Control Flow ---");
        
        // Try-catch-finally
        System.out.println("Exception handling example:");
        
        try {
            System.out.println("  Entering try block");
            int[] numbers = {1, 2, 3};
            
            // This will cause an exception
            System.out.println("  Accessing numbers[5]: " + numbers[5]);
            
            System.out.println("  This line won't execute");
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  Caught exception: " + e.getMessage());
            System.out.println("  Handling the error gracefully");
            
        } finally {
            System.out.println("  Finally block always executes");
        }
        
        System.out.println("  Program continues after exception handling");
        
        // Multiple catch blocks
        System.out.println("\nMultiple exception types:");
        
        String[] testInputs = {"123", "abc", null};
        
        for (String input : testInputs) {
            try {
                System.out.println("  Processing: " + input);
                int length = input.length();           // May throw NullPointerException
                int number = Integer.parseInt(input);   // May throw NumberFormatException
                System.out.println("    Success: " + number + " (length: " + length + ")");
                
            } catch (NullPointerException e) {
                System.out.println("    Error: Input is null");
                
            } catch (NumberFormatException e) {
                System.out.println("    Error: Not a valid number");
                
            } catch (Exception e) {
                System.out.println("    Unexpected error: " + e.getMessage());
            }
        }
        
        // Try-with-resources (automatic resource management)
        System.out.println("\nTry-with-resources simulation:");
        
        // Simulating resource management
        class MockResource implements AutoCloseable {
            private final String name;
            
            public MockResource(String name) {
                this.name = name;
                System.out.println("    Opening resource: " + name);
            }
            
            public void doSomething() {
                System.out.println("    Using resource: " + name);
            }
            
            @Override
            public void close() {
                System.out.println("    Closing resource: " + name);
            }
        }
        
        try (MockResource resource = new MockResource("Database Connection")) {
            resource.doSomething();
            // Resource will be automatically closed
            
        } catch (Exception e) {
            System.out.println("    Error using resource: " + e.getMessage());
        }
        
        System.out.println("    Resource has been automatically closed");
    }
    
    /**
     * Demonstrates practical examples combining multiple control flow concepts
     */
    private void demonstratePracticalExamples() {
        System.out.println("\n--- Practical Examples ---");
        
        // Example 1: Simple calculator
        System.out.println("Calculator simulation:");
        char[] operations = {'+', '-', '*', '/', '%'};
        int a = 15, b = 4;
        
        for (char op : operations) {
            try {
                double result = switch (op) {
                    case '+' -> a + b;
                    case '-' -> a - b;
                    case '*' -> a * b;
                    case '/' -> {
                        if (b == 0) throw new ArithmeticException("Division by zero");
                        yield (double) a / b;
                    }
                    case '%' -> {
                        if (b == 0) throw new ArithmeticException("Modulus by zero");
                        yield a % b;
                    }
                    default -> throw new IllegalArgumentException("Unknown operation");
                };
                System.out.printf("  %d %c %d = %.2f%n", a, op, b, result);
                
            } catch (ArithmeticException e) {
                System.out.printf("  %d %c %d = Error: %s%n", a, op, b, e.getMessage());
            }
        }
        
        // Example 2: Password strength checker
        System.out.println("\nPassword strength checker:");
        String[] passwords = {"abc", "Password1", "P@ssw0rd!", "weak"};
        
        for (String password : passwords) {
            System.out.print("  Password: '" + password + "' - ");
            
            int strength = 0;
            boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
            
            // Analyze password
            for (char c : password.toCharArray()) {
                if (Character.isUpperCase(c)) hasUpper = true;
                else if (Character.isLowerCase(c)) hasLower = true;
                else if (Character.isDigit(c)) hasDigit = true;
                else hasSpecial = true;
            }
            
            // Calculate strength
            if (password.length() >= 8) strength++;
            if (hasUpper) strength++;
            if (hasLower) strength++;
            if (hasDigit) strength++;
            if (hasSpecial) strength++;
            
            // Evaluate strength
            String strengthLevel = switch (strength) {
                case 0, 1, 2 -> "Weak";
                case 3 -> "Medium";
                case 4 -> "Strong";
                case 5 -> "Very Strong";
                default -> "Unknown";
            };
            
            System.out.println(strengthLevel + " (score: " + strength + "/5)");
        }
        
        // Example 3: Simple menu system
        System.out.println("\nMenu system simulation:");
        int[] userChoices = {1, 3, 5, 2, 4};  // Simulated user inputs
        
        for (int choice : userChoices) {
            System.out.println("User selected: " + choice);
            
            boolean continueMenu = switch (choice) {
                case 1 -> {
                    System.out.println("  Executing: View Profile");
                    yield true;
                }
                case 2 -> {
                    System.out.println("  Executing: Edit Settings");
                    yield true;
                }
                case 3 -> {
                    System.out.println("  Executing: View Reports");
                    yield true;
                }
                case 4 -> {
                    System.out.println("  Executing: Logout");
                    yield false;  // Exit menu
                }
                default -> {
                    System.out.println("  Invalid choice. Please try again.");
                    yield true;
                }
            };
            
            if (!continueMenu) {
                System.out.println("  Exiting menu system");
                break;
            }
        }
    }
}