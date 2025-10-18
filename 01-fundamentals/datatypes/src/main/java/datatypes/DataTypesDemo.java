package datatypes;

/**
 * Java Data Types Comprehensive Demo
 * 
 * This class demonstrates all Java data types including:
 * - Primitive data types (8 types)
 * - Reference data types
 * - Type conversion and casting
 * - Wrapper classes
 * - Constants and literals
 */
public class DataTypesDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Java Data Types Comprehensive Demo ===");
        
        DataTypesDemo demo = new DataTypesDemo();
        
        demo.demonstratePrimitiveTypes();
        demo.demonstrateReferenceTypes();
        demo.demonstrateTypeConversion();
        demo.demonstrateWrapperClasses();
        demo.demonstrateLiteralsAndConstants();
        demo.demonstrateTypeRanges();
        
        System.out.println("\n=== End of Data Types Demo ===");
    }
    
    /**
     * Demonstrates all 8 primitive data types in Java
     */
    private void demonstratePrimitiveTypes() {
        System.out.println("\n--- Primitive Data Types (8 types) ---");
        
        // Integer types
        byte byteVar = 127;                    // 8-bit, range: -128 to 127
        short shortVar = 32000;                // 16-bit, range: -32,768 to 32,767
        int intVar = 2147483647;               // 32-bit, range: -2^31 to 2^31-1
        long longVar = 9223372036854775807L;   // 64-bit, range: -2^63 to 2^63-1
        
        // Floating-point types
        float floatVar = 3.14159f;             // 32-bit IEEE 754
        double doubleVar = 3.141592653589793;  // 64-bit IEEE 754
        
        // Character type
        char charVar = 'A';                    // 16-bit Unicode character
        
        // Boolean type
        boolean booleanVar = true;             // true or false
        
        System.out.println("Integer Types:");
        System.out.println("  byte: " + byteVar + " (size: 1 byte)");
        System.out.println("  short: " + shortVar + " (size: 2 bytes)");
        System.out.println("  int: " + intVar + " (size: 4 bytes)");
        System.out.println("  long: " + longVar + " (size: 8 bytes)");
        
        System.out.println("Floating-point Types:");
        System.out.println("  float: " + floatVar + " (size: 4 bytes)");
        System.out.println("  double: " + doubleVar + " (size: 8 bytes)");
        
        System.out.println("Other Types:");
        System.out.println("  char: " + charVar + " (Unicode: " + (int)charVar + ") (size: 2 bytes)");
        System.out.println("  boolean: " + booleanVar + " (size: 1 bit, typically 1 byte)");
    }
    
    /**
     * Demonstrates reference data types
     */
    private void demonstrateReferenceTypes() {
        System.out.println("\n--- Reference Data Types ---");
        
        // String (most commonly used reference type)
        String stringVar = "Hello, Java!";
        
        // Arrays (reference types)
        int[] intArray = {1, 2, 3, 4, 5};
        String[] stringArray = {"Apple", "Banana", "Cherry"};
        
        // Objects
        StringBuilder stringBuilder = new StringBuilder("Mutable string");
        
        System.out.println("String: " + stringVar);
        System.out.println("String length: " + stringVar.length());
        System.out.println("String memory address (hashCode): " + stringVar.hashCode());
        
        System.out.print("Int Array: ");
        for (int num : intArray) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        System.out.print("String Array: ");
        for (String fruit : stringArray) {
            System.out.print(fruit + " ");
        }
        System.out.println();
        
        System.out.println("StringBuilder: " + stringBuilder.toString());
        stringBuilder.append(" - modified");
        System.out.println("After modification: " + stringBuilder.toString());
        
        // Null reference
        String nullString = null;
        System.out.println("Null reference: " + nullString);
    }
    
    /**
     * Demonstrates type conversion and casting
     */
    private void demonstrateTypeConversion() {
        System.out.println("\n--- Type Conversion and Casting ---");
        
        // Implicit conversion (widening)
        int intValue = 100;
        long longValue = intValue;        // int to long (automatic)
        double doubleValue = longValue;   // long to double (automatic)
        
        System.out.println("Implicit Conversion (Widening):");
        System.out.println("  int " + intValue + " → long " + longValue + " → double " + doubleValue);
        
        // Explicit casting (narrowing)
        double originalDouble = 123.456;
        int castToInt = (int) originalDouble;  // Truncates decimal part
        byte castToByte = (byte) castToInt;
        
        System.out.println("Explicit Casting (Narrowing):");
        System.out.println("  double " + originalDouble + " → int " + castToInt + " → byte " + castToByte);
        
        // Character and number conversion
        char letter = 'Z';
        int asciiValue = letter;           // Automatic conversion
        char backToChar = (char) (asciiValue + 1);  // Next character
        
        System.out.println("Character Conversion:");
        System.out.println("  char '" + letter + "' → int " + asciiValue + " → char '" + backToChar + "'");
        
        // String to number conversion
        String numberString = "12345";
        int parsedInt = Integer.parseInt(numberString);
        double parsedDouble = Double.parseDouble("123.45");
        
        System.out.println("String to Number:");
        System.out.println("  String \"" + numberString + "\" → int " + parsedInt);
        System.out.println("  String \"123.45\" → double " + parsedDouble);
    }
    
    /**
     * Demonstrates wrapper classes for primitive types
     */
    private void demonstrateWrapperClasses() {
        System.out.println("\n--- Wrapper Classes ---");
        
        // Primitive vs Wrapper
        int primitiveInt = 42;
        Integer wrapperInt = Integer.valueOf(42);  // Boxing
        Integer autoBoxed = 42;                    // Autoboxing
        
        System.out.println("Boxing/Unboxing:");
        System.out.println("  Primitive int: " + primitiveInt);
        System.out.println("  Wrapper Integer: " + wrapperInt);
        System.out.println("  Auto-boxed: " + autoBoxed);
        
        // Wrapper class methods
        System.out.println("Wrapper Class Methods:");
        System.out.println("  Integer.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("  Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("  Integer.SIZE: " + Integer.SIZE + " bits");
        
        // All wrapper classes
        Byte byteWrapper = 127;
        Short shortWrapper = 1000;
        Long longWrapper = 1000000L;
        Float floatWrapper = 3.14f;
        Double doubleWrapper = 2.718281828;
        Character charWrapper = 'J';
        Boolean boolWrapper = false;
        
        System.out.println("All Wrapper Types:");
        System.out.println("  Byte: " + byteWrapper + ", Short: " + shortWrapper);
        System.out.println("  Long: " + longWrapper + ", Float: " + floatWrapper);
        System.out.println("  Double: " + doubleWrapper + ", Character: " + charWrapper);
        System.out.println("  Boolean: " + boolWrapper);
        
        // Null values (only possible with wrapper classes)
        Integer nullableInt = null;
        System.out.println("Nullable wrapper: " + nullableInt);
    }
    
    /**
     * Demonstrates literals and constants
     */
    private void demonstrateLiteralsAndConstants() {
        System.out.println("\n--- Literals and Constants ---");
        
        // Integer literals
        int decimal = 26;          // Decimal
        int octal = 032;           // Octal (starts with 0)
        int hexadecimal = 0x1A;    // Hexadecimal (starts with 0x)
        int binary = 0b11010;      // Binary (starts with 0b)
        
        System.out.println("Integer Literals:");
        System.out.println("  Decimal 26 = Octal 032 = Hex 0x1A = Binary 0b11010");
        System.out.println("  Values: " + decimal + ", " + octal + ", " + hexadecimal + ", " + binary);
        
        // Floating-point literals
        double scientific = 1.23e4;    // Scientific notation: 1.23 × 10^4
        float floatLiteral = 3.14f;    // Must end with 'f' for float
        
        System.out.println("Floating-point Literals:");
        System.out.println("  Scientific notation 1.23e4: " + scientific);
        System.out.println("  Float literal 3.14f: " + floatLiteral);
        
        // Character literals
        char regular = 'A';
        char unicode = '\u0041';       // Unicode for 'A'
        char escape = '\n';            // Escape sequence for newline
        char tab = '\t';               // Tab character
        
        System.out.println("Character Literals:");
        System.out.println("  Regular: '" + regular + "', Unicode \\u0041: '" + unicode + "'");
        System.out.println("  Escape sequences: newline, tab, etc.");
        
        // String literals
        String normalString = "Hello World";
        String escapedString = "Line 1\nLine 2\tTabbed";
        String quotedString = "He said, \"Hello!\"";
        
        System.out.println("String Literals:");
        System.out.println("  Normal: " + normalString);
        System.out.println("  With escapes: " + escapedString.replace("\n", "\\n").replace("\t", "\\t"));
        System.out.println("  With quotes: " + quotedString);
        
        // Constants (final variables)
        final double PI = 3.141592653589793;
        final String COMPANY = "Java Learning Corp";
        final int MAX_USERS = 1000;
        
        System.out.println("Constants (final variables):");
        System.out.println("  PI: " + PI);
        System.out.println("  COMPANY: " + COMPANY);
        System.out.println("  MAX_USERS: " + MAX_USERS);
    }
    
    /**
     * Demonstrates the ranges and limits of data types
     */
    private void demonstrateTypeRanges() {
        System.out.println("\n--- Data Type Ranges and Limits ---");
        
        System.out.println("Integer Type Ranges:");
        System.out.println("  byte: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("  short: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("  int: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("  long: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        
        System.out.println("Floating-point Type Ranges:");
        System.out.println("  float: " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);
        System.out.println("  double: " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);
        
        System.out.println("Character Type Range:");
        System.out.println("  char: " + (int)Character.MIN_VALUE + " to " + (int)Character.MAX_VALUE + " (Unicode values)");
        
        // Demonstrate overflow
        System.out.println("\nOverflow Example:");
        int maxInt = Integer.MAX_VALUE;
        System.out.println("  Max int: " + maxInt);
        System.out.println("  Max int + 1 (overflow): " + (maxInt + 1));  // Wraps to negative
        
        // Memory usage
        System.out.println("\nMemory Usage (typical):");
        System.out.println("  boolean: 1 bit (usually stored as 1 byte)");
        System.out.println("  byte: 1 byte, char: 2 bytes, short: 2 bytes");
        System.out.println("  int: 4 bytes, float: 4 bytes");
        System.out.println("  long: 8 bytes, double: 8 bytes");
        System.out.println("  Reference types: 4-8 bytes (depends on JVM architecture)");
    }
}