package operators;

/**
 * Java Operators Comprehensive Demo
 * 
 * This class demonstrates all types of operators in Java:
 * - Arithmetic operators
 * - Assignment operators
 * - Comparison operators
 * - Logical operators
 * - Bitwise operators
 * - Unary operators
 * - Ternary operator
 * - Instanceof operator
 */
public class OperatorsDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Java Operators Comprehensive Demo ===");
        
        OperatorsDemo demo = new OperatorsDemo();
        
        demo.demonstrateArithmeticOperators();
        demo.demonstrateAssignmentOperators();
        demo.demonstrateComparisonOperators();
        demo.demonstrateLogicalOperators();
        demo.demonstrateUnaryOperators();
        demo.demonstrateBitwiseOperators();
        demo.demonstrateTernaryOperator();
        demo.demonstrateInstanceofOperator();
        demo.demonstrateOperatorPrecedence();
        
        System.out.println("\n=== End of Operators Demo ===");
    }
    
    /**
     * Demonstrates arithmetic operators (+, -, *, /, %)
     */
    private void demonstrateArithmeticOperators() {
        System.out.println("\n--- Arithmetic Operators ---");
        
        int a = 15;
        int b = 4;
        
        // Basic arithmetic operations
        int addition = a + b;           // 19
        int subtraction = a - b;        // 11
        int multiplication = a * b;     // 60
        int division = a / b;           // 3 (integer division)
        int modulus = a % b;            // 3 (remainder)
        
        System.out.println("Given: a = " + a + ", b = " + b);
        System.out.println("Addition (a + b): " + addition);
        System.out.println("Subtraction (a - b): " + subtraction);
        System.out.println("Multiplication (a * b): " + multiplication);
        System.out.println("Division (a / b): " + division + " (integer division)");
        System.out.println("Modulus (a % b): " + modulus + " (remainder)");
        
        // Floating-point division
        double floatDivision = (double) a / b;  // 3.75
        System.out.println("Float Division ((double)a / b): " + floatDivision);
        
        // Working with different data types
        double x = 10.5;
        int y = 3;
        double result = x + y;          // Automatic type promotion
        System.out.println("Mixed types (10.5 + 3): " + result);
        
        // Special cases
        System.out.println("Division by zero handling:");
        try {
            int divByZero = 10 / 0;     // This will throw ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("  Integer division by zero: " + e.getMessage());
        }
        
        double floatDivByZero = 10.0 / 0;   // Returns Infinity
        System.out.println("  Float division by zero: " + floatDivByZero);
        
        double nanResult = 0.0 / 0.0;       // Returns NaN
        System.out.println("  0.0 / 0.0 result: " + nanResult);
    }
    
    /**
     * Demonstrates assignment operators (=, +=, -=, *=, /=, %=)
     */
    private void demonstrateAssignmentOperators() {
        System.out.println("\n--- Assignment Operators ---");
        
        int value = 10;
        System.out.println("Initial value: " + value);
        
        // Compound assignment operators
        value += 5;     // value = value + 5 → 15
        System.out.println("After += 5: " + value);
        
        value -= 3;     // value = value - 3 → 12
        System.out.println("After -= 3: " + value);
        
        value *= 2;     // value = value * 2 → 24
        System.out.println("After *= 2: " + value);
        
        value /= 4;     // value = value / 4 → 6
        System.out.println("After /= 4: " + value);
        
        value %= 5;     // value = value % 5 → 1
        System.out.println("After %= 5: " + value);
        
        // Bitwise compound assignments
        int bits = 12;  // Binary: 1100
        System.out.println("\nBitwise assignments (starting with " + bits + "):");
        
        bits &= 10;     // AND assignment: 1100 & 1010 = 1000 → 8
        System.out.println("After &= 10: " + bits);
        
        bits |= 5;      // OR assignment: 1000 | 0101 = 1101 → 13
        System.out.println("After |= 5: " + bits);
        
        bits ^= 7;      // XOR assignment: 1101 ^ 0111 = 1010 → 10
        System.out.println("After ^= 7: " + bits);
        
        bits <<= 1;     // Left shift: 1010 << 1 = 10100 → 20
        System.out.println("After <<= 1: " + bits);
        
        bits >>= 2;     // Right shift: 10100 >> 2 = 101 → 5
        System.out.println("After >>= 2: " + bits);
    }
    
    /**
     * Demonstrates comparison operators (==, !=, <, >, <=, >=)
     */
    private void demonstrateComparisonOperators() {
        System.out.println("\n--- Comparison Operators ---");
        
        int x = 10;
        int y = 15;
        int z = 10;
        
        System.out.println("Given: x = " + x + ", y = " + y + ", z = " + z);
        
        // Equality operators
        boolean equal = (x == z);           // true
        boolean notEqual = (x != y);        // true
        System.out.println("x == z: " + equal);
        System.out.println("x != y: " + notEqual);
        
        // Relational operators
        boolean lessThan = (x < y);         // true
        boolean greaterThan = (x > y);      // false
        boolean lessOrEqual = (x <= z);     // true
        boolean greaterOrEqual = (y >= x);  // true
        
        System.out.println("x < y: " + lessThan);
        System.out.println("x > y: " + greaterThan);
        System.out.println("x <= z: " + lessOrEqual);
        System.out.println("y >= x: " + greaterOrEqual);
        
        // String comparison (reference vs content)
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String("Hello");
        
        System.out.println("\nString comparisons:");
        System.out.println("str1 == str2: " + (str1 == str2));           // true (same reference)
        System.out.println("str1 == str3: " + (str1 == str3));           // false (different reference)
        System.out.println("str1.equals(str3): " + str1.equals(str3));   // true (same content)
        
        // Comparing different data types requires casting
        double d = 10.0;
        System.out.println("int 10 == double 10.0: " + (x == d));        // true (automatic conversion)
        
        // Character comparison
        char c1 = 'A';
        char c2 = 65;   // ASCII value of 'A'
        System.out.println("'A' == 65: " + (c1 == c2));                  // true
    }
    
    /**
     * Demonstrates logical operators (&&, ||, !)
     */
    private void demonstrateLogicalOperators() {
        System.out.println("\n--- Logical Operators ---");
        
        boolean a = true;
        boolean b = false;
        boolean c = true;
        
        System.out.println("Given: a = " + a + ", b = " + b + ", c = " + c);
        
        // AND operator (&&)
        boolean andResult = a && c;         // true && true = true
        boolean andResult2 = a && b;        // true && false = false
        System.out.println("a && c: " + andResult);
        System.out.println("a && b: " + andResult2);
        
        // OR operator (||)
        boolean orResult = a || b;          // true || false = true
        boolean orResult2 = b || false;     // false || false = false
        System.out.println("a || b: " + orResult);
        System.out.println("b || false: " + orResult2);
        
        // NOT operator (!)
        boolean notResult = !a;             // !true = false
        boolean notResult2 = !b;            // !false = true
        System.out.println("!a: " + notResult);
        System.out.println("!b: " + notResult2);
        
        // Complex expressions
        boolean complex = (a && c) || (!b && a);    // (true && true) || (!false && true) = true || true = true
        System.out.println("(a && c) || (!b && a): " + complex);
        
        // Short-circuit evaluation
        System.out.println("\nShort-circuit evaluation:");
        int x = 5;
        boolean shortCircuit = (x > 10) && (++x > 0);  // Second part not evaluated
        System.out.println("(5 > 10) && (++x > 0): " + shortCircuit + ", x = " + x);  // x is still 5
        
        boolean noShortCircuit = (x < 10) && (++x > 0); // Second part is evaluated
        System.out.println("(5 < 10) && (++x > 0): " + noShortCircuit + ", x = " + x); // x is now 6
        
        // Practical example
        String str = null;
        boolean safeCheck = (str != null) && (str.length() > 0);    // Prevents NullPointerException
        System.out.println("Safe null check: " + safeCheck);
    }
    
    /**
     * Demonstrates unary operators (++, --, +, -, !)
     */
    private void demonstrateUnaryOperators() {
        System.out.println("\n--- Unary Operators ---");
        
        int value = 10;
        System.out.println("Initial value: " + value);
        
        // Pre-increment and post-increment
        int preIncrement = ++value;     // Increment first, then use: value becomes 11, return 11
        System.out.println("Pre-increment (++value): " + preIncrement + ", value: " + value);
        
        int postIncrement = value++;    // Use first, then increment: return 11, value becomes 12
        System.out.println("Post-increment (value++): " + postIncrement + ", value: " + value);
        
        // Pre-decrement and post-decrement
        int preDecrement = --value;     // Decrement first, then use: value becomes 11, return 11
        System.out.println("Pre-decrement (--value): " + preDecrement + ", value: " + value);
        
        int postDecrement = value--;    // Use first, then decrement: return 11, value becomes 10
        System.out.println("Post-decrement (value--): " + postDecrement + ", value: " + value);
        
        // Unary plus and minus
        int positive = +value;          // Unary plus (usually redundant)
        int negative = -value;          // Unary minus (negation)
        System.out.println("Unary plus (+value): " + positive);
        System.out.println("Unary minus (-value): " + negative);
        
        // Logical NOT
        boolean flag = true;
        boolean notFlag = !flag;        // Logical negation
        System.out.println("Logical NOT (!true): " + notFlag);
        
        // Bitwise NOT (complement)
        int bits = 5;                   // Binary: 00000101
        int complement = ~bits;         // Binary: 11111010 (two's complement)
        System.out.println("Bitwise NOT (~5): " + complement);
        
        // Practical examples
        System.out.println("\nPractical examples:");
        
        // Loop counter
        int counter = 0;
        System.out.println("Loop simulation:");
        while (counter < 3) {
            System.out.println("  Iteration " + (++counter));
        }
        
        // Toggle boolean
        boolean toggle = false;
        toggle = !toggle;               // Flip the value
        System.out.println("Toggle boolean: " + toggle);
    }
    
    /**
     * Demonstrates bitwise operators (&, |, ^, ~, <<, >>, >>>)
     */
    private void demonstrateBitwiseOperators() {
        System.out.println("\n--- Bitwise Operators ---");
        
        int a = 12;     // Binary: 1100
        int b = 10;     // Binary: 1010
        
        System.out.println("Given: a = " + a + " (binary: " + Integer.toBinaryString(a) + ")");
        System.out.println("       b = " + b + " (binary: " + Integer.toBinaryString(b) + ")");
        
        // Bitwise AND
        int andResult = a & b;          // 1100 & 1010 = 1000 → 8
        System.out.println("AND (a & b): " + andResult + " (binary: " + Integer.toBinaryString(andResult) + ")");
        
        // Bitwise OR
        int orResult = a | b;           // 1100 | 1010 = 1110 → 14
        System.out.println("OR (a | b): " + orResult + " (binary: " + Integer.toBinaryString(orResult) + ")");
        
        // Bitwise XOR
        int xorResult = a ^ b;          // 1100 ^ 1010 = 0110 → 6
        System.out.println("XOR (a ^ b): " + xorResult + " (binary: " + Integer.toBinaryString(xorResult) + ")");
        
        // Bitwise NOT (Complement)
        int notResult = ~a;             // ~1100 = ...11110011 (two's complement)
        System.out.println("NOT (~a): " + notResult + " (binary: " + Integer.toBinaryString(notResult) + ")");
        
        // Left shift
        int leftShift = a << 2;         // 1100 << 2 = 110000 → 48
        System.out.println("Left shift (a << 2): " + leftShift + " (binary: " + Integer.toBinaryString(leftShift) + ")");
        
        // Right shift (signed)
        int rightShift = a >> 1;        // 1100 >> 1 = 110 → 6
        System.out.println("Right shift (a >> 1): " + rightShift + " (binary: " + Integer.toBinaryString(rightShift) + ")");
        
        // Unsigned right shift
        int unsignedRightShift = a >>> 1;   // Same as >> for positive numbers
        System.out.println("Unsigned right shift (a >>> 1): " + unsignedRightShift);
        
        // Negative number example
        int negative = -8;              // Two's complement representation
        System.out.println("\nNegative number example: " + negative);
        System.out.println("Signed right shift (-8 >> 1): " + (negative >> 1));
        System.out.println("Unsigned right shift (-8 >>> 1): " + (negative >>> 1));
        
        // Practical applications
        System.out.println("\nPractical applications:");
        
        // Check if number is even/odd using bitwise AND
        int number = 15;
        boolean isEven = (number & 1) == 0;
        System.out.println(number + " is even: " + isEven);
        
        // Multiply/divide by powers of 2 using shifts
        int multiplyBy4 = number << 2;      // Equivalent to number * 4
        int divideBy2 = number >> 1;        // Equivalent to number / 2
        System.out.println(number + " * 4 = " + multiplyBy4 + " (using << 2)");
        System.out.println(number + " / 2 = " + divideBy2 + " (using >> 1)");
        
        // Set/clear/toggle bits (bit manipulation)
        int flags = 0;                      // Starting with no flags
        int flag1 = 1 << 0;                 // First bit: 0001
        int flag2 = 1 << 1;                 // Second bit: 0010
        int flag3 = 1 << 2;                 // Third bit: 0100
        
        flags |= flag1;                     // Set first flag
        flags |= flag3;                     // Set third flag
        System.out.println("Set flags 1 and 3: " + Integer.toBinaryString(flags));
        
        boolean hasFlag2 = (flags & flag2) != 0;   // Check if flag2 is set
        System.out.println("Has flag 2: " + hasFlag2);
        
        flags ^= flag1;                     // Toggle first flag
        System.out.println("Toggle flag 1: " + Integer.toBinaryString(flags));
    }
    
    /**
     * Demonstrates ternary operator (condition ? value1 : value2)
     */
    private void demonstrateTernaryOperator() {
        System.out.println("\n--- Ternary Operator ---");
        
        int a = 15;
        int b = 10;
        
        // Basic ternary operation
        int max = (a > b) ? a : b;          // If a > b, return a, else return b
        System.out.println("Maximum of " + a + " and " + b + ": " + max);
        
        int min = (a < b) ? a : b;          // If a < b, return a, else return b
        System.out.println("Minimum of " + a + " and " + b + ": " + min);
        
        // String result
        String result = (a > b) ? "a is greater" : "b is greater or equal";
        System.out.println("Comparison result: " + result);
        
        // Nested ternary operators
        int x = 5;
        String category = (x > 10) ? "High" : (x > 5) ? "Medium" : "Low";
        System.out.println("Category for " + x + ": " + category);
        
        // Ternary with method calls
        String message = (a % 2 == 0) ? getEvenMessage(a) : getOddMessage(a);
        System.out.println("Number type message: " + message);
        
        // Ternary for null safety
        String nullableString = null;
        String safeString = (nullableString != null) ? nullableString : "Default Value";
        System.out.println("Safe string: " + safeString);
        
        // Complex conditions
        boolean isPositive = a > 0;
        boolean isEven = a % 2 == 0;
        String description = (isPositive && isEven) ? "Positive Even" :
                           (isPositive && !isEven) ? "Positive Odd" :
                           (!isPositive && isEven) ? "Negative Even" : "Negative Odd";
        System.out.println("Number description for " + a + ": " + description);
        
        // Ternary vs if-else comparison
        System.out.println("\nTernary vs If-Else:");
        
        // Using ternary
        int ternaryResult = (a > b) ? a * 2 : b * 2;
        System.out.println("Ternary result: " + ternaryResult);
        
        // Equivalent if-else
        int ifElseResult;
        if (a > b) {
            ifElseResult = a * 2;
        } else {
            ifElseResult = b * 2;
        }
        System.out.println("If-else result: " + ifElseResult);
    }
    
    /**
     * Helper method for ternary operator demonstration
     */
    private String getEvenMessage(int number) {
        return number + " is an even number";
    }
    
    /**
     * Helper method for ternary operator demonstration
     */
    private String getOddMessage(int number) {
        return number + " is an odd number";
    }
    
    /**
     * Demonstrates instanceof operator
     */
    private void demonstrateInstanceofOperator() {
        System.out.println("\n--- Instanceof Operator ---");
        
        // Create objects of different types
        Object obj = "Hello World";
        String str = "Java Programming";
        Integer num = 42;
        Object nullObj = null;
        
        // instanceof checks
        boolean isString = obj instanceof String;           // true
        boolean isInteger = obj instanceof Integer;         // false
        boolean isObject = str instanceof Object;           // true (String extends Object)
        boolean isStringFromStr = str instanceof String;    // true
        boolean isNumber = num instanceof Number;           // true (Integer extends Number)
        boolean isNull = nullObj instanceof String;         // false (null is not instance of anything)
        
        System.out.println("obj (\"Hello World\") instanceof String: " + isString);
        System.out.println("obj instanceof Integer: " + isInteger);
        System.out.println("str instanceof Object: " + isObject);
        System.out.println("str instanceof String: " + isStringFromStr);
        System.out.println("num instanceof Number: " + isNumber);
        System.out.println("null instanceof String: " + isNull);
        
        // Practical usage with type casting
        System.out.println("\nPractical usage with casting:");
        
        Object[] objects = {"Hello", 123, 45.67, true};
        
        for (Object item : objects) {
            if (item instanceof String) {
                String stringItem = (String) item;
                System.out.println("String: " + stringItem + " (length: " + stringItem.length() + ")");
            } else if (item instanceof Integer) {
                Integer intItem = (Integer) item;
                System.out.println("Integer: " + intItem + " (doubled: " + (intItem * 2) + ")");
            } else if (item instanceof Double) {
                Double doubleItem = (Double) item;
                System.out.println("Double: " + doubleItem + " (squared: " + (doubleItem * doubleItem) + ")");
            } else if (item instanceof Boolean) {
                Boolean boolItem = (Boolean) item;
                System.out.println("Boolean: " + boolItem + " (negated: " + (!boolItem) + ")");
            } else {
                System.out.println("Unknown type: " + item.getClass().getSimpleName());
            }
        }
        
        // Inheritance example
        System.out.println("\nInheritance example:");
        
        class Animal {}
        class Dog extends Animal {}
        class Cat extends Animal {}
        
        Animal dog = new Dog();
        Animal cat = new Cat();
        
        System.out.println("dog instanceof Animal: " + (dog instanceof Animal));   // true
        System.out.println("dog instanceof Dog: " + (dog instanceof Dog));         // true
        System.out.println("dog instanceof Cat: " + (dog instanceof Cat));         // false
        System.out.println("cat instanceof Animal: " + (cat instanceof Animal));   // true
    }
    
    /**
     * Demonstrates operator precedence and associativity
     */
    private void demonstrateOperatorPrecedence() {
        System.out.println("\n--- Operator Precedence and Associativity ---");
        
        // Arithmetic precedence (* and / before + and -)
        int result1 = 2 + 3 * 4;        // 2 + 12 = 14 (not 20)
        int result2 = (2 + 3) * 4;      // 5 * 4 = 20
        System.out.println("2 + 3 * 4 = " + result1 + " (multiplication first)");
        System.out.println("(2 + 3) * 4 = " + result2 + " (parentheses change order)");
        
        // Mixed operators
        int a = 10, b = 5, c = 2;
        int result3 = a + b * c / 2 - 1;    // 10 + (5 * 2) / 2 - 1 = 10 + 5 - 1 = 14
        System.out.println("10 + 5 * 2 / 2 - 1 = " + result3);
        
        // Logical operators precedence
        boolean x = true, y = false, z = true;
        boolean result4 = x || y && z;      // x || (y && z) = true || false = true
        boolean result5 = (x || y) && z;    // (true || false) && true = true
        System.out.println("true || false && true = " + result4 + " (&& has higher precedence)");
        System.out.println("(true || false) && true = " + result5);
        
        // Assignment and comparison
        int value = 5;
        // boolean result6 = value = 10 > 8;   // This won't compile! Assignment has lower precedence
        // Correct way:
        boolean result7 = (value = 10) > 8; // Assign 10 to value, then compare with 8
        System.out.println("(value = 10) > 8 = " + result7 + ", value = " + value);
        
        // Associativity examples
        int left = 20 - 10 - 5;            // Left-to-right: (20 - 10) - 5 = 5
        int assign = a = b = c = 15;       // Right-to-left: a = (b = (c = 15))
        System.out.println("20 - 10 - 5 = " + left + " (left associativity)");
        System.out.println("a = b = c = 15 results in a = " + a + ", b = " + b + ", c = " + c);
        
        // Complex expression
        int complex = 2 + 3 * 4 > 10 ? 100 : 200;   // ((2 + (3 * 4)) > 10) ? 100 : 200
        System.out.println("2 + 3 * 4 > 10 ? 100 : 200 = " + complex);
        
        // Operator precedence table (highest to lowest)
        System.out.println("\nOperator Precedence (highest to lowest):");
        System.out.println("1. Postfix: expr++, expr--");
        System.out.println("2. Unary: ++expr, --expr, +expr, -expr, ~, !");
        System.out.println("3. Multiplicative: *, /, %");
        System.out.println("4. Additive: +, -");
        System.out.println("5. Shift: <<, >>, >>>");
        System.out.println("6. Relational: <, >, <=, >=, instanceof");
        System.out.println("7. Equality: ==, !=");
        System.out.println("8. Bitwise AND: &");
        System.out.println("9. Bitwise XOR: ^");
        System.out.println("10. Bitwise OR: |");
        System.out.println("11. Logical AND: &&");
        System.out.println("12. Logical OR: ||");
        System.out.println("13. Ternary: ? :");
        System.out.println("14. Assignment: =, +=, -=, *=, /=, %=, &=, |=, ^=, <<=, >>=, >>>=");
    }
}