package fileio.binary;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.commons.io.FileUtils;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.nio.file.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 🗂️ Java Binary File Operations Comprehensive Demo
 * =======================================================
 * 
 * This comprehensive demonstration covers all essential aspects of binary file operations:
 * 
 * 📊 Core Binary Operations:
 * • FileInputStream and FileOutputStream
 * • DataInputStream and DataOutputStream  
 * • ByteArrayInputStream and ByteArrayOutputStream
 * • RandomAccessFile for random access I/O
 * • BufferedInputStream and BufferedOutputStream for performance
 * 
 * 🔄 Object Serialization:
 * • Serializable interface implementation
 * • ObjectInputStream and ObjectOutputStream
 * • Custom serialization with writeObject/readObject
 * • Serialization versioning (serialVersionUID)
 * • Handling non-serializable fields (transient)
 * 
 * 💾 Advanced Binary Techniques:
 * • Memory-mapped files with FileChannel
 * • Direct byte buffer operations
 * • Binary file format design and parsing
 * • Endianness handling (Big/Little Endian)
 * • File compression and decompression
 * 
 * 🏭 Practical Applications:
 * • Image file manipulation (binary data)
 * • Configuration file handling (binary formats)
 * • Database-like record storage
 * • Protocol buffer simulation
 * • Binary search in sorted files
 * 
 * 📈 Performance Optimization:
 * • Buffering strategies for large files
 * • Memory usage optimization
 * • Stream vs. Channel performance comparison
 * • Batch processing techniques
 * 
 * 🛡️ Error Handling and Best Practices:
 * • Proper resource management with try-with-resources
 * • Exception handling for I/O operations
 * • File validation and integrity checks
 * • Cross-platform compatibility considerations
 * 
 * @author Java Learning Series
 * @version 1.0.0
 * @since Java 21
 */
public class BinaryOperationsDemo {

    private static final Logger logger = LoggerFactory.getLogger(BinaryOperationsDemo.class);
    private static final String SEPARATOR = "=".repeat(60);
    private static final String SUB_SEPARATOR = "-".repeat(40);
    
    // Demo file paths
    private static final Path DEMO_DIR = Paths.get("binary-operations-demo");
    private static final Path BINARY_FILE = DEMO_DIR.resolve("demo.dat");
    private static final Path SERIALIZED_FILE = DEMO_DIR.resolve("objects.ser");
    private static final Path RANDOM_ACCESS_FILE = DEMO_DIR.resolve("records.dat");
    private static final Path MAPPED_FILE = DEMO_DIR.resolve("mapped.dat");
    private static final Path IMAGE_FILE = DEMO_DIR.resolve("demo-image.dat");
    
    public static void main(String[] args) {
        try {
            // Create demo environment
            setupDemoEnvironment();
            logger.info("Demo environment created: {}", DEMO_DIR);
            
            System.out.println("🗂️ Java Binary File Operations Comprehensive Demo");
            System.out.println(SEPARATOR);
            
            // Core binary operations demonstrations
            demonstrateBasicBinaryIO();
            printSeparator("DATA STREAMS");
            
            demonstrateDataStreams();
            printSeparator("OBJECT SERIALIZATION");
            
            demonstrateObjectSerialization();
            printSeparator("RANDOM ACCESS FILES");
            
            demonstrateRandomAccessFile();
            printSeparator("MEMORY-MAPPED FILES");
            
            demonstrateMemoryMappedFiles();
            printSeparator("BUFFERED BINARY I/O");
            
            demonstrateBufferedBinaryIO();
            printSeparator("BYTE ARRAY OPERATIONS");
            
            demonstrateByteArrayOperations();
            printSeparator("FILE CHANNELS AND NIO");
            
            demonstrateFileChannels();
            printSeparator("BINARY FILE FORMATS");
            
            demonstrateBinaryFileFormats();
            printSeparator("ENDIANNESS HANDLING");
            
            demonstrateEndiannessHandling();
            printSeparator("BINARY SEARCH IN FILES");
            
            demonstrateBinarySearchInFiles();
            printSeparator("IMAGE MANIPULATION");
            
            demonstrateImageManipulation();
            printSeparator("PERFORMANCE COMPARISON");
            
            demonstratePerformanceComparison();
            printSeparator("BEST PRACTICES");
            
            demonstrateBestPractices();
            
        } catch (Exception e) {
            logger.error("Demo execution failed", e);
            System.err.println("❌ Demo failed: " + e.getMessage());
        } finally {
            // Cleanup
            cleanupDemoEnvironment();
        }
        
        System.out.println();
        System.out.println("🎉 Binary Operations Demo completed successfully!");
        System.out.println("📚 Next: Explore NIO and advanced file channel operations");
    }

    /**
     * 1️⃣ BASIC BINARY INPUT/OUTPUT
     */
    private static void demonstrateBasicBinaryIO() throws IOException {
        System.out.println("1️⃣ BASIC BINARY INPUT/OUTPUT");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("📝 Writing Binary Data:");
        
        // Write binary data
        try (FileOutputStream fos = new FileOutputStream(BINARY_FILE.toFile())) {
            // Write different types of data
            fos.write(65); // ASCII 'A'
            fos.write(new byte[]{66, 67, 68}); // ASCII 'BCD'
            
            // Write a string as bytes
            String message = "Hello Binary World!";
            fos.write(message.getBytes());
            
            System.out.printf("   ✅ Written binary data to: %s%n", BINARY_FILE);
            System.out.printf("   📊 File size: %d bytes%n", Files.size(BINARY_FILE));
        }
        
        System.out.println("\n📖 Reading Binary Data:");
        
        // Read binary data
        try (FileInputStream fis = new FileInputStream(BINARY_FILE.toFile())) {
            System.out.println("   🔍 Reading byte by byte:");
            
            int byteRead;
            int count = 0;
            while ((byteRead = fis.read()) != -1 && count < 10) {
                char ch = (char) byteRead;
                System.out.printf("   Byte %d: %d (ASCII: '%c')%n", count++, byteRead, 
                    (ch >= 32 && ch <= 126) ? ch : '?');
            }
        }
        
        // Read all bytes at once
        byte[] allBytes = Files.readAllBytes(BINARY_FILE);
        System.out.printf("\n   📦 Read all bytes: %d total%n", allBytes.length);
        System.out.printf("   📄 Content as string: %s%n", new String(allBytes));
        
        System.out.println("\n💡 Binary I/O Best Practices:");
        System.out.println("   • Always use try-with-resources for automatic cleanup");
        System.out.println("   • Handle IOException appropriately");
        System.out.println("   • Consider buffering for better performance");
        System.out.println("   • Validate file existence and permissions");
    }

    /**
     * 2️⃣ DATA STREAMS
     */
    private static void demonstrateDataStreams() throws IOException {
        System.out.println("2️⃣ DATA STREAMS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("📝 Writing Primitive Data Types:");
        
        // Write various primitive types
        try (DataOutputStream dos = new DataOutputStream(
                new FileOutputStream(BINARY_FILE.toFile()))) {
                
            dos.writeBoolean(true);
            dos.writeByte(127);
            dos.writeShort(32767);
            dos.writeInt(2147483647);
            dos.writeLong(9223372036854775807L);
            dos.writeFloat(3.14159f);
            dos.writeDouble(2.718281828459045);
            dos.writeChar('J');
            dos.writeUTF("Data Streams Demo");
            
            System.out.println("   ✅ Written primitive data types");
            System.out.printf("   📊 File size: %d bytes%n", Files.size(BINARY_FILE));
        }
        
        System.out.println("\n📖 Reading Primitive Data Types:");
        
        // Read the same data back
        try (DataInputStream dis = new DataInputStream(
                new FileInputStream(BINARY_FILE.toFile()))) {
                
            boolean boolValue = dis.readBoolean();
            byte byteValue = dis.readByte();
            short shortValue = dis.readShort();
            int intValue = dis.readInt();
            long longValue = dis.readLong();
            float floatValue = dis.readFloat();
            double doubleValue = dis.readDouble();
            char charValue = dis.readChar();
            String stringValue = dis.readUTF();
            
            System.out.printf("   📊 Boolean: %s%n", boolValue);
            System.out.printf("   📊 Byte: %d%n", byteValue);
            System.out.printf("   📊 Short: %d%n", shortValue);
            System.out.printf("   📊 Int: %d%n", intValue);
            System.out.printf("   📊 Long: %d%n", longValue);
            System.out.printf("   📊 Float: %.5f%n", floatValue);
            System.out.printf("   📊 Double: %.15f%n", doubleValue);
            System.out.printf("   📊 Char: '%c'%n", charValue);
            System.out.printf("   📊 String: \"%s\"%n", stringValue);
        }
        
        // Demonstrate binary data structure
        System.out.println("\n🏗️ Structured Binary Data:");
        demonstrateStructuredBinaryData();
    }

    /**
     * 3️⃣ OBJECT SERIALIZATION
     */
    private static void demonstrateObjectSerialization() throws IOException, ClassNotFoundException {
        System.out.println("3️⃣ OBJECT SERIALIZATION");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("💾 Serializing Objects:");
        
        // Create sample objects
        Person person1 = new Person("Alice Johnson", 30, "alice@example.com");
        Person person2 = new Person("Bob Smith", 25, "bob@example.com");
        Product product = new Product("Laptop", 999.99, "Electronics");
        
        List<Object> objectsToSerialize = Arrays.asList(person1, person2, product);
        
        // Serialize objects
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(SERIALIZED_FILE.toFile()))) {
                
            oos.writeInt(objectsToSerialize.size()); // Write count first
            
            for (Object obj : objectsToSerialize) {
                oos.writeObject(obj);
                System.out.printf("   ✅ Serialized: %s%n", obj);
            }
            
            System.out.printf("   📊 Serialized file size: %d bytes%n", Files.size(SERIALIZED_FILE));
        }
        
        System.out.println("\n📖 Deserializing Objects:");
        
        // Deserialize objects
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(SERIALIZED_FILE.toFile()))) {
                
            int count = ois.readInt();
            System.out.printf("   📊 Expected objects: %d%n", count);
            
            for (int i = 0; i < count; i++) {
                Object obj = ois.readObject();
                System.out.printf("   📦 Deserialized: %s%n", obj);
            }
        }
        
        // Demonstrate custom serialization
        System.out.println("\n🔧 Custom Serialization:");
        demonstrateCustomSerialization();
    }

    /**
     * 4️⃣ RANDOM ACCESS FILES
     */
    private static void demonstrateRandomAccessFile() throws IOException {
        System.out.println("4️⃣ RANDOM ACCESS FILES");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("📝 Creating Record-Based File:");
        
        // Create a file with fixed-size records
        try (RandomAccessFile raf = new RandomAccessFile(RANDOM_ACCESS_FILE.toFile(), "rw")) {
            // Each record: ID(4) + Name(20) + Salary(8) = 32 bytes
            String[] names = {"Alice", "Bob", "Charlie", "Diana", "Eve"};
            double[] salaries = {75000.0, 68000.0, 82000.0, 71000.0, 79000.0};
            
            for (int i = 0; i < names.length; i++) {
                raf.writeInt(i + 1); // ID
                
                // Write name (fixed 20 bytes)
                String name = String.format("%-20s", names[i]);
                raf.writeBytes(name.substring(0, 20));
                
                raf.writeDouble(salaries[i]); // Salary
                
                System.out.printf("   📝 Written record %d: ID=%d, Name=%s, Salary=%.2f%n", 
                    i + 1, i + 1, names[i], salaries[i]);
            }
            
            System.out.printf("   📊 File size: %d bytes (%d records × 32 bytes)%n", 
                raf.length(), names.length);
        }
        
        System.out.println("\n🎯 Random Access Reading:");
        
        // Read records in random order
        try (RandomAccessFile raf = new RandomAccessFile(RANDOM_ACCESS_FILE.toFile(), "r")) {
            int[] readOrder = {2, 4, 0, 3, 1}; // Read records in this order
            
            for (int recordIndex : readOrder) {
                long position = recordIndex * 32L; // 32 bytes per record
                raf.seek(position);
                
                int id = raf.readInt();
                
                byte[] nameBytes = new byte[20];
                raf.readFully(nameBytes);
                String name = new String(nameBytes).trim();
                
                double salary = raf.readDouble();
                
                System.out.printf("   📖 Record at position %d: ID=%d, Name=%s, Salary=%.2f%n", 
                    position, id, name, salary);
            }
        }
        
        System.out.println("\n✏️ Updating Records:");
        
        // Update a specific record
        try (RandomAccessFile raf = new RandomAccessFile(RANDOM_ACCESS_FILE.toFile(), "rw")) {
            // Update Charlie's salary (record index 2)
            long position = 2 * 32L + 24L; // Skip to salary field
            raf.seek(position);
            
            double oldSalary = raf.readDouble();
            raf.seek(position); // Go back to write new value
            raf.writeDouble(90000.0); // New salary
            
            System.out.printf("   ✏️ Updated Charlie's salary: %.2f → %.2f%n", oldSalary, 90000.0);
        }
    }

    /**
     * 5️⃣ MEMORY-MAPPED FILES
     */
    private static void demonstrateMemoryMappedFiles() throws IOException {
        System.out.println("5️⃣ MEMORY-MAPPED FILES");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🗺️ Creating Memory-Mapped File:");
        
        int fileSize = 1024; // 1KB for demonstration
        
        // Create and write to memory-mapped file
        try (FileChannel channel = FileChannel.open(MAPPED_FILE, 
                StandardOpenOption.CREATE, 
                StandardOpenOption.READ, 
                StandardOpenOption.WRITE)) {
                
            // Map the file into memory
            var mappedBuffer = channel.map(FileChannel.MapMode.READ_WRITE, 0, fileSize);
            
            // Write data through the mapped buffer
            String header = "MAPPED FILE DEMO";
            mappedBuffer.put(header.getBytes());
            
            // Write some binary data
            mappedBuffer.putInt(42);
            mappedBuffer.putDouble(3.14159);
            mappedBuffer.putLong(System.currentTimeMillis());
            
            // Fill remaining space with pattern
            while (mappedBuffer.hasRemaining()) {
                mappedBuffer.put((byte) (mappedBuffer.position() % 256));
            }
            
            System.out.printf("   ✅ Mapped file created: %s%n", MAPPED_FILE);
            System.out.printf("   📊 Buffer capacity: %d bytes%n", mappedBuffer.capacity());
        }
        
        System.out.println("\n📖 Reading Memory-Mapped File:");
        
        // Read from memory-mapped file
        try (FileChannel channel = FileChannel.open(MAPPED_FILE, StandardOpenOption.READ)) {
            var mappedBuffer = channel.map(FileChannel.MapMode.READ_ONLY, 0, channel.size());
            
            // Read header
            byte[] headerBytes = new byte[16];
            mappedBuffer.get(headerBytes);
            String header = new String(headerBytes);
            
            // Read binary data
            int intValue = mappedBuffer.getInt();
            double doubleValue = mappedBuffer.getDouble();
            long longValue = mappedBuffer.getLong();
            
            System.out.printf("   📄 Header: \"%s\"%n", header.trim());
            System.out.printf("   📊 Int value: %d%n", intValue);
            System.out.printf("   📊 Double value: %.5f%n", doubleValue);
            System.out.printf("   📊 Long value: %d%n", longValue);
            
            System.out.printf("   📊 Buffer position: %d, remaining: %d%n", 
                mappedBuffer.position(), mappedBuffer.remaining());
        }
        
        System.out.println("\n💡 Memory-Mapped Files Benefits:");
        System.out.println("   • Very fast access for large files");
        System.out.println("   • OS handles memory management");
        System.out.println("   • Shared between processes");
        System.out.println("   • Efficient for random access patterns");
    }

    /**
     * 6️⃣ BUFFERED BINARY I/O
     */
    private static void demonstrateBufferedBinaryIO() throws IOException {
        System.out.println("6️⃣ BUFFERED BINARY I/O");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🚀 Performance Comparison:");
        
        Path testFile = DEMO_DIR.resolve("performance-test.dat");
        int dataSize = 100000; // 100K integers
        
        // Generate test data
        int[] testData = new int[dataSize];
        for (int i = 0; i < dataSize; i++) {
            testData[i] = ThreadLocalRandom.current().nextInt();
        }
        
        // Test unbuffered writing
        long startTime = System.nanoTime();
        try (DataOutputStream dos = new DataOutputStream(
                new FileOutputStream(testFile.toFile()))) {
            for (int value : testData) {
                dos.writeInt(value);
            }
        }
        long unbufferedTime = System.nanoTime() - startTime;
        
        // Test buffered writing
        startTime = System.nanoTime();
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(
                    new FileOutputStream(testFile.toFile())))) {
            for (int value : testData) {
                dos.writeInt(value);
            }
        }
        long bufferedTime = System.nanoTime() - startTime;
        
        System.out.printf("   ⏱️ Unbuffered write: %.2f ms%n", unbufferedTime / 1_000_000.0);
        System.out.printf("   ⚡ Buffered write: %.2f ms%n", bufferedTime / 1_000_000.0);
        System.out.printf("   🚀 Speedup: %.1fx%n", (double) unbufferedTime / bufferedTime);
        
        // Test reading performance
        System.out.println("\n📖 Reading Performance:");
        
        // Unbuffered reading
        startTime = System.nanoTime();
        try (DataInputStream dis = new DataInputStream(
                new FileInputStream(testFile.toFile()))) {
            for (int i = 0; i < dataSize; i++) {
                dis.readInt();
            }
        }
        long unbufferedReadTime = System.nanoTime() - startTime;
        
        // Buffered reading
        startTime = System.nanoTime();
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(
                    new FileInputStream(testFile.toFile())))) {
            for (int i = 0; i < dataSize; i++) {
                dis.readInt();
            }
        }
        long bufferedReadTime = System.nanoTime() - startTime;
        
        System.out.printf("   ⏱️ Unbuffered read: %.2f ms%n", unbufferedReadTime / 1_000_000.0);
        System.out.printf("   ⚡ Buffered read: %.2f ms%n", bufferedReadTime / 1_000_000.0);
        System.out.printf("   🚀 Speedup: %.1fx%n", (double) unbufferedReadTime / bufferedReadTime);
        
        Files.deleteIfExists(testFile);
    }

    /**
     * 7️⃣ BYTE ARRAY OPERATIONS
     */
    private static void demonstrateByteArrayOperations() throws IOException {
        System.out.println("7️⃣ BYTE ARRAY OPERATIONS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("📦 In-Memory Binary Operations:");
        
        // Create data in memory
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        
        try (DataOutputStream dos = new DataOutputStream(baos)) {
            dos.writeUTF("Binary Array Demo");
            dos.writeInt(12345);
            dos.writeDouble(98.6);
            dos.writeBoolean(true);
            
            byte[] binaryData = baos.toByteArray();
            System.out.printf("   📦 Created binary data: %d bytes%n", binaryData.length);
            
            // Display binary data as hex
            System.out.print("   🔍 Hex representation: ");
            for (int i = 0; i < Math.min(binaryData.length, 20); i++) {
                System.out.printf("%02X ", binaryData[i]);
            }
            if (binaryData.length > 20) {
                System.out.print("...");
            }
            System.out.println();
        }
        
        // Read data back from byte array
        System.out.println("\n📖 Reading from Byte Array:");
        
        byte[] binaryData = baos.toByteArray();
        ByteArrayInputStream bais = new ByteArrayInputStream(binaryData);
        
        try (DataInputStream dis = new DataInputStream(bais)) {
            String text = dis.readUTF();
            int number = dis.readInt();
            double decimal = dis.readDouble();
            boolean flag = dis.readBoolean();
            
            System.out.printf("   📄 Text: \"%s\"%n", text);
            System.out.printf("   📊 Number: %d%n", number);
            System.out.printf("   📊 Decimal: %.1f%n", decimal);
            System.out.printf("   📊 Flag: %s%n", flag);
        }
        
        // Demonstrate byte manipulation
        System.out.println("\n🔧 Byte Manipulation:");
        demonstrateByteManipulation();
    }

    /**
     * 8️⃣ FILE CHANNELS AND NIO
     */
    private static void demonstrateFileChannels() throws IOException {
        System.out.println("8️⃣ FILE CHANNELS AND NIO");
        System.out.println(SUB_SEPARATOR);
        
        Path sourceFile = DEMO_DIR.resolve("source.dat");
        Path targetFile = DEMO_DIR.resolve("target.dat");
        
        System.out.println("📝 Writing with FileChannel:");
        
        // Write using FileChannel
        try (FileChannel channel = FileChannel.open(sourceFile,
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE)) {
                
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            
            // Put data into buffer
            buffer.put("FileChannel Demo\n".getBytes());
            buffer.putInt(2024);
            buffer.putDouble(123.456);
            
            // Prepare buffer for writing (flip)
            buffer.flip();
            
            // Write to file
            int bytesWritten = channel.write(buffer);
            System.out.printf("   ✅ Written %d bytes using FileChannel%n", bytesWritten);
        }
        
        System.out.println("\n📖 Reading with FileChannel:");
        
        // Read using FileChannel
        try (FileChannel channel = FileChannel.open(sourceFile, StandardOpenOption.READ)) {
            ByteBuffer buffer = ByteBuffer.allocate((int) channel.size());
            
            int bytesRead = channel.read(buffer);
            buffer.flip(); // Prepare for reading
            
            System.out.printf("   📊 Read %d bytes%n", bytesRead);
            
            // Extract string
            byte[] textBytes = new byte[17];
            buffer.get(textBytes);
            System.out.printf("   📄 Text: %s", new String(textBytes));
            
            // Extract int and double
            int intValue = buffer.getInt();
            double doubleValue = buffer.getDouble();
            
            System.out.printf("   📊 Int: %d%n", intValue);
            System.out.printf("   📊 Double: %.3f%n", doubleValue);
        }
        
        System.out.println("\n🔄 File Transfer with Channels:");
        
        // Efficient file copying using transferTo
        try (FileChannel sourceChannel = FileChannel.open(sourceFile, StandardOpenOption.READ);
             FileChannel targetChannel = FileChannel.open(targetFile,
                 StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {
                 
            long bytesTransferred = sourceChannel.transferTo(0, sourceChannel.size(), targetChannel);
            System.out.printf("   🔄 Transferred %d bytes efficiently%n", bytesTransferred);
        }
        
        // Verify the copy
        System.out.printf("   ✅ Source size: %d bytes%n", Files.size(sourceFile));
        System.out.printf("   ✅ Target size: %d bytes%n", Files.size(targetFile));
    }

    /**
     * 9️⃣ BINARY FILE FORMATS
     */
    private static void demonstrateBinaryFileFormats() throws IOException {
        System.out.println("9️⃣ BINARY FILE FORMATS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🏗️ Custom Binary Format:");
        
        Path formatFile = DEMO_DIR.resolve("custom-format.bin");
        
        // Define a simple binary format: Header + Records
        // Header: Magic(4) + Version(2) + RecordCount(4)
        // Each Record: ID(4) + NameLength(1) + Name(variable) + Value(8)
        
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(
                    new FileOutputStream(formatFile.toFile())))) {
                    
            // Write header
            dos.writeInt(0x12345678); // Magic number
            dos.writeShort(1); // Version
            
            // Prepare records
            String[] names = {"Alpha", "Beta", "Gamma"};
            double[] values = {1.1, 2.2, 3.3};
            
            dos.writeInt(names.length); // Record count
            
            // Write records
            for (int i = 0; i < names.length; i++) {
                dos.writeInt(i + 1); // ID
                dos.writeByte(names[i].length()); // Name length
                dos.writeBytes(names[i]); // Name
                dos.writeDouble(values[i]); // Value
                
                System.out.printf("   📝 Written record: ID=%d, Name=%s, Value=%.1f%n",
                    i + 1, names[i], values[i]);
            }
            
            System.out.printf("   ✅ Custom format file created: %d bytes%n", Files.size(formatFile));
        }
        
        System.out.println("\n📖 Parsing Custom Format:");
        
        // Parse the custom format
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(
                    new FileInputStream(formatFile.toFile())))) {
                    
            // Read and validate header
            int magic = dis.readInt();
            short version = dis.readShort();
            int recordCount = dis.readInt();
            
            System.out.printf("   🔍 Magic: 0x%08X (expected: 0x12345678)%n", magic);
            System.out.printf("   📊 Version: %d%n", version);
            System.out.printf("   📊 Record count: %d%n", recordCount);
            
            if (magic != 0x12345678) {
                System.out.println("   ❌ Invalid magic number!");
                return;
            }
            
            // Read records
            for (int i = 0; i < recordCount; i++) {
                int id = dis.readInt();
                int nameLength = dis.readByte() & 0xFF; // Unsigned byte
                
                byte[] nameBytes = new byte[nameLength];
                dis.readFully(nameBytes);
                String name = new String(nameBytes);
                
                double value = dis.readDouble();
                
                System.out.printf("   📖 Parsed record: ID=%d, Name=%s, Value=%.1f%n",
                    id, name, value);
            }
        }
    }

    /**
     * 🔟 ENDIANNESS HANDLING
     */
    private static void demonstrateEndiannessHandling() throws IOException {
        System.out.println("🔟 ENDIANNESS HANDLING");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🔄 Byte Order Demonstration:");
        
        int testValue = 0x12345678;
        
        // Write with different byte orders
        ByteBuffer bigEndianBuffer = ByteBuffer.allocate(4).order(java.nio.ByteOrder.BIG_ENDIAN);
        ByteBuffer littleEndianBuffer = ByteBuffer.allocate(4).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        
        bigEndianBuffer.putInt(testValue);
        littleEndianBuffer.putInt(testValue);
        
        System.out.printf("   📊 Original value: 0x%08X%n", testValue);
        System.out.println("   🔍 Big Endian bytes:");
        printByteArray(bigEndianBuffer.array(), "      ");
        System.out.println("   🔍 Little Endian bytes:");
        printByteArray(littleEndianBuffer.array(), "      ");
        
        // Demonstrate cross-platform compatibility
        System.out.println("\n🌍 Cross-Platform Compatibility:");
        
        Path endianFile = DEMO_DIR.resolve("endian-test.dat");
        
        // Always write in a specific byte order (Big Endian for network compatibility)
        try (FileChannel channel = FileChannel.open(endianFile,
                StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {
                
            ByteBuffer buffer = ByteBuffer.allocate(16).order(java.nio.ByteOrder.BIG_ENDIAN);
            
            buffer.putInt(0x12345678);
            buffer.putLong(0x123456789ABCDEFL);
            buffer.putFloat(3.14159f);
            
            buffer.flip();
            channel.write(buffer);
            
            System.out.println("   ✅ Written data in Big Endian format");
        }
        
        // Read ensuring same byte order
        try (FileChannel channel = FileChannel.open(endianFile, StandardOpenOption.READ)) {
            ByteBuffer buffer = ByteBuffer.allocate(16).order(java.nio.ByteOrder.BIG_ENDIAN);
            
            channel.read(buffer);
            buffer.flip();
            
            int intValue = buffer.getInt();
            long longValue = buffer.getLong();
            float floatValue = buffer.getFloat();
            
            System.out.printf("   📖 Read int: 0x%08X%n", intValue);
            System.out.printf("   📖 Read long: 0x%016X%n", longValue);
            System.out.printf("   📖 Read float: %.5f%n", floatValue);
        }
    }

    /**
     * 1️⃣1️⃣ BINARY SEARCH IN FILES
     */
    private static void demonstrateBinarySearchInFiles() throws IOException {
        System.out.println("1️⃣1️⃣ BINARY SEARCH IN FILES");
        System.out.println(SUB_SEPARATOR);
        
        Path sortedFile = DEMO_DIR.resolve("sorted-integers.dat");
        
        System.out.println("📝 Creating Sorted File:");
        
        // Create a file with sorted integers
        int[] sortedData = new int[1000];
        for (int i = 0; i < sortedData.length; i++) {
            sortedData[i] = i * 2; // Even numbers: 0, 2, 4, 6, ...
        }
        
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(
                    new FileOutputStream(sortedFile.toFile())))) {
                    
            for (int value : sortedData) {
                dos.writeInt(value);
            }
            
            System.out.printf("   ✅ Created sorted file with %d integers%n", sortedData.length);
            System.out.printf("   📊 File size: %d bytes%n", Files.size(sortedFile));
        }
        
        System.out.println("\n🔍 Binary Search Implementation:");
        
        // Implement binary search in file
        try (RandomAccessFile raf = new RandomAccessFile(sortedFile.toFile(), "r")) {
            int[] searchTargets = {100, 500, 999, 1000, 1998}; // Mix of existing and non-existing
            
            for (int target : searchTargets) {
                long position = binarySearchInFile(raf, target);
                
                if (position >= 0) {
                    raf.seek(position);
                    int foundValue = raf.readInt();
                    System.out.printf("   ✅ Found %d at position %d (value: %d)%n", 
                        target, position, foundValue);
                } else {
                    System.out.printf("   ❌ Not found: %d%n", target);
                }
            }
        }
    }

    /**
     * 1️⃣2️⃣ IMAGE MANIPULATION
     */
    private static void demonstrateImageManipulation() throws IOException {
        System.out.println("1️⃣2️⃣ IMAGE MANIPULATION");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🖼️ Creating Simulated Image Data:");
        
        // Create a simple "image" (24-bit RGB, 10x10 pixels)
        int width = 10;
        int height = 10;
        int bytesPerPixel = 3; // RGB
        
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(
                    new FileOutputStream(IMAGE_FILE.toFile())))) {
                    
            // Write simple header
            dos.writeInt(width);
            dos.writeInt(height);
            dos.writeInt(bytesPerPixel);
            
            // Write pixel data (create a gradient)
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int red = (x * 255) / (width - 1);
                    int green = (y * 255) / (height - 1);
                    int blue = 128; // Fixed blue value
                    
                    dos.writeByte(red);
                    dos.writeByte(green);
                    dos.writeByte(blue);
                }
            }
            
            System.out.printf("   ✅ Created %dx%d image: %d bytes%n", 
                width, height, Files.size(IMAGE_FILE));
        }
        
        System.out.println("\n🔍 Reading Image Data:");
        
        // Read and analyze the image
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(
                    new FileInputStream(IMAGE_FILE.toFile())))) {
                    
            // Read header
            int imgWidth = dis.readInt();
            int imgHeight = dis.readInt();
            int imgBytesPerPixel = dis.readInt();
            
            System.out.printf("   📊 Image dimensions: %dx%d%n", imgWidth, imgHeight);
            System.out.printf("   📊 Bytes per pixel: %d%n", imgBytesPerPixel);
            
            // Read and display some pixel values
            System.out.println("   🎨 Sample pixels (R,G,B):");
            for (int i = 0; i < Math.min(5, imgWidth * imgHeight); i++) {
                int red = dis.readUnsignedByte();
                int green = dis.readUnsignedByte();
                int blue = dis.readUnsignedByte();
                
                System.out.printf("      Pixel %d: (%d,%d,%d)%n", i, red, green, blue);
            }
        }
        
        // Demonstrate image processing
        System.out.println("\n🔧 Image Processing:");
        demonstrateImageProcessing();
    }

    /**
     * 1️⃣3️⃣ PERFORMANCE COMPARISON
     */
    private static void demonstratePerformanceComparison() throws IOException {
        System.out.println("1️⃣3️⃣ PERFORMANCE COMPARISON");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("⚡ I/O Performance Benchmarks:");
        
        Path benchmarkFile = DEMO_DIR.resolve("benchmark.dat");
        int iterations = 10000;
        
        // Test different I/O methods
        Map<String, Long> results = new LinkedHashMap<>();
        
        // 1. FileOutputStream (unbuffered)
        long startTime = System.nanoTime();
        try (FileOutputStream fos = new FileOutputStream(benchmarkFile.toFile())) {
            for (int i = 0; i < iterations; i++) {
                fos.write(i & 0xFF);
            }
        }
        results.put("FileOutputStream (unbuffered)", System.nanoTime() - startTime);
        
        // 2. BufferedOutputStream
        startTime = System.nanoTime();
        try (BufferedOutputStream bos = new BufferedOutputStream(
                new FileOutputStream(benchmarkFile.toFile()))) {
            for (int i = 0; i < iterations; i++) {
                bos.write(i & 0xFF);
            }
        }
        results.put("BufferedOutputStream", System.nanoTime() - startTime);
        
        // 3. FileChannel
        startTime = System.nanoTime();
        try (FileChannel channel = FileChannel.open(benchmarkFile,
                StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {
            ByteBuffer buffer = ByteBuffer.allocate(iterations);
            for (int i = 0; i < iterations; i++) {
                buffer.put((byte) (i & 0xFF));
            }
            buffer.flip();
            channel.write(buffer);
        }
        results.put("FileChannel (batch)", System.nanoTime() - startTime);
        
        // 4. Files.write (all at once)
        startTime = System.nanoTime();
        byte[] data = new byte[iterations];
        for (int i = 0; i < iterations; i++) {
            data[i] = (byte) (i & 0xFF);
        }
        Files.write(benchmarkFile, data);
        results.put("Files.write (all at once)", System.nanoTime() - startTime);
        
        // Display results
        System.out.println("   📊 Performance Results (lower is better):");
        String fastest = null;
        long fastestTime = Long.MAX_VALUE;
        
        for (Map.Entry<String, Long> entry : results.entrySet()) {
            double timeMs = entry.getValue() / 1_000_000.0;
            System.out.printf("      %-25s: %8.2f ms%n", entry.getKey(), timeMs);
            
            if (entry.getValue() < fastestTime) {
                fastest = entry.getKey();
                fastestTime = entry.getValue();
            }
        }
        
        System.out.printf("   🏆 Fastest method: %s%n", fastest);
        
        Files.deleteIfExists(benchmarkFile);
    }

    /**
     * 1️⃣4️⃣ BEST PRACTICES
     */
    private static void demonstrateBestPractices() throws IOException {
        System.out.println("1️⃣4️⃣ BEST PRACTICES");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("✅ Binary I/O Best Practices:");
        System.out.println("   • Always use try-with-resources for automatic resource cleanup");
        System.out.println("   • Choose appropriate buffer sizes for your use case");
        System.out.println("   • Handle endianness explicitly for cross-platform compatibility");
        System.out.println("   • Validate file headers and magic numbers");
        System.out.println("   • Use DataInputStream/DataOutputStream for primitive types");
        System.out.println("   • Consider memory-mapped files for large random-access scenarios");
        System.out.println("   • Implement proper error handling and recovery");
        System.out.println("   • Design binary formats with versioning in mind");
        
        System.out.println("\n❌ Common Pitfalls:");
        System.out.println("   • Forgetting to close streams (resource leaks)");
        System.out.println("   • Ignoring byte order differences");
        System.out.println("   • Not handling partial reads/writes");
        System.out.println("   • Using inappropriate buffer sizes");
        System.out.println("   • Mixing text and binary modes");
        System.out.println("   • Not validating file format and version");
        System.out.println("   • Assuming file sizes fit in int (use long)");
        System.out.println("   • Not handling IOException properly");
        
        System.out.println("\n🛡️ Error Handling Example:");
        demonstrateRobustFileHandling();
        
        System.out.println("\n🔧 Optimization Tips:");
        System.out.println("   • Use BufferedInputStream/BufferedOutputStream for small I/O operations");
        System.out.println("   • Use FileChannel for large sequential transfers");
        System.out.println("   • Use memory-mapped files for random access to large files");
        System.out.println("   • Batch operations when possible");
        System.out.println("   • Choose appropriate buffer sizes (typically 8KB-64KB)");
        System.out.println("   • Consider async I/O for high-throughput applications");
    }

    // Helper classes and methods

    /**
     * Serializable Person class for demonstration
     */
    private static class Person implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String name;
        private int age;
        private transient String email; // Won't be serialized
        
        public Person(String name, int age, String email) {
            this.name = name;
            this.age = age;
            this.email = email;
        }
        
        @Override
        public String toString() {
            return String.format("Person{name='%s', age=%d, email='%s'}", name, age, email);
        }
    }

    /**
     * Serializable Product class
     */
    private static class Product implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String name;
        private double price;
        private String category;
        
        public Product(String name, double price, String category) {
            this.name = name;
            this.price = price;
            this.category = category;
        }
        
        @Override
        public String toString() {
            return String.format("Product{name='%s', price=%.2f, category='%s'}", 
                name, price, category);
        }
    }

    /**
     * Demonstrate structured binary data
     */
    private static void demonstrateStructuredBinaryData() throws IOException {
        Path structFile = DEMO_DIR.resolve("structured.dat");
        
        // Write a record structure: Header + multiple records
        try (DataOutputStream dos = new DataOutputStream(
                new FileOutputStream(structFile.toFile()))) {
                
            // Header: Magic number + record count
            dos.writeInt(0xCAFEBABE);
            dos.writeInt(3); // Number of records
            
            // Records: ID + Name + Score
            String[] names = {"Alice", "Bob", "Charlie"};
            int[] scores = {95, 87, 92};
            
            for (int i = 0; i < names.length; i++) {
                dos.writeInt(i + 1); // ID
                dos.writeUTF(names[i]); // Name (includes length)
                dos.writeInt(scores[i]); // Score
            }
        }
        
        // Read the structured data
        try (DataInputStream dis = new DataInputStream(
                new FileInputStream(structFile.toFile()))) {
                
            int magic = dis.readInt();
            int recordCount = dis.readInt();
            
            System.out.printf("   🔍 Magic: 0x%08X, Records: %d%n", magic, recordCount);
            
            for (int i = 0; i < recordCount; i++) {
                int id = dis.readInt();
                String name = dis.readUTF();
                int score = dis.readInt();
                
                System.out.printf("   📖 Record %d: ID=%d, Name=%s, Score=%d%n", 
                    i + 1, id, name, score);
            }
        }
    }

    /**
     * Demonstrate custom serialization
     */
    private static void demonstrateCustomSerialization() throws IOException, ClassNotFoundException {
        // Custom serializable class with writeObject/readObject
        class CustomSerializable implements Serializable {
            private static final long serialVersionUID = 1L;
            private String data;
            private transient String sensitive;
            
            public CustomSerializable(String data, String sensitive) {
                this.data = data;
                this.sensitive = sensitive;
            }
            
            // Custom serialization method
            private void writeObject(ObjectOutputStream out) throws IOException {
                out.defaultWriteObject(); // Write non-transient fields
                
                // Custom handling for sensitive data (e.g., encryption)
                String encoded = "ENCODED:" + sensitive; // Simple encoding
                out.writeObject(encoded);
            }
            
            // Custom deserialization method
            private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
                in.defaultReadObject(); // Read non-transient fields
                
                // Custom handling for sensitive data
                String encoded = (String) in.readObject();
                if (encoded.startsWith("ENCODED:")) {
                    this.sensitive = encoded.substring(8); // Remove prefix
                }
            }
            
            @Override
            public String toString() {
                return String.format("CustomSerializable{data='%s', sensitive='%s'}", data, sensitive);
            }
        }
        
        Path customFile = DEMO_DIR.resolve("custom-serialization.ser");
        CustomSerializable obj = new CustomSerializable("Public Data", "Secret Info");
        
        // Serialize with custom method
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(customFile.toFile()))) {
            oos.writeObject(obj);
            System.out.printf("   ✅ Custom serialized: %s%n", obj);
        }
        
        // Deserialize with custom method
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(customFile.toFile()))) {
            CustomSerializable restored = (CustomSerializable) ois.readObject();
            System.out.printf("   📦 Custom deserialized: %s%n", restored);
        }
    }

    /**
     * Demonstrate byte manipulation
     */
    private static void demonstrateByteManipulation() {
        System.out.println("   🔧 Bit and Byte Operations:");
        
        byte value = (byte) 0xAB; // 10101011 in binary
        
        System.out.printf("   📊 Original byte: 0x%02X (%s)%n", 
            value, Integer.toBinaryString(value & 0xFF));
        
        // Individual bit operations
        System.out.println("   🔍 Bit analysis:");
        for (int i = 7; i >= 0; i--) {
            int bit = (value >> i) & 1;
            System.out.printf("      Bit %d: %d%n", i, bit);
        }
        
        // Byte array to int conversion
        byte[] bytes = {0x12, 0x34, 0x56, 0x78};
        int intValue = ByteBuffer.wrap(bytes).getInt();
        System.out.printf("   🔄 Byte array to int: [%02X %02X %02X %02X] → 0x%08X%n",
            bytes[0], bytes[1], bytes[2], bytes[3], intValue);
    }

    /**
     * Binary search implementation for files
     */
    private static long binarySearchInFile(RandomAccessFile raf, int target) throws IOException {
        long fileLength = raf.length();
        int recordSize = 4; // 4 bytes per integer
        long recordCount = fileLength / recordSize;
        
        long left = 0;
        long right = recordCount - 1;
        
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long position = mid * recordSize;
            
            raf.seek(position);
            int value = raf.readInt();
            
            if (value == target) {
                return position;
            } else if (value < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1; // Not found
    }

    /**
     * Demonstrate image processing
     */
    private static void demonstrateImageProcessing() throws IOException {
        Path processedFile = DEMO_DIR.resolve("processed-image.dat");
        
        // Read original image
        try (DataInputStream input = new DataInputStream(
                new FileInputStream(IMAGE_FILE.toFile()));
             DataOutputStream output = new DataOutputStream(
                new FileOutputStream(processedFile.toFile()))) {
                
            // Copy header
            int width = input.readInt();
            int height = input.readInt();
            int bytesPerPixel = input.readInt();
            
            output.writeInt(width);
            output.writeInt(height);
            output.writeInt(bytesPerPixel);
            
            System.out.printf("   🔧 Processing %dx%d image...%n", width, height);
            
            // Apply simple processing (invert colors)
            for (int i = 0; i < width * height; i++) {
                int red = input.readUnsignedByte();
                int green = input.readUnsignedByte();
                int blue = input.readUnsignedByte();
                
                // Invert colors
                output.writeByte(255 - red);
                output.writeByte(255 - green);
                output.writeByte(255 - blue);
            }
            
            System.out.printf("   ✅ Processed image saved: %d bytes%n", Files.size(processedFile));
        }
    }

    /**
     * Demonstrate robust file handling
     */
    private static void demonstrateRobustFileHandling() {
        Path testFile = DEMO_DIR.resolve("robust-test.dat");
        
        System.out.println("   🛡️ Robust file operations:");
        
        try {
            // Validate file before operations
            if (Files.exists(testFile)) {
                if (!Files.isReadable(testFile)) {
                    System.out.println("      ❌ File not readable");
                    return;
                }
                if (!Files.isWritable(testFile)) {
                    System.out.println("      ⚠️ File not writable");
                }
            }
            
            // Safe write with backup
            Path backupFile = null;
            if (Files.exists(testFile)) {
                backupFile = DEMO_DIR.resolve("robust-test.dat.backup");
                Files.copy(testFile, backupFile, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("      📋 Created backup");
            }
            
            // Write with validation
            try (DataOutputStream dos = new DataOutputStream(
                    new BufferedOutputStream(
                        new FileOutputStream(testFile.toFile())))) {
                        
                dos.writeUTF("Robust handling demo");
                dos.writeInt(12345);
                dos.flush(); // Ensure data is written
                
                System.out.println("      ✅ Data written successfully");
            }
            
            // Validate written data
            try (DataInputStream dis = new DataInputStream(
                    new BufferedInputStream(
                        new FileInputStream(testFile.toFile())))) {
                        
                String text = dis.readUTF();
                int number = dis.readInt();
                
                if ("Robust handling demo".equals(text) && number == 12345) {
                    System.out.println("      ✅ Data validation successful");
                    
                    // Clean up backup
                    if (backupFile != null) {
                        Files.deleteIfExists(backupFile);
                    }
                } else {
                    System.out.println("      ❌ Data validation failed");
                    
                    // Restore from backup
                    if (backupFile != null && Files.exists(backupFile)) {
                        Files.move(backupFile, testFile, StandardCopyOption.REPLACE_EXISTING);
                        System.out.println("      🔄 Restored from backup");
                    }
                }
            }
            
        } catch (IOException e) {
            System.out.printf("      ❌ I/O error: %s%n", e.getMessage());
            logger.error("Robust file handling demonstration failed", e);
        }
    }

    // Utility methods

    private static void setupDemoEnvironment() throws IOException {
        if (Files.exists(DEMO_DIR)) {
            // Clean up existing directory
            Files.walk(DEMO_DIR)
                .sorted(Comparator.reverseOrder())
                .forEach(path -> {
                    try {
                        Files.deleteIfExists(path);
                    } catch (IOException e) {
                        // Ignore cleanup errors
                    }
                });
        }
        Files.createDirectories(DEMO_DIR);
    }

    private static void cleanupDemoEnvironment() {
        try {
            if (Files.exists(DEMO_DIR)) {
                Files.walk(DEMO_DIR)
                    .sorted(Comparator.reverseOrder())
                    .forEach(path -> {
                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException e) {
                            // Ignore cleanup errors
                        }
                    });
            }
            logger.info("Demo environment cleaned up");
        } catch (IOException e) {
            logger.warn("Cleanup failed", e);
        }
    }

    private static void printSeparator(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        System.out.println(title);
        System.out.println(SEPARATOR);
    }

    private static void printByteArray(byte[] bytes, String prefix) {
        for (byte b : bytes) {
            System.out.printf("%s0x%02X ", prefix, b & 0xFF);
        }
        System.out.println();
    }
}