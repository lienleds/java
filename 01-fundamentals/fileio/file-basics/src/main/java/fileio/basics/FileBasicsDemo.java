package fileio.basics;

import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.util.*;
import java.util.stream.Stream;
import java.time.*;
import java.time.format.DateTimeFormatter;

/**
 * 📄 COMPREHENSIVE File Basics Demonstration
 * 
 * This demo covers ALL fundamental file operations and file system concepts:
 * - File class fundamentals and file system navigation
 * - Creating, deleting, and checking file existence  
 * - File properties: size, timestamps, attributes
 * - Directory creation, listing, and traversal
 * - Path resolution and canonical paths
 * - Cross-platform file handling
 * - File system information and disk space
 * - File permissions and access control
 * - Symbolic links and hard links
 * - File comparison and metadata analysis
 * 
 * Learning Objectives:
 * ✅ Master File class and file system concepts
 * ✅ Understand path handling and resolution
 * ✅ Learn file properties and metadata management
 * ✅ Practice directory operations and navigation
 * ✅ Handle cross-platform compatibility issues
 * ✅ Work with file permissions and attributes
 * ✅ Explore file system monitoring and links
 */
public class FileBasicsDemo {
    
    private static final String DEMO_DIR = "file-basics-demo";
    private static final String TEST_FILE = "test-file.txt";
    private static final String TEST_DIR = "test-directory";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public static void main(String[] args) {
        System.out.println("🚀 Java File I/O: File Basics Comprehensive Demo");
        System.out.println("=" .repeat(60));
        
        FileBasicsDemo demo = new FileBasicsDemo();
        
        try {
            // Setup demo environment
            demo.setupDemoEnvironment();
            
            // Core demonstrations
            demo.demonstrateFileClassBasics();
            demo.demonstrateFileCreationAndDeletion();
            demo.demonstrateFileProperties();
            demo.demonstrateDirectoryOperations();
            demo.demonstratePathHandling();
            demo.demonstrateFileSystemInformation();
            demo.demonstrateFilePermissions();
            demo.demonstrateFileAttributes();
            demo.demonstrateFileComparison();
            demo.demonstrateFileSystemNavigation();
            demo.demonstrateAdvancedFileOperations();
            demo.demonstrateFileSystemWatching();
            demo.demonstrateCrossPlatformHandling();
            demo.demonstrateFileMetadataAnalysis();
            demo.demonstrateProductionFileOperations();
            
        } catch (Exception e) {
            System.err.println("❌ Demo execution failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cleanup
            demo.cleanup();
        }
        
        System.out.println("\n🎉 File Basics Demo completed successfully!");
        System.out.println("📚 Next: Explore text-processing for character encoding and text file handling");
    }
    
    /**
     * 1️⃣ FILE CLASS FUNDAMENTALS
     * Core File class concepts and basic usage patterns
     */
    private void demonstrateFileClassBasics() {
        System.out.println("\n1️⃣ FILE CLASS FUNDAMENTALS");
        System.out.println("-".repeat(40));
        
        try {
            // File object creation (doesn't create actual file)
            File file1 = new File(TEST_FILE);
            File file2 = new File(DEMO_DIR, TEST_FILE);
            File file3 = new File(DEMO_DIR + File.separator + TEST_FILE);
            
            System.out.println("📁 File Object Creation:");
            System.out.println("   Simple: " + file1.getPath());
            System.out.println("   With parent: " + file2.getPath());
            System.out.println("   With separator: " + file3.getPath());
            
            // File existence and type checking
            System.out.println("\n🔍 File Existence and Type Checking:");
            checkFileStatus(file1, "Simple file");
            
            // Create demo file for further testing
            file2.getParentFile().mkdirs();
            file2.createNewFile();
            checkFileStatus(file2, "Created file");
            
            // Path information
            System.out.println("\n📍 Path Information:");
            System.out.println("   Name: " + file2.getName());
            System.out.println("   Parent: " + file2.getParent());
            System.out.println("   Absolute path: " + file2.getAbsolutePath());
            System.out.println("   Canonical path: " + file2.getCanonicalPath());
            
            // Platform-specific separators
            System.out.println("\n🖥️ Platform Information:");
            System.out.println("   File separator: '" + File.separator + "'");
            System.out.println("   Path separator: '" + File.pathSeparator + "'");
            System.out.println("   Line separator: '" + System.lineSeparator().replace("\n", "\\n").replace("\r", "\\r") + "'");
            
        } catch (IOException e) {
            System.err.println("❌ File class basics demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 2️⃣ FILE CREATION AND DELETION
     * Comprehensive file and directory creation/deletion operations
     */
    private void demonstrateFileCreationAndDeletion() {
        System.out.println("\n2️⃣ FILE CREATION AND DELETION");
        System.out.println("-".repeat(40));
        
        try {
            // File creation methods
            System.out.println("📝 File Creation Methods:");
            
            File newFile = new File(DEMO_DIR, "created-file.txt");
            boolean created = newFile.createNewFile();
            System.out.println("   createNewFile(): " + created + " -> " + newFile.getName());
            
            // Directory creation
            File newDir = new File(DEMO_DIR, "nested/deep/directory");
            boolean dirCreated = newDir.mkdirs();
            System.out.println("   mkdirs(): " + dirCreated + " -> " + newDir.getPath());
            
            File singleDir = new File(DEMO_DIR, "single-dir");
            boolean singleDirCreated = singleDir.mkdir();
            System.out.println("   mkdir(): " + singleDirCreated + " -> " + singleDir.getName());
            
            // Temporary file creation
            File tempFile = File.createTempFile("demo-", ".tmp");
            System.out.println("   createTempFile(): " + tempFile.getName() + " in " + tempFile.getParent());
            
            // File deletion
            System.out.println("\n🗑️ File Deletion:");
            System.out.println("   Deleting temp file: " + tempFile.delete());
            System.out.println("   Deleting created file: " + newFile.delete());
            
            // Directory deletion (must be empty)
            System.out.println("   Deleting single directory: " + singleDir.delete());
            
            // Recursive directory deletion
            deleteDirectoryRecursively(newDir.getParentFile().getParentFile());
            System.out.println("   Deleted nested directories recursively");
            
            // Delete on exit
            File deleteOnExit = new File(DEMO_DIR, "delete-on-exit.tmp");
            deleteOnExit.createNewFile();
            deleteOnExit.deleteOnExit();
            System.out.println("   Marked for deletion on exit: " + deleteOnExit.getName());
            
        } catch (IOException e) {
            System.err.println("❌ File creation/deletion demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 3️⃣ FILE PROPERTIES AND METADATA
     * Comprehensive exploration of file properties and metadata
     */
    private void demonstrateFileProperties() {
        System.out.println("\n3️⃣ FILE PROPERTIES AND METADATA");
        System.out.println("-".repeat(40));
        
        try {
            // Create test file with content
            File testFile = new File(DEMO_DIR, "properties-test.txt");
            try (FileWriter writer = new FileWriter(testFile)) {
                writer.write("This is a test file for demonstrating file properties.\n");
                writer.write("It contains multiple lines of text.\n");
                writer.write("File size and timestamps will be analyzed.\n");
            }
            
            System.out.println("📊 File Properties Analysis:");
            System.out.println("   File: " + testFile.getName());
            System.out.println("   Size: " + testFile.length() + " bytes");
            System.out.println("   Can read: " + testFile.canRead());
            System.out.println("   Can write: " + testFile.canWrite());
            System.out.println("   Can execute: " + testFile.canExecute());
            System.out.println("   Is hidden: " + testFile.isHidden());
            
            // Timestamps
            long lastModified = testFile.lastModified();
            System.out.println("\n🕐 Timestamp Information:");
            System.out.println("   Last modified: " + formatTimestamp(lastModified));
            System.out.println("   Last modified (raw): " + lastModified);
            
            // Modify timestamp
            long newTimestamp = System.currentTimeMillis() - 86400000; // 24 hours ago
            testFile.setLastModified(newTimestamp);
            System.out.println("   Modified timestamp to: " + formatTimestamp(newTimestamp));
            System.out.println("   Actual timestamp: " + formatTimestamp(testFile.lastModified()));
            
            // File permissions modification
            System.out.println("\n🔐 Permission Modifications:");
            System.out.println("   Original - Read: " + testFile.canRead() + ", Write: " + testFile.canWrite() + ", Execute: " + testFile.canExecute());
            
            testFile.setReadOnly();
            System.out.println("   After setReadOnly - Read: " + testFile.canRead() + ", Write: " + testFile.canWrite());
            
            testFile.setWritable(true);
            System.out.println("   After setWritable(true) - Write: " + testFile.canWrite());
            
            testFile.setExecutable(true);
            System.out.println("   After setExecutable(true) - Execute: " + testFile.canExecute());
            
        } catch (IOException e) {
            System.err.println("❌ File properties demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 4️⃣ DIRECTORY OPERATIONS
     * Comprehensive directory manipulation and traversal
     */
    private void demonstrateDirectoryOperations() {
        System.out.println("\n4️⃣ DIRECTORY OPERATIONS");
        System.out.println("-".repeat(40));
        
        try {
            // Create directory structure
            File baseDir = new File(DEMO_DIR, "directory-demo");
            baseDir.mkdirs();
            
            // Create test files and subdirectories
            createDirectoryStructure(baseDir);
            
            System.out.println("📁 Directory Listing:");
            listDirectoryContents(baseDir, 0);
            
            // Directory traversal
            System.out.println("\n🚶 Directory Traversal:");
            traverseDirectory(baseDir, 0);
            
            // File filtering
            System.out.println("\n🔍 File Filtering:");
            demonstrateFileFiltering(baseDir);
            
            // Directory space usage
            System.out.println("\n💾 Directory Space Analysis:");
            long totalSize = calculateDirectorySize(baseDir);
            System.out.println("   Total size: " + formatFileSize(totalSize));
            
            int fileCount = countFilesRecursively(baseDir);
            System.out.println("   Total files: " + fileCount);
            
        } catch (Exception e) {
            System.err.println("❌ Directory operations demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 5️⃣ PATH HANDLING AND RESOLUTION
     * Modern path handling with Path interface and legacy File class
     */
    private void demonstratePathHandling() {
        System.out.println("\n5️⃣ PATH HANDLING AND RESOLUTION");
        System.out.println("-".repeat(40));
        
        try {
            // Legacy File path handling
            System.out.println("📁 Legacy File Path Handling:");
            File file = new File(DEMO_DIR, "path-demo.txt");
            file.createNewFile();
            
            System.out.println("   Path: " + file.getPath());
            System.out.println("   Absolute path: " + file.getAbsolutePath());
            System.out.println("   Canonical path: " + file.getCanonicalPath());
            System.out.println("   Parent: " + file.getParent());
            System.out.println("   Name: " + file.getName());
            
            // Modern Path interface
            System.out.println("\n🛤️ Modern Path Interface:");
            Path path = file.toPath();
            System.out.println("   Path: " + path);
            System.out.println("   Absolute path: " + path.toAbsolutePath());
            System.out.println("   Real path: " + path.toRealPath());
            System.out.println("   Parent: " + path.getParent());
            System.out.println("   File name: " + path.getFileName());
            System.out.println("   Root: " + path.getRoot());
            
            // Path resolution and relatives
            System.out.println("\n🔗 Path Resolution:");
            Path basePath = Paths.get(DEMO_DIR);
            Path relativePath = Paths.get("subdir", "file.txt");
            Path resolvedPath = basePath.resolve(relativePath);
            System.out.println("   Base: " + basePath);
            System.out.println("   Relative: " + relativePath);
            System.out.println("   Resolved: " + resolvedPath);
            
            // Normalize paths
            Path unnormalizedPath = Paths.get(DEMO_DIR + "/./subdir/../file.txt");
            Path normalizedPath = unnormalizedPath.normalize();
            System.out.println("   Unnormalized: " + unnormalizedPath);
            System.out.println("   Normalized: " + normalizedPath);
            
            // Path comparison
            System.out.println("\n⚖️ Path Comparison:");
            Path path1 = Paths.get("file.txt");
            Path path2 = Paths.get("./file.txt");
            System.out.println("   Path1: " + path1);
            System.out.println("   Path2: " + path2);
            System.out.println("   Equals: " + path1.equals(path2));
            System.out.println("   Normalized equals: " + path1.normalize().equals(path2.normalize()));
            
        } catch (IOException e) {
            System.err.println("❌ Path handling demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 6️⃣ FILE SYSTEM INFORMATION
     * Comprehensive file system analysis and disk space information
     */
    private void demonstrateFileSystemInformation() {
        System.out.println("\n6️⃣ FILE SYSTEM INFORMATION");
        System.out.println("-".repeat(40));
        
        try {
            // File system roots
            System.out.println("🖥️ File System Roots:");
            File[] roots = File.listRoots();
            for (File root : roots) {
                System.out.println("   Root: " + root);
                System.out.println("     Total space: " + formatFileSize(root.getTotalSpace()));
                System.out.println("     Free space: " + formatFileSize(root.getFreeSpace()));
                System.out.println("     Usable space: " + formatFileSize(root.getUsableSpace()));
                System.out.println("     Used space: " + formatFileSize(root.getTotalSpace() - root.getFreeSpace()));
                
                double usagePercent = (double)(root.getTotalSpace() - root.getFreeSpace()) / root.getTotalSpace() * 100;
                System.out.println("     Usage: " + String.format("%.1f%%", usagePercent));
            }
            
            // Current working directory
            System.out.println("\n📍 Current Directory Information:");
            String currentDir = System.getProperty("user.dir");
            File currentDirFile = new File(currentDir);
            System.out.println("   Working directory: " + currentDir);
            System.out.println("   Is directory: " + currentDirFile.isDirectory());
            System.out.println("   Can read: " + currentDirFile.canRead());
            System.out.println("   Can write: " + currentDirFile.canWrite());
            
            // File system properties
            System.out.println("\n⚙️ File System Properties:");
            System.out.println("   OS: " + System.getProperty("os.name"));
            System.out.println("   File separator: '" + File.separator + "'");
            System.out.println("   Path separator: '" + File.pathSeparator + "'");
            System.out.println("   Case sensitive: " + isFileSystemCaseSensitive());
            
        } catch (Exception e) {
            System.err.println("❌ File system information demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 7️⃣ FILE PERMISSIONS AND ACCESS CONTROL
     * Advanced file permissions and access control demonstrations
     */
    private void demonstrateFilePermissions() {
        System.out.println("\n7️⃣ FILE PERMISSIONS AND ACCESS CONTROL");
        System.out.println("-".repeat(40));
        
        try {
            // Create test file for permissions demo
            File permFile = new File(DEMO_DIR, "permissions-test.txt");
            permFile.createNewFile();
            
            System.out.println("🔐 Basic Permission Operations:");
            System.out.println("   File: " + permFile.getName());
            System.out.println("   Initial - Read: " + permFile.canRead() + 
                             ", Write: " + permFile.canWrite() + 
                             ", Execute: " + permFile.canExecute());
            
            // Modify permissions
            System.out.println("\n🔧 Permission Modifications:");
            
            // Set read-only
            permFile.setReadOnly();
            System.out.println("   After setReadOnly() - Write: " + permFile.canWrite());
            
            // Restore write permission
            permFile.setWritable(true);
            System.out.println("   After setWritable(true) - Write: " + permFile.canWrite());
            
            // Set executable
            permFile.setExecutable(true);
            System.out.println("   After setExecutable(true) - Execute: " + permFile.canExecute());
            
            // Owner-only permissions
            permFile.setReadable(true, true); // owner only
            permFile.setWritable(true, true); // owner only
            permFile.setExecutable(false, false); // remove from all
            
            System.out.println("   After owner-only settings - Read: " + permFile.canRead() + 
                             ", Write: " + permFile.canWrite() + 
                             ", Execute: " + permFile.canExecute());
            
            // POSIX permissions (if supported)
            if (permFile.toPath().getFileSystem().supportedFileAttributeViews().contains("posix")) {
                demonstratePosixPermissions(permFile.toPath());
            } else {
                System.out.println("   POSIX permissions not supported on this file system");
            }
            
        } catch (Exception e) {
            System.err.println("❌ File permissions demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 8️⃣ FILE ATTRIBUTES AND METADATA
     * Advanced file attributes and metadata exploration
     */
    private void demonstrateFileAttributes() {
        System.out.println("\n8️⃣ FILE ATTRIBUTES AND METADATA");
        System.out.println("-".repeat(40));
        
        try {
            File attrFile = new File(DEMO_DIR, "attributes-test.txt");
            try (FileWriter writer = new FileWriter(attrFile)) {
                writer.write("File for attributes demonstration\n");
                writer.write("Created at: " + Instant.now() + "\n");
            }
            
            Path path = attrFile.toPath();
            
            // Basic attributes
            System.out.println("📊 Basic File Attributes:");
            BasicFileAttributes attrs = Files.readAttributes(path, BasicFileAttributes.class);
            System.out.println("   Size: " + formatFileSize(attrs.size()));
            System.out.println("   Creation time: " + formatTimestamp(attrs.creationTime().toMillis()));
            System.out.println("   Last modified: " + formatTimestamp(attrs.lastModifiedTime().toMillis()));
            System.out.println("   Last accessed: " + formatTimestamp(attrs.lastAccessTime().toMillis()));
            System.out.println("   Is directory: " + attrs.isDirectory());
            System.out.println("   Is regular file: " + attrs.isRegularFile());
            System.out.println("   Is symbolic link: " + attrs.isSymbolicLink());
            
            // File owner (if supported)
            try {
                UserPrincipal owner = Files.getOwner(path);
                System.out.println("   Owner: " + owner.getName());
            } catch (UnsupportedOperationException e) {
                System.out.println("   Owner information not supported");
            }
            
            // DOS attributes (Windows)
            if (path.getFileSystem().supportedFileAttributeViews().contains("dos")) {
                demonstrateDosAttributes(path);
            }
            
            // File store information
            System.out.println("\n💽 File Store Information:");
            FileStore store = Files.getFileStore(path);
            System.out.println("   Store name: " + store.name());
            System.out.println("   Store type: " + store.type());
            System.out.println("   Total space: " + formatFileSize(store.getTotalSpace()));
            System.out.println("   Usable space: " + formatFileSize(store.getUsableSpace()));
            System.out.println("   Unallocated space: " + formatFileSize(store.getUnallocatedSpace()));
            
        } catch (IOException e) {
            System.err.println("❌ File attributes demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 9️⃣ FILE COMPARISON AND ANALYSIS
     * Advanced file comparison and content analysis
     */
    private void demonstrateFileComparison() {
        System.out.println("\n9️⃣ FILE COMPARISON AND ANALYSIS");
        System.out.println("-".repeat(40));
        
        try {
            // Create test files for comparison
            File file1 = new File(DEMO_DIR, "compare1.txt");
            File file2 = new File(DEMO_DIR, "compare2.txt");
            File file3 = new File(DEMO_DIR, "compare3.txt");
            
            String content1 = "This is the first file content.\nIt has multiple lines.\n";
            String content2 = "This is different content.\nIt also has multiple lines.\n";
            String content3 = "This is the first file content.\nIt has multiple lines.\n"; // Same as file1
            
            writeStringToFile(file1, content1);
            writeStringToFile(file2, content2);
            writeStringToFile(file3, content3);
            
            System.out.println("📋 File Comparison Analysis:");
            
            // Size comparison
            System.out.println("   File sizes:");
            System.out.println("     " + file1.getName() + ": " + file1.length() + " bytes");
            System.out.println("     " + file2.getName() + ": " + file2.length() + " bytes");
            System.out.println("     " + file3.getName() + ": " + file3.length() + " bytes");
            
            // Timestamp comparison
            System.out.println("   Last modified:");
            System.out.println("     " + file1.getName() + ": " + formatTimestamp(file1.lastModified()));
            System.out.println("     " + file2.getName() + ": " + formatTimestamp(file2.lastModified()));
            System.out.println("     " + file3.getName() + ": " + formatTimestamp(file3.lastModified()));
            
            // Content comparison using NIO.2
            System.out.println("\n🔍 Content Comparison (NIO.2):");
            try {
                boolean files1And2Same = Files.isSameFile(file1.toPath(), file2.toPath());
                boolean files1And3Same = Files.isSameFile(file1.toPath(), file3.toPath());
                System.out.println("   Files 1 and 2 same file: " + files1And2Same);
                System.out.println("   Files 1 and 3 same file: " + files1And3Same);
                
                // Byte-level comparison
                byte[] bytes1 = Files.readAllBytes(file1.toPath());
                byte[] bytes2 = Files.readAllBytes(file2.toPath());
                byte[] bytes3 = Files.readAllBytes(file3.toPath());
                
                System.out.println("   Content comparison:");
                System.out.println("     Files 1 and 2 identical: " + Arrays.equals(bytes1, bytes2));
                System.out.println("     Files 1 and 3 identical: " + Arrays.equals(bytes1, bytes3));
                
            } catch (IOException e) {
                System.err.println("   Content comparison failed: " + e.getMessage());
            }
            
            // File modification detection
            System.out.println("\n⏰ File Modification Detection:");
            long originalModTime = file1.lastModified();
            
            // Modify file
            Thread.sleep(1000); // Ensure different timestamp
            writeStringToFile(file1, content1 + "Modified content\n");
            
            long newModTime = file1.lastModified();
            System.out.println("   Original mod time: " + formatTimestamp(originalModTime));
            System.out.println("   New mod time: " + formatTimestamp(newModTime));
            System.out.println("   File was modified: " + (newModTime > originalModTime));
            
        } catch (Exception e) {
            System.err.println("❌ File comparison demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 🔟 FILE SYSTEM NAVIGATION
     * Advanced file system navigation and path traversal
     */
    private void demonstrateFileSystemNavigation() {
        System.out.println("\n🔟 FILE SYSTEM NAVIGATION");
        System.out.println("-".repeat(40));
        
        try {
            System.out.println("🧭 File System Navigation:");
            
            // Current directory navigation
            File currentDir = new File(".");
            System.out.println("   Current directory: " + currentDir.getCanonicalPath());
            
            // Parent directory navigation
            File parent = currentDir.getParentFile();
            if (parent != null) {
                System.out.println("   Parent directory: " + parent.getCanonicalPath());
            }
            
            // Relative path navigation
            File demoDir = new File(DEMO_DIR);
            System.out.println("   Demo directory: " + demoDir.getAbsolutePath());
            
            // Find files by pattern
            System.out.println("\n🔍 File Pattern Matching:");
            File[] txtFiles = demoDir.listFiles((dir, name) -> name.endsWith(".txt"));
            if (txtFiles != null) {
                System.out.println("   Text files in demo directory:");
                for (File txtFile : txtFiles) {
                    System.out.println("     - " + txtFile.getName());
                }
            }
            
            // Directory tree traversal with depth limit
            System.out.println("\n🌳 Directory Tree (depth limited):");
            traverseDirectoryWithDepth(demoDir, 0, 3);
            
            // Find largest and smallest files
            System.out.println("\n📊 File Size Analysis:");
            findLargestAndSmallestFiles(demoDir);
            
        } catch (IOException e) {
            System.err.println("❌ File system navigation demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 1️⃣1️⃣ ADVANCED FILE OPERATIONS
     * Advanced file operations including links and file watching
     */
    private void demonstrateAdvancedFileOperations() {
        System.out.println("\n1️⃣1️⃣ ADVANCED FILE OPERATIONS");
        System.out.println("-".repeat(40));
        
        try {
            // File copying
            System.out.println("📄 File Operations:");
            File sourceFile = new File(DEMO_DIR, "source.txt");
            File targetFile = new File(DEMO_DIR, "target-copy.txt");
            
            writeStringToFile(sourceFile, "This is the source file content for copying demonstration.\n");
            
            // Copy using traditional streams
            copyFile(sourceFile, targetFile);
            System.out.println("   Copied " + sourceFile.getName() + " to " + targetFile.getName());
            System.out.println("   Source size: " + sourceFile.length() + " bytes");
            System.out.println("   Target size: " + targetFile.length() + " bytes");
            
            // File moving/renaming
            File renamedFile = new File(DEMO_DIR, "renamed-file.txt");
            boolean renamed = targetFile.renameTo(renamedFile);
            System.out.println("   Renamed " + targetFile.getName() + " to " + renamedFile.getName() + ": " + renamed);
            
            // Temporary directory creation
            File tempDir = createTempDirectory("demo-temp-");
            System.out.println("   Created temp directory: " + tempDir.getAbsolutePath());
            
            // Symbolic links (if supported)
            if (Files.getFileStore(Paths.get(".")).supportsFileAttributeView(PosixFileAttributeView.class)) {
                demonstrateSymbolicLinks();
            } else {
                System.out.println("   Symbolic links not supported on this file system");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Advanced file operations demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 1️⃣2️⃣ FILE SYSTEM WATCHING
     * File system monitoring and change detection
     */
    private void demonstrateFileSystemWatching() {
        System.out.println("\n1️⃣2️⃣ FILE SYSTEM WATCHING");
        System.out.println("-".repeat(40));
        
        try {
            File watchDir = new File(DEMO_DIR, "watch-demo");
            watchDir.mkdirs();
            
            System.out.println("👀 File System Monitoring Setup:");
            System.out.println("   Monitoring directory: " + watchDir.getAbsolutePath());
            
            // Simple file monitoring simulation
            System.out.println("   Creating files to demonstrate monitoring...");
            
            File monitorFile1 = new File(watchDir, "monitor1.txt");
            File monitorFile2 = new File(watchDir, "monitor2.txt");
            
            long startTime = System.currentTimeMillis();
            
            // Create files
            writeStringToFile(monitorFile1, "First monitored file\n");
            System.out.println("   Created: " + monitorFile1.getName());
            
            Thread.sleep(100);
            
            writeStringToFile(monitorFile2, "Second monitored file\n");
            System.out.println("   Created: " + monitorFile2.getName());
            
            // Modify files
            Thread.sleep(100);
            writeStringToFile(monitorFile1, "First monitored file - MODIFIED\n");
            System.out.println("   Modified: " + monitorFile1.getName());
            
            // Delete files
            Thread.sleep(100);
            boolean deleted1 = monitorFile1.delete();
            System.out.println("   Deleted: " + monitorFile1.getName() + " (" + deleted1 + ")");
            
            long endTime = System.currentTimeMillis();
            System.out.println("   Monitoring simulation completed in " + (endTime - startTime) + "ms");
            
            // Directory change detection
            System.out.println("\n📊 Directory Change Detection:");
            long dirModTime = watchDir.lastModified();
            System.out.println("   Directory last modified: " + formatTimestamp(dirModTime));
            
            // List remaining files
            File[] remainingFiles = watchDir.listFiles();
            System.out.println("   Remaining files: " + (remainingFiles != null ? remainingFiles.length : 0));
            
        } catch (Exception e) {
            System.err.println("❌ File system watching demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 1️⃣3️⃣ CROSS-PLATFORM HANDLING
     * Cross-platform file handling and compatibility
     */
    private void demonstrateCrossPlatformHandling() {
        System.out.println("\n1️⃣3️⃣ CROSS-PLATFORM HANDLING");
        System.out.println("-".repeat(40));
        
        try {
            System.out.println("🌐 Cross-Platform Compatibility:");
            
            // Platform detection
            String os = System.getProperty("os.name").toLowerCase();
            System.out.println("   Operating System: " + System.getProperty("os.name"));
            System.out.println("   Architecture: " + System.getProperty("os.arch"));
            System.out.println("   Version: " + System.getProperty("os.version"));
            
            // Path separator handling
            System.out.println("\n📁 Path Separators:");
            System.out.println("   File separator: '" + File.separator + "'");
            System.out.println("   Path separator: '" + File.pathSeparator + "'");
            
            boolean isWindows = os.contains("win");
            boolean isMac = os.contains("mac");
            boolean isUnix = os.contains("nix") || os.contains("nux") || os.contains("aix");
            
            System.out.println("   Platform type: " + 
                             (isWindows ? "Windows" : isMac ? "macOS" : isUnix ? "Unix/Linux" : "Unknown"));
            
            // Safe path construction
            System.out.println("\n🛡️ Safe Path Construction:");
            File crossPlatformFile = new File(DEMO_DIR, "cross" + File.separator + "platform" + File.separator + "test.txt");
            crossPlatformFile.getParentFile().mkdirs();
            crossPlatformFile.createNewFile();
            
            System.out.println("   Cross-platform path: " + crossPlatformFile.getPath());
            System.out.println("   Absolute path: " + crossPlatformFile.getAbsolutePath());
            System.out.println("   Canonical path: " + crossPlatformFile.getCanonicalPath());
            
            // Line separator handling
            System.out.println("\n↩️ Line Separator Handling:");
            String lineSep = System.lineSeparator();
            String displayLineSep = lineSep.replace("\r", "\\r").replace("\n", "\\n");
            System.out.println("   System line separator: '" + displayLineSep + "'");
            System.out.println("   Length: " + lineSep.length() + " characters");
            
            // File name restrictions
            System.out.println("\n🚫 File Name Restrictions:");
            demonstrateFileNameRestrictions();
            
        } catch (Exception e) {
            System.err.println("❌ Cross-platform handling demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 1️⃣4️⃣ FILE METADATA ANALYSIS
     * Comprehensive file metadata analysis and reporting
     */
    private void demonstrateFileMetadataAnalysis() {
        System.out.println("\n1️⃣4️⃣ FILE METADATA ANALYSIS");
        System.out.println("-".repeat(40));
        
        try {
            System.out.println("📊 Complete Metadata Analysis:");
            
            File analysisDir = new File(DEMO_DIR);
            
            // Collect all files recursively
            List<File> allFiles = new ArrayList<>();
            collectFilesRecursively(analysisDir, allFiles);
            
            System.out.println("   Total files analyzed: " + allFiles.size());
            
            // File type analysis
            Map<String, Integer> extensionCount = new HashMap<>();
            long totalSize = 0;
            long oldestTime = Long.MAX_VALUE;
            long newestTime = Long.MIN_VALUE;
            File oldestFile = null;
            File newestFile = null;
            
            for (File file : allFiles) {
                if (file.isFile()) {
                    // Extension analysis
                    String extension = getFileExtension(file.getName());
                    extensionCount.merge(extension, 1, Integer::sum);
                    
                    // Size analysis
                    totalSize += file.length();
                    
                    // Time analysis
                    long modTime = file.lastModified();
                    if (modTime < oldestTime) {
                        oldestTime = modTime;
                        oldestFile = file;
                    }
                    if (modTime > newestTime) {
                        newestTime = modTime;
                        newestFile = file;
                    }
                }
            }
            
            // Report results
            System.out.println("\n📈 Analysis Results:");
            System.out.println("   Total size: " + formatFileSize(totalSize));
            System.out.println("   Average size: " + formatFileSize(allFiles.isEmpty() ? 0 : totalSize / allFiles.size()));
            
            if (oldestFile != null) {
                System.out.println("   Oldest file: " + oldestFile.getName() + " (" + formatTimestamp(oldestTime) + ")");
            }
            if (newestFile != null) {
                System.out.println("   Newest file: " + newestFile.getName() + " (" + formatTimestamp(newestTime) + ")");
            }
            
            System.out.println("\n📁 File Type Distribution:");
            extensionCount.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(entry -> 
                    System.out.println("   ." + entry.getKey() + ": " + entry.getValue() + " files")
                );
            
        } catch (Exception e) {
            System.err.println("❌ File metadata analysis demo failed: " + e.getMessage());
        }
    }
    
    /**
     * 1️⃣5️⃣ PRODUCTION FILE OPERATIONS
     * Production-ready file operation patterns and best practices
     */
    private void demonstrateProductionFileOperations() {
        System.out.println("\n1️⃣5️⃣ PRODUCTION FILE OPERATIONS");
        System.out.println("-".repeat(40));
        
        try {
            System.out.println("🏢 Production File Operation Patterns:");
            
            // Safe file writing with atomic operations
            File productionFile = new File(DEMO_DIR, "production-data.txt");
            safeWriteFile(productionFile, "Critical production data\nRequires atomic write operation\n");
            System.out.println("   Atomic file write completed: " + productionFile.getName());
            
            // File locking simulation
            System.out.println("\n🔒 File Access Control:");
            demonstrateFileLockingPattern(productionFile);
            
            // Backup and recovery patterns
            System.out.println("\n💾 Backup Operations:");
            File backupFile = createBackup(productionFile);
            System.out.println("   Created backup: " + backupFile.getName());
            
            // Validation and integrity checking
            System.out.println("\n✅ File Integrity:");
            boolean integrityCheck = validateFileIntegrity(productionFile);
            System.out.println("   File integrity check: " + (integrityCheck ? "PASSED" : "FAILED"));
            
            // Cleanup and maintenance
            System.out.println("\n🧹 Maintenance Operations:");
            performMaintenanceOperations();
            
        } catch (Exception e) {
            System.err.println("❌ Production file operations demo failed: " + e.getMessage());
        }
    }
    
    // ===========================================
    // HELPER METHODS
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
    
    private void checkFileStatus(File file, String description) {
        System.out.println("   " + description + ":");
        System.out.println("     Exists: " + file.exists());
        System.out.println("     Is file: " + file.isFile());
        System.out.println("     Is directory: " + file.isDirectory());
        System.out.println("     Is absolute: " + file.isAbsolute());
    }
    
    private String formatTimestamp(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault())
                .format(DATE_FORMAT);
    }
    
    private String formatFileSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.1f %sB", bytes / Math.pow(1024, exp), pre);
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
    
    private void createDirectoryStructure(File baseDir) throws IOException {
        // Create subdirectories
        new File(baseDir, "subdir1").mkdirs();
        new File(baseDir, "subdir2").mkdirs();
        new File(baseDir, "subdir1/nested").mkdirs();
        
        // Create test files
        new File(baseDir, "file1.txt").createNewFile();
        new File(baseDir, "file2.log").createNewFile();
        new File(baseDir, "subdir1/nested-file.txt").createNewFile();
        new File(baseDir, "subdir2/another-file.dat").createNewFile();
    }
    
    private void listDirectoryContents(File directory, int indent) {
        String indentStr = "  ".repeat(indent);
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                System.out.println(indentStr + "- " + file.getName() + 
                                 (file.isDirectory() ? "/" : " (" + file.length() + " bytes)"));
            }
        }
    }
    
    private void traverseDirectory(File directory, int depth) {
        String indent = "  ".repeat(depth);
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                System.out.println(indent + file.getName());
                if (file.isDirectory() && depth < 2) { // Limit recursion
                    traverseDirectory(file, depth + 1);
                }
            }
        }
    }
    
    private void demonstrateFileFiltering(File directory) {
        // Filter by extension
        File[] txtFiles = directory.listFiles((dir, name) -> name.endsWith(".txt"));
        System.out.println("   Text files: " + (txtFiles != null ? txtFiles.length : 0));
        
        // Filter by size
        File[] smallFiles = directory.listFiles(file -> file.isFile() && file.length() < 100);
        System.out.println("   Small files (<100 bytes): " + (smallFiles != null ? smallFiles.length : 0));
        
        // Filter directories
        File[] directories = directory.listFiles(File::isDirectory);
        System.out.println("   Subdirectories: " + (directories != null ? directories.length : 0));
    }
    
    private long calculateDirectorySize(File directory) {
        long size = 0;
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    size += file.length();
                } else if (file.isDirectory()) {
                    size += calculateDirectorySize(file);
                }
            }
        }
        return size;
    }
    
    private int countFilesRecursively(File directory) {
        int count = 0;
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    count++;
                } else if (file.isDirectory()) {
                    count += countFilesRecursively(file);
                }
            }
        }
        return count;
    }
    
    private boolean isFileSystemCaseSensitive() {
        try {
            File tempFile = File.createTempFile("case", "test");
            String upperName = tempFile.getAbsolutePath().toUpperCase();
            boolean caseSensitive = !new File(upperName).exists();
            tempFile.delete();
            return caseSensitive;
        } catch (IOException e) {
            return true; // Default assumption
        }
    }
    
    private void demonstratePosixPermissions(Path path) throws IOException {
        System.out.println("\n🐧 POSIX Permissions:");
        Set<PosixFilePermission> permissions = Files.getPosixFilePermissions(path);
        System.out.println("   Current permissions: " + PosixFilePermissions.toString(permissions));
        
        // Modify permissions
        Set<PosixFilePermission> newPerms = EnumSet.of(
            PosixFilePermission.OWNER_READ,
            PosixFilePermission.OWNER_WRITE,
            PosixFilePermission.GROUP_READ
        );
        Files.setPosixFilePermissions(path, newPerms);
        System.out.println("   New permissions: " + PosixFilePermissions.toString(newPerms));
    }
    
    private void demonstrateDosAttributes(Path path) throws IOException {
        System.out.println("\n🪟 DOS Attributes:");
        DosFileAttributes dosAttrs = Files.readAttributes(path, DosFileAttributes.class);
        System.out.println("   Archive: " + dosAttrs.isArchive());
        System.out.println("   Hidden: " + dosAttrs.isHidden());
        System.out.println("   Read-only: " + dosAttrs.isReadOnly());
        System.out.println("   System: " + dosAttrs.isSystem());
    }
    
    private void writeStringToFile(File file, String content) throws IOException {
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        }
    }
    
    private void traverseDirectoryWithDepth(File directory, int currentDepth, int maxDepth) {
        if (currentDepth > maxDepth) return;
        
        String indent = "  ".repeat(currentDepth);
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                System.out.println(indent + file.getName() + (file.isDirectory() ? "/" : ""));
                if (file.isDirectory()) {
                    traverseDirectoryWithDepth(file, currentDepth + 1, maxDepth);
                }
            }
        }
    }
    
    private void findLargestAndSmallestFiles(File directory) {
        File[] files = directory.listFiles();
        if (files == null || files.length == 0) return;
        
        File largest = null, smallest = null;
        long maxSize = 0, minSize = Long.MAX_VALUE;
        
        for (File file : files) {
            if (file.isFile()) {
                long size = file.length();
                if (size > maxSize) {
                    maxSize = size;
                    largest = file;
                }
                if (size < minSize) {
                    minSize = size;
                    smallest = file;
                }
            }
        }
        
        if (largest != null) {
            System.out.println("   Largest file: " + largest.getName() + " (" + formatFileSize(maxSize) + ")");
        }
        if (smallest != null) {
            System.out.println("   Smallest file: " + smallest.getName() + " (" + formatFileSize(minSize) + ")");
        }
    }
    
    private void copyFile(File source, File target) throws IOException {
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(target)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        }
    }
    
    private File createTempDirectory(String prefix) throws IOException {
        File tempFile = File.createTempFile(prefix, null);
        tempFile.delete();
        tempFile.mkdirs();
        return tempFile;
    }
    
    private void demonstrateSymbolicLinks() {
        try {
            Path target = Paths.get(DEMO_DIR, "link-target.txt");
            Path link = Paths.get(DEMO_DIR, "symbolic-link.txt");
            
            Files.write(target, "This is the target of a symbolic link\n".getBytes());
            Files.createSymbolicLink(link, target);
            
            System.out.println("   Created symbolic link: " + link.getFileName() + " -> " + target.getFileName());
            System.out.println("   Link exists: " + Files.exists(link));
            System.out.println("   Link is symbolic link: " + Files.isSymbolicLink(link));
            System.out.println("   Target exists: " + Files.exists(target));
        } catch (Exception e) {
            System.out.println("   Symbolic link creation failed: " + e.getMessage());
        }
    }
    
    private void demonstrateFileNameRestrictions() {
        String[] problematicNames = {"con.txt", "aux.log", "file?.txt", "file*.dat", "file|pipe.txt"};
        
        for (String name : problematicNames) {
            try {
                File testFile = new File(DEMO_DIR, name);
                boolean canCreate = testFile.createNewFile();
                if (canCreate) {
                    testFile.delete();
                }
                System.out.println("   '" + name + "': " + (canCreate ? "ALLOWED" : "RESTRICTED"));
            } catch (IOException e) {
                System.out.println("   '" + name + "': RESTRICTED (" + e.getMessage() + ")");
            }
        }
    }
    
    private void collectFilesRecursively(File directory, List<File> fileList) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    fileList.add(file);
                } else if (file.isDirectory()) {
                    collectFilesRecursively(file, fileList);
                }
            }
        }
    }
    
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        return lastDot > 0 ? fileName.substring(lastDot + 1).toLowerCase() : "no-extension";
    }
    
    private void safeWriteFile(File targetFile, String content) throws IOException {
        File tempFile = new File(targetFile.getAbsolutePath() + ".tmp");
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write(content);
        }
        // Atomic move (rename)
        if (!tempFile.renameTo(targetFile)) {
            throw new IOException("Failed to atomically write file");
        }
    }
    
    private void demonstrateFileLockingPattern(File file) {
        try {
            System.out.println("   Simulating file locking for: " + file.getName());
            // In a real application, you would use FileChannel.lock()
            System.out.println("   Lock acquired (simulated)");
            Thread.sleep(100);
            System.out.println("   Lock released (simulated)");
        } catch (InterruptedException e) {
            System.err.println("   Lock simulation interrupted");
        }
    }
    
    private File createBackup(File originalFile) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        File backupFile = new File(originalFile.getParent(), originalFile.getName() + ".backup." + timestamp);
        copyFile(originalFile, backupFile);
        return backupFile;
    }
    
    private boolean validateFileIntegrity(File file) {
        try {
            // Simple integrity check - file exists and is readable
            return file.exists() && file.canRead() && file.length() > 0;
        } catch (Exception e) {
            return false;
        }
    }
    
    private void performMaintenanceOperations() {
        try {
            File demoDir = new File(DEMO_DIR);
            
            // Clean up temporary files
            File[] tempFiles = demoDir.listFiles((dir, name) -> 
                name.endsWith(".tmp") || name.contains("temp"));
            if (tempFiles != null) {
                for (File tempFile : tempFiles) {
                    tempFile.delete();
                }
                System.out.println("   Cleaned up " + tempFiles.length + " temporary files");
            }
            
            // Report disk usage
            long totalSize = calculateDirectorySize(demoDir);
            System.out.println("   Demo directory size: " + formatFileSize(totalSize));
            
        } catch (Exception e) {
            System.err.println("   Maintenance operations failed: " + e.getMessage());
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
}