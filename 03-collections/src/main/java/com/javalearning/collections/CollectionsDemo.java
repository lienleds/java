package com.javalearning.collections;package com.javalearning.collections;



import java.util.*;import java.util.*;

import java.util.concurrent.*;import java.util.concurrent.*;

import java.util.stream.Collectors;import java.util.stream.Collectors;



/**/**

 * 📊 Collections Framework Demo - Comprehensive Examples * 📊 Collections Framework Demo - Comprehensive Examples

 *  * 

 * This class demonstrates all major Java Collections: * This class demonstrates all major Java Collections:

 * - List implementations (ArrayList, LinkedList, Vector) * - List implementations (ArrayList, LinkedList, Vector)

 * - Set implementations (HashSet, LinkedHashSet, TreeSet) * - Set implementations (HashSet, LinkedHashSet, TreeSet)

 * - Map implementations (HashMap, LinkedHashMap, TreeMap) * - Map implementations (HashMap, LinkedHashMap, TreeMap)

 * - Queue implementations (ArrayDeque, PriorityQueue) * - Queue implementations (ArrayDeque, PriorityQueue)

 * - Collections utility methods * - Collections utility methods

 * - Iterator patterns and enhanced for loops * - Iterator patterns and enhanced for loops

 * - Performance comparisons and best practices * - Performance comparisons and best practices

 *  * 

 * @author Java Learning Repository * @author Java Learning Repository

 * @version 1.0 * @version 1.0

 */ */

public class CollectionsDemo {public class CollectionsDemo {

        

    public static void main(String[] args) {    public static void main(String[] args) {

        System.out.println("📊 JAVA COLLECTIONS FRAMEWORK DEMO");        System.out.println("📊 JAVA COLLECTIONS FRAMEWORK DEMO");

        System.out.println("=".repeat(50));        System.out.println("=".repeat(50));

                

        demonstrateCollectionHierarchy();        demonstrateCollectionHierarchy();

        demonstrateListImplementations();        demonstrateListImplementations();

        demonstrateSetImplementations();        demonstrateSetImplementations();

        demonstrateMapImplementations();        demonstrateMapImplementations();

        demonstrateQueueImplementations();        demonstrateQueueImplementations();

        demonstrateIteratorPatterns();        demonstrateIteratorPatterns();

        demonstrateCollectionUtilities();        demonstrateCollectionUtilities();

        demonstratePerformanceComparison();        demonstratePerformanceComparison();

        demonstrateRealWorldExamples();        demonstrateRealWorldExamples();

                

        System.out.println("\n✅ Collections Framework Demo Completed!");        System.out.println("\n✅ Collections Framework Demo Completed!");

        System.out.println("🚀 Ready to explore Advanced Java Features!");        System.out.println("🚀 Ready to explore Advanced Java Features!");

    }    }

        

    /**    /**

     * 🏗️ Shows the Collections Framework hierarchy     * 🏗️ Shows the Collections Framework hierarchy

     */     */

    public static void demonstrateCollectionHierarchy() {    public static void demonstrateCollectionHierarchy() {

        System.out.println("\n🏗️ COLLECTIONS FRAMEWORK HIERARCHY");        System.out.println("\n🏗️ COLLECTIONS FRAMEWORK HIERARCHY");

        System.out.println("-".repeat(40));        System.out.println("-".repeat(40));

                

        System.out.println("📚 Collection Interface Hierarchy:");        System.out.println("📚 Collection Interface Hierarchy:");

        System.out.println("Collection (interface)");        System.out.println("Collection (interface)");

        System.out.println("├── List (interface) - Ordered, allows duplicates");        System.out.println("├── List (interface) - Ordered, allows duplicates");

        System.out.println("│   ├── ArrayList - Dynamic array, fast random access");        System.out.println("│   ├── ArrayList - Dynamic array, fast random access");

        System.out.println("│   ├── LinkedList - Doubly-linked list, fast insertion/deletion");        System.out.println("│   ├── LinkedList - Doubly-linked list, fast insertion/deletion");

        System.out.println("│   └── Vector - Synchronized ArrayList (legacy)");        System.out.println("│   └── Vector - Synchronized ArrayList (legacy)");

        System.out.println("├── Set (interface) - No duplicates");        System.out.println("├── Set (interface) - No duplicates");

        System.out.println("│   ├── HashSet - Hash table, no order guarantee");        System.out.println("│   ├── HashSet - Hash table, no order guarantee");

        System.out.println("│   ├── LinkedHashSet - Hash table + linked list, insertion order");        System.out.println("│   ├── LinkedHashSet - Hash table + linked list, insertion order");

        System.out.println("│   └── TreeSet - Red-black tree, sorted order");        System.out.println("│   └── TreeSet - Red-black tree, sorted order");

        System.out.println("└── Queue (interface) - FIFO operations");        System.out.println("└── Queue (interface) - FIFO operations");

        System.out.println("    ├── ArrayDeque - Dynamic array implementation");        System.out.println("    ├── ArrayDeque - Dynamic array implementation");

        System.out.println("    ├── PriorityQueue - Heap-based priority queue");        System.out.println("    ├── PriorityQueue - Heap-based priority queue");

        System.out.println("    └── LinkedList - Also implements Queue");        System.out.println("    └── LinkedList - Also implements Queue");

        System.out.println();        System.out.println();

        System.out.println("Map (interface) - Key-value pairs (separate hierarchy)");        System.out.println("Map (interface) - Key-value pairs (separate hierarchy)");

        System.out.println("├── HashMap - Hash table, no order guarantee");        System.out.println("├── HashMap - Hash table, no order guarantee");

        System.out.println("├── LinkedHashMap - Hash table + linked list, insertion order");        System.out.println("├── LinkedHashMap - Hash table + linked list, insertion order");

        System.out.println("└── TreeMap - Red-black tree, sorted by keys");        System.out.println("└── TreeMap - Red-black tree, sorted by keys");

                

        System.out.println("\n💡 Key Characteristics:");        System.out.println("\n💡 Key Characteristics:");

        System.out.println("• Collections are generic (type-safe since Java 5)");        System.out.println("• Collections are generic (type-safe since Java 5)");

        System.out.println("• All collections implement Iterable interface");        System.out.println("• All collections implement Iterable interface");

        System.out.println("• Collections provide dynamic sizing (unlike arrays)");        System.out.println("• Collections provide dynamic sizing (unlike arrays)");

        System.out.println("• Thread-safe collections available in java.util.concurrent");        System.out.println("• Thread-safe collections available in java.util.concurrent");

    }        

            System.out.println("📋 Collection Interface Hierarchy:");

    /**        System.out.println("Collection (interface)");

     * 📋 Demonstrates List implementations and their characteristics        System.out.println("├── List (interface) - Ordered, allows duplicates");

     */        System.out.println("│   ├── ArrayList - Resizable array, fast random access");

    public static void demonstrateListImplementations() {        System.out.println("│   ├── LinkedList - Doubly linked list, fast insertion/deletion");

        System.out.println("\n📋 LIST IMPLEMENTATIONS");        System.out.println("│   └── Vector - Synchronized ArrayList (legacy)");

        System.out.println("-".repeat(25));        System.out.println("├── Set (interface) - No duplicates");

                System.out.println("│   ├── HashSet - Hash table, no order guarantee");

        // ArrayList - Most commonly used List        System.out.println("│   ├── TreeSet - Sorted set, implements NavigableSet");

        System.out.println("🔸 ArrayList - Dynamic Array:");        System.out.println("│   └── LinkedHashSet - Hash table + linked list, insertion order");

        List<String> arrayList = new ArrayList<>();        System.out.println("└── Queue (interface) - FIFO operations");

                System.out.println("    ├── PriorityQueue - Heap-based priority queue");

        // Adding elements        System.out.println("    └── Deque (interface) - Double-ended queue");

        arrayList.add("Apple");        System.out.println("        └── ArrayDeque - Resizable array deque");

        arrayList.add("Banana");        System.out.println();

        arrayList.add("Cherry");        System.out.println("Map (interface) - Key-value pairs, not part of Collection");

        arrayList.add("Date");        System.out.println("├── HashMap - Hash table, no order guarantee");

        arrayList.add("Apple"); // Duplicates allowed        System.out.println("├── TreeMap - Sorted map, implements NavigableMap");

                System.out.println("├── LinkedHashMap - Hash table + linked list, insertion order");

        System.out.printf("ArrayList: %s%n", arrayList);        System.out.println("└── ConcurrentHashMap - Thread-safe HashMap");

        System.out.printf("Size: %d, Get(1): %s%n", arrayList.size(), arrayList.get(1));        

                // Basic collection operations common to all collections

        // Index-based operations        System.out.println("\n🔧 Common Collection Operations:");

        arrayList.add(2, "Blueberry"); // Insert at index 2        Collection<String> collection = new ArrayList<>();

        arrayList.set(0, "Apricot");   // Replace element at index 0        

        System.out.printf("After insertions: %s%n", arrayList);        // Basic operations

                collection.add("Apple");

        // LinkedList - Good for frequent insertions/deletions        collection.add("Banana");

        System.out.println("\n🔸 LinkedList - Doubly Linked List:");        collection.add("Orange");

        List<Integer> linkedList = new LinkedList<>();        

                System.out.printf("Size: %d%n", collection.size());

        // Adding elements        System.out.printf("Is empty: %b%n", collection.isEmpty());

        for (int i = 1; i <= 5; i++) {        System.out.printf("Contains 'Apple': %b%n", collection.contains("Apple"));

            linkedList.add(i * 10);        

        }        // Bulk operations

        System.out.printf("LinkedList: %s%n", linkedList);        Collection<String> fruits = Arrays.asList("Mango", "Grape");

                collection.addAll(fruits);

        // LinkedList specific operations (casting to access Deque methods)        System.out.printf("After adding more fruits: %s%n", collection);

        LinkedList<Integer> dequeList = (LinkedList<Integer>) linkedList;        

        dequeList.addFirst(5);   // Add to beginning        collection.remove("Banana");

        dequeList.addLast(60);   // Add to end        System.out.printf("After removing Banana: %s%n", collection);

        System.out.printf("After deque operations: %s%n", dequeList);        

                // Iterator

        // Vector - Legacy synchronized list        System.out.print("Iterating with iterator: ");

        System.out.println("\n🔸 Vector - Legacy Synchronized List:");        Iterator<String> iterator = collection.iterator();

        List<String> vector = new Vector<>();        while (iterator.hasNext()) {

        vector.addAll(Arrays.asList("Vector", "is", "synchronized", "by", "default"));            System.out.print(iterator.next() + " ");

        System.out.printf("Vector: %s%n", vector);        }

        System.out.println("💡 Note: Vector is synchronized but generally prefer ArrayList + synchronization");        System.out.println();

                

        // List operations        // Enhanced for loop

        System.out.println("\n🔧 Common List Operations:");        System.out.print("Iterating with enhanced for: ");

        List<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry", "Date"));        for (String fruit : collection) {

                    System.out.print(fruit + " ");

        // Searching        }

        System.out.printf("Contains 'Banana': %b%n", fruits.contains("Banana"));        System.out.println();

        System.out.printf("Index of 'Cherry': %d%n", fruits.indexOf("Cherry"));    }

        System.out.printf("Last index of 'Apple': %d%n", fruits.lastIndexOf("Apple"));    

            /**

        // Sublist     * 📋 Demonstrates List interface implementations

        List<String> subList = fruits.subList(1, 3);     */

        System.out.printf("Sublist (1,3): %s%n", subList);    public static void demonstrateListOperations() {

                System.out.println("\n📋 LIST OPERATIONS");

        // Sorting        System.out.println("-".repeat(20));

        Collections.sort(fruits);        

        System.out.printf("Sorted: %s%n", fruits);        // ArrayList - Best for random access and iteration

                System.out.println("🔸 ArrayList Examples:");

        Collections.reverse(fruits);        List<Integer> arrayList = new ArrayList<>();

        System.out.printf("Reversed: %s%n", fruits);        

                // Adding elements

        // Converting between arrays and lists        arrayList.add(10);

        System.out.println("\n🔄 Array ↔ List Conversion:");        arrayList.add(20);

        String[] array = fruits.toArray(new String[0]);        arrayList.add(30);

        System.out.printf("List to Array: %s%n", Arrays.toString(array));        arrayList.add(1, 15); // Insert at index 1

                

        List<String> fromArray = Arrays.asList("One", "Two", "Three");        System.out.printf("ArrayList: %s%n", arrayList);

        System.out.printf("Array to List: %s%n", fromArray);        System.out.printf("Element at index 2: %d%n", arrayList.get(2));

                System.out.printf("Index of 20: %d%n", arrayList.indexOf(20));

        // Mutable vs Immutable lists        

        List<String> mutableList = new ArrayList<>(fromArray);        // List-specific operations

        mutableList.add("Four");        arrayList.set(0, 5); // Replace element at index 0

        System.out.printf("Mutable list: %s%n", mutableList);        System.out.printf("After setting index 0 to 5: %s%n", arrayList);

                

        // List.of() creates immutable list (Java 9+)        // SubList operations

        try {        List<Integer> subList = arrayList.subList(1, 3);

            List<String> immutableList = List.of("Immutable", "List", "Example");        System.out.printf("SubList (1 to 3): %s%n", subList);

            System.out.printf("Immutable list: %s%n", immutableList);        

            // immutableList.add("Cannot add"); // This would throw UnsupportedOperationException        // LinkedList - Best for frequent insertions/deletions

        } catch (UnsupportedOperationException e) {        System.out.println("\n🔸 LinkedList Examples:");

            System.out.println("Cannot modify immutable list!");        LinkedList<String> linkedList = new LinkedList<>();

        }        

    }        linkedList.add("First");

            linkedList.add("Second");

    /**        linkedList.add("Third");

     * 🎯 Demonstrates Set implementations - no duplicates allowed        

     */        // LinkedList specific methods (implements Deque)

    public static void demonstrateSetImplementations() {        linkedList.addFirst("Start");

        System.out.println("\n🎯 SET IMPLEMENTATIONS");        linkedList.addLast("End");

        System.out.println("-".repeat(22));        System.out.printf("LinkedList: %s%n", linkedList);

                

        // HashSet - No order, fastest performance        System.out.printf("First element: %s%n", linkedList.getFirst());

        System.out.println("🔸 HashSet - No Order Guarantee:");        System.out.printf("Last element: %s%n", linkedList.getLast());

        Set<String> hashSet = new HashSet<>();        

                linkedList.removeFirst();

        // Adding elements (duplicates ignored)        linkedList.removeLast();

        hashSet.add("Java");        System.out.printf("After removing first and last: %s%n", linkedList);

        hashSet.add("Python");        

        hashSet.add("JavaScript");        // Vector - Synchronized (thread-safe) but slower

        hashSet.add("Java"); // Duplicate - will be ignored        System.out.println("\n🔸 Vector Examples:");

        hashSet.add("C++");        Vector<Double> vector = new Vector<>();

                vector.add(1.1);

        System.out.printf("HashSet: %s%n", hashSet);        vector.add(2.2);

        System.out.printf("Size: %d (duplicates ignored)%n", hashSet.size());        vector.add(3.3);

        System.out.printf("Contains 'Java': %b%n", hashSet.contains("Java"));        

                System.out.printf("Vector: %s%n", vector);

        // LinkedHashSet - Maintains insertion order        System.out.printf("Capacity: %d, Size: %d%n", vector.capacity(), vector.size());

        System.out.println("\n🔸 LinkedHashSet - Insertion Order:");        

        Set<Integer> linkedHashSet = new LinkedHashSet<>();        // List algorithms and utilities

                System.out.println("\n🔧 List Algorithms:");

        // Adding numbers in specific order        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);

        linkedHashSet.addAll(Arrays.asList(30, 10, 20, 40, 10, 50));        System.out.printf("Original list: %s%n", numbers);

        System.out.printf("LinkedHashSet: %s%n", linkedHashSet);        

        System.out.println("💡 Maintains insertion order, ignores duplicates");        List<Integer> mutableNumbers = new ArrayList<>(numbers);

                

        // TreeSet - Natural ordering (sorted)        Collections.sort(mutableNumbers);

        System.out.println("\n🔸 TreeSet - Natural Ordering:");        System.out.printf("Sorted: %s%n", mutableNumbers);

        Set<String> treeSet = new TreeSet<>();        

                Collections.shuffle(mutableNumbers);

        // Adding elements (will be automatically sorted)        System.out.printf("Shuffled: %s%n", mutableNumbers);

        treeSet.addAll(Arrays.asList("Zebra", "Apple", "Monkey", "Banana", "Cat"));        

        System.out.printf("TreeSet: %s%n", treeSet);        Collections.reverse(mutableNumbers);

                System.out.printf("Reversed: %s%n", mutableNumbers);

        // TreeSet with custom comparator        

        Set<String> lengthSortedSet = new TreeSet<>(Comparator.comparing(String::length));        System.out.printf("Max element: %d%n", Collections.max(mutableNumbers));

        lengthSortedSet.addAll(Arrays.asList("Java", "C", "JavaScript", "Python", "Go"));        System.out.printf("Min element: %d%n", Collections.min(mutableNumbers));

        System.out.printf("TreeSet (by length): %s%n", lengthSortedSet);        

                // Binary search (list must be sorted)

        // Set operations        Collections.sort(mutableNumbers);

        System.out.println("\n🔧 Set Operations:");        int index = Collections.binarySearch(mutableNumbers, 5);

        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));        System.out.printf("Binary search for 5: index %d%n", index);

        Set<Integer> set2 = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));        

                // Performance comparison hint

        System.out.printf("Set 1: %s%n", set1);        System.out.println("\n⚡ Performance Hints:");

        System.out.printf("Set 2: %s%n", set2);        System.out.println("• ArrayList: O(1) access, O(n) insertion/deletion in middle");

                System.out.println("• LinkedList: O(n) access, O(1) insertion/deletion at ends");

        // Union        System.out.println("• Vector: Same as ArrayList but synchronized (slower)");

        Set<Integer> union = new HashSet<>(set1);    }

        union.addAll(set2);    

        System.out.printf("Union: %s%n", union);    /**

             * 🎯 Demonstrates Set interface implementations

        // Intersection     */

        Set<Integer> intersection = new HashSet<>(set1);    public static void demonstrateSetOperations() {

        intersection.retainAll(set2);        System.out.println("\n🎯 SET OPERATIONS");

        System.out.printf("Intersection: %s%n", intersection);        System.out.println("-".repeat(18));

                

        // Difference        // HashSet - No duplicates, no order guarantee, O(1) operations

        Set<Integer> difference = new HashSet<>(set1);        System.out.println("🔸 HashSet Examples:");

        difference.removeAll(set2);        Set<String> hashSet = new HashSet<>();

        System.out.printf("Difference (Set1 - Set2): %s%n", difference);        

                hashSet.add("Apple");

        // Practical example: Remove duplicates from list        hashSet.add("Banana");

        System.out.println("\n💼 Practical Example - Remove Duplicates:");        hashSet.add("Orange");

        List<String> listWithDuplicates = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "date");        hashSet.add("Apple"); // Duplicate - will not be added

        System.out.printf("Original list: %s%n", listWithDuplicates);        

                System.out.printf("HashSet: %s%n", hashSet);

        Set<String> uniqueElements = new LinkedHashSet<>(listWithDuplicates);        System.out.printf("Size: %d (duplicates ignored)%n", hashSet.size());

        List<String> uniqueList = new ArrayList<>(uniqueElements);        System.out.printf("Contains 'Banana': %b%n", hashSet.contains("Banana"));

        System.out.printf("Without duplicates: %s%n", uniqueList);        

    }        // TreeSet - Sorted set, elements must implement Comparable or use Comparator

            System.out.println("\n🔸 TreeSet Examples:");

    /**        Set<Integer> treeSet = new TreeSet<>();

     * 🗺️ Demonstrates Map implementations - key-value pairs        

     */        treeSet.add(5);

    public static void demonstrateMapImplementations() {        treeSet.add(2);

        System.out.println("\n🗺️ MAP IMPLEMENTATIONS");        treeSet.add(8);

        System.out.println("-".repeat(22));        treeSet.add(1);

                treeSet.add(5); // Duplicate

        // HashMap - Most commonly used Map        

        System.out.println("🔸 HashMap - No Order Guarantee:");        System.out.printf("TreeSet (automatically sorted): %s%n", treeSet);

        Map<String, Integer> hashMap = new HashMap<>();        

                // TreeSet specific operations (NavigableSet)

        // Adding key-value pairs        TreeSet<Integer> navigableSet = (TreeSet<Integer>) treeSet;

        hashMap.put("Alice", 25);        System.out.printf("First (smallest): %d%n", navigableSet.first());

        hashMap.put("Bob", 30);        System.out.printf("Last (largest): %d%n", navigableSet.last());

        hashMap.put("Charlie", 35);        System.out.printf("Lower than 5: %d%n", navigableSet.lower(5));

        hashMap.put("Diana", 28);        System.out.printf("Higher than 5: %d%n", navigableSet.higher(5));

        hashMap.put("Bob", 31); // Updates existing key        

                // Subset operations

        System.out.printf("HashMap: %s%n", hashMap);        System.out.printf("HeadSet (< 5): %s%n", navigableSet.headSet(5));

        System.out.printf("Bob's age: %d%n", hashMap.get("Bob"));        System.out.printf("TailSet (>= 5): %s%n", navigableSet.tailSet(5));

        System.out.printf("Contains key 'Alice': %b%n", hashMap.containsKey("Alice"));        System.out.printf("SubSet (2 to 7): %s%n", navigableSet.subSet(2, 8));

        System.out.printf("Contains value 28: %b%n", hashMap.containsValue(28));        

                // LinkedHashSet - Maintains insertion order

        // LinkedHashMap - Maintains insertion order        System.out.println("\n🔸 LinkedHashSet Examples:");

        System.out.println("\n🔸 LinkedHashMap - Insertion Order:");        Set<String> linkedHashSet = new LinkedHashSet<>();

        Map<String, String> linkedHashMap = new LinkedHashMap<>();        

                linkedHashSet.add("Third");

        linkedHashMap.put("Country", "USA");        linkedHashSet.add("First");

        linkedHashMap.put("State", "California");        linkedHashSet.add("Second");

        linkedHashMap.put("City", "San Francisco");        linkedHashSet.add("First"); // Duplicate

        linkedHashMap.put("Zip", "94101");        

                System.out.printf("LinkedHashSet (insertion order): %s%n", linkedHashSet);

        System.out.printf("LinkedHashMap: %s%n", linkedHashMap);        

        System.out.println("💡 Maintains insertion order of keys");        // Set operations (mathematical set operations)

                System.out.println("\n🔧 Set Operations:");

        // TreeMap - Sorted by keys        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));

        System.out.println("\n🔸 TreeMap - Sorted by Keys:");        Set<Integer> set2 = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));

        Map<Integer, String> treeMap = new TreeMap<>();        

                System.out.printf("Set 1: %s%n", set1);

        treeMap.put(3, "Three");        System.out.printf("Set 2: %s%n", set2);

        treeMap.put(1, "One");        

        treeMap.put(4, "Four");        // Union

        treeMap.put(2, "Two");        Set<Integer> union = new HashSet<>(set1);

        treeMap.put(5, "Five");        union.addAll(set2);

                System.out.printf("Union: %s%n", union);

        System.out.printf("TreeMap: %s%n", treeMap);        

        System.out.println("💡 Keys are automatically sorted");        // Intersection

                Set<Integer> intersection = new HashSet<>(set1);

        // Map operations and iteration        intersection.retainAll(set2);

        System.out.println("\n🔧 Map Operations and Iteration:");        System.out.printf("Intersection: %s%n", intersection);

        Map<String, Integer> scores = new HashMap<>();        

        scores.put("Math", 95);        // Difference (set1 - set2)

        scores.put("Science", 87);        Set<Integer> difference = new HashSet<>(set1);

        scores.put("English", 92);        difference.removeAll(set2);

        scores.put("History", 89);        System.out.printf("Difference (set1 - set2): %s%n", difference);

                

        System.out.printf("Scores: %s%n", scores);        // Symmetric difference (union - intersection)

                Set<Integer> symmetricDiff = new HashSet<>(union);

        // Different ways to iterate        symmetricDiff.removeAll(intersection);

        System.out.println("\n🔄 Map Iteration Methods:");        System.out.printf("Symmetric difference: %s%n", symmetricDiff);

                

        // 1. Iterate over keys        // Custom objects in Set (requires proper equals and hashCode)

        System.out.print("Keys: ");        System.out.println("\n👤 Custom Objects in Set:");

        for (String key : scores.keySet()) {        Set<Person> personSet = new HashSet<>();

            System.out.print(key + " ");        personSet.add(new Person("Alice", 25));

        }        personSet.add(new Person("Bob", 30));

        System.out.println();        personSet.add(new Person("Alice", 25)); // Same person, should not be added

                

        // 2. Iterate over values        System.out.printf("Person set size: %d%n", personSet.size());

        System.out.print("Values: ");        for (Person person : personSet) {

        for (Integer value : scores.values()) {            System.out.println("  " + person);

            System.out.print(value + " ");        }

        }    }

        System.out.println();    

            /**

        // 3. Iterate over entries (key-value pairs)     * 🗺️ Demonstrates Map interface implementations

        System.out.println("Entries:");     */

        for (Map.Entry<String, Integer> entry : scores.entrySet()) {    public static void demonstrateMapOperations() {

            System.out.printf("  %s: %d%n", entry.getKey(), entry.getValue());        System.out.println("\n🗺️ MAP OPERATIONS");

        }        System.out.println("-".repeat(18));

                

        // 4. Using forEach (Java 8+)        // HashMap - Key-value pairs, no order guarantee, O(1) operations

        System.out.println("Using forEach:");        System.out.println("🔸 HashMap Examples:");

        scores.forEach((subject, score) ->         Map<String, Integer> hashMap = new HashMap<>();

            System.out.printf("  %s: %d%s%n", subject, score, score >= 90 ? " ⭐" : ""));        

                // Adding key-value pairs

        // Map utility methods        hashMap.put("Apple", 10);

        System.out.println("\n🛠️ Map Utility Methods:");        hashMap.put("Banana", 5);

                hashMap.put("Orange", 8);

        // getOrDefault        hashMap.put("Apple", 15); // Updates existing key

        int defaultScore = scores.getOrDefault("Art", 0);        

        System.out.printf("Art score (with default): %d%n", defaultScore);        System.out.printf("HashMap: %s%n", hashMap);

                System.out.printf("Value for 'Apple': %d%n", hashMap.get("Apple"));

        // putIfAbsent        System.out.printf("Contains key 'Banana': %b%n", hashMap.containsKey("Banana"));

        scores.putIfAbsent("Art", 85);        System.out.printf("Contains value 5: %b%n", hashMap.containsValue(5));

        System.out.printf("After putIfAbsent: %s%n", scores);        

                // Safe access methods

        // compute methods        System.out.printf("Get with default: %d%n", hashMap.getOrDefault("Grape", 0));

        scores.compute("Math", (key, value) -> value + 5); // Add 5 bonus points        

        System.out.printf("After compute (Math +5): %s%n", scores);        // Compute methods (Java 8+)

                hashMap.compute("Apple", (key, value) -> value != null ? value + 5 : 5);

        scores.computeIfAbsent("Geography", key -> 78);        System.out.printf("After compute on Apple: %s%n", hashMap);

        System.out.printf("After computeIfAbsent: %s%n", scores);        

                hashMap.computeIfAbsent("Grape", key -> 3);

        // merge method        System.out.printf("After computeIfAbsent for Grape: %s%n", hashMap);

        scores.merge("Science", 10, Integer::sum); // Add 10 to existing value        

        System.out.printf("After merge: %s%n", scores);        // TreeMap - Sorted by keys

                System.out.println("\n🔸 TreeMap Examples:");

        // Practical example: Word frequency counter        Map<String, String> treeMap = new TreeMap<>();

        System.out.println("\n💼 Practical Example - Word Frequency:");        

        String text = "java is great java is powerful java is versatile";        treeMap.put("Zebra", "Striped animal");

        Map<String, Integer> wordCount = new HashMap<>();        treeMap.put("Apple", "Fruit");

                treeMap.put("Dog", "Pet animal");

        for (String word : text.split(" ")) {        treeMap.put("Car", "Vehicle");

            wordCount.merge(word, 1, Integer::sum);        

        }        System.out.printf("TreeMap (sorted by keys): %s%n", treeMap);

                

        System.out.printf("Word frequencies: %s%n", wordCount);        // TreeMap specific operations (NavigableMap)

    }        TreeMap<String, String> navigableMap = (TreeMap<String, String>) treeMap;

            System.out.printf("First key: %s%n", navigableMap.firstKey());

    /**        System.out.printf("Last key: %s%n", navigableMap.lastKey());

     * 🚶 Demonstrates Queue implementations - FIFO and priority ordering        System.out.printf("Keys before 'Dog': %s%n", navigableMap.headMap("Dog").keySet());

     */        System.out.printf("Keys after 'Dog': %s%n", navigableMap.tailMap("Dog").keySet());

    public static void demonstrateQueueImplementations() {        

        System.out.println("\n🚶 QUEUE IMPLEMENTATIONS");        // LinkedHashMap - Maintains insertion order

        System.out.println("-".repeat(24));        System.out.println("\n🔸 LinkedHashMap Examples:");

                Map<Integer, String> linkedHashMap = new LinkedHashMap<>();

        // ArrayDeque - Most efficient queue implementation        

        System.out.println("🔸 ArrayDeque - Double-ended Queue:");        linkedHashMap.put(3, "Three");

        Queue<String> arrayDeque = new ArrayDeque<>();        linkedHashMap.put(1, "One");

                linkedHashMap.put(2, "Two");

        // Queue operations (FIFO)        

        arrayDeque.offer("First");   // Add to rear        System.out.printf("LinkedHashMap (insertion order): %s%n", linkedHashMap);

        arrayDeque.offer("Second");        

        arrayDeque.offer("Third");        // Map iteration methods

        arrayDeque.offer("Fourth");        System.out.println("\n🔄 Map Iteration:");

                Map<String, Integer> fruits = new HashMap<>();

        System.out.printf("Queue: %s%n", arrayDeque);        fruits.put("Apple", 10);

        System.out.printf("Peek (front): %s%n", arrayDeque.peek());        fruits.put("Banana", 5);

        System.out.printf("Poll (remove front): %s%n", arrayDeque.poll());        fruits.put("Orange", 8);

        System.out.printf("After poll: %s%n", arrayDeque);        

                System.out.println("Iterate through entries:");

        // Deque operations (both ends)        for (Map.Entry<String, Integer> entry : fruits.entrySet()) {

        Deque<String> deque = new ArrayDeque<>();            System.out.printf("  %s: %d%n", entry.getKey(), entry.getValue());

        deque.addFirst("Front");        }

        deque.addLast("Back");        

        deque.addFirst("New Front");        System.out.println("Iterate through keys:");

        deque.addLast("New Back");        for (String key : fruits.keySet()) {

                    System.out.printf("  %s%n", key);

        System.out.printf("Deque: %s%n", deque);        }

        System.out.printf("Remove first: %s%n", deque.removeFirst());        

        System.out.printf("Remove last: %s%n", deque.removeLast());        System.out.println("Iterate through values:");

        System.out.printf("Final deque: %s%n", deque);        for (Integer value : fruits.values()) {

                    System.out.printf("  %d%n", value);

        // PriorityQueue - Natural ordering or custom comparator        }

        System.out.println("\n🔸 PriorityQueue - Heap-based Priority:");        

        Queue<Integer> priorityQueue = new PriorityQueue<>();        // Java 8 forEach

                System.out.println("Java 8 forEach:");

        // Add elements (will be ordered by natural ordering)        fruits.forEach((key, value) -> System.out.printf("  %s -> %d%n", key, value));

        priorityQueue.addAll(Arrays.asList(30, 10, 50, 20, 40));        

        System.out.printf("PriorityQueue: %s%n", priorityQueue);        // Merge operation (Java 8+)

                System.out.println("\n🔧 Merge Operations:");

        System.out.println("Polling elements (sorted order):");        Map<String, Integer> inventory1 = new HashMap<>();

        while (!priorityQueue.isEmpty()) {        inventory1.put("Apple", 10);

            System.out.printf("  Poll: %d%n", priorityQueue.poll());        inventory1.put("Banana", 5);

        }        

                Map<String, Integer> inventory2 = new HashMap<>();

        // PriorityQueue with custom comparator (max heap)        inventory2.put("Apple", 15);

        System.out.println("\n🔸 PriorityQueue - Custom Comparator (Max Heap):");        inventory2.put("Orange", 8);

        Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());        

                System.out.printf("Inventory 1: %s%n", inventory1);

        maxHeap.addAll(Arrays.asList(30, 10, 50, 20, 40));        System.out.printf("Inventory 2: %s%n", inventory2);

        System.out.printf("Max Heap: %s%n", maxHeap);        

                // Merge inventories by summing values

        System.out.println("Polling from max heap:");        for (Map.Entry<String, Integer> entry : inventory2.entrySet()) {

        while (!maxHeap.isEmpty()) {            inventory1.merge(entry.getKey(), entry.getValue(), Integer::sum);

            System.out.printf("  Poll: %d%n", maxHeap.poll());        }

        }        

                System.out.printf("Merged inventory: %s%n", inventory1);

        // Practical example: Task scheduler with priorities    }

        System.out.println("\n💼 Practical Example - Task Scheduler:");    

            /**

        class Task implements Comparable<Task> {     * 📥 Demonstrates Queue and Deque operations

            String name;     */

            int priority; // Lower number = higher priority    public static void demonstrateQueueOperations() {

                    System.out.println("\n📥 QUEUE OPERATIONS");

            Task(String name, int priority) {        System.out.println("-".repeat(20));

                this.name = name;        

                this.priority = priority;        // Queue interface operations

            }        System.out.println("🔸 Queue Interface Methods:");

                    Queue<String> queue = new LinkedList<>();

            @Override        

            public int compareTo(Task other) {        // Add elements (offer is preferred over add for capacity-restricted queues)

                return Integer.compare(this.priority, other.priority);        queue.offer("First");

            }        queue.offer("Second");

                    queue.offer("Third");

            @Override        

            public String toString() {        System.out.printf("Queue: %s%n", queue);

                return String.format("%s(P%d)", name, priority);        System.out.printf("Size: %d%n", queue.size());

            }        

        }        // Examine head without removing

                System.out.printf("Peek (head): %s%n", queue.peek());

        Queue<Task> taskQueue = new PriorityQueue<>();        System.out.printf("Element (head): %s%n", queue.element()); // Throws exception if empty

        taskQueue.offer(new Task("Email", 3));        

        taskQueue.offer(new Task("Critical Bug Fix", 1));        // Remove elements (poll is preferred over remove)

        taskQueue.offer(new Task("Documentation", 5));        System.out.printf("Poll (remove head): %s%n", queue.poll());

        taskQueue.offer(new Task("Code Review", 2));        System.out.printf("Queue after poll: %s%n", queue);

        taskQueue.offer(new Task("Meeting Prep", 4));        

                // PriorityQueue - Heap-based priority queue

        System.out.println("Task execution order:");        System.out.println("\n🔸 PriorityQueue Examples:");

        while (!taskQueue.isEmpty()) {        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();

            Task task = taskQueue.poll();        

            System.out.printf("  Executing: %s%n", task);        priorityQueue.offer(5);

        }        priorityQueue.offer(2);

    }        priorityQueue.offer(8);

            priorityQueue.offer(1);

    /**        

     * 🔄 Demonstrates Iterator patterns and enhanced for loops        System.out.printf("PriorityQueue: %s%n", priorityQueue);

     */        System.out.println("Polling elements (in priority order):");

    public static void demonstrateIteratorPatterns() {        while (!priorityQueue.isEmpty()) {

        System.out.println("\n🔄 ITERATOR PATTERNS");            System.out.printf("  Polled: %d%n", priorityQueue.poll());

        System.out.println("-".repeat(20));        }

                

        List<String> languages = Arrays.asList("Java", "Python", "JavaScript", "C++", "Go");        // Custom priority with Comparator

                System.out.println("\n🔸 Custom Priority (String length):");

        // 1. Enhanced for loop (for-each) - Recommended for read-only iteration        PriorityQueue<String> stringPriorityQueue = new PriorityQueue<>(

        System.out.println("🔸 Enhanced For Loop (for-each):");            Comparator.comparing(String::length)

        for (String language : languages) {        );

            System.out.printf("  Language: %s%n", language);        

        }        stringPriorityQueue.offer("Long string");

                stringPriorityQueue.offer("Short");

        // 2. Traditional Iterator        stringPriorityQueue.offer("A");

        System.out.println("\n🔸 Iterator Interface:");        stringPriorityQueue.offer("Medium");

        Iterator<String> iterator = languages.iterator();        

        while (iterator.hasNext()) {        System.out.println("Polling by string length (shortest first):");

            String language = iterator.next();        while (!stringPriorityQueue.isEmpty()) {

            System.out.printf("  Language: %s%n", language);            System.out.printf("  Polled: '%s'%n", stringPriorityQueue.poll());

            // iterator.remove(); // Can safely remove during iteration        }

        }        

                // Deque (Double-ended queue) - ArrayDeque

        // 3. ListIterator - bidirectional iteration for Lists        System.out.println("\n🔸 Deque (ArrayDeque) Examples:");

        System.out.println("\n🔸 ListIterator (bidirectional):");        Deque<String> deque = new ArrayDeque<>();

        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));        

        ListIterator<Integer> listIterator = numbers.listIterator();        // Add to both ends

                deque.addFirst("Middle");

        System.out.print("Forward: ");        deque.addFirst("First");

        while (listIterator.hasNext()) {        deque.addLast("Last");

            System.out.print(listIterator.next() + " ");        

        }        System.out.printf("Deque: %s%n", deque);

        System.out.println();        

                // Access both ends

        System.out.print("Backward: ");        System.out.printf("First: %s, Last: %s%n", deque.peekFirst(), deque.peekLast());

        while (listIterator.hasPrevious()) {        

            System.out.print(listIterator.previous() + " ");        // Remove from both ends

        }        System.out.printf("Remove first: %s%n", deque.removeFirst());

        System.out.println();        System.out.printf("Remove last: %s%n", deque.removeLast());

                System.out.printf("Deque after removals: %s%n", deque);

        // 4. Traditional for loop with index        

        System.out.println("\n🔸 Traditional For Loop (with index):");        // Use as Stack (LIFO)

        for (int i = 0; i < languages.size(); i++) {        System.out.println("\n🔸 Using Deque as Stack:");

            System.out.printf("  [%d]: %s%n", i, languages.get(i));        Deque<Integer> stack = new ArrayDeque<>();

        }        

                // Push elements

        // 5. Stream forEach (Java 8+)        stack.push(1);

        System.out.println("\n🔸 Stream forEach:");        stack.push(2);

        languages.stream()        stack.push(3);

                .filter(lang -> lang.length() > 4)        

                .forEach(lang -> System.out.printf("  Long name: %s%n", lang));        System.out.printf("Stack: %s%n", stack);

                

        // Safe removal during iteration        // Pop elements (LIFO order)

        System.out.println("\n🔸 Safe Element Removal:");        System.out.println("Popping elements:");

        List<Integer> numbersToModify = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));        while (!stack.isEmpty()) {

        System.out.printf("Original: %s%n", numbersToModify);            System.out.printf("  Popped: %d%n", stack.pop());

                }

        // Remove even numbers using iterator    }

        Iterator<Integer> removalIterator = numbersToModify.iterator();    

        while (removalIterator.hasNext()) {    /**

            Integer number = removalIterator.next();     * 🛠️ Demonstrates Collections utility class methods

            if (number % 2 == 0) {     */

                removalIterator.remove(); // Safe removal    public static void demonstrateCollectionsUtilities() {

            }        System.out.println("\n🛠️ COLLECTIONS UTILITIES");

        }        System.out.println("-".repeat(28));

        System.out.printf("After removing even numbers: %s%n", numbersToModify);        

                List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9, 3));

        // Using removeIf (Java 8+) - more concise        System.out.printf("Original list: %s%n", numbers);

        List<Integer> moreNumbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));        

        moreNumbers.removeIf(n -> n % 2 == 0);        // Sorting

        System.out.printf("Using removeIf: %s%n", moreNumbers);        System.out.println("\n🔧 Sorting Operations:");

                Collections.sort(numbers);

        // Iteration best practices        System.out.printf("Sorted ascending: %s%n", numbers);

        System.out.println("\n💡 Iteration Best Practices:");        

        System.out.println("• Use enhanced for loop for read-only iteration");        Collections.sort(numbers, Collections.reverseOrder());

        System.out.println("• Use Iterator for safe removal during iteration");        System.out.printf("Sorted descending: %s%n", numbers);

        System.out.println("• Use ListIterator for bidirectional iteration");        

        System.out.println("• Use Stream API for functional-style processing");        // Searching

        System.out.println("• Avoid modifying collection size during for-each loop");        System.out.println("\n🔍 Searching Operations:");

    }        Collections.sort(numbers); // Must be sorted for binary search

            int index = Collections.binarySearch(numbers, 5);

    /**        System.out.printf("Binary search for 5: index %d%n", index);

     * 🛠️ Demonstrates Collections utility class methods        

     */        // Min/Max

    public static void demonstrateCollectionUtilities() {        System.out.printf("Min: %d, Max: %d%n", 

        System.out.println("\n🛠️ COLLECTIONS UTILITIES");                         Collections.min(numbers), Collections.max(numbers));

        System.out.println("-".repeat(25));        

                // Shuffling and rotating

        // Collections.sort()        System.out.println("\n🎲 Shuffling and Rotating:");

        System.out.println("🔸 Sorting:");        Collections.shuffle(numbers);

        List<String> fruits = new ArrayList<>(Arrays.asList("Banana", "Apple", "Cherry", "Date"));        System.out.printf("Shuffled: %s%n", numbers);

        System.out.printf("Original: %s%n", fruits);        

                Collections.rotate(numbers, 2);

        Collections.sort(fruits);        System.out.printf("Rotated right by 2: %s%n", numbers);

        System.out.printf("Sorted: %s%n", fruits);        

                Collections.rotate(numbers, -3);

        Collections.sort(fruits, Collections.reverseOrder());        System.out.printf("Rotated left by 3: %s%n", numbers);

        System.out.printf("Reverse sorted: %s%n", fruits);        

                // Reversing

        // Custom sorting        Collections.reverse(numbers);

        Collections.sort(fruits, Comparator.comparing(String::length));        System.out.printf("Reversed: %s%n", numbers);

        System.out.printf("Sorted by length: %s%n", fruits);        

                // Fill and replace

        // Collections.shuffle()        System.out.println("\n🔄 Fill and Replace:");

        System.out.println("\n🔸 Shuffling:");        List<String> words = new ArrayList<>(Arrays.asList("apple", "banana", "apple", "orange"));

        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));        System.out.printf("Original words: %s%n", words);

        System.out.printf("Original: %s%n", numbers);        

                Collections.replaceAll(words, "apple", "APPLE");

        Collections.shuffle(numbers);        System.out.printf("After replacing 'apple' with 'APPLE': %s%n", words);

        System.out.printf("Shuffled: %s%n", numbers);        

                Collections.fill(words, "EMPTY");

        // Collections.reverse()        System.out.printf("After filling with 'EMPTY': %s%n", words);

        Collections.reverse(numbers);        

        System.out.printf("Reversed: %s%n", numbers);        // Frequency

                System.out.println("\n📊 Frequency Analysis:");

        // Collections.rotate()        List<String> colors = Arrays.asList("red", "blue", "red", "green", "blue", "red");

        Collections.rotate(numbers, 3);        System.out.printf("Colors: %s%n", colors);

        System.out.printf("Rotated by 3: %s%n", numbers);        System.out.printf("Frequency of 'red': %d%n", Collections.frequency(colors, "red"));

                System.out.printf("Frequency of 'blue': %d%n", Collections.frequency(colors, "blue"));

        // Collections.fill()        

        System.out.println("\n🔸 Fill and Replace:");        // Creating different types of collections

        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E"));        System.out.println("\n🏭 Factory Methods:");

        System.out.printf("Original: %s%n", list);        

                // Immutable collections

        Collections.fill(list, "X");        List<String> immutableList = Collections.unmodifiableList(

        System.out.printf("After fill: %s%n", list);            new ArrayList<>(Arrays.asList("A", "B", "C"))

                );

        // Collections.replaceAll()        System.out.printf("Unmodifiable list: %s%n", immutableList);

        List<String> words = new ArrayList<>(Arrays.asList("cat", "dog", "cat", "bird", "cat"));        

        System.out.printf("Before replace: %s%n", words);        // Singleton collections

        Collections.replaceAll(words, "cat", "kitten");        Set<String> singleton = Collections.singleton("OnlyElement");

        System.out.printf("After replace: %s%n", words);        System.out.printf("Singleton set: %s%n", singleton);

                

        // Collections.binarySearch()        // Empty collections

        System.out.println("\n🔸 Searching:");        List<String> emptyList = Collections.emptyList();

        List<Integer> sortedNumbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70);        Set<String> emptySet = Collections.emptySet();

        int index = Collections.binarySearch(sortedNumbers, 40);        Map<String, String> emptyMap = Collections.emptyMap();

        System.out.printf("Binary search for 40: index %d%n", index);        

                System.out.printf("Empty collections - List: %s, Set: %s, Map: %s%n", 

        index = Collections.binarySearch(sortedNumbers, 35);                         emptyList, emptySet, emptyMap);

        System.out.printf("Binary search for 35 (not found): %d (insertion point: %d)%n",         

                         index, -index - 1);        // Synchronized collections

                System.out.println("\n🔒 Synchronized Collections:");

        // Collections.min() and max()        List<String> syncList = Collections.synchronizedList(new ArrayList<>());

        System.out.println("\n🔸 Min/Max:");        Set<String> syncSet = Collections.synchronizedSet(new HashSet<>());

        List<Integer> values = Arrays.asList(45, 12, 89, 3, 67, 23);        Map<String, String> syncMap = Collections.synchronizedMap(new HashMap<>());

        System.out.printf("Values: %s%n", values);        

        System.out.printf("Min: %d, Max: %d%n", Collections.min(values), Collections.max(values));        System.out.println("Created synchronized wrappers for thread-safe access");

                

        // Collections.frequency()        // Checked collections (compile-time type safety at runtime)

        System.out.println("\n🔸 Frequency:");        System.out.println("\n✅ Checked Collections:");

        List<String> letters = Arrays.asList("A", "B", "A", "C", "A", "B", "D");        List<String> checkedList = Collections.checkedList(new ArrayList<>(), String.class);

        System.out.printf("Letters: %s%n", letters);        checkedList.add("Valid string");

        System.out.printf("Frequency of 'A': %d%n", Collections.frequency(letters, "A"));        System.out.printf("Checked list: %s%n", checkedList);

            }

        // Collections.disjoint()    

        System.out.println("\n🔸 Set Operations:");    /**

        List<Integer> set1 = Arrays.asList(1, 2, 3, 4);     * ⚡ Demonstrates performance characteristics of different collections

        List<Integer> set2 = Arrays.asList(5, 6, 7, 8);     */

        List<Integer> set3 = Arrays.asList(3, 4, 5, 6);    public static void demonstratePerformanceComparison() {

                System.out.println("\n⚡ PERFORMANCE COMPARISON");

        System.out.printf("Set1: %s, Set2: %s%n", set1, set2);        System.out.println("-".repeat(30));

        System.out.printf("Disjoint (no common elements): %b%n", Collections.disjoint(set1, set2));        

        System.out.printf("Set1 and Set3 disjoint: %b%n", Collections.disjoint(set1, set3));        System.out.println("🏁 Performance Characteristics:");

                System.out.println();

        // Immutable collections        

        System.out.println("\n🔸 Immutable Collections:");        System.out.println("📋 List Implementations:");

        List<String> mutableList = new ArrayList<>(Arrays.asList("One", "Two", "Three"));        System.out.println("┌─────────────┬──────────────┬──────────────┬──────────────┐");

        List<String> immutableList = Collections.unmodifiableList(mutableList);        System.out.println("│ Operation   │ ArrayList    │ LinkedList   │ Vector       │");

                System.out.println("├─────────────┼──────────────┼──────────────┼──────────────┤");

        System.out.printf("Immutable list: %s%n", immutableList);        System.out.println("│ Get(index)  │ O(1)         │ O(n)         │ O(1)         │");

        try {        System.out.println("│ Add(end)    │ O(1)*        │ O(1)         │ O(1)*        │");

            immutableList.add("Four"); // This will throw exception        System.out.println("│ Add(middle) │ O(n)         │ O(n)         │ O(n)         │");

        } catch (UnsupportedOperationException e) {        System.out.println("│ Remove      │ O(n)         │ O(n)         │ O(n)         │");

            System.out.println("Cannot modify unmodifiable list!");        System.out.println("│ Thread Safe │ No           │ No           │ Yes          │");

        }        System.out.println("└─────────────┴──────────────┴──────────────┴──────────────┘");

                System.out.println("* Amortized time complexity");

        // Synchronized collections        

        System.out.println("\n🔸 Synchronized Collections:");        System.out.println("\n🎯 Set Implementations:");

        List<String> syncList = Collections.synchronizedList(new ArrayList<>());        System.out.println("┌─────────────┬──────────────┬──────────────┬──────────────┐");

        Set<String> syncSet = Collections.synchronizedSet(new HashSet<>());        System.out.println("│ Operation   │ HashSet      │ TreeSet      │ LinkedHashSet│");

        Map<String, Integer> syncMap = Collections.synchronizedMap(new HashMap<>());        System.out.println("├─────────────┼──────────────┼──────────────┼──────────────┤");

                System.out.println("│ Add/Remove  │ O(1)*        │ O(log n)     │ O(1)*        │");

        System.out.println("Synchronized collections created for thread safety");        System.out.println("│ Contains    │ O(1)*        │ O(log n)     │ O(1)*        │");

        System.out.println("💡 For better performance, consider java.util.concurrent collections");        System.out.println("│ Ordering    │ No           │ Sorted       │ Insertion    │");

    }        System.out.println("│ Null values │ One allowed  │ Not allowed  │ One allowed  │");

            System.out.println("└─────────────┴──────────────┴──────────────┴──────────────┘");

    /**        System.out.println("* Average case, O(n) worst case");

     * 📊 Compares performance of different collection implementations        

     */        System.out.println("\n🗺️ Map Implementations:");

    public static void demonstratePerformanceComparison() {        System.out.println("┌─────────────┬──────────────┬──────────────┬──────────────┐");

        System.out.println("\n📊 PERFORMANCE COMPARISON");        System.out.println("│ Operation   │ HashMap      │ TreeMap      │ LinkedHashMap│");

        System.out.println("-".repeat(28));        System.out.println("├─────────────┼──────────────┼──────────────┼──────────────┤");

                System.out.println("│ Get/Put     │ O(1)*        │ O(log n)     │ O(1)*        │");

        int size = 100000;        System.out.println("│ Remove      │ O(1)*        │ O(log n)     │ O(1)*        │");

                System.out.println("│ Ordering    │ No           │ Sorted keys  │ Insertion    │");

        System.out.println("🔸 List Performance (100k elements):");        System.out.println("│ Null keys   │ One allowed  │ Not allowed  │ One allowed  │");

                System.out.println("└─────────────┴──────────────┴──────────────┴──────────────┘");

        // ArrayList performance        

        long start = System.nanoTime();        // Simple benchmark

        List<Integer> arrayList = new ArrayList<>();        System.out.println("\n⏱️ Simple Benchmark (10,000 operations):");

        for (int i = 0; i < size; i++) {        int size = 10000;

            arrayList.add(i);        

        }        // ArrayList vs LinkedList for random access

        long arrayListTime = System.nanoTime() - start;        List<Integer> arrayList = new ArrayList<>();

                List<Integer> linkedList = new LinkedList<>();

        // LinkedList performance        

        start = System.nanoTime();        // Fill lists

        List<Integer> linkedList = new LinkedList<>();        for (int i = 0; i < size; i++) {

        for (int i = 0; i < size; i++) {            arrayList.add(i);

            linkedList.add(i);            linkedList.add(i);

        }        }

        long linkedListTime = System.nanoTime() - start;        

                // Benchmark random access

        System.out.printf("ArrayList add: %.2f ms%n", arrayListTime / 1_000_000.0);        long startTime = System.nanoTime();

        System.out.printf("LinkedList add: %.2f ms%n", linkedListTime / 1_000_000.0);        for (int i = 0; i < 1000; i++) {

                    arrayList.get(size / 2);

        // Random access performance        }

        start = System.nanoTime();        long arrayListTime = System.nanoTime() - startTime;

        for (int i = 0; i < 1000; i++) {        

            arrayList.get(i * 50);        startTime = System.nanoTime();

        }        for (int i = 0; i < 1000; i++) {

        long arrayListAccess = System.nanoTime() - start;            linkedList.get(size / 2);

                }

        start = System.nanoTime();        long linkedListTime = System.nanoTime() - startTime;

        for (int i = 0; i < 1000; i++) {        

            linkedList.get(i * 50);        System.out.printf("Random access (1000x middle element):%n");

        }        System.out.printf("  ArrayList: %.3f ms%n", arrayListTime / 1_000_000.0);

        long linkedListAccess = System.nanoTime() - start;        System.out.printf("  LinkedList: %.3f ms%n", linkedListTime / 1_000_000.0);

                System.out.printf("  ArrayList is %.1fx faster%n", 

        System.out.printf("ArrayList random access: %.2f ms%n", arrayListAccess / 1_000_000.0);                         (double) linkedListTime / arrayListTime);

        System.out.printf("LinkedList random access: %.2f ms%n", linkedListAccess / 1_000_000.0);        

                System.out.println("\n💡 Selection Guidelines:");

        System.out.println("\n🔸 Set Performance:");        System.out.println("• Use ArrayList for frequent random access");

                System.out.println("• Use LinkedList for frequent insertions/deletions in middle");

        // Set performance comparison        System.out.println("• Use HashSet for fast lookups without order");

        Set<Integer> hashSet = new HashSet<>();        System.out.println("• Use TreeSet when you need sorted elements");

        Set<Integer> treeSet = new TreeSet<>();        System.out.println("• Use HashMap for key-value mapping without order");

                System.out.println("• Use TreeMap when you need sorted keys");

        start = System.nanoTime();    }

        for (int i = 0; i < 10000; i++) {    

            hashSet.add(i);    /**

        }     * 🔒 Demonstrates thread safety considerations

        long hashSetTime = System.nanoTime() - start;     */

            public static void demonstrateThreadSafety() {

        start = System.nanoTime();        System.out.println("\n🔒 THREAD SAFETY");

        for (int i = 0; i < 10000; i++) {        System.out.println("-".repeat(18));

            treeSet.add(i);        

        }        System.out.println("⚠️ Thread-Safety Status:");

        long treeSetTime = System.nanoTime() - start;        System.out.println("❌ NOT Thread-Safe:");

                System.out.println("  • ArrayList, LinkedList");

        System.out.printf("HashSet add (10k): %.2f ms%n", hashSetTime / 1_000_000.0);        System.out.println("  • HashSet, TreeSet, LinkedHashSet");

        System.out.printf("TreeSet add (10k): %.2f ms%n", treeSetTime / 1_000_000.0);        System.out.println("  • HashMap, TreeMap, LinkedHashMap");

                System.out.println("  • ArrayDeque, PriorityQueue");

        System.out.println("\n💡 Performance Guidelines:");        

        System.out.println("• ArrayList: Best for random access, iterations");        System.out.println("\n✅ Thread-Safe (Legacy):");

        System.out.println("• LinkedList: Best for frequent insertions/deletions");        System.out.println("  • Vector, Stack");

        System.out.println("• HashSet: Fastest for contains(), add(), remove()");        System.out.println("  • Hashtable");

        System.out.println("• TreeSet: Use when you need sorted order");        System.out.println("  • Collections.synchronizedXxx() wrappers");

        System.out.println("• HashMap: Fastest for key-based access");        

        System.out.println("• TreeMap: Use when you need sorted keys");        System.out.println("\n🚀 Modern Thread-Safe (java.util.concurrent):");

    }        System.out.println("  • ConcurrentHashMap");

            System.out.println("  • CopyOnWriteArrayList");

    /**        System.out.println("  • BlockingQueue implementations");

     * 💼 Real-world examples using collections        

     */        // Demonstrate synchronized wrappers

    public static void demonstrateRealWorldExamples() {        System.out.println("\n🔧 Synchronized Wrappers:");

        System.out.println("\n💼 REAL-WORLD EXAMPLES");        List<String> unsafeList = new ArrayList<>();

        System.out.println("-".repeat(25));        List<String> safeList = Collections.synchronizedList(unsafeList);

                

        // Example 1: Student Grade Management System        safeList.add("Thread-safe element");

        System.out.println("🎓 Student Grade Management:");        System.out.printf("Synchronized list: %s%n", safeList);

                

        class Student {        System.out.println("⚠️ Note: Manual synchronization needed for iteration:");

            String name;        System.out.println("synchronized(safeList) {");

            Map<String, Integer> grades;        System.out.println("    for (String item : safeList) {");

                    System.out.println("        // process item");

            Student(String name) {        System.out.println("    }");

                this.name = name;        System.out.println("}");

                this.grades = new HashMap<>();        

            }        // ConcurrentHashMap example

                    System.out.println("\n🔧 ConcurrentHashMap:");

            void addGrade(String subject, int grade) {        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();

                grades.put(subject, grade);        concurrentMap.put("key1", 1);

            }        concurrentMap.put("key2", 2);

                    

            double getAverageGrade() {        // Atomic operations

                if (grades.isEmpty()) return 0.0;        concurrentMap.compute("key1", (key, value) -> value != null ? value + 1 : 1);

                return grades.values().stream().mapToInt(Integer::intValue).average().orElse(0.0);        System.out.printf("ConcurrentHashMap: %s%n", concurrentMap);

            }        

                    System.out.println("\n💡 Best Practices:");

            @Override        System.out.println("• Use concurrent collections from java.util.concurrent package");

            public String toString() {        System.out.println("• Avoid legacy synchronized collections (Vector, Hashtable)");

                return String.format("%s (Avg: %.1f)", name, getAverageGrade());        System.out.println("• Use Collections.synchronizedXxx() sparingly");

            }        System.out.println("• Consider immutable collections for thread safety");

        }    }

            

        List<Student> students = new ArrayList<>();    /**

             * 🎨 Demonstrates custom collection implementations

        Student alice = new Student("Alice");     */

        alice.addGrade("Math", 95);    public static void demonstrateCustomCollections() {

        alice.addGrade("Science", 87);        System.out.println("\n🎨 CUSTOM COLLECTIONS");

        alice.addGrade("English", 92);        System.out.println("-".repeat(25));

                

        Student bob = new Student("Bob");        System.out.println("🔧 Custom Comparators:");

        bob.addGrade("Math", 78);        

        bob.addGrade("Science", 85);        // Custom Person class with different sorting strategies

        bob.addGrade("English", 89);        List<Person> people = Arrays.asList(

                    new Person("Alice", 30),

        students.add(alice);            new Person("Bob", 25),

        students.add(bob);            new Person("Charlie", 35),

                    new Person("Diana", 28)

        System.out.println("Students:");        );

        students.forEach(System.out::println);        

                System.out.printf("Original list: %s%n", people);

        // Sort by average grade        

        students.sort((s1, s2) -> Double.compare(s2.getAverageGrade(), s1.getAverageGrade()));        // Sort by name

        System.out.println("Sorted by average grade:");        List<Person> sortedByName = new ArrayList<>(people);

        students.forEach(System.out::println);        Collections.sort(sortedByName, Comparator.comparing(Person::getName));

                System.out.printf("Sorted by name: %s%n", sortedByName);

        // Example 2: Shopping Cart        

        System.out.println("\n🛒 Shopping Cart System:");        // Sort by age

                List<Person> sortedByAge = new ArrayList<>(people);

        class Product {        Collections.sort(sortedByAge, Comparator.comparingInt(Person::getAge));

            String name;        System.out.printf("Sorted by age: %s%n", sortedByAge);

            double price;        

                    // Sort by age descending, then by name

            Product(String name, double price) {        List<Person> sortedComplex = new ArrayList<>(people);

                this.name = name;        Collections.sort(sortedComplex, 

                this.price = price;            Comparator.comparingInt(Person::getAge).reversed()

            }                     .thenComparing(Person::getName));

                    System.out.printf("Sorted by age (desc), then name: %s%n", sortedComplex);

            @Override        

            public String toString() {        // Custom collection with specific behavior

                return String.format("%s ($%.2f)", name, price);        System.out.println("\n🏗️ Custom Collection Implementation:");

            }        

                    // Example: LimitedSizeList - automatically removes oldest elements

            @Override        LimitedSizeList<String> limitedList = new LimitedSizeList<>(3);

            public boolean equals(Object obj) {        

                if (this == obj) return true;        limitedList.add("First");

                if (obj == null || getClass() != obj.getClass()) return false;        limitedList.add("Second");

                Product product = (Product) obj;        limitedList.add("Third");

                return Double.compare(product.price, price) == 0 && Objects.equals(name, product.name);        System.out.printf("Limited list (capacity 3): %s%n", limitedList);

            }        

                    limitedList.add("Fourth"); // Should remove "First"

            @Override        limitedList.add("Fifth");  // Should remove "Second"

            public int hashCode() {        System.out.printf("After adding more elements: %s%n", limitedList);

                return Objects.hash(name, price);        

            }        System.out.println("\n📈 Benefits of Custom Collections:");

        }        System.out.println("• Encapsulate specific business logic");

                System.out.println("• Provide type-safe operations");

        Map<Product, Integer> cart = new LinkedHashMap<>(); // Maintains insertion order        System.out.println("• Optimize for specific use cases");

                System.out.println("• Maintain invariants automatically");

        Product laptop = new Product("Laptop", 999.99);    }

        Product mouse = new Product("Mouse", 25.99);    

        Product keyboard = new Product("Keyboard", 79.99);    // ========================================

            // HELPER CLASSES

        // Add items to cart    // ========================================

        cart.put(laptop, 1);    

        cart.put(mouse, 2);    /**

        cart.put(keyboard, 1);     * Simple Person class for demonstrations

             */

        System.out.println("Shopping Cart:");    static class Person {

        double total = 0;        private String name;

        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {        private int age;

            Product product = entry.getKey();        

            int quantity = entry.getValue();        public Person(String name, int age) {

            double subtotal = product.price * quantity;            this.name = name;

            total += subtotal;            this.age = age;

                    }

            System.out.printf("  %s x%d = $%.2f%n", product, quantity, subtotal);        

        }        public String getName() { return name; }

        System.out.printf("Total: $%.2f%n", total);        public int getAge() { return age; }

                

        // Example 3: Event Planning System        @Override

        System.out.println("\n🎉 Event Planning System:");        public boolean equals(Object obj) {

                    if (this == obj) return true;

        Map<String, Set<String>> eventAttendees = new HashMap<>();            if (obj == null || getClass() != obj.getClass()) return false;

                    Person person = (Person) obj;

        eventAttendees.put("Java Conference", new HashSet<>(Arrays.asList("Alice", "Bob", "Charlie")));            return age == person.age && Objects.equals(name, person.name);

        eventAttendees.put("Spring Workshop", new HashSet<>(Arrays.asList("Alice", "Diana", "Eve")));        }

        eventAttendees.put("Code Review Meeting", new HashSet<>(Arrays.asList("Bob", "Charlie", "Frank")));        

                @Override

        // Find people attending multiple events        public int hashCode() {

        Map<String, Integer> attendanceCount = new HashMap<>();            return Objects.hash(name, age);

        for (Set<String> attendees : eventAttendees.values()) {        }

            for (String attendee : attendees) {        

                attendanceCount.merge(attendee, 1, Integer::sum);        @Override

            }        public String toString() {

        }            return String.format("%s(%d)", name, age);

                }

        System.out.println("Event attendance:");    }

        eventAttendees.forEach((event, attendees) ->     

            System.out.printf("  %s: %s%n", event, attendees));    /**

             * Custom collection that maintains a maximum size

        System.out.println("Attendance frequency:");     */

        attendanceCount.entrySet().stream()    static class LimitedSizeList<E> extends ArrayList<E> {

            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())        private final int maxSize;

            .forEach(entry -> System.out.printf("  %s: %d events%n", entry.getKey(), entry.getValue()));        

                public LimitedSizeList(int maxSize) {

        System.out.println("\n✨ Collections Framework Summary:");            this.maxSize = maxSize;

        System.out.println("• Choose the right collection for your use case");        }

        System.out.println("• Consider performance characteristics");        

        System.out.println("• Use generics for type safety");        @Override

        System.out.println("• Leverage utility methods in Collections class");        public boolean add(E element) {

        System.out.println("• Prefer immutable collections when possible");            boolean added = super.add(element);

        System.out.println("• Use concurrent collections for thread safety");            while (size() > maxSize) {

    }                remove(0); // Remove oldest element

}            }
            return added;
        }
        
        @Override
        public void add(int index, E element) {
            super.add(index, element);
            while (size() > maxSize) {
                remove(0);
            }
        }
        
        public int getMaxSize() {
            return maxSize;
        }
    }
}