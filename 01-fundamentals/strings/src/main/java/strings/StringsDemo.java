package strings;

import java.util.Arrays;
import java.util.StringJoiner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Comprehensive demonstration of Java String manipulation, formatting, and operations.
 * This class covers all aspects of working with strings in Java including:
 * - String creation and immutability
 * - String methods and operations
 * - StringBuilder and StringBuffer
 * - String formatting and templates
 * - Regular expressions with strings
 * - Performance considerations
 * - String pools and memory management
 */
public class StringsDemo {

    // String constants for demonstration
    private static final String COMPANY_NAME = "Java Learning Corp";
    private static final String SEPARATOR = "=".repeat(50);

    public static void main(String[] args) {
        System.out.println("=== Java Strings Comprehensive Demo ===");
        System.out.println();

        // Demonstrate all string concepts
        demonstrateStringCreation();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateStringMethods();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateStringBuilder();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateStringFormatting();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateRegularExpressions();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateStringComparison();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateStringPool();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstratePerformanceConsiderations();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstratePracticalExamples();

        System.out.println();
        System.out.println("=== End of Strings Demo ===");
    }

    /**
     * Demonstrates different ways to create strings and string immutability
     */
    private static void demonstrateStringCreation() {
        System.out.println("--- String Creation and Immutability ---");
        
        // Different ways to create strings
        String literal = "Hello World";
        String constructor = new String("Hello World");
        String charArray = new String(new char[]{'J', 'a', 'v', 'a'});
        String byteArray = new String(new byte[]{72, 101, 108, 108, 111}); // "Hello"
        String empty = "";
        String nullString = null;

        System.out.println("String literal: \"" + literal + "\"");
        System.out.println("String constructor: \"" + constructor + "\"");
        System.out.println("From char array: \"" + charArray + "\"");
        System.out.println("From byte array: \"" + byteArray + "\"");
        System.out.println("Empty string: \"" + empty + "\" (length: " + empty.length() + ")");
        System.out.println("Null string: " + nullString);

        // String immutability demonstration
        System.out.println("\nString Immutability:");
        String original = "Original";
        String modified = original.concat(" String");
        System.out.println("Original: \"" + original + "\" (unchanged)");
        System.out.println("Modified: \"" + modified + "\" (new object)");
        System.out.println("Same reference: " + (original == modified));

        // Memory address comparison
        System.out.println("\nMemory addresses (hashCode):");
        System.out.println("literal hashCode: " + literal.hashCode());
        System.out.println("constructor hashCode: " + constructor.hashCode());
        System.out.println("Same content, different objects: " + (literal != constructor));
    }

    /**
     * Demonstrates essential string methods and operations
     */
    private static void demonstrateStringMethods() {
        System.out.println("--- String Methods and Operations ---");
        
        String sample = "  Java Programming Language  ";
        System.out.println("Sample string: \"" + sample + "\"");
        System.out.println("Length: " + sample.length());
        
        // Character and substring operations
        System.out.println("\nCharacter and Substring Operations:");
        System.out.println("charAt(2): '" + sample.charAt(2) + "'");
        System.out.println("substring(2, 6): \"" + sample.substring(2, 6) + "\"");
        System.out.println("substring(7): \"" + sample.substring(7) + "\"");
        
        // Case operations
        System.out.println("\nCase Operations:");
        System.out.println("toUpperCase(): \"" + sample.toUpperCase() + "\"");
        System.out.println("toLowerCase(): \"" + sample.toLowerCase() + "\"");
        
        // Trimming and whitespace
        System.out.println("\nWhitespace Operations:");
        System.out.println("trim(): \"" + sample.trim() + "\"");
        System.out.println("strip(): \"" + sample.strip() + "\""); // Java 11+
        System.out.println("stripLeading(): \"" + sample.stripLeading() + "\"");
        System.out.println("stripTrailing(): \"" + sample.stripTrailing() + "\"");
        
        // Search operations
        System.out.println("\nSearch Operations:");
        System.out.println("indexOf('a'): " + sample.indexOf('a'));
        System.out.println("lastIndexOf('a'): " + sample.lastIndexOf('a'));
        System.out.println("indexOf(\"Java\"): " + sample.indexOf("Java"));
        System.out.println("contains(\"Program\"): " + sample.contains("Program"));
        System.out.println("startsWith(\"  Java\"): " + sample.startsWith("  Java"));
        System.out.println("endsWith(\"Language  \"): " + sample.endsWith("Language  "));
        
        // Replacement operations
        System.out.println("\nReplacement Operations:");
        System.out.println("replace('a', '@'): \"" + sample.replace('a', '@') + "\"");
        System.out.println("replace(\"Java\", \"Python\"): \"" + sample.replace("Java", "Python") + "\"");
        System.out.println("replaceAll(\"\\\\s+\", \"-\"): \"" + sample.replaceAll("\\s+", "-") + "\"");
        System.out.println("replaceFirst(\"a\", \"A\"): \"" + sample.replaceFirst("a", "A") + "\"");
        
        // Splitting and joining
        System.out.println("\nSplitting Operations:");
        String[] words = sample.trim().split("\\s+");
        System.out.println("split(\"\\\\s+\"): " + Arrays.toString(words));
        System.out.println("join(\"-\", words): \"" + String.join("-", words) + "\"");
        
        // Boolean checks
        System.out.println("\nBoolean Checks:");
        System.out.println("isEmpty(): " + sample.isEmpty());
        System.out.println("isBlank(): " + sample.isBlank()); // Java 11+
        System.out.println("trim().isEmpty(): " + sample.trim().isEmpty());
        System.out.println("\"\".isEmpty(): " + "".isEmpty());
        System.out.println("\"   \".isBlank(): " + "   ".isBlank());
    }

    /**
     * Demonstrates StringBuilder and StringBuffer for mutable string operations
     */
    private static void demonstrateStringBuilder() {
        System.out.println("--- StringBuilder and StringBuffer ---");
        
        // StringBuilder demonstration
        System.out.println("StringBuilder Operations:");
        StringBuilder sb = new StringBuilder();
        System.out.println("Initial capacity: " + sb.capacity());
        
        sb.append("Hello");
        sb.append(" ");
        sb.append("World");
        sb.append("!");
        System.out.println("After appends: \"" + sb.toString() + "\"");
        System.out.println("Length: " + sb.length() + ", Capacity: " + sb.capacity());
        
        // Insert and delete operations
        sb.insert(6, "Beautiful ");
        System.out.println("After insert: \"" + sb.toString() + "\"");
        
        sb.delete(6, 16);
        System.out.println("After delete: \"" + sb.toString() + "\"");
        
        sb.reverse();
        System.out.println("After reverse: \"" + sb.toString() + "\"");
        
        sb.reverse(); // Reverse back
        sb.replace(0, 5, "Hi");
        System.out.println("After replace: \"" + sb.toString() + "\"");
        
        // StringBuilder with initial capacity
        System.out.println("\nStringBuilder with Initial Capacity:");
        StringBuilder sbCapacity = new StringBuilder(50);
        System.out.println("Custom capacity: " + sbCapacity.capacity());
        
        // StringBuffer (thread-safe)
        System.out.println("\nStringBuffer (Thread-Safe):");
        StringBuffer stringBuffer = new StringBuffer("Thread-Safe");
        stringBuffer.append(" String");
        stringBuffer.insert(0, "Synchronized ");
        System.out.println("StringBuffer result: \"" + stringBuffer.toString() + "\"");
        
        // Performance comparison demonstration
        System.out.println("\nPerformance Comparison (1000 concatenations):");
        long startTime, endTime;
        
        // String concatenation (slow)
        startTime = System.nanoTime();
        String result = "";
        for (int i = 0; i < 1000; i++) {
            result += "a";
        }
        endTime = System.nanoTime();
        System.out.println("String concatenation time: " + (endTime - startTime) / 1000000.0 + " ms");
        
        // StringBuilder (fast)
        startTime = System.nanoTime();
        StringBuilder sbPerf = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sbPerf.append("a");
        }
        String sbResult = sbPerf.toString();
        endTime = System.nanoTime();
        System.out.println("StringBuilder time: " + (endTime - startTime) / 1000000.0 + " ms");
    }

    /**
     * Demonstrates various string formatting techniques
     */
    private static void demonstrateStringFormatting() {
        System.out.println("--- String Formatting ---");
        
        // Basic formatting with String.format()
        String name = "Alice";
        int age = 30;
        double salary = 75000.50;
        LocalDateTime now = LocalDateTime.now();
        
        System.out.println("Basic Formatting:");
        System.out.println(String.format("Name: %s, Age: %d, Salary: $%.2f", name, age, salary));
        
        // Different format specifiers
        System.out.println("\nFormat Specifiers:");
        System.out.println(String.format("String: %s", name));
        System.out.println(String.format("Integer: %d", age));
        System.out.println(String.format("Float: %.2f", salary));
        System.out.println(String.format("Scientific: %e", salary));
        System.out.println(String.format("Hex: %x", age));
        System.out.println(String.format("Octal: %o", age));
        System.out.println(String.format("Boolean: %b", true));
        System.out.println(String.format("Character: %c", 'A'));
        
        // Width and alignment
        System.out.println("\nWidth and Alignment:");
        System.out.println(String.format("Right aligned: '%10s'", name));
        System.out.println(String.format("Left aligned: '%-10s'", name));
        System.out.println(String.format("Zero padded: %05d", age));
        System.out.println(String.format("Space padded: % d", age));
        System.out.println(String.format("With sign: %+d", age));
        
        // Date formatting with java.util.Date for String.format compatibility
        System.out.println("\nDate Formatting:");
        java.util.Date date = java.sql.Timestamp.valueOf(now);
        System.out.println(String.format("Date: %tD", date)); // MM/dd/yy
        System.out.println(String.format("Time: %tT", date)); // HH:MM:SS
        System.out.println(String.format("DateTime: %tc", date)); // Full date/time
        System.out.println(String.format("Year: %tY, Month: %tB, Day: %td", date, date, date));
        
        // Custom date formatting
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("Custom format: " + now.format(formatter));
        
        // MessageFormat for complex templates
        System.out.println("\nMessageFormat:");
        String template = "Hello {0}, you have {1} messages and {2,number,currency} in your account.";
        String formatted = MessageFormat.format(template, name, 5, salary);
        System.out.println(formatted);
        
        // Text blocks (Java 15+)
        System.out.println("\nText Blocks (Java 15+):");
        String json = """
                {
                    "name": "%s",
                    "age": %d,
                    "salary": %.2f,
                    "active": %b
                }
                """.formatted(name, age, salary, true);
        System.out.println(json);
        
        // StringJoiner
        System.out.println("StringJoiner:");
        StringJoiner joiner = new StringJoiner(", ", "[", "]");
        joiner.add("Apple").add("Banana").add("Cherry");
        System.out.println("Joined: " + joiner.toString());
    }

    /**
     * Demonstrates regular expressions with strings
     */
    private static void demonstrateRegularExpressions() {
        System.out.println("--- Regular Expressions ---");
        
        String text = "Contact us at info@company.com or support@help.org. Phone: 123-456-7890";
        System.out.println("Sample text: " + text);
        
        // Email validation
        System.out.println("\nEmail Validation:");
        String emailPattern = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(text);
        
        while (matcher.find()) {
            System.out.println("Found email: " + matcher.group());
        }
        
        // Phone number extraction
        System.out.println("\nPhone Number Extraction:");
        String phonePattern = "\\d{3}-\\d{3}-\\d{4}";
        Pattern phonePatternObj = Pattern.compile(phonePattern);
        Matcher phoneMatcher = phonePatternObj.matcher(text);
        
        if (phoneMatcher.find()) {
            System.out.println("Found phone: " + phoneMatcher.group());
        }
        
        // String methods with regex
        System.out.println("\nString Methods with Regex:");
        String sample = "The year 2023 was great, but 2024 will be better!";
        System.out.println("Original: " + sample);
        System.out.println("matches(\".*\\\\d{4}.*\"): " + sample.matches(".*\\d{4}.*"));
        System.out.println("replaceAll(\"\\\\d{4}\", \"YYYY\"): " + sample.replaceAll("\\d{4}", "YYYY"));
        
        String[] parts = sample.split("\\d{4}");
        System.out.println("split(\"\\\\d{4}\"): " + Arrays.toString(parts));
        
        // Common regex patterns
        System.out.println("\nCommon Regex Validations:");
        validateWithRegex("john.doe@email.com", "Email", emailPattern);
        validateWithRegex("123-45-6789", "SSN", "\\d{3}-\\d{2}-\\d{4}");
        validateWithRegex("(555) 123-4567", "Phone", "\\(\\d{3}\\)\\s\\d{3}-\\d{4}");
        validateWithRegex("ABC123", "License Plate", "[A-Z]{3}\\d{3}");
        validateWithRegex("https://www.example.com", "URL", "https?://[\\w.-]+\\.[a-zA-Z]{2,}");
    }

    /**
     * Helper method for regex validation
     */
    private static void validateWithRegex(String input, String type, String pattern) {
        boolean matches = input.matches(pattern);
        System.out.println(String.format("%s \"%s\": %s", type, input, matches ? "Valid" : "Invalid"));
    }

    /**
     * Demonstrates different ways to compare strings
     */
    private static void demonstrateStringComparison() {
        System.out.println("--- String Comparison ---");
        
        String str1 = "Hello";
        String str2 = "hello";
        String str3 = "Hello";
        String str4 = new String("Hello");
        
        System.out.println("str1 = \"" + str1 + "\"");
        System.out.println("str2 = \"" + str2 + "\"");
        System.out.println("str3 = \"" + str3 + "\"");
        System.out.println("str4 = new String(\"Hello\")");
        
        // Reference comparison
        System.out.println("\nReference Comparison (==):");
        System.out.println("str1 == str3: " + (str1 == str3)); // true (string pool)
        System.out.println("str1 == str4: " + (str1 == str4)); // false (different objects)
        
        // Content comparison
        System.out.println("\nContent Comparison (.equals()):");
        System.out.println("str1.equals(str3): " + str1.equals(str3));
        System.out.println("str1.equals(str4): " + str1.equals(str4));
        System.out.println("str1.equals(str2): " + str1.equals(str2));
        System.out.println("str1.equalsIgnoreCase(str2): " + str1.equalsIgnoreCase(str2));
        
        // Null-safe comparison
        System.out.println("\nNull-Safe Comparison:");
        String nullStr = null;
        System.out.println("str1.equals(null): " + str1.equals(nullStr));
        // System.out.println("null.equals(str1): " + nullStr.equals(str1)); // NullPointerException
        System.out.println("Objects.equals(str1, null): " + java.util.Objects.equals(str1, nullStr));
        System.out.println("Objects.equals(null, null): " + java.util.Objects.equals(nullStr, nullStr));
        
        // Lexicographic comparison
        System.out.println("\nLexicographic Comparison (.compareTo()):");
        System.out.println("str1.compareTo(str2): " + str1.compareTo(str2));
        System.out.println("str1.compareToIgnoreCase(str2): " + str1.compareToIgnoreCase(str2));
        
        String[] words = {"banana", "apple", "cherry", "date"};
        System.out.println("Before sorting: " + Arrays.toString(words));
        Arrays.sort(words);
        System.out.println("After sorting: " + Arrays.toString(words));
        
        // Regional comparison
        System.out.println("\nRegional Comparison:");
        System.out.println("str1.regionMatches(0, str3, 0, 3): " + str1.regionMatches(0, str3, 0, 3));
        System.out.println("str1.regionMatches(true, 0, str2, 0, 5): " + str1.regionMatches(true, 0, str2, 0, 5));
    }

    /**
     * Demonstrates string pool and memory management
     */
    private static void demonstrateStringPool() {
        System.out.println("--- String Pool and Memory Management ---");
        
        // String literals go to string pool
        String literal1 = "Java";
        String literal2 = "Java";
        System.out.println("String literals:");
        System.out.println("literal1 == literal2: " + (literal1 == literal2)); // true
        
        // Constructor creates new object
        String constructed = new String("Java");
        System.out.println("literal1 == constructed: " + (literal1 == constructed)); // false
        
        // Interning strings
        String interned = constructed.intern();
        System.out.println("literal1 == interned: " + (literal1 == interned)); // true
        
        // Compile-time constants
        final String CONST = "Ja";
        String concatenated = CONST + "va"; // Compile-time constant
        System.out.println("literal1 == concatenated: " + (literal1 == concatenated)); // true
        
        // Runtime concatenation
        String prefix = "Ja";
        String runtime = prefix + "va"; // Runtime concatenation
        System.out.println("literal1 == runtime: " + (literal1 == runtime)); // false
        
        System.out.println("\nMemory Usage Demonstration:");
        System.out.println("All 'Java' literals share same memory location");
        System.out.println("Constructor creates new object in heap");
        System.out.println("intern() returns string pool reference");
        
        // String deduplication (modern JVMs)
        System.out.println("\nString Deduplication:");
        System.out.println("Modern JVMs can deduplicate identical strings to save memory");
        System.out.println("This is automatic and transparent to the application");
    }

    /**
     * Demonstrates performance considerations when working with strings
     */
    private static void demonstratePerformanceConsiderations() {
        System.out.println("--- Performance Considerations ---");
        
        // String concatenation performance
        int iterations = 5000;
        System.out.println("Comparing performance for " + iterations + " concatenations:");
        
        // Method 1: String concatenation (slowest)
        long startTime = System.currentTimeMillis();
        String result1 = "";
        for (int i = 0; i < iterations; i++) {
            result1 += "a";
        }
        long endTime = System.currentTimeMillis();
        System.out.println("String concatenation: " + (endTime - startTime) + " ms");
        
        // Method 2: StringBuilder (fastest)
        startTime = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("a");
        }
        String result2 = sb.toString();
        endTime = System.currentTimeMillis();
        System.out.println("StringBuilder: " + (endTime - startTime) + " ms");
        
        // Method 3: StringBuffer (thread-safe, slower than StringBuilder)
        startTime = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sbf.append("a");
        }
        String result3 = sbf.toString();
        endTime = System.currentTimeMillis();
        System.out.println("StringBuffer: " + (endTime - startTime) + " ms");
        
        // Method 4: String.join() for known elements
        String[] elements = new String[iterations];
        Arrays.fill(elements, "a");
        startTime = System.currentTimeMillis();
        String result4 = String.join("", elements);
        endTime = System.currentTimeMillis();
        System.out.println("String.join(): " + (endTime - startTime) + " ms");
        
        System.out.println("\nBest Practices:");
        System.out.println("• Use StringBuilder for multiple concatenations in loops");
        System.out.println("• Use StringBuffer only when thread safety is required");
        System.out.println("• Use String.join() for joining known collections");
        System.out.println("• Avoid string concatenation in loops");
        System.out.println("• Consider StringBuilder initial capacity for large strings");
    }

    /**
     * Demonstrates practical string manipulation examples
     */
    private static void demonstratePracticalExamples() {
        System.out.println("--- Practical Examples ---");
        
        // Example 1: Text processing
        System.out.println("1. Text Processing:");
        String article = "Java is a popular programming language. Java is object-oriented. Java runs on JVM.";
        System.out.println("Original: " + article);
        
        String processed = article.toLowerCase()
                                 .replace("java", "Python")
                                 .replace("jvm", "Python interpreter");
        System.out.println("Processed: " + processed);
        
        // Example 2: CSV parsing
        System.out.println("\n2. CSV Parsing:");
        String csvLine = "John,Doe,30,Engineer,75000";
        String[] fields = csvLine.split(",");
        System.out.println("Name: " + fields[0] + " " + fields[1]);
        System.out.println("Age: " + fields[2]);
        System.out.println("Job: " + fields[3]);
        System.out.println("Salary: $" + fields[4]);
        
        // Example 3: URL building
        System.out.println("\n3. URL Building:");
        String baseUrl = "https://api.example.com";
        String endpoint = "users";
        String userId = "123";
        String params = "?include=profile&format=json";
        
        String fullUrl = String.join("/", baseUrl, endpoint, userId) + params;
        System.out.println("Full URL: " + fullUrl);
        
        // Example 4: Password validation
        System.out.println("\n4. Password Validation:");
        String[] passwords = {"weak", "StrongPass1!", "12345678", "Abc123!@#"};
        for (String password : passwords) {
            System.out.println("Password '" + password + "': " + validatePassword(password));
        }
        
        // Example 5: File path manipulation
        System.out.println("\n5. File Path Manipulation:");
        String filePath = "/home/user/documents/report.pdf";
        System.out.println("Full path: " + filePath);
        System.out.println("File name: " + getFileName(filePath));
        System.out.println("Extension: " + getFileExtension(filePath));
        System.out.println("Directory: " + getDirectory(filePath));
        
        // Example 6: Template engine simulation
        System.out.println("\n6. Simple Template Engine:");
        String template = "Hello {{name}}, your order #{{orderNumber}} totaling {{total}} has been {{status}}.";
        String message = template.replace("{{name}}", "Alice")
                                .replace("{{orderNumber}}", "12345")
                                .replace("{{total}}", "$99.99")
                                .replace("{{status}}", "shipped");
        System.out.println("Template result: " + message);
    }

    /**
     * Helper method for password validation
     */
    private static String validatePassword(String password) {
        if (password == null || password.length() < 8) {
            return "Too short";
        }
        
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
        
        int score = (hasUpper ? 1 : 0) + (hasLower ? 1 : 0) + (hasDigit ? 1 : 0) + (hasSpecial ? 1 : 0);
        
        return switch (score) {
            case 4 -> "Very Strong";
            case 3 -> "Strong";
            case 2 -> "Moderate";
            default -> "Weak";
        };
    }

    /**
     * Helper method to extract file name from path
     */
    private static String getFileName(String path) {
        return path.substring(path.lastIndexOf('/') + 1);
    }

    /**
     * Helper method to extract file extension
     */
    private static String getFileExtension(String path) {
        String fileName = getFileName(path);
        int dotIndex = fileName.lastIndexOf('.');
        return dotIndex > 0 ? fileName.substring(dotIndex + 1) : "";
    }

    /**
     * Helper method to extract directory from path
     */
    private static String getDirectory(String path) {
        int lastSlash = path.lastIndexOf('/');
        return lastSlash > 0 ? path.substring(0, lastSlash) : "";
    }
}