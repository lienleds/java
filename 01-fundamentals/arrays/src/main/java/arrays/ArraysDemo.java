package arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Comprehensive demonstration of Java arrays including:
 * - Array declaration and initialization
 * - Single and multidimensional arrays
 * - Array manipulation and operations
 * - Searching and sorting algorithms
 * - Array utilities and best practices
 * - Performance considerations
 * - Practical examples and use cases
 */
public class ArraysDemo {

    // Constants for demonstration
    private static final String SEPARATOR = "=".repeat(50);
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        System.out.println("=== Java Arrays Comprehensive Demo ===");
        System.out.println();

        // Demonstrate all array concepts
        demonstrateArrayDeclaration();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateArrayInitialization();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateArrayOperations();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateMultidimensionalArrays();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateArrayUtilities();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateSearchingAndSorting();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateArrayVsList();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstrateJaggedArrays();
        System.out.println(SEPARATOR);
        System.out.println();

        demonstratePracticalExamples();

        System.out.println();
        System.out.println("=== End of Arrays Demo ===");
    }

    /**
     * Demonstrates different ways to declare arrays
     */
    private static void demonstrateArrayDeclaration() {
        System.out.println("--- Array Declaration ---");
        
        // Different declaration syntaxes
        int[] intArray1;        // Preferred style
        int intArray2[];        // C-style (not recommended)
        int[] intArray3, intArray4; // Multiple arrays of same type
        
        System.out.println("Array declaration syntaxes:");
        System.out.println("• int[] array;     (Preferred Java style)");
        System.out.println("• int array[];     (C-style, not recommended)");
        System.out.println("• int[] arr1, arr2; (Multiple arrays)");
        
        // Array of different types
        byte[] byteArray;
        short[] shortArray;
        int[] intArray;
        long[] longArray;
        float[] floatArray;
        double[] doubleArray;
        char[] charArray;
        boolean[] booleanArray;
        String[] stringArray;
        Object[] objectArray;
        
        System.out.println("\nArrays can be declared for all data types:");
        System.out.println("• Primitive types: byte[], short[], int[], long[], float[], double[], char[], boolean[]");
        System.out.println("• Reference types: String[], Object[], CustomClass[]");
        
        // Array references
        System.out.println("\nArray references:");
        System.out.println("• Declared arrays are initially null (reference type)");
        System.out.println("• Must be instantiated before use");
        System.out.println("• Arrays are objects in Java");
    }

    /**
     * Demonstrates various ways to initialize arrays
     */
    private static void demonstrateArrayInitialization() {
        System.out.println("--- Array Initialization ---");
        
        // Method 1: Declaration and instantiation separately
        System.out.println("1. Separate Declaration and Instantiation:");
        int[] numbers1;
        numbers1 = new int[5]; // Default values: 0 for int
        System.out.println("int[] numbers = new int[5]: " + Arrays.toString(numbers1));
        
        // Method 2: Declaration with instantiation
        System.out.println("\n2. Declaration with Instantiation:");
        int[] numbers2 = new int[5];
        System.out.println("int[] numbers = new int[5]: " + Arrays.toString(numbers2));
        
        // Method 3: Array literal (inline initialization)
        System.out.println("\n3. Array Literal Initialization:");
        int[] numbers3 = {1, 2, 3, 4, 5};
        System.out.println("int[] numbers = {1, 2, 3, 4, 5}: " + Arrays.toString(numbers3));
        
        // Method 4: Anonymous array
        System.out.println("\n4. Anonymous Array:");
        int[] numbers4 = new int[]{10, 20, 30, 40, 50};
        System.out.println("int[] numbers = new int[]{10, 20, 30, 40, 50}: " + Arrays.toString(numbers4));
        
        // Default values for different types
        System.out.println("\n5. Default Values:");
        int[] intDefaults = new int[3];
        double[] doubleDefaults = new double[3];
        boolean[] booleanDefaults = new boolean[3];
        String[] stringDefaults = new String[3];
        
        System.out.println("int array defaults: " + Arrays.toString(intDefaults));
        System.out.println("double array defaults: " + Arrays.toString(doubleDefaults));
        System.out.println("boolean array defaults: " + Arrays.toString(booleanDefaults));
        System.out.println("String array defaults: " + Arrays.toString(stringDefaults));
        
        // Dynamic initialization
        System.out.println("\n6. Dynamic Initialization:");
        int size = 5;
        int[] dynamicArray = new int[size];
        for (int i = 0; i < dynamicArray.length; i++) {
            dynamicArray[i] = (i + 1) * 10;
        }
        System.out.println("Dynamically initialized: " + Arrays.toString(dynamicArray));
        
        // Array of objects
        System.out.println("\n7. Object Arrays:");
        String[] fruits = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};
        System.out.println("String array: " + Arrays.toString(fruits));
        
        Person[] people = {
            new Person("Alice", 25),
            new Person("Bob", 30),
            new Person("Charlie", 35)
        };
        System.out.println("Person array:");
        for (Person person : people) {
            System.out.println("  " + person);
        }
    }

    /**
     * Demonstrates basic array operations
     */
    private static void demonstrateArrayOperations() {
        System.out.println("--- Array Operations ---");
        
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Original array: " + Arrays.toString(numbers));
        
        // Accessing elements
        System.out.println("\n1. Accessing Elements:");
        System.out.println("First element (index 0): " + numbers[0]);
        System.out.println("Last element (index " + (numbers.length - 1) + "): " + numbers[numbers.length - 1]);
        System.out.println("Array length: " + numbers.length);
        
        // Modifying elements
        System.out.println("\n2. Modifying Elements:");
        System.out.println("Before modification: " + Arrays.toString(numbers));
        numbers[2] = 99;
        System.out.println("After setting index 2 to 99: " + Arrays.toString(numbers));
        
        // Iterating through arrays
        System.out.println("\n3. Iteration Methods:");
        
        // Traditional for loop
        System.out.print("Traditional for loop: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        
        // Enhanced for loop (for-each)
        System.out.print("Enhanced for loop: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // While loop
        System.out.print("While loop: ");
        int index = 0;
        while (index < numbers.length) {
            System.out.print(numbers[index] + " ");
            index++;
        }
        System.out.println();
        
        // Array bounds
        System.out.println("\n4. Array Bounds:");
        System.out.println("Valid indices: 0 to " + (numbers.length - 1));
        System.out.println("Accessing invalid index would throw ArrayIndexOutOfBoundsException");
        
        try {
            int invalidAccess = numbers[10]; // This will throw an exception
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        // Array copying
        System.out.println("\n5. Array Copying:");
        int[] originalArray = {1, 2, 3, 4, 5};
        
        // Shallow copy with clone()
        int[] clonedArray = originalArray.clone();
        System.out.println("Original: " + Arrays.toString(originalArray));
        System.out.println("Cloned: " + Arrays.toString(clonedArray));
        
        // Copy with Arrays.copyOf()
        int[] copiedArray = Arrays.copyOf(originalArray, originalArray.length);
        System.out.println("Copied with Arrays.copyOf(): " + Arrays.toString(copiedArray));
        
        // Partial copy
        int[] partialCopy = Arrays.copyOfRange(originalArray, 1, 4);
        System.out.println("Partial copy (indices 1-3): " + Arrays.toString(partialCopy));
        
        // System.arraycopy()
        int[] systemCopy = new int[5];
        System.arraycopy(originalArray, 0, systemCopy, 0, originalArray.length);
        System.out.println("System.arraycopy() result: " + Arrays.toString(systemCopy));
    }

    /**
     * Demonstrates multidimensional arrays
     */
    private static void demonstrateMultidimensionalArrays() {
        System.out.println("--- Multidimensional Arrays ---");
        
        // 2D Array Declaration and Initialization
        System.out.println("1. 2D Arrays:");
        
        // Method 1: Separate declaration and initialization
        int[][] matrix1 = new int[3][4]; // 3 rows, 4 columns
        System.out.println("3x4 matrix (default values):");
        print2DArray(matrix1);
        
        // Method 2: Direct initialization
        int[][] matrix2 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        System.out.println("\nInitialized 3x4 matrix:");
        print2DArray(matrix2);
        
        // Accessing 2D array elements
        System.out.println("\n2. Accessing 2D Array Elements:");
        System.out.println("Element at [1][2]: " + matrix2[1][2]);
        System.out.println("Number of rows: " + matrix2.length);
        System.out.println("Number of columns in first row: " + matrix2[0].length);
        
        // Modifying 2D array
        matrix2[1][2] = 99;
        System.out.println("After modifying [1][2] to 99:");
        print2DArray(matrix2);
        
        // 3D Array
        System.out.println("\n3. 3D Arrays:");
        int[][][] cube = new int[2][3][4]; // 2 matrices, 3 rows each, 4 columns each
        
        // Initialize 3D array
        int value = 1;
        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    cube[i][j][k] = value++;
                }
            }
        }
        
        System.out.println("3D Array (2x3x4):");
        print3DArray(cube);
        
        // Array of arrays (different from rectangular arrays)
        System.out.println("\n4. Array of Arrays vs Rectangular Arrays:");
        System.out.println("Rectangular array: All rows have same number of columns");
        System.out.println("Array of arrays: Rows can have different lengths (jagged array)");
    }

    /**
     * Demonstrates array utility methods
     */
    private static void demonstrateArrayUtilities() {
        System.out.println("--- Array Utilities (java.util.Arrays) ---");
        
        int[] numbers = {5, 2, 8, 1, 9, 3};
        System.out.println("Original array: " + Arrays.toString(numbers));
        
        // Sorting
        System.out.println("\n1. Sorting:");
        int[] sortedArray = numbers.clone();
        Arrays.sort(sortedArray);
        System.out.println("Sorted array: " + Arrays.toString(sortedArray));
        
        // Reverse sorting using Collections
        Integer[] integerArray = {5, 2, 8, 1, 9, 3};
        Arrays.sort(integerArray, Collections.reverseOrder());
        System.out.println("Reverse sorted: " + Arrays.toString(integerArray));
        
        // Binary search (requires sorted array)
        System.out.println("\n2. Binary Search:");
        int[] searchArray = {1, 2, 3, 5, 8, 9};
        System.out.println("Sorted array: " + Arrays.toString(searchArray));
        int index = Arrays.binarySearch(searchArray, 5);
        System.out.println("Index of 5: " + index);
        int notFoundIndex = Arrays.binarySearch(searchArray, 7);
        System.out.println("Index of 7 (not found): " + notFoundIndex + " (insertion point: " + (-notFoundIndex - 1) + ")");
        
        // Filling arrays
        System.out.println("\n3. Filling Arrays:");
        int[] fillArray = new int[10];
        Arrays.fill(fillArray, 42);
        System.out.println("Array filled with 42: " + Arrays.toString(fillArray));
        
        // Partial fill
        Arrays.fill(fillArray, 2, 7, 99);
        System.out.println("Partial fill (indices 2-6 with 99): " + Arrays.toString(fillArray));
        
        // Comparing arrays
        System.out.println("\n4. Comparing Arrays:");
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {1, 2, 3, 4, 5};
        int[] array3 = {1, 2, 3, 4, 6};
        
        System.out.println("array1: " + Arrays.toString(array1));
        System.out.println("array2: " + Arrays.toString(array2));
        System.out.println("array3: " + Arrays.toString(array3));
        System.out.println("Arrays.equals(array1, array2): " + Arrays.equals(array1, array2));
        System.out.println("Arrays.equals(array1, array3): " + Arrays.equals(array1, array3));
        
        // Deep equals for multidimensional arrays
        int[][] matrix1 = {{1, 2}, {3, 4}};
        int[][] matrix2 = {{1, 2}, {3, 4}};
        System.out.println("Arrays.deepEquals(matrix1, matrix2): " + Arrays.deepEquals(matrix1, matrix2));
        
        // Hash codes
        System.out.println("\n5. Hash Codes:");
        System.out.println("Arrays.hashCode(array1): " + Arrays.hashCode(array1));
        System.out.println("Arrays.deepHashCode(matrix1): " + Arrays.deepHashCode(matrix1));
        
        // Converting to string
        System.out.println("\n6. String Representation:");
        System.out.println("Arrays.toString(array1): " + Arrays.toString(array1));
        System.out.println("Arrays.deepToString(matrix1): " + Arrays.deepToString(matrix1));
    }

    /**
     * Demonstrates searching and sorting algorithms
     */
    private static void demonstrateSearchingAndSorting() {
        System.out.println("--- Searching and Sorting Algorithms ---");
        
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original array: " + Arrays.toString(numbers));
        
        // Linear search
        System.out.println("\n1. Linear Search:");
        int target = 25;
        int linearResult = linearSearch(numbers, target);
        System.out.println("Linear search for " + target + ": index " + linearResult);
        
        // Bubble sort
        System.out.println("\n2. Bubble Sort:");
        int[] bubbleArray = numbers.clone();
        bubbleSort(bubbleArray);
        System.out.println("Bubble sort result: " + Arrays.toString(bubbleArray));
        
        // Selection sort
        System.out.println("\n3. Selection Sort:");
        int[] selectionArray = numbers.clone();
        selectionSort(selectionArray);
        System.out.println("Selection sort result: " + Arrays.toString(selectionArray));
        
        // Insertion sort
        System.out.println("\n4. Insertion Sort:");
        int[] insertionArray = numbers.clone();
        insertionSort(insertionArray);
        System.out.println("Insertion sort result: " + Arrays.toString(insertionArray));
        
        // Arrays.sort() - optimized (Timsort/Dual-Pivot Quicksort)
        System.out.println("\n5. Arrays.sort() (Optimized):");
        int[] optimizedArray = numbers.clone();
        Arrays.sort(optimizedArray);
        System.out.println("Arrays.sort() result: " + Arrays.toString(optimizedArray));
        
        // Binary search on sorted array
        System.out.println("\n6. Binary Search (on sorted array):");
        int binaryResult = Arrays.binarySearch(optimizedArray, target);
        System.out.println("Binary search for " + target + ": index " + binaryResult);
        
        // Performance comparison
        System.out.println("\n7. Performance Comparison (1000 elements):");
        performanceComparison();
    }

    /**
     * Demonstrates arrays vs ArrayLists
     */
    private static void demonstrateArrayVsList() {
        System.out.println("--- Arrays vs ArrayList ---");
        
        // Arrays characteristics
        System.out.println("1. Arrays:");
        int[] array = new int[5];
        System.out.println("• Fixed size: " + array.length);
        System.out.println("• Can store primitives and objects");
        System.out.println("• Direct access by index: O(1)");
        System.out.println("• Memory efficient");
        System.out.println("• Type-safe at compile time");
        
        // ArrayList characteristics
        System.out.println("\n2. ArrayList:");
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println("• Dynamic size: " + list.size());
        System.out.println("• Can only store objects (autoboxing for primitives)");
        System.out.println("• Access by index: O(1)");
        System.out.println("• Automatic resizing");
        System.out.println("• Rich API for operations");
        
        // Conversion between array and list
        System.out.println("\n3. Conversion:");
        
        // Array to List
        String[] stringArray = {"A", "B", "C", "D"};
        List<String> stringList = Arrays.asList(stringArray);
        System.out.println("Array to List: " + stringList);
        
        // List to Array
        String[] convertedArray = stringList.toArray(new String[0]);
        System.out.println("List to Array: " + Arrays.toString(convertedArray));
        
        // Performance comparison
        System.out.println("\n4. Performance Comparison:");
        compareArrayVsList();
        
        System.out.println("\n5. When to Use:");
        System.out.println("Use Arrays when:");
        System.out.println("• Size is known and fixed");
        System.out.println("• Performance is critical");
        System.out.println("• Working with primitives");
        System.out.println("• Memory usage is important");
        
        System.out.println("\nUse ArrayList when:");
        System.out.println("• Size varies during runtime");
        System.out.println("• Need rich collection operations");
        System.out.println("• Convenience is more important than raw performance");
        System.out.println("• Working with object references");
    }

    /**
     * Demonstrates jagged arrays (arrays with different row lengths)
     */
    private static void demonstrateJaggedArrays() {
        System.out.println("--- Jagged Arrays ---");
        
        // Creating jagged array
        System.out.println("1. Creating Jagged Array:");
        int[][] jaggedArray = new int[4][];
        
        jaggedArray[0] = new int[2];        // First row has 2 elements
        jaggedArray[1] = new int[4];        // Second row has 4 elements
        jaggedArray[2] = new int[1];        // Third row has 1 element
        jaggedArray[3] = new int[3];        // Fourth row has 3 elements
        
        // Initialize values
        int value = 1;
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                jaggedArray[i][j] = value++;
            }
        }
        
        System.out.println("Jagged array structure:");
        printJaggedArray(jaggedArray);
        
        // Direct initialization
        System.out.println("\n2. Direct Initialization:");
        int[][] jaggedDirect = {
            {1, 2},
            {3, 4, 5, 6},
            {7},
            {8, 9, 10}
        };
        
        System.out.println("Directly initialized jagged array:");
        printJaggedArray(jaggedDirect);
        
        // Practical use case: Triangle matrix
        System.out.println("\n3. Practical Use Case - Triangle Matrix:");
        int size = 5;
        int[][] triangleMatrix = new int[size][];
        
        for (int i = 0; i < size; i++) {
            triangleMatrix[i] = new int[i + 1];  // Row i has i+1 elements
            for (int j = 0; j <= i; j++) {
                triangleMatrix[i][j] = (i + 1) * 10 + (j + 1);
            }
        }
        
        System.out.println("Triangle matrix:");
        printJaggedArray(triangleMatrix);
        
        System.out.println("\n4. Memory Efficiency:");
        System.out.println("Jagged arrays save memory when rows have different lengths");
        System.out.println("Rectangular array would waste space for shorter rows");
        
        // Calculate memory usage
        int rectangularMemory = size * size; // Full rectangular array
        int jaggedMemory = 0;
        for (int i = 0; i < size; i++) {
            jaggedMemory += (i + 1); // Sum of row lengths
        }
        
        System.out.println("Rectangular array (" + size + "x" + size + "): " + rectangularMemory + " elements");
        System.out.println("Jagged array (triangle): " + jaggedMemory + " elements");
        System.out.println("Memory saved: " + (rectangularMemory - jaggedMemory) + " elements (" + 
                          String.format("%.1f", ((double)(rectangularMemory - jaggedMemory) / rectangularMemory * 100)) + "%)");
    }

    /**
     * Demonstrates practical array examples and use cases
     */
    private static void demonstratePracticalExamples() {
        System.out.println("--- Practical Examples ---");
        
        // Example 1: Grade book
        System.out.println("1. Grade Book System:");
        String[] students = {"Alice", "Bob", "Charlie", "Diana", "Eve"};
        int[][] grades = {
            {85, 92, 78, 96},  // Alice's grades
            {76, 84, 88, 72},  // Bob's grades
            {95, 89, 91, 87},  // Charlie's grades
            {88, 93, 85, 94},  // Diana's grades
            {79, 81, 83, 86}   // Eve's grades
        };
        
        System.out.println("Student Grade Report:");
        for (int i = 0; i < students.length; i++) {
            double average = calculateAverage(grades[i]);
            System.out.printf("%-8s: %s (Average: %.1f)%n", 
                             students[i], Arrays.toString(grades[i]), average);
        }
        
        // Example 2: Matrix operations
        System.out.println("\n2. Matrix Operations:");
        int[][] matrixA = {{1, 2, 3}, {4, 5, 6}};
        int[][] matrixB = {{7, 8}, {9, 10}, {11, 12}};
        
        System.out.println("Matrix A (2x3):");
        print2DArray(matrixA);
        System.out.println("Matrix B (3x2):");
        print2DArray(matrixB);
        
        int[][] product = multiplyMatrices(matrixA, matrixB);
        System.out.println("Matrix A × B (2x2):");
        print2DArray(product);
        
        // Example 3: Frequency counter
        System.out.println("\n3. Character Frequency Counter:");
        String text = "Hello World Programming";
        int[] frequency = new int[26]; // For a-z (case insensitive)
        
        for (char c : text.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                frequency[c - 'a']++;
            }
        }
        
        System.out.println("Text: \"" + text + "\"");
        System.out.println("Character frequencies:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.printf("'%c': %d  ", (char)('a' + i), frequency[i]);
            }
        }
        System.out.println();
        
        // Example 4: Game board (Tic-tac-toe)
        System.out.println("\n4. Tic-Tac-Toe Game Board:");
        char[][] board = {
            {'X', 'O', 'X'},
            {'O', 'X', 'O'},
            {' ', 'X', 'O'}
        };
        
        printTicTacToeBoard(board);
        
        // Example 5: Statistical analysis
        System.out.println("\n5. Statistical Analysis:");
        int[] dataset = {12, 15, 18, 22, 25, 28, 30, 35, 40, 45, 50, 55, 60, 65, 70};
        System.out.println("Dataset: " + Arrays.toString(dataset));
        
        double mean = calculateMean(dataset);
        double median = calculateMedian(dataset);
        int mode = calculateMode(dataset);
        int min = Arrays.stream(dataset).min().orElse(0);
        int max = Arrays.stream(dataset).max().orElse(0);
        
        System.out.printf("Mean: %.2f%n", mean);
        System.out.printf("Median: %.2f%n", median);
        System.out.printf("Mode: %d%n", mode);
        System.out.printf("Min: %d%n", min);
        System.out.printf("Max: %d%n", max);
        System.out.printf("Range: %d%n", max - min);
    }

    // Helper methods for demonstrations

    /**
     * Linear search algorithm
     */
    private static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Bubble sort algorithm
     */
    private static void bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Selection sort algorithm
     */
    private static void selectionSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap elements
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }

    /**
     * Insertion sort algorithm
     */
    private static void insertionSort(int[] array) {
        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j = j - 1;
            }
            array[j + 1] = key;
        }
    }

    /**
     * Performance comparison of array operations
     */
    private static void performanceComparison() {
        int size = 1000;
        int[] array = new int[size];
        Random rand = new Random();
        
        // Fill array with random numbers
        for (int i = 0; i < size; i++) {
            array[i] = rand.nextInt(1000);
        }
        
        // Test bubble sort
        int[] bubbleArray = array.clone();
        long startTime = System.nanoTime();
        bubbleSort(bubbleArray);
        long bubbleTime = System.nanoTime() - startTime;
        
        // Test Arrays.sort()
        int[] sortArray = array.clone();
        startTime = System.nanoTime();
        Arrays.sort(sortArray);
        long sortTime = System.nanoTime() - startTime;
        
        System.out.printf("Bubble sort: %.2f ms%n", bubbleTime / 1_000_000.0);
        System.out.printf("Arrays.sort(): %.2f ms%n", sortTime / 1_000_000.0);
        System.out.printf("Arrays.sort() is %.1fx faster%n", (double) bubbleTime / sortTime);
    }

    /**
     * Compare array vs ArrayList performance
     */
    private static void compareArrayVsList() {
        int size = 1_000_000;
        
        // Array access time
        int[] array = new int[size];
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        long arrayTime = System.nanoTime() - startTime;
        
        // ArrayList access time
        List<Integer> list = new ArrayList<>(size);
        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        long listTime = System.nanoTime() - startTime;
        
        System.out.printf("Array access: %.2f ms%n", arrayTime / 1_000_000.0);
        System.out.printf("ArrayList access: %.2f ms%n", listTime / 1_000_000.0);
        System.out.printf("Array is %.1fx faster for sequential access%n", (double) listTime / arrayTime);
    }

    /**
     * Print 2D array in matrix format
     */
    private static void print2DArray(int[][] array) {
        for (int[] row : array) {
            for (int element : row) {
                System.out.printf("%4d", element);
            }
            System.out.println();
        }
    }

    /**
     * Print 3D array
     */
    private static void print3DArray(int[][][] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("Matrix " + (i + 1) + ":");
            print2DArray(array[i]);
            System.out.println();
        }
    }

    /**
     * Print jagged array
     */
    private static void printJaggedArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.printf("Row %d: %s%n", i, Arrays.toString(array[i]));
        }
    }

    /**
     * Print tic-tac-toe board
     */
    private static void printTicTacToeBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < board[i].length - 1) System.out.print("|");
            }
            System.out.println();
            if (i < board.length - 1) System.out.println("-----------");
        }
    }

    /**
     * Calculate average of an array
     */
    private static double calculateAverage(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return (double) sum / array.length;
    }

    /**
     * Matrix multiplication
     */
    private static int[][] multiplyMatrices(int[][] a, int[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        
        int[][] result = new int[rowsA][colsB];
        
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        
        return result;
    }

    /**
     * Calculate mean
     */
    private static double calculateMean(int[] array) {
        return Arrays.stream(array).average().orElse(0.0);
    }

    /**
     * Calculate median
     */
    private static double calculateMedian(int[] array) {
        int[] sorted = array.clone();
        Arrays.sort(sorted);
        int n = sorted.length;
        
        if (n % 2 == 0) {
            return (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;
        } else {
            return sorted[n / 2];
        }
    }

    /**
     * Calculate mode (returns first mode found)
     */
    private static int calculateMode(int[] array) {
        int maxCount = 0;
        int mode = array[0];
        
        for (int i = 0; i < array.length; i++) {
            int count = 0;
            for (int j = 0; j < array.length; j++) {
                if (array[j] == array[i]) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mode = array[i];
            }
        }
        
        return mode;
    }

    /**
     * Simple Person class for object array demonstration
     */
    private static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public String toString() {
            return name + " (age " + age + ")";
        }
    }
}