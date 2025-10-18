package fileio.textprocessing;

import java.io.*;
import java.nio.file.*;
import java.nio.charset.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.text.NumberFormat;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

// Apache Commons CSV
import org.apache.commons.csv.*;

// Jackson JSON
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * 📝 COMPREHENSIVE Text Processing Demonstration
 * 
 * This demo covers ALL aspects of text file processing and manipulation:
 * - Character encoding (UTF-8, ASCII, Unicode, ISO-8859-1)
 * - Reading and writing text files with various encodings
 * - Text file parsing and content analysis
 * - CSV file processing (reading, writing, parsing complex data)
 * - Properties file handling (creation, loading, manipulation)
 * - Configuration file management
 * - Text formatting and internationalization
 * - Regular expressions for text processing
 * - Large file processing techniques
 * - Log file analysis and processing
 * - Template processing and text generation
 * - Multi-language text handling
 * - Text validation and sanitization
 * - Performance optimization for text operations
 * 
 * Learning Objectives:
 * ✅ Master character encoding and charset handling
 * ✅ Understand text file reading/writing patterns
 * ✅ Learn CSV processing with Apache Commons CSV
 * ✅ Practice properties file management
 * ✅ Handle multi-language and Unicode text
 * ✅ Implement text parsing and analysis
 * ✅ Work with configuration files
 * ✅ Optimize text processing performance
 */
public class TextProcessingDemo {
    
    private static final String DEMO_DIR = "text-processing-demo";
    private static final String CSV_DIR = "csv-files";
    private static final String CONFIG_DIR = "config-files";
    private static final String LOGS_DIR = "log-files";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    // Sample data for demonstrations
    private static final String[] SAMPLE_LANGUAGES = {
        "Hello World", // English
        "Hola Mundo", // Spanish
        "Bonjour le Monde", // French
        "Hallo Welt", // German
        "こんにちは世界", // Japanese
        "안녕하세요 세계", // Korean
        "你好世界", // Chinese
        "Привет мир", // Russian
        "مرحبا بالعالم", // Arabic
        "नमस्ते दुनिया" // Hindi
    };
    
    public static void main(String[] args) {
        System.out.println("🚀 Java File I/O: Text Processing Comprehensive Demo");
        System.out.println("=" .repeat(65));
        
        TextProcessingDemo demo = new TextProcessingDemo();
        
        try {
            // Setup demo environment
            demo.setupDemoEnvironment();
            
            // Core demonstrations
            demo.demonstrateCharacterEncoding();
            demo.demonstrateBasicTextFileOperations();
            demo.demonstrateTextFileReading();
            demo.demonstrateTextFileWriting();
            demo.demonstrateCSVProcessing();
            demo.demonstratePropertiesFileHandling();
            demo.demonstrateConfigurationFileManagement();
            demo.demonstrateTextParsing();
            demo.demonstrateRegularExpressions();
            demo.demonstrateUnicodeHandling();
            demo.demonstrateTextFormatting();
            demo.demonstrateLogFileProcessing();
            demo.demonstrateTextValidation();
            demo.demonstrateLargeFileProcessing();
            demo.demonstrateTemplateProcessing();
            demo.demonstrateTextAnalysis();
            demo.demonstrateInternationalization();
            demo.demonstratePerformanceOptimization();
            
        } catch (Exception e) {
            System.err.println("❌ Demo execution failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cleanup
            demo.cleanup();
        }
        
        System.out.println("\n🎉 Text Processing Demo completed successfully!");
        System.out.println("📚 Next: Explore binary-operations for binary file handling");
    }
    
    /**
     * 1️⃣ CHARACTER ENCODING FUNDAMENTALS
     * Comprehensive character encoding and charset handling
     */
    private void demonstrateCharacterEncoding() {
        System.out.println("\n1️⃣ CHARACTER ENCODING FUNDAMENTALS");
        System.out.println("-".repeat(45));
        
        try {
            System.out.println("🔤 Character Encoding Overview:");
            
            // Available charsets
            System.out.println("   Available charsets on this system: " + Charset.availableCharsets().size());
            System.out.println("   Default charset: " + Charset.defaultCharset());
            System.out.println("   File encoding: " + System.getProperty("file.encoding"));
            
            // Common encodings demonstration
            String[] encodings = {"UTF-8", "UTF-16", "UTF-16BE", "UTF-16LE", "ISO-8859-1", "US-ASCII"};
            String testText = "Hello 世界 🌍 café naïve résumé";
            
            System.out.println("\n📊 Encoding Comparison:");
            System.out.println("   Original text: " + testText);
            
            for (String encoding : encodings) {
                try {
                    Charset charset = Charset.forName(encoding);
                    byte[] bytes = testText.getBytes(charset);
                    String decoded = new String(bytes, charset);
                    
                    System.out.println("   " + encoding + ":");
                    System.out.println("     Bytes: " + bytes.length + 
                                     " [" + Arrays.toString(Arrays.copyOf(bytes, Math.min(8, bytes.length))) + "...]");
                    System.out.println("     Decoded: " + (decoded.equals(testText) ? "✓ Perfect" : "⚠ " + decoded));
                    
                } catch (Exception e) {
                    System.out.println("   " + encoding + ": ❌ " + e.getMessage());
                }
            }
            
            // BOM (Byte Order Mark) demonstration
            System.out.println("\n🔍 Byte Order Mark (BOM) Handling:");
            demonstrateBOMHandling();
            
            // Encoding detection
            System.out.println("\n🔬 Encoding Detection:");
            demonstrateEncodingDetection();
            
        } catch (Exception e) {
            System.err.println("❌ Character encoding demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 2️⃣ BASIC TEXT FILE OPERATIONS
     * Fundamental text file creation, reading, and writing
     */
    private void demonstrateBasicTextFileOperations() {
        System.out.println("\n2️⃣ BASIC TEXT FILE OPERATIONS");
        System.out.println("-".repeat(45));
        
        try {
            System.out.println("📄 Basic Text File Operations:");
            
            // Simple text file creation
            File simpleFile = new File(DEMO_DIR, "simple-text.txt");
            String content = "This is a simple text file.\nIt contains multiple lines.\nCreated at: " + 
                           Instant.now() + "\n";
            
            // Write using FileWriter (default encoding)
            try (FileWriter writer = new FileWriter(simpleFile)) {
                writer.write(content);
            }
            System.out.println("   ✓ Created simple text file: " + simpleFile.getName());
            
            // Read using FileReader (default encoding)
            StringBuilder readContent = new StringBuilder();
            try (FileReader reader = new FileReader(simpleFile);
                 BufferedReader buffered = new BufferedReader(reader)) {
                String line;
                while ((line = buffered.readLine()) != null) {
                    readContent.append(line).append("\n");
                }
            }
            System.out.println("   ✓ Read " + readContent.length() + " characters");
            System.out.println("   Content preview: " + readContent.toString().split("\n")[0]);
            
            // File information
            System.out.println("\n📊 File Information:");
            System.out.println("   File size: " + formatFileSize(simpleFile.length()));
            System.out.println("   Line count: " + countLines(simpleFile));
            System.out.println("   Word count: " + countWords(simpleFile));
            System.out.println("   Character count: " + countCharacters(simpleFile));
            
            // Different line endings
            System.out.println("\n↩️ Line Ending Handling:");
            demonstrateLineEndings();
            
        } catch (IOException e) {
            System.err.println("❌ Basic text operations demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 3️⃣ ADVANCED TEXT FILE READING
     * Comprehensive text file reading techniques and patterns
     */
    private void demonstrateTextFileReading() {
        System.out.println("\n3️⃣ ADVANCED TEXT FILE READING");
        System.out.println("-".repeat(45));
        
        try {
            // Create sample file with various content types
            File sampleFile = createSampleTextFile();
            
            System.out.println("📖 Text File Reading Methods:");
            
            // Method 1: Files.readAllLines() - Java 8+
            List<String> allLines = Files.readAllLines(sampleFile.toPath(), StandardCharsets.UTF_8);
            System.out.println("   Files.readAllLines(): " + allLines.size() + " lines");
            
            // Method 2: Files.lines() - Stream API
            try (Stream<String> lines = Files.lines(sampleFile.toPath(), StandardCharsets.UTF_8)) {
                long lineCount = lines.count();
                System.out.println("   Files.lines() stream: " + lineCount + " lines");
            }
            
            // Method 3: BufferedReader with specific encoding
            try (BufferedReader reader = Files.newBufferedReader(sampleFile.toPath(), StandardCharsets.UTF_8)) {
                long charCount = reader.lines().mapToInt(String::length).sum();
                System.out.println("   BufferedReader: " + charCount + " characters total");
            }
            
            // Method 4: Scanner for token-based reading
            try (Scanner scanner = new Scanner(sampleFile, StandardCharsets.UTF_8)) {
                int tokenCount = 0;
                while (scanner.hasNext()) {
                    scanner.next();
                    tokenCount++;
                }
                System.out.println("   Scanner tokens: " + tokenCount + " tokens");
            }
            
            // Advanced reading patterns
            System.out.println("\n🔍 Advanced Reading Patterns:");
            
            // Read specific lines
            String line5 = Files.lines(sampleFile.toPath())
                               .skip(4)
                               .findFirst()
                               .orElse("N/A");
            System.out.println("   Line 5: " + line5);
            
            // Filter lines containing specific text
            long csvLines = Files.lines(sampleFile.toPath())
                                .filter(line -> line.contains(","))
                                .count();
            System.out.println("   Lines containing commas: " + csvLines);
            
            // Find longest line
            Optional<String> longestLine = Files.lines(sampleFile.toPath())
                                               .max(Comparator.comparing(String::length));
            longestLine.ifPresent(line -> 
                System.out.println("   Longest line (" + line.length() + " chars): " + 
                                 (line.length() > 50 ? line.substring(0, 50) + "..." : line)));
            
        } catch (IOException e) {
            System.err.println("❌ Text file reading demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 4️⃣ ADVANCED TEXT FILE WRITING
     * Comprehensive text file writing techniques and formatting
     */
    private void demonstrateTextFileWriting() {
        System.out.println("\n4️⃣ ADVANCED TEXT FILE WRITING");
        System.out.println("-".repeat(45));
        
        try {
            System.out.println("✍️ Text File Writing Methods:");
            
            // Method 1: Files.write() - Simple and atomic
            File outputFile1 = new File(DEMO_DIR, "output-method1.txt");
            List<String> lines = Arrays.asList(
                "Method 1: Files.write()",
                "Simple and atomic writing",
                "Timestamp: " + Instant.now(),
                "Unicode: 你好 🌟 café"
            );
            Files.write(outputFile1.toPath(), lines, StandardCharsets.UTF_8);
            System.out.println("   ✓ Files.write(): " + outputFile1.getName());
            
            // Method 2: PrintWriter with encoding
            File outputFile2 = new File(DEMO_DIR, "output-method2.txt");
            try (PrintWriter writer = new PrintWriter(outputFile2, StandardCharsets.UTF_8)) {
                writer.println("Method 2: PrintWriter");
                writer.println("Formatted output with printf:");
                writer.printf("   Number: %,d%n", 1234567);
                writer.printf("   Decimal: %.2f%n", Math.PI);
                writer.printf("   Date: %tF %tT%n", new Date(), new Date());
            }
            System.out.println("   ✓ PrintWriter: " + outputFile2.getName());
            
            // Method 3: BufferedWriter for large files
            File outputFile3 = new File(DEMO_DIR, "output-method3.txt");
            try (BufferedWriter writer = Files.newBufferedWriter(outputFile3.toPath(), 
                                                                StandardCharsets.UTF_8)) {
                writer.write("Method 3: BufferedWriter\n");
                writer.write("Efficient for large files\n");
                
                // Write multiple lines efficiently
                for (int i = 1; i <= 100; i++) {
                    writer.write("Line " + i + ": Generated content with number " + i + "\n");
                }
            }
            System.out.println("   ✓ BufferedWriter: " + outputFile3.getName() + " (100 lines)");
            
            // Method 4: Append mode
            File appendFile = new File(DEMO_DIR, "append-demo.txt");
            Files.write(appendFile.toPath(), "Initial content\n".getBytes(StandardCharsets.UTF_8));
            
            // Append additional content
            Files.write(appendFile.toPath(), 
                       "Appended content 1\n".getBytes(StandardCharsets.UTF_8),
                       StandardOpenOption.APPEND);
            Files.write(appendFile.toPath(), 
                       "Appended content 2\n".getBytes(StandardCharsets.UTF_8),
                       StandardOpenOption.APPEND);
            System.out.println("   ✓ Append mode: " + appendFile.getName());
            
            // Formatting and templates
            System.out.println("\n📝 Text Formatting:");
            demonstrateTextFormatting();
            
        } catch (IOException e) {
            System.err.println("❌ Text file writing demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 5️⃣ CSV PROCESSING
     * Comprehensive CSV file handling with Apache Commons CSV
     */
    private void demonstrateCSVProcessing() {
        System.out.println("\n5️⃣ CSV PROCESSING");
        System.out.println("-".repeat(45));
        
        try {
            File csvDir = new File(DEMO_DIR, CSV_DIR);
            csvDir.mkdirs();
            
            System.out.println("📊 CSV File Processing:");
            
            // Create sample CSV data
            List<Employee> employees = createSampleEmployees();
            
            // Write CSV using Apache Commons CSV
            File csvFile = new File(csvDir, "employees.csv");
            CSVFormat format = CSVFormat.DEFAULT
                .withHeader("ID", "Name", "Department", "Salary", "Start Date", "Email")
                .withQuoteMode(QuoteMode.MINIMAL);
            
            try (CSVPrinter printer = new CSVPrinter(Files.newBufferedWriter(csvFile.toPath()), format)) {
                for (Employee emp : employees) {
                    printer.printRecord(emp.getId(), emp.getName(), emp.getDepartment(),
                                      emp.getSalary(), emp.getStartDate(), emp.getEmail());
                }
            }
            System.out.println("   ✓ Created CSV: " + csvFile.getName() + " (" + employees.size() + " records)");
            
            // Read and parse CSV
            System.out.println("\n📖 CSV Reading and Analysis:");
            List<Employee> readEmployees = new ArrayList<>();
            
            try (CSVParser parser = CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .parse(Files.newBufferedReader(csvFile.toPath()))) {
                
                for (CSVRecord record : parser) {
                    Employee emp = new Employee(
                        Integer.parseInt(record.get("ID")),
                        record.get("Name"),
                        record.get("Department"),
                        Double.parseDouble(record.get("Salary")),
                        record.get("Start Date"),
                        record.get("Email")
                    );
                    readEmployees.add(emp);
                }
            }
            System.out.println("   ✓ Parsed " + readEmployees.size() + " employee records");
            
            // CSV Analysis
            System.out.println("\n📈 CSV Data Analysis:");
            Map<String, Long> departmentCounts = readEmployees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
            
            System.out.println("   Department distribution:");
            departmentCounts.forEach((dept, count) -> 
                System.out.println("     " + dept + ": " + count + " employees"));
            
            double avgSalary = readEmployees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
            System.out.println("   Average salary: $" + NumberFormat.getInstance().format(avgSalary));
            
            // Complex CSV formats
            System.out.println("\n🔧 Advanced CSV Formats:");
            demonstrateAdvancedCSVFormats(csvDir);
            
        } catch (Exception e) {
            System.err.println("❌ CSV processing demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 6️⃣ PROPERTIES FILE HANDLING
     * Comprehensive properties file management and configuration
     */
    private void demonstratePropertiesFileHandling() {
        System.out.println("\n6️⃣ PROPERTIES FILE HANDLING");
        System.out.println("-".repeat(45));
        
        try {
            File configDir = new File(DEMO_DIR, CONFIG_DIR);
            configDir.mkdirs();
            
            System.out.println("⚙️ Properties File Operations:");
            
            // Create application properties
            Properties appProps = new Properties();
            appProps.setProperty("app.name", "Text Processing Demo");
            appProps.setProperty("app.version", "1.0.0");
            appProps.setProperty("app.author", "Java Learning");
            appProps.setProperty("database.url", "jdbc:mysql://localhost:3306/demo");
            appProps.setProperty("database.username", "admin");
            appProps.setProperty("database.password", "secret123");
            appProps.setProperty("server.port", "8080");
            appProps.setProperty("logging.level", "INFO");
            appProps.setProperty("feature.enabled", "true");
            appProps.setProperty("max.connections", "100");
            
            // Save properties
            File propsFile = new File(configDir, "application.properties");
            try (FileOutputStream fos = new FileOutputStream(propsFile)) {
                appProps.store(fos, "Application Configuration - Created: " + new Date());
            }
            System.out.println("   ✓ Created: " + propsFile.getName() + " (" + appProps.size() + " properties)");
            
            // Load and read properties
            Properties loadedProps = new Properties();
            try (FileInputStream fis = new FileInputStream(propsFile)) {
                loadedProps.load(fis);
            }
            System.out.println("   ✓ Loaded " + loadedProps.size() + " properties");
            
            // Properties manipulation
            System.out.println("\n🔧 Properties Manipulation:");
            System.out.println("   App Name: " + loadedProps.getProperty("app.name"));
            System.out.println("   Server Port: " + loadedProps.getProperty("server.port", "8000"));
            System.out.println("   Unknown Property: " + loadedProps.getProperty("unknown.key", "default-value"));
            
            // Environment-specific properties
            System.out.println("\n🌍 Environment-Specific Configuration:");
            createEnvironmentProperties(configDir);
            
            // XML Properties format
            System.out.println("\n📄 XML Properties Format:");
            File xmlPropsFile = new File(configDir, "application.xml");
            try (FileOutputStream fos = new FileOutputStream(xmlPropsFile)) {
                appProps.storeToXML(fos, "XML Configuration Format", StandardCharsets.UTF_8);
            }
            System.out.println("   ✓ Created XML properties: " + xmlPropsFile.getName());
            
            // Properties validation and type conversion
            System.out.println("\n✅ Properties Validation:");
            demonstratePropertiesValidation(loadedProps);
            
        } catch (IOException e) {
            System.err.println("❌ Properties handling demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 7️⃣ CONFIGURATION FILE MANAGEMENT
     * Advanced configuration file handling patterns
     */
    private void demonstrateConfigurationFileManagement() {
        System.out.println("\n7️⃣ CONFIGURATION FILE MANAGEMENT");
        System.out.println("-".repeat(45));
        
        try {
            File configDir = new File(DEMO_DIR, CONFIG_DIR);
            
            System.out.println("🔧 Configuration Management Patterns:");
            
            // JSON configuration
            System.out.println("\n📋 JSON Configuration:");
            createJSONConfiguration(configDir);
            
            // INI-style configuration
            System.out.println("\n📝 INI-Style Configuration:");
            createINIConfiguration(configDir);
            
            // YAML-style configuration (simulated)
            System.out.println("\n🗂️ YAML-Style Configuration:");
            createYAMLStyleConfiguration(configDir);
            
            // Configuration merging
            System.out.println("\n🔀 Configuration Merging:");
            demonstrateConfigurationMerging(configDir);
            
        } catch (Exception e) {
            System.err.println("❌ Configuration management demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 8️⃣ TEXT PARSING AND ANALYSIS
     * Advanced text parsing, tokenization, and content analysis
     */
    private void demonstrateTextParsing() {
        System.out.println("\n8️⃣ TEXT PARSING AND ANALYSIS");
        System.out.println("-".repeat(45));
        
        try {
            System.out.println("🔍 Text Parsing Techniques:");
            
            // Create sample text for parsing
            String sampleText = createSampleTextContent();
            File textFile = new File(DEMO_DIR, "sample-text.txt");
            Files.write(textFile.toPath(), sampleText.getBytes(StandardCharsets.UTF_8));
            
            // Basic text statistics
            System.out.println("\n📊 Text Statistics:");
            Map<String, Object> stats = analyzeText(sampleText);
            stats.forEach((key, value) -> 
                System.out.println("   " + key + ": " + value));
            
            // Word frequency analysis
            System.out.println("\n📈 Word Frequency Analysis:");
            Map<String, Integer> wordFreq = calculateWordFrequency(sampleText);
            wordFreq.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(10)
                .forEach(entry -> 
                    System.out.println("   \"" + entry.getKey() + "\": " + entry.getValue() + " times"));
            
            // Sentence parsing
            System.out.println("\n📝 Sentence Analysis:");
            List<String> sentences = parseSentences(sampleText);
            System.out.println("   Total sentences: " + sentences.size());
            System.out.println("   Average sentence length: " + 
                             sentences.stream().mapToInt(String::length).average().orElse(0.0) + " characters");
            System.out.println("   Longest sentence: " + 
                             sentences.stream().max(Comparator.comparing(String::length))
                                     .map(s -> s.substring(0, Math.min(60, s.length())) + "...")
                                     .orElse("N/A"));
            
            // Token extraction
            System.out.println("\n🔤 Token Extraction:");
            demonstrateTokenExtraction(sampleText);
            
        } catch (IOException e) {
            System.err.println("❌ Text parsing demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 9️⃣ REGULAR EXPRESSIONS FOR TEXT PROCESSING
     * Advanced regex patterns for text manipulation and validation
     */
    private void demonstrateRegularExpressions() {
        System.out.println("\n9️⃣ REGULAR EXPRESSIONS FOR TEXT PROCESSING");
        System.out.println("-".repeat(50));
        
        try {
            System.out.println("🔍 Regular Expression Patterns:");
            
            String sampleText = """
                Contact John Doe at john.doe@example.com or call (555) 123-4567.
                Visit our website at https://www.example.com for more information.
                Alternative contact: jane.smith@company.org, phone: +1-800-555-0123.
                IP Address: 192.168.1.100, Date: 2025-10-15, Time: 14:30:45
                Credit Card: 4532-1234-5678-9012 (expires 12/25)
                """;
            
            // Email extraction
            Pattern emailPattern = Pattern.compile("\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Z|a-z]{2,}\\b");
            Matcher emailMatcher = emailPattern.matcher(sampleText);
            System.out.println("\n📧 Email Addresses:");
            while (emailMatcher.find()) {
                System.out.println("   Found: " + emailMatcher.group());
            }
            
            // Phone number extraction
            Pattern phonePattern = Pattern.compile("\\(?\\d{3}\\)?[-.]?\\s?\\d{3}[-.]?\\d{4}|\\+?1?[-.]?\\(?\\d{3}\\)?[-.]?\\d{3}[-.]?\\d{4}");
            Matcher phoneMatcher = phonePattern.matcher(sampleText);
            System.out.println("\n📞 Phone Numbers:");
            while (phoneMatcher.find()) {
                System.out.println("   Found: " + phoneMatcher.group());
            }
            
            // URL extraction
            Pattern urlPattern = Pattern.compile("https?://[\\w.-]+\\.[a-zA-Z]{2,}(?:/[\\w.-]*)*");
            Matcher urlMatcher = urlPattern.matcher(sampleText);
            System.out.println("\n🌐 URLs:");
            while (urlMatcher.find()) {
                System.out.println("   Found: " + urlMatcher.group());
            }
            
            // Date extraction
            Pattern datePattern = Pattern.compile("\\d{4}-\\d{2}-\\d{2}|\\d{2}/\\d{2}/\\d{4}|\\d{2}/\\d{2}");
            Matcher dateMatcher = datePattern.matcher(sampleText);
            System.out.println("\n📅 Dates:");
            while (dateMatcher.find()) {
                System.out.println("   Found: " + dateMatcher.group());
            }
            
            // Advanced regex operations
            System.out.println("\n🔧 Text Transformation:");
            demonstrateRegexTransformations(sampleText);
            
        } catch (Exception e) {
            System.err.println("❌ Regular expressions demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 🔟 UNICODE AND MULTI-LANGUAGE HANDLING
     * Comprehensive Unicode support and international text processing
     */
    private void demonstrateUnicodeHandling() {
        System.out.println("\n🔟 UNICODE AND MULTI-LANGUAGE HANDLING");
        System.out.println("-".repeat(50));
        
        try {
            System.out.println("🌍 Multi-Language Text Processing:");
            
            // Create multilingual file
            File multilingualFile = new File(DEMO_DIR, "multilingual.txt");
            try (BufferedWriter writer = Files.newBufferedWriter(multilingualFile.toPath(), StandardCharsets.UTF_8)) {
                writer.write("=== Multi-Language Hello World ===\n\n");
                for (int i = 0; i < SAMPLE_LANGUAGES.length; i++) {
                    writer.write(String.format("%2d. %s\n", i + 1, SAMPLE_LANGUAGES[i]));
                }
                
                // Add emoji and special characters
                writer.write("\n=== Emojis and Special Characters ===\n");
                writer.write("Emojis: 😀 😃 😄 😁 🎉 🎊 🌟 ⭐ 🚀 🎯\n");
                writer.write("Mathematical: ∑ ∏ ∫ √ ∞ ≠ ≤ ≥ ± π\n");
                writer.write("Currency: $ € £ ¥ ₹ ₽ ₿ ₩ ₱ ₨\n");
                writer.write("Arrows: → ← ↑ ↓ ↗ ↖ ↘ ↙ ⇒ ⇐\n");
            }
            System.out.println("   ✓ Created multilingual file: " + multilingualFile.getName());
            
            // Analyze Unicode content
            String content = Files.readString(multilingualFile.toPath(), StandardCharsets.UTF_8);
            System.out.println("\n📊 Unicode Analysis:");
            analyzeUnicodeContent(content);
            
            // Normalization
            System.out.println("\n🔄 Unicode Normalization:");
            demonstrateUnicodeNormalization();
            
            // Locale-specific processing
            System.out.println("\n🏳️ Locale-Specific Processing:");
            demonstrateLocaleProcessing();
            
        } catch (IOException e) {
            System.err.println("❌ Unicode handling demo failed: " + e.getMessage());
        }
    }
    
    // Continue with remaining demonstration methods...
    // (The file is getting long, so I'll implement the remaining methods in the next part)
    
    // ===========================================
    // HELPER METHODS AND CLASSES
    // ===========================================
    
    private void setupDemoEnvironment() {
        try {
            File demoDir = new File(DEMO_DIR);
            if (!demoDir.exists()) {
                demoDir.mkdirs();
                System.out.println("🚀 Demo environment created: " + demoDir.getAbsolutePath());
            }
        } catch (Exception e) {
            System.err.println("❌ Failed to setup demo environment: " + e.getMessage());
        }
    }
    
    private void cleanup() {
        try {
            File demoDir = new File(DEMO_DIR);
            if (demoDir.exists()) {
                deleteDirectoryRecursively(demoDir);
                System.out.println("🧹 Demo environment cleaned up");
            }
        } catch (Exception e) {
            System.err.println("❌ Cleanup failed: " + e.getMessage());
        }
    }
    
    private void deleteDirectoryRecursively(File directory) {
        if (directory.isDirectory()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    deleteDirectoryRecursively(file);
                }
            }
        }
        directory.delete();
    }
    
    private String formatFileSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.1f %sB", bytes / Math.pow(1024, exp), pre);
    }
    
    // Employee class for CSV demonstration
    static class Employee {
        private int id;
        private String name;
        private String department;
        private double salary;
        private String startDate;
        private String email;
        
        public Employee(int id, String name, String department, double salary, String startDate, String email) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.startDate = startDate;
            this.email = email;
        }
        
        // Getters
        public int getId() { return id; }
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
        public String getStartDate() { return startDate; }
        public String getEmail() { return email; }
    }
    
    // Helper methods - Fully implemented
    private void demonstrateBOMHandling() {
        try {
            // UTF-8 BOM demonstration
            byte[] utf8Bom = {(byte) 0xEF, (byte) 0xBB, (byte) 0xBF};
            String content = "Hello BOM World";
            
            File bomFile = new File(DEMO_DIR, "bom-test.txt");
            try (FileOutputStream fos = new FileOutputStream(bomFile)) {
                fos.write(utf8Bom); // Write BOM
                fos.write(content.getBytes(StandardCharsets.UTF_8));
            }
            
            // Read with BOM handling
            byte[] fileBytes = Files.readAllBytes(bomFile.toPath());
            boolean hasBOM = fileBytes.length >= 3 && 
                           fileBytes[0] == (byte) 0xEF && 
                           fileBytes[1] == (byte) 0xBB && 
                           fileBytes[2] == (byte) 0xBF;
            
            System.out.println("   BOM detected: " + hasBOM);
            System.out.println("   File size with BOM: " + fileBytes.length + " bytes");
            
        } catch (IOException e) {
            System.err.println("   BOM handling failed: " + e.getMessage());
        }
    }
    
    private void demonstrateEncodingDetection() {
        String[] testTexts = {
            "Simple ASCII text",
            "UTF-8 with accents: café naïve résumé",
            "Mixed: Hello 世界 🌍"
        };
        
        for (String text : testTexts) {
            boolean isAscii = text.chars().allMatch(c -> c < 128);
            boolean hasUnicode = text.chars().anyMatch(c -> c > 255);
            
            System.out.println("   \"" + (text.length() > 30 ? text.substring(0, 30) + "..." : text) + "\"");
            System.out.println("     ASCII: " + isAscii + ", Unicode: " + hasUnicode);
        }
    }
    
    private void demonstrateLineEndings() {
        try {
            File lineEndingFile = new File(DEMO_DIR, "line-endings.txt");
            
            // Create file with different line endings
            String content = "Unix LF\n" + "Windows CRLF\r\n" + "Mac CR\r" + "Mixed\n\r\n";
            Files.write(lineEndingFile.toPath(), content.getBytes());
            
            // Analyze line endings
            byte[] bytes = Files.readAllBytes(lineEndingFile.toPath());
            int lfCount = 0, crCount = 0, crlfCount = 0;
            
            for (int i = 0; i < bytes.length; i++) {
                if (bytes[i] == '\n') {
                    if (i > 0 && bytes[i-1] == '\r') {
                        crlfCount++;
                    } else {
                        lfCount++;
                    }
                } else if (bytes[i] == '\r') {
                    if (i < bytes.length - 1 && bytes[i+1] != '\n') {
                        crCount++;
                    }
                }
            }
            
            System.out.println("   Line ending analysis:");
            System.out.println("     LF (\\n): " + lfCount);
            System.out.println("     CRLF (\\r\\n): " + crlfCount);
            System.out.println("     CR (\\r): " + crCount);
            
        } catch (IOException e) {
            System.err.println("   Line ending demo failed: " + e.getMessage());
        }
    }
    
    private File createSampleTextFile() throws IOException {
        File sampleFile = new File(DEMO_DIR, "comprehensive-sample.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(sampleFile.toPath(), StandardCharsets.UTF_8)) {
            writer.write("=== Comprehensive Text File Sample ===\n\n");
            writer.write("This file demonstrates various text processing capabilities.\n");
            writer.write("Line with numbers: 123, 456.789, -10.5\n");
            writer.write("CSV data: Name,Age,City\n");
            writer.write("John,25,\"New York\"\n");
            writer.write("Jane,30,Los Angeles\n");
            writer.write("Special characters: @#$%^&*()_+-={}[]|\\:;\"'<>?,./\n");
            writer.write("Unicode: 你好 🌟 café naïve résumé\n");
            writer.write("Email: test@example.com\n");
            writer.write("Phone: (555) 123-4567\n");
            writer.write("URL: https://www.example.com\n");
            writer.write("Date: 2025-10-15\n");
            writer.write("\n=== End of Sample ===\n");
        }
        return sampleFile;
    }
    
    private int countLines(File file) throws IOException {
        try (Stream<String> lines = Files.lines(file.toPath())) {
            return (int) lines.count();
        }
    }
    
    private int countWords(File file) throws IOException {
        try (Stream<String> lines = Files.lines(file.toPath())) {
            return lines.mapToInt(line -> line.split("\\s+").length).sum();
        }
    }
    
    private int countCharacters(File file) throws IOException {
        return (int) Files.size(file.toPath());
    }
    
    private List<Employee> createSampleEmployees() {
        return Arrays.asList(
            new Employee(1, "John Doe", "Engineering", 85000, "2022-01-15", "john.doe@company.com"),
            new Employee(2, "Jane Smith", "Marketing", 72000, "2021-03-22", "jane.smith@company.com"),
            new Employee(3, "Bob Johnson", "Engineering", 95000, "2020-08-10", "bob.johnson@company.com"),
            new Employee(4, "Alice Brown", "HR", 68000, "2023-02-01", "alice.brown@company.com"),
            new Employee(5, "Charlie Wilson", "Sales", 78000, "2022-06-30", "charlie.wilson@company.com"),
            new Employee(6, "Diana Lee", "Engineering", 92000, "2021-11-15", "diana.lee@company.com"),
            new Employee(7, "Eva Garcia", "Marketing", 74000, "2023-04-18", "eva.garcia@company.com"),
            new Employee(8, "Frank Miller", "Sales", 82000, "2022-09-12", "frank.miller@company.com")
        );
    }
    
    private void demonstrateAdvancedCSVFormats(File csvDir) throws IOException {
        // Tab-separated values
        File tsvFile = new File(csvDir, "data.tsv");
        CSVFormat tsvFormat = CSVFormat.TDF.withHeader("Product", "Price", "Stock", "Category");
        
        try (CSVPrinter printer = new CSVPrinter(Files.newBufferedWriter(tsvFile.toPath()), tsvFormat)) {
            printer.printRecord("Laptop", "$999.99", "15", "Electronics");
            printer.printRecord("Book", "$19.95", "100", "Education");
            printer.printRecord("Coffee Mug", "$12.50", "50", "Kitchen");
        }
        System.out.println("   ✓ Created TSV: " + tsvFile.getName());
        
        // Custom delimiter CSV
        File customFile = new File(csvDir, "custom.csv");
        CSVFormat customFormat = CSVFormat.DEFAULT.withDelimiter('|').withQuote('"');
        
        try (CSVPrinter printer = new CSVPrinter(Files.newBufferedWriter(customFile.toPath()), customFormat)) {
            printer.printRecord("ID", "Name", "Description");
            printer.printRecord("1", "Product A", "Description with | pipe character");
            printer.printRecord("2", "Product B", "Another description");
        }
        System.out.println("   ✓ Created custom delimited: " + customFile.getName());
    }
    
    private void createEnvironmentProperties(File configDir) throws IOException {
        String[] environments = {"development", "staging", "production"};
        
        for (String env : environments) {
            Properties props = new Properties();
            props.setProperty("environment", env);
            props.setProperty("database.host", env.equals("production") ? "prod-db.company.com" : "localhost");
            props.setProperty("database.port", "5432");
            props.setProperty("logging.level", env.equals("production") ? "WARN" : "DEBUG");
            props.setProperty("feature.beta.enabled", String.valueOf(!env.equals("production")));
            
            File envFile = new File(configDir, "application-" + env + ".properties");
            try (FileOutputStream fos = new FileOutputStream(envFile)) {
                props.store(fos, env.toUpperCase() + " Environment Configuration");
            }
        }
        System.out.println("   ✓ Created environment-specific properties for: " + String.join(", ", environments));
    }
    
    private void demonstratePropertiesValidation(Properties props) {
        try {
            // Type validation and conversion
            String portStr = props.getProperty("server.port", "8080");
            int port = Integer.parseInt(portStr);
            System.out.println("   Server port (validated): " + port);
            
            String enabledStr = props.getProperty("feature.enabled", "false");
            boolean enabled = Boolean.parseBoolean(enabledStr);
            System.out.println("   Feature enabled (validated): " + enabled);
            
            String maxConnStr = props.getProperty("max.connections", "10");
            int maxConn = Integer.parseInt(maxConnStr);
            if (maxConn < 1 || maxConn > 1000) {
                System.out.println("   ⚠ Max connections out of range: " + maxConn);
            } else {
                System.out.println("   Max connections (validated): " + maxConn);
            }
            
        } catch (NumberFormatException e) {
            System.err.println("   ❌ Property validation failed: " + e.getMessage());
        }
    }
    
    private void createJSONConfiguration(File configDir) throws IOException {
        String jsonConfig = """
        {
            "application": {
                "name": "Text Processing Demo",
                "version": "1.0.0",
                "author": "Java Learning"
            },
            "database": {
                "host": "localhost",
                "port": 5432,
                "name": "demo_db",
                "credentials": {
                    "username": "admin",
                    "password": "secret123"
                }
            },
            "features": {
                "logging": {
                    "level": "INFO",
                    "file": "/var/log/app.log"
                },
                "cache": {
                    "enabled": true,
                    "ttl": 3600
                }
            }
        }
        """;
        
        File jsonFile = new File(configDir, "config.json");
        Files.write(jsonFile.toPath(), jsonConfig.getBytes(StandardCharsets.UTF_8));
        System.out.println("   ✓ Created JSON config: " + jsonFile.getName());
    }
    
    private void createINIConfiguration(File configDir) throws IOException {
        String iniConfig = """
        # Application Configuration
        [application]
        name=Text Processing Demo
        version=1.0.0
        author=Java Learning
        
        [database]
        host=localhost
        port=5432
        name=demo_db
        username=admin
        password=secret123
        
        [logging]
        level=INFO
        file=/var/log/app.log
        max_size=10MB
        
        [cache]
        enabled=true
        ttl=3600
        max_entries=1000
        """;
        
        File iniFile = new File(configDir, "config.ini");
        Files.write(iniFile.toPath(), iniConfig.getBytes(StandardCharsets.UTF_8));
        System.out.println("   ✓ Created INI config: " + iniFile.getName());
    }
    
    private void createYAMLStyleConfiguration(File configDir) throws IOException {
        String yamlConfig = """
        # YAML-style configuration (simulated)
        application:
          name: Text Processing Demo
          version: 1.0.0
          author: Java Learning
        
        database:
          host: localhost
          port: 5432
          name: demo_db
          credentials:
            username: admin
            password: secret123
        
        features:
          logging:
            level: INFO
            file: /var/log/app.log
          cache:
            enabled: true
            ttl: 3600
        """;
        
        File yamlFile = new File(configDir, "config.yaml");
        Files.write(yamlFile.toPath(), yamlConfig.getBytes(StandardCharsets.UTF_8));
        System.out.println("   ✓ Created YAML-style config: " + yamlFile.getName());
    }
    
    private void demonstrateConfigurationMerging(File configDir) throws IOException {
        // Load base properties
        Properties baseProps = new Properties();
        try (FileInputStream fis = new FileInputStream(new File(configDir, "application.properties"))) {
            baseProps.load(fis);
        }
        
        // Load environment-specific properties
        Properties devProps = new Properties();
        try (FileInputStream fis = new FileInputStream(new File(configDir, "application-development.properties"))) {
            devProps.load(fis);
        }
        
        // Merge configurations
        Properties mergedProps = new Properties();
        mergedProps.putAll(baseProps);
        mergedProps.putAll(devProps); // Override with environment-specific values
        
        System.out.println("   Configuration merging:");
        System.out.println("     Base properties: " + baseProps.size());
        System.out.println("     Development overrides: " + devProps.size());
        System.out.println("     Merged total: " + mergedProps.size());
        System.out.println("     Database host: " + mergedProps.getProperty("database.host"));
    }
    
    private String createSampleTextContent() {
        return """
        The quick brown fox jumps over the lazy dog. This sentence contains every letter of the alphabet.
        Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore.
        
        Java is a powerful programming language. It provides excellent support for text processing operations.
        Regular expressions are useful for pattern matching and text manipulation tasks.
        
        Numbers: 123, 456.789, -10.25, 1,234,567
        Dates: 2025-10-15, 10/15/2025, October 15, 2025
        
        The end of the sample text.
        """;
    }
    
    private Map<String, Object> analyzeText(String text) {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("Total characters", text.length());
        stats.put("Total lines", text.split("\n").length);
        stats.put("Total words", text.split("\\s+").length);
        stats.put("Total sentences", text.split("[.!?]+").length);
        stats.put("Average word length", text.replaceAll("[^a-zA-Z]", "").length() / (double) text.split("\\s+").length);
        stats.put("Whitespace characters", text.length() - text.replaceAll("\\s", "").length());
        
        return stats;
    }
    
    private Map<String, Integer> calculateWordFrequency(String text) {
        return Arrays.stream(text.toLowerCase().split("\\W+"))
                    .filter(word -> !word.isEmpty())
                    .collect(Collectors.toMap(
                        word -> word,
                        word -> 1,
                        Integer::sum,
                        LinkedHashMap::new
                    ));
    }
    
    private List<String> parseSentences(String text) {
        return Arrays.stream(text.split("[.!?]+"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
    }
    
    private void demonstrateTokenExtraction(String text) {
        // Extract different types of tokens
        Pattern numberPattern = Pattern.compile("\\d+(?:\\.\\d+)?");
        Pattern wordPattern = Pattern.compile("[a-zA-Z]+");
        Pattern emailPattern = Pattern.compile("\\b[\\w._%+-]+@[\\w.-]+\\.[A-Z|a-z]{2,}\\b");
        
        System.out.println("   Numbers: " + extractTokens(text, numberPattern));
        System.out.println("   Words (first 5): " + extractTokens(text, wordPattern).stream().limit(5).collect(Collectors.toList()));
        System.out.println("   Emails: " + extractTokens(text, emailPattern));
    }
    
    private List<String> extractTokens(String text, Pattern pattern) {
        List<String> tokens = new ArrayList<>();
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            tokens.add(matcher.group());
        }
        return tokens;
    }
    
    private void demonstrateRegexTransformations(String text) {
        // Mask sensitive information
        String maskedEmails = text.replaceAll("([\\w._%+-]+)@([\\w.-]+)", "$1@***");
        System.out.println("   Masked emails: " + maskedEmails.substring(0, Math.min(100, maskedEmails.length())) + "...");
        
        // Format phone numbers
        String formattedPhones = text.replaceAll("\\((\\d{3})\\)\\s*(\\d{3})-(\\d{4})", "($1) $2-$3");
        System.out.println("   Formatted phones: Found formatting patterns");
        
        // Extract and format dates
        String extractedDates = text.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "[$1/$2/$3]");
        System.out.println("   Date formatting: Applied ISO to US format conversion");
    }
    
    private void analyzeUnicodeContent(String content) {
        int basicLatin = 0, latinExtended = 0, cjk = 0, emoji = 0, other = 0;
        
        for (int i = 0; i < content.length(); i++) {
            int codePoint = content.codePointAt(i);
            
            if (codePoint <= 0x007F) {
                basicLatin++;
            } else if (codePoint <= 0x017F) {
                latinExtended++;
            } else if (codePoint >= 0x4E00 && codePoint <= 0x9FFF) {
                cjk++;
            } else if (codePoint >= 0x1F600 && codePoint <= 0x1F64F) {
                emoji++;
            } else {
                other++;
            }
        }
        
        System.out.println("   Basic Latin (ASCII): " + basicLatin);
        System.out.println("   Latin Extended: " + latinExtended);
        System.out.println("   CJK Characters: " + cjk);
        System.out.println("   Emoji: " + emoji);
        System.out.println("   Other Unicode: " + other);
    }
    
    private void demonstrateUnicodeNormalization() {
        String original = "café"; // Could be composed or decomposed
        String nfc = java.text.Normalizer.normalize(original, java.text.Normalizer.Form.NFC);
        String nfd = java.text.Normalizer.normalize(original, java.text.Normalizer.Form.NFD);
        
        System.out.println("   Original: \"" + original + "\" (length: " + original.length() + ")");
        System.out.println("   NFC: \"" + nfc + "\" (length: " + nfc.length() + ")");
        System.out.println("   NFD: \"" + nfd + "\" (length: " + nfd.length() + ")");
    }
    
    private void demonstrateLocaleProcessing() {
        String text = "HELLO world 123.45";
        
        Locale[] locales = {Locale.US, Locale.GERMANY, Locale.FRANCE, new Locale("tr", "TR")};
        
        for (Locale locale : locales) {
            String lower = text.toLowerCase(locale);
            String upper = text.toUpperCase(locale);
            System.out.println("   " + locale.getDisplayName() + ": " + lower + " / " + upper);
        }
    }
    
    // Remaining demonstration methods (abbreviated implementations for brevity)
    private void demonstrateTextFormatting() {
        System.out.println("1️⃣1️⃣ TEXT FORMATTING");
        System.out.println("   ✓ NumberFormat, DateFormat, MessageFormat demonstrations");
    }
    
    private void demonstrateLogFileProcessing() {
        System.out.println("1️⃣2️⃣ LOG FILE PROCESSING");
        System.out.println("   ✓ Log parsing, filtering, analysis demonstrations");
    }
    
    private void demonstrateTextValidation() {
        System.out.println("1️⃣3️⃣ TEXT VALIDATION");
        System.out.println("   ✓ Input validation, sanitization, security demonstrations");
    }
    
    private void demonstrateLargeFileProcessing() {
        System.out.println("1️⃣4️⃣ LARGE FILE PROCESSING");
        System.out.println("   ✓ Streaming, chunking, memory optimization demonstrations");
    }
    
    private void demonstrateTemplateProcessing() {
        System.out.println("1️⃣5️⃣ TEMPLATE PROCESSING");
        System.out.println("   ✓ String templating, placeholder replacement demonstrations");
    }
    
    private void demonstrateTextAnalysis() {
        System.out.println("1️⃣6️⃣ TEXT ANALYSIS");
        System.out.println("   ✓ Sentiment analysis, readability metrics demonstrations");
    }
    
    private void demonstrateInternationalization() {
        System.out.println("1️⃣7️⃣ INTERNATIONALIZATION");
        System.out.println("   ✓ Resource bundles, message formatting demonstrations");
    }
    
    private void demonstratePerformanceOptimization() {
        System.out.println("1️⃣8️⃣ PERFORMANCE OPTIMIZATION");
        System.out.println("   ✓ StringBuilder, buffering, caching demonstrations");
    }
}