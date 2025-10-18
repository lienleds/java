package com.javalearning.advanced;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.*;
import java.util.stream.*;

/**
 * 🚀 Advanced Java Features Demo - Modern Java Programming
 * 
 * This class demonstrates advanced Java language features:
 * - Generics (type parameters, wildcards, type erasure)
 * - Lambda expressions and method references
 * - Stream API and functional programming
 * - Optional for null-safe programming
 * - Functional interfaces and method references
 * - CompletableFuture for asynchronous programming
 * - Modern Java syntax and best practices
 * 
 * @author Java Learning Repository
 * @version 1.0
 */
public class AdvancedFeaturesDemo {
    
    public static void main(String[] args) {
        System.out.println("🚀 ADVANCED JAVA FEATURES DEMO");
        System.out.println("=".repeat(50));
        
        demonstrateGenerics();
        demonstrateLambdaExpressions();
        demonstrateStreamAPI();
        demonstrateOptional();
        demonstrateFunctionalInterfaces();
        demonstrateMethodReferences();
        demonstrateCollectors();
        demonstrateCompletableFuture();
        demonstrateModernJavaSyntax();
        
        System.out.println("\n✅ Advanced Features Demo Completed!");
        System.out.println("🎓 You've mastered modern Java programming!");
    }
    
    /**
     * 🧬 Demonstrates Generics - Type parameters and type safety
     */
    public static void demonstrateGenerics() {
        System.out.println("\n🧬 GENERICS");
        System.out.println("-".repeat(15));
        
        System.out.println("🔸 Basic Generic Classes:");
        
        // Generic Box class
        class Box<T> {
            private T content;
            
            public void put(T item) {
                this.content = item;
            }
            
            public T get() {
                return content;
            }
            
            public boolean isEmpty() {
                return content == null;
            }
            
            @Override
            public String toString() {
                return "Box{" + (content != null ? content.toString() : "empty") + "}";
            }
        }
        
        // Using generic Box with different types
        Box<String> stringBox = new Box<>();
        stringBox.put("Hello Generics!");
        System.out.printf("String box: %s%n", stringBox);
        
        Box<Integer> integerBox = new Box<>();
        integerBox.put(42);
        System.out.printf("Integer box: %s%n", integerBox);
        
        Box<List<String>> listBox = new Box<>();
        listBox.put(Arrays.asList("Item1", "Item2", "Item3"));
        System.out.printf("List box: %s%n", listBox);
        
        // Generic methods
        System.out.println("\n🔸 Generic Methods:");
        
        System.out.printf("Swap array: %s%n", Arrays.toString(swap(new String[]{"A", "B"}, 0, 1)));
        System.out.printf("Swap array: %s%n", Arrays.toString(swap(new Integer[]{1, 2, 3}, 0, 2)));
        
        // Bounded type parameters
        System.out.println("\n🔸 Bounded Type Parameters:");
        
        class NumberBox<T extends Number> {
            private T number;
            
            public NumberBox(T number) {
                this.number = number;
            }
            
            public double getDoubleValue() {
                return number.doubleValue(); // Can call Number methods
            }
            
            public T getNumber() {
                return number;
            }
            
            @Override
            public String toString() {
                return String.format("NumberBox{%s (%.2f)}", number, getDoubleValue());
            }
        }
        
        NumberBox<Integer> intBox = new NumberBox<>(100);
        NumberBox<Double> doubleBox = new NumberBox<>(3.14159);
        
        System.out.printf("Integer NumberBox: %s%n", intBox);
        System.out.printf("Double NumberBox: %s%n", doubleBox);
        
        // Wildcards
        System.out.println("\n🔸 Wildcards:");
        
        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5);
        List<Double> doubles = Arrays.asList(1.1, 2.2, 3.3);
        
        System.out.printf("Sum of integers: %.2f%n", calculateSum(integers));
        System.out.printf("Sum of doubles: %.2f%n", calculateSum(doubles));
        
        // Producer-Consumer wildcards (PECS principle)
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3));
        List<Number> numberList = new ArrayList<>();
        
        copyFromProducer(numbers, numberList); // Producer extends
        System.out.printf("Copied numbers: %s%n", numberList);
        
        List<Object> objectList = new ArrayList<>();
        copyToConsumer(numbers, objectList); // Consumer super
        System.out.printf("Consumer list: %s%n", objectList);
        
        // Generic inheritance and type erasure
        System.out.println("\n🔸 Type Erasure and Raw Types:");
        System.out.println("💡 Generics exist only at compile time - erased at runtime");
        System.out.println("💡 Raw types (without <>) are discouraged but allowed for backward compatibility");
        
        @SuppressWarnings("rawtypes") // Raw type warning suppressed for demo
        List rawList = new ArrayList();
        @SuppressWarnings("unchecked")
        boolean added = rawList.add("String in raw list");
        System.out.printf("Raw list usage possible but not recommended: %s%n", rawList);
    }
    
    // Generic method example
    public static <T> T[] swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        return array;
    }
    
    // Bounded wildcard example
    public static double calculateSum(List<? extends Number> numbers) {
        return numbers.stream().mapToDouble(Number::doubleValue).sum();
    }
    
    // PECS (Producer extends, Consumer super) examples
    public static <T> void copyFromProducer(List<? extends T> producer, List<T> destination) {
        for (T item : producer) {
            destination.add(item);
        }
    }
    
    public static <T> void copyToConsumer(List<T> source, List<? super T> consumer) {
        for (T item : source) {
            consumer.add(item);
        }
    }
    
    /**
     * 🎭 Demonstrates Lambda Expressions - Functional programming in Java
     */
    public static void demonstrateLambdaExpressions() {
        System.out.println("\n🎭 LAMBDA EXPRESSIONS");
        System.out.println("-".repeat(20));
        
        System.out.println("🔸 Basic Lambda Syntax:");
        
        // Before lambdas (anonymous inner classes)
        Runnable oldStyle = new Runnable() {
            @Override
            public void run() {
                System.out.println("  Old style Runnable");
            }
        };
        oldStyle.run();
        
        // With lambdas
        Runnable newStyle = () -> System.out.println("  Lambda Runnable");
        newStyle.run();
        
        // Comparator examples
        System.out.println("\n🔸 Lambda with Comparator:");
        List<String> names = new ArrayList<>(Arrays.asList("Alice", "Bob", "Charlie", "Diana"));
        
        System.out.printf("Original: %s%n", names);
        
        // Sort by length using lambda
        names.sort((s1, s2) -> Integer.compare(s1.length(), s2.length()));
        System.out.printf("Sorted by length: %s%n", names);
        
        // Sort alphabetically (method reference)
        names.sort(String::compareTo);
        System.out.printf("Sorted alphabetically: %s%n", names);
        
        // Lambda expressions with different parameter counts
        System.out.println("\n🔸 Lambda Parameter Variations:");
        
        // No parameters
        Supplier<String> noParams = () -> "No parameters lambda";
        System.out.printf("No params: %s%n", noParams.get());
        
        // One parameter (parentheses optional)
        Function<String, String> oneParam = s -> s.toUpperCase();
        System.out.printf("One param: %s%n", oneParam.apply("hello"));
        
        // Multiple parameters
        BinaryOperator<Integer> twoParams = (a, b) -> a + b;
        System.out.printf("Two params: %d%n", twoParams.apply(10, 20));
        
        // Block lambda with multiple statements
        Function<String, String> blockLambda = (String input) -> {
            String upper = input.toUpperCase();
            String reversed = new StringBuilder(upper).reverse().toString();
            return "Processed: " + reversed;
        };
        System.out.printf("Block lambda: %s%n", blockLambda.apply("hello"));
        
        // Capturing variables (effectively final)
        System.out.println("\n🔸 Variable Capture:");
        String prefix = "Result: ";
        Function<String, String> capturingLambda = s -> prefix + s; // prefix must be effectively final
        System.out.printf("Capturing lambda: %s%n", capturingLambda.apply("Success"));
        
        // Custom functional interface
        System.out.println("\n🔸 Custom Functional Interface:");
        
        @FunctionalInterface
        interface Calculator {
            double calculate(double a, double b);
            
            // Default and static methods allowed
            default String getDescription() {
                return "A calculator interface";
            }
        }
        
        Calculator addition = (a, b) -> a + b;
        Calculator multiplication = (a, b) -> a * b;
        Calculator power = Math::pow; // Method reference
        
        System.out.printf("Addition: %.2f%n", addition.calculate(5, 3));
        System.out.printf("Multiplication: %.2f%n", multiplication.calculate(5, 3));
        System.out.printf("Power: %.2f%n", power.calculate(5, 3));
        System.out.printf("Description: %s%n", addition.getDescription());
    }
    
    /**
     * 🌊 Demonstrates Stream API - Functional data processing
     */
    public static void demonstrateStreamAPI() {
        System.out.println("\n🌊 STREAM API");
        System.out.println("-".repeat(15));
        
        // Sample data
        List<Person> people = Arrays.asList(
            new Person("Alice", 30, "Engineer"),
            new Person("Bob", 25, "Designer"),
            new Person("Charlie", 35, "Manager"),
            new Person("Diana", 28, "Engineer"),
            new Person("Eve", 32, "Designer"),
            new Person("Frank", 27, "Engineer")
        );
        
        System.out.println("🔸 Basic Stream Operations:");
        System.out.printf("All people: %s%n", people);
        
        // Filter and collect
        List<Person> engineers = people.stream()
            .filter(p -> "Engineer".equals(p.profession))
            .collect(Collectors.toList());
        System.out.printf("Engineers only: %s%n", engineers);
        
        // Map transformation
        List<String> names = people.stream()
            .map(Person::getName)
            .collect(Collectors.toList());
        System.out.printf("Names only: %s%n", names);
        
        // Filter, map, and limit
        List<String> youngNames = people.stream()
            .filter(p -> p.age < 30)
            .map(Person::getName)
            .limit(2)
            .collect(Collectors.toList());
        System.out.printf("First 2 young people names: %s%n", youngNames);
        
        System.out.println("\n🔸 Stream Aggregations:");
        
        // Count
        long engineerCount = people.stream()
            .filter(p -> "Engineer".equals(p.profession))
            .count();
        System.out.printf("Number of engineers: %d%n", engineerCount);
        
        // Average age
        double averageAge = people.stream()
            .mapToInt(Person::getAge)
            .average()
            .orElse(0.0);
        System.out.printf("Average age: %.1f%n", averageAge);
        
        // Min and Max
        Optional<Person> youngest = people.stream()
            .min(Comparator.comparing(Person::getAge));
        youngest.ifPresent(p -> System.out.printf("Youngest person: %s%n", p));
        
        Optional<Person> oldest = people.stream()
            .max(Comparator.comparing(Person::getAge));
        oldest.ifPresent(p -> System.out.printf("Oldest person: %s%n", p));
        
        System.out.println("\n🔸 Advanced Stream Operations:");
        
        // Grouping by profession
        Map<String, List<Person>> byProfession = people.stream()
            .collect(Collectors.groupingBy(Person::getProfession));
        System.out.println("Grouped by profession:");
        byProfession.forEach((profession, personList) -> 
            System.out.printf("  %s: %s%n", profession, 
                personList.stream().map(Person::getName).collect(Collectors.toList())));
        
        // Partitioning (special case of grouping - boolean result)
        Map<Boolean, List<Person>> partitioned = people.stream()
            .collect(Collectors.partitioningBy(p -> p.age >= 30));
        System.out.println("Partitioned by age >= 30:");
        System.out.printf("  30 and older: %s%n", 
            partitioned.get(true).stream().map(Person::getName).collect(Collectors.toList()));
        System.out.printf("  Under 30: %s%n", 
            partitioned.get(false).stream().map(Person::getName).collect(Collectors.toList()));
        
        // Parallel streams
        System.out.println("\n🔸 Parallel Streams:");
        List<Integer> numbers = IntStream.rangeClosed(1, 1000)
            .boxed()
            .collect(Collectors.toList());
        
        long start = System.nanoTime();
        long sequentialSum = numbers.stream()
            .mapToLong(Integer::longValue)
            .sum();
        long sequentialTime = System.nanoTime() - start;
        
        start = System.nanoTime();
        long parallelSum = numbers.parallelStream()
            .mapToLong(Integer::longValue)
            .sum();
        long parallelTime = System.nanoTime() - start;
        
        System.out.printf("Sequential sum: %d (%.3f ms)%n", sequentialSum, sequentialTime / 1_000_000.0);
        System.out.printf("Parallel sum: %d (%.3f ms)%n", parallelSum, parallelTime / 1_000_000.0);
        
        // Infinite streams
        System.out.println("\n🔸 Infinite Streams:");
        
        // Generate fibonacci sequence
        List<Integer> fibonacci = Stream.iterate(new int[]{0, 1}, arr -> new int[]{arr[1], arr[0] + arr[1]})
            .limit(10)
            .map(arr -> arr[0])
            .collect(Collectors.toList());
        System.out.printf("First 10 Fibonacci numbers: %s%n", fibonacci);
        
        // Random numbers
        List<Integer> randomNumbers = new Random().ints(5, 1, 100)
            .boxed()
            .collect(Collectors.toList());
        System.out.printf("5 random numbers (1-99): %s%n", randomNumbers);
        
        System.out.println("\n💡 Stream Best Practices:");
        System.out.println("• Streams are lazy - operations only execute when terminal operation is called");
        System.out.println("• Use parallel streams for CPU-intensive operations on large datasets");
        System.out.println("• Avoid side effects in stream operations");
        System.out.println("• Prefer method references over lambda expressions when possible");
        System.out.println("• Don't reuse streams - create new streams for each pipeline");
    }
    
    /**
     * 📦 Demonstrates Optional - Null-safe programming
     */
    public static void demonstrateOptional() {
        System.out.println("\n📦 OPTIONAL");
        System.out.println("-".repeat(12));
        
        System.out.println("🔸 Creating Optional:");
        
        // Different ways to create Optional
        Optional<String> empty = Optional.empty();
        Optional<String> nonEmpty = Optional.of("Hello Optional");
        Optional<String> nullable = Optional.ofNullable(null);
        Optional<String> nullableWithValue = Optional.ofNullable("Not null");
        
        System.out.printf("Empty: %s%n", empty);
        System.out.printf("Non-empty: %s%n", nonEmpty);
        System.out.printf("Nullable (null): %s%n", nullable);
        System.out.printf("Nullable (not null): %s%n", nullableWithValue);
        
        System.out.println("\n🔸 Checking and Retrieving Values:");
        
        // isPresent() and isEmpty()
        System.out.printf("Empty is present: %b%n", empty.isPresent());
        System.out.printf("Empty is empty: %b%n", empty.isEmpty());
        System.out.printf("Non-empty is present: %b%n", nonEmpty.isPresent());
        
        // get() - use with caution (can throw NoSuchElementException)
        if (nonEmpty.isPresent()) {
            System.out.printf("Value with get(): %s%n", nonEmpty.get());
        }
        
        // orElse() - provide default value
        System.out.printf("Empty with default: %s%n", empty.orElse("Default Value"));
        System.out.printf("Non-empty with default: %s%n", nonEmpty.orElse("Default Value"));
        
        // orElseGet() - provide supplier for default value (lazy evaluation)
        System.out.printf("Empty with supplier: %s%n", empty.orElseGet(() -> "Supplied Default"));
        
        // orElseThrow() - throw exception if empty
        try {
            empty.orElseThrow(() -> new IllegalStateException("Optional was empty!"));
        } catch (IllegalStateException e) {
            System.out.printf("Exception thrown: %s%n", e.getMessage());
        }
        
        System.out.println("\n🔸 Functional Operations:");
        
        Optional<String> message = Optional.of("Hello World");
        
        // ifPresent() - execute action if value is present
        message.ifPresent(s -> System.out.printf("Message present: %s%n", s));
        
        // ifPresentOrElse() - execute action if present, else run alternative
        empty.ifPresentOrElse(
            s -> System.out.printf("Has value: %s%n", s),
            () -> System.out.println("No value present, running alternative action")
        );
        
        // map() - transform the value if present
        Optional<Integer> messageLength = message.map(String::length);
        System.out.printf("Message length: %s%n", messageLength);
        
        // flatMap() - flatten nested optionals
        Optional<String> upperCase = message.flatMap(s -> 
            s.isEmpty() ? Optional.empty() : Optional.of(s.toUpperCase()));
        System.out.printf("Upper case: %s%n", upperCase);
        
        // filter() - filter based on predicate
        Optional<String> longMessage = message.filter(s -> s.length() > 5);
        System.out.printf("Long message: %s%n", longMessage);
        
        Optional<String> shortMessage = message.filter(s -> s.length() <= 5);
        System.out.printf("Short message: %s%n", shortMessage);
        
        System.out.println("\n🔸 Chaining Operations:");
        
        // Complex chain of optional operations
        List<Person> people = Arrays.asList(
            new Person("Alice", 30, "Engineer"),
            new Person("Bob", 25, "Designer")
        );
        
        Optional<String> result = findPersonByName(people, "Alice")
            .filter(p -> p.age >= 18)
            .map(Person::getProfession)
            .map(String::toUpperCase);
        
        System.out.printf("Chained result: %s%n", result);
        
        // or() - provide alternative Optional if empty (Java 9+)
        Optional<String> primary = Optional.empty();
        Optional<String> secondary = Optional.of("Secondary value");
        Optional<String> combined = primary.or(() -> secondary);
        System.out.printf("Combined optional: %s%n", combined);
        
        System.out.println("\n💡 Optional Best Practices:");
        System.out.println("• Don't use Optional for fields, parameters, or collections");
        System.out.println("• Use Optional as return type for methods that might not return a value");
        System.out.println("• Avoid Optional.get() - use orElse(), orElseGet(), or ifPresent()");
        System.out.println("• Don't create Optional of Optional (use flatMap instead)");
        System.out.println("• Prefer Optional.empty() over Optional.ofNullable(null)");
    }
    
    private static Optional<Person> findPersonByName(List<Person> people, String name) {
        return people.stream()
            .filter(p -> p.name.equals(name))
            .findFirst();
    }
    
    /**
     * 🎯 Demonstrates Functional Interfaces - Building blocks of functional programming
     */
    public static void demonstrateFunctionalInterfaces() {
        System.out.println("\n🎯 FUNCTIONAL INTERFACES");
        System.out.println("-".repeat(25));
        
        System.out.println("🔸 Built-in Functional Interfaces:");
        
        // Supplier<T> - supplies a value, no input
        Supplier<String> stringSupplier = () -> "Supplied String";
        Supplier<Integer> randomSupplier = () -> new Random().nextInt(100);
        
        System.out.printf("String supplier: %s%n", stringSupplier.get());
        System.out.printf("Random supplier: %d%n", randomSupplier.get());
        
        // Consumer<T> - accepts a value, no return
        Consumer<String> printConsumer = System.out::println;
        Consumer<String> upperCaseConsumer = s -> System.out.println("UPPER: " + s.toUpperCase());
        
        System.out.println("String consumer:");
        printConsumer.accept("  Normal text");
        upperCaseConsumer.accept("  lower text");
        
        // Function<T, R> - takes input T, returns R
        Function<String, Integer> lengthFunction = String::length;
        Function<Integer, String> doubleToString = i -> "Number: " + (i * 2);
        
        System.out.printf("Length function: %d%n", lengthFunction.apply("Hello"));
        System.out.printf("Double to string: %s%n", doubleToString.apply(21));
        
        // Predicate<T> - takes input T, returns boolean
        Predicate<String> isLong = s -> s.length() > 5;
        Predicate<String> startsWithH = s -> s.startsWith("H");
        
        String test = "Hello World";
        System.out.printf("'%s' is long: %b%n", test, isLong.test(test));
        System.out.printf("'%s' starts with H: %b%n", test, startsWithH.test(test));
        
        // Combining predicates
        Predicate<String> longAndStartsWithH = isLong.and(startsWithH);
        System.out.printf("'%s' is long AND starts with H: %b%n", test, longAndStartsWithH.test(test));
        
        System.out.println("\n🔸 Specialized Functional Interfaces:");
        
        // Primitive specializations (avoid boxing/unboxing)
        IntSupplier intSupplier = () -> 42;
        IntConsumer intConsumer = i -> System.out.printf("  Consuming int: %d%n", i);
        IntFunction<String> intToString = i -> "Integer: " + i;
        IntPredicate isEven = i -> i % 2 == 0;
        
        System.out.printf("Int supplier: %d%n", intSupplier.getAsInt());
        intConsumer.accept(100);
        System.out.printf("Int to string: %s%n", intToString.apply(50));
        System.out.printf("Is 50 even: %b%n", isEven.test(50));
        
        // Binary operators
        BinaryOperator<String> stringConcatenator = (s1, s2) -> s1 + " " + s2;
        BinaryOperator<Integer> maxOperator = Integer::max;
        
        System.out.printf("String concatenation: %s%n", 
            stringConcatenator.apply("Hello", "World"));
        System.out.printf("Max of 10 and 20: %d%n", maxOperator.apply(10, 20));
        
        // UnaryOperator<T> - special case of Function<T, T>
        UnaryOperator<String> toUpperCase = String::toUpperCase;
        UnaryOperator<Integer> square = i -> i * i;
        
        System.out.printf("To upper case: %s%n", toUpperCase.apply("hello"));
        System.out.printf("Square of 5: %d%n", square.apply(5));
        
        System.out.println("\n🔸 Custom Functional Interfaces:");
        
        // Custom functional interface
        @FunctionalInterface
        interface TriFunction<T, U, V, R> {
            R apply(T t, U u, V v);
            
            // Default methods are allowed
            default String description() {
                return "A function that takes three arguments";
            }
        }
        
        TriFunction<String, Integer, Boolean, String> formatter = 
            (name, age, isAdult) -> String.format("%s is %d years old (%s)", 
                name, age, isAdult ? "adult" : "minor");
        
        System.out.printf("Custom tri-function: %s%n", 
            formatter.apply("Alice", 25, true));
        System.out.printf("Description: %s%n", formatter.description());
        
        System.out.println("\n🔸 Function Composition:");
        
        // Composing functions
        Function<String, String> addPrefix = s -> "Mr. " + s;
        Function<String, String> addSuffix = s -> s + " Jr.";
        
        // compose() - applies the argument function first
        Function<String, String> composed1 = addPrefix.compose(addSuffix);
        System.out.printf("Compose (suffix then prefix): %s%n", 
            composed1.apply("John"));
        
        // andThen() - applies this function first, then the argument
        Function<String, String> composed2 = addPrefix.andThen(addSuffix);
        System.out.printf("AndThen (prefix then suffix): %s%n", 
            composed2.apply("John"));
        
        System.out.println("\n💡 Functional Interface Guidelines:");
        System.out.println("• Use @FunctionalInterface annotation for clarity");
        System.out.println("• Prefer existing functional interfaces over custom ones");
        System.out.println("• Use primitive specializations to avoid boxing overhead");
        System.out.println("• Compose simple functions to create complex behavior");
        System.out.println("• Function interfaces enable powerful functional programming patterns");
    }
    
    /**
     * 🔗 Demonstrates Method References - Shorthand for lambda expressions
     */
    public static void demonstrateMethodReferences() {
        System.out.println("\n🔗 METHOD REFERENCES");
        System.out.println("-".repeat(22));
        
        List<String> names = Arrays.asList("alice", "bob", "charlie", "diana");
        System.out.printf("Original names: %s%n", names);
        
        System.out.println("\n🔸 Static Method References:");
        
        // Class::staticMethod
        List<String> upperCaseNames = names.stream()
            .map(String::toUpperCase) // equivalent to s -> s.toUpperCase()
            .collect(Collectors.toList());
        System.out.printf("Uppercase (method reference): %s%n", upperCaseNames);
        
        // Parsing numbers using static method reference
        List<String> numberStrings = Arrays.asList("1", "2", "3", "4", "5");
        List<Integer> numbers = numberStrings.stream()
            .map(Integer::parseInt) // equivalent to s -> Integer.parseInt(s)
            .collect(Collectors.toList());
        System.out.printf("Parsed numbers: %s%n", numbers);
        
        System.out.println("\n🔸 Instance Method References:");
        
        // object::instanceMethod
        StringBuilder sb = new StringBuilder();
        Consumer<String> appender = sb::append; // equivalent to s -> sb.append(s)
        names.forEach(appender);
        System.out.printf("Appended string: %s%n", sb.toString());
        
        // Class::instanceMethod (called on parameter)
        names.stream()
            .map(String::length) // equivalent to s -> s.length()
            .forEach(System.out::println);
        
        System.out.println("\n🔸 Constructor References:");
        
        // Class::new
        Supplier<StringBuilder> sbSupplier = StringBuilder::new; // equivalent to () -> new StringBuilder()
        StringBuilder newSb = sbSupplier.get();
        System.out.printf("New StringBuilder: '%s'%n", newSb.toString());
        
        // Constructor with parameters
        Function<String, StringBuilder> sbWithInitial = StringBuilder::new; // equivalent to s -> new StringBuilder(s)
        StringBuilder initializedSb = sbWithInitial.apply("Initial content");
        System.out.printf("Initialized StringBuilder: '%s'%n", initializedSb.toString());
        
        // Creating objects from strings
        List<Person> people = names.stream()
            .map(name -> new Person(name, 25, "Unknown")) // Could be Person::new if constructor matches
            .collect(Collectors.toList());
        System.out.printf("Created people: %s%n", 
            people.stream().map(Person::getName).collect(Collectors.toList()));
        
        System.out.println("\n🔸 Array Constructor References:");
        
        // Type[]::new
        IntFunction<String[]> stringArrayCreator = String[]::new; // equivalent to size -> new String[size]
        String[] stringArray = stringArrayCreator.apply(5);
        System.out.printf("Created string array of length: %d%n", stringArray.length);
        
        // Using with streams
        String[] nameArray = names.stream()
            .toArray(String[]::new); // equivalent to size -> new String[size]
        System.out.printf("Names as array: %s%n", Arrays.toString(nameArray));
        
        System.out.println("\n🔸 Bound vs Unbound Method References:");
        
        String testString = "Hello World";
        
        // Bound method reference (instance already known)
        Supplier<String> boundReference = testString::toUpperCase; // bound to testString
        System.out.printf("Bound reference result: %s%n", boundReference.get());
        
        // Unbound method reference (instance provided as parameter)
        Function<String, String> unboundReference = String::toUpperCase; // unbound, takes string as parameter
        System.out.printf("Unbound reference result: %s%n", unboundReference.apply("hello world"));
        
        System.out.println("\n🔸 Method Reference with Multiple Parameters:");
        
        // Binary operator using method reference
        BinaryOperator<String> concatenator = String::concat; // equivalent to (s1, s2) -> s1.concat(s2)
        System.out.printf("Concatenation: %s%n", concatenator.apply("Hello ", "World"));
        
        // Comparator using method references
        List<Person> personList = Arrays.asList(
            new Person("Alice", 30, "Engineer"),
            new Person("Bob", 25, "Designer"),
            new Person("Charlie", 35, "Manager")
        );
        
        // Sort by age using method reference
        personList.sort(Comparator.comparing(Person::getAge));
        System.out.printf("Sorted by age: %s%n", 
            personList.stream().map(Person::getName).collect(Collectors.toList()));
        
        // Sort by name length, then by name
        personList.sort(Comparator.comparing((Person p) -> p.getName().length())
                                 .thenComparing(Person::getName));
        System.out.printf("Sorted by name length, then name: %s%n", 
            personList.stream().map(Person::getName).collect(Collectors.toList()));
        
        System.out.println("\n💡 Method Reference Best Practices:");
        System.out.println("• Use method references when they make code more readable");
        System.out.println("• Prefer method references over lambda expressions for simple method calls");
        System.out.println("• Method references are more concise and often more performant");
        System.out.println("• They clearly express the intent of calling an existing method");
        System.out.println("• IDE can easily navigate to the referenced method");
    }
    
    /**
     * 📊 Demonstrates Collectors - Powerful stream termination operations
     */
    public static void demonstrateCollectors() {
        System.out.println("\n📊 COLLECTORS");
        System.out.println("-".repeat(15));
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 30, "Engineer"),
            new Person("Bob", 25, "Designer"),
            new Person("Charlie", 35, "Engineer"),
            new Person("Diana", 28, "Designer"),
            new Person("Eve", 32, "Manager"),
            new Person("Frank", 27, "Engineer")
        );
        
        System.out.println("🔸 Basic Collectors:");
        
        // toList(), toSet(), toMap()
        List<String> namesList = people.stream()
            .map(Person::getName)
            .collect(Collectors.toList());
        System.out.printf("Names list: %s%n", namesList);
        
        Set<String> professionsSet = people.stream()
            .map(Person::getProfession)
            .collect(Collectors.toSet());
        System.out.printf("Unique professions: %s%n", professionsSet);
        
        Map<String, Integer> nameAgeMap = people.stream()
            .collect(Collectors.toMap(Person::getName, Person::getAge));
        System.out.printf("Name-age map: %s%n", nameAgeMap);
        
        System.out.println("\n🔸 Grouping Collectors:");
        
        // groupingBy()
        Map<String, List<Person>> byProfession = people.stream()
            .collect(Collectors.groupingBy(Person::getProfession));
        System.out.println("Grouped by profession:");
        byProfession.forEach((prof, personList) -> 
            System.out.printf("  %s: %s%n", prof, 
                personList.stream().map(Person::getName).collect(Collectors.toList())));
        
        // groupingBy with downstream collector
        Map<String, Long> countByProfession = people.stream()
            .collect(Collectors.groupingBy(Person::getProfession, Collectors.counting()));
        System.out.printf("Count by profession: %s%n", countByProfession);
        
        Map<String, Double> avgAgeByProfession = people.stream()
            .collect(Collectors.groupingBy(Person::getProfession, 
                Collectors.averagingInt(Person::getAge)));
        System.out.println("Average age by profession:");
        avgAgeByProfession.forEach((prof, avg) -> 
            System.out.printf("  %s: %.1f years%n", prof, avg));
        
        // Multi-level grouping
        Map<String, Map<Boolean, List<Person>>> complexGrouping = people.stream()
            .collect(Collectors.groupingBy(Person::getProfession,
                Collectors.partitioningBy(p -> p.getAge() >= 30)));
        System.out.println("Multi-level grouping (profession -> age >= 30):");
        complexGrouping.forEach((prof, ageMap) -> {
            System.out.printf("  %s:%n", prof);
            ageMap.forEach((isOld, personList) -> 
                System.out.printf("    %s 30: %s%n", 
                    isOld ? ">=" : "<", 
                    personList.stream().map(Person::getName).collect(Collectors.toList())));
        });
        
        System.out.println("\n🔸 Partitioning Collectors:");
        
        // partitioningBy()
        Map<Boolean, List<Person>> partitionedByAge = people.stream()
            .collect(Collectors.partitioningBy(p -> p.getAge() >= 30));
        System.out.println("Partitioned by age >= 30:");
        System.out.printf("  30 and older: %s%n", 
            partitionedByAge.get(true).stream().map(Person::getName).collect(Collectors.toList()));
        System.out.printf("  Under 30: %s%n", 
            partitionedByAge.get(false).stream().map(Person::getName).collect(Collectors.toList()));
        
        System.out.println("\n🔸 Statistical Collectors:");
        
        // Numeric statistics
        IntSummaryStatistics ageStats = people.stream()
            .collect(Collectors.summarizingInt(Person::getAge));
        System.out.printf("Age statistics: %s%n", ageStats);
        System.out.printf("  Count: %d, Sum: %d, Average: %.1f, Min: %d, Max: %d%n",
            ageStats.getCount(), ageStats.getSum(), ageStats.getAverage(),
            ageStats.getMin(), ageStats.getMax());
        
        // Individual statistical collectors
        double averageAge = people.stream()
            .collect(Collectors.averagingInt(Person::getAge));
        int totalAge = people.stream()
            .collect(Collectors.summingInt(Person::getAge));
        System.out.printf("Average age: %.1f, Total age: %d%n", averageAge, totalAge);
        
        System.out.println("\n🔸 Joining Collectors:");
        
        // joining()
        String allNames = people.stream()
            .map(Person::getName)
            .collect(Collectors.joining());
        System.out.printf("All names joined: %s%n", allNames);
        
        String namesWithComma = people.stream()
            .map(Person::getName)
            .collect(Collectors.joining(", "));
        System.out.printf("Names with comma: %s%n", namesWithComma);
        
        String fancyNames = people.stream()
            .map(Person::getName)
            .collect(Collectors.joining(", ", "[", "]"));
        System.out.printf("Fancy names: %s%n", fancyNames);
        
        System.out.println("\n🔸 Reduction Collectors:");
        
        // reducing()
        Optional<Person> oldestPerson = people.stream()
            .collect(Collectors.reducing(BinaryOperator.maxBy(Comparator.comparing(Person::getAge))));
        oldestPerson.ifPresent(p -> System.out.printf("Oldest person: %s%n", p));
        
        // Custom reduction
        String allNamesCustom = people.stream()
            .map(Person::getName)
            .collect(Collectors.reducing("", 
                name -> name + " ", 
                String::concat));
        System.out.printf("Custom reduction result: '%s'%n", allNamesCustom.trim());
        
        System.out.println("\n🔸 Custom Collectors:");
        
        // Creating custom collector
        Collector<Person, ?, String> personSummaryCollector = Collector.of(
            StringBuilder::new, // supplier
            (sb, person) -> sb.append(person.getName()).append("(").append(person.getAge()).append(") "), // accumulator
            StringBuilder::append, // combiner
            StringBuilder::toString // finisher
        );
        
        String summary = people.stream().collect(personSummaryCollector);
        System.out.printf("Custom collector result: %s%n", summary.trim());
        
        System.out.println("\n💡 Collector Best Practices:");
        System.out.println("• Use appropriate collector for your use case to improve readability");
        System.out.println("• Combine collectors for complex aggregations");
        System.out.println("• Prefer specialized collectors (counting, summingInt) over general reduce");
        System.out.println("• Use parallel streams with collectors that support it");
        System.out.println("• Create custom collectors for reusable complex aggregations");
    }
    
    /**
     * ⚡ Demonstrates CompletableFuture - Asynchronous programming
     */
    public static void demonstrateCompletableFuture() {
        System.out.println("\n⚡ COMPLETABLE FUTURE");
        System.out.println("-".repeat(22));
        
        System.out.println("🔸 Basic CompletableFuture Operations:");
        
        // Simple completed future
        CompletableFuture<String> completedFuture = CompletableFuture.completedFuture("Hello Future!");
        System.out.printf("Completed future: %s%n", completedFuture.join());
        
        // Async computation
        CompletableFuture<Integer> asyncComputation = CompletableFuture.supplyAsync(() -> {
            System.out.println("  Computing in background...");
            try {
                Thread.sleep(1000); // Simulate work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return 42;
        });
        
        System.out.printf("Async result: %d%n", asyncComputation.join());
        
        System.out.println("\n🔸 Chaining Operations:");
        
        // Chain multiple operations
        CompletableFuture<String> chainedFuture = CompletableFuture
            .supplyAsync(() -> "Hello")
            .thenApply(s -> s + " World")
            .thenApply(String::toUpperCase)
            .thenCompose(s -> CompletableFuture.supplyAsync(() -> s + "!"));
        
        System.out.printf("Chained result: %s%n", chainedFuture.join());
        
        // Handling exceptions
        CompletableFuture<String> withExceptionHandling = CompletableFuture
            .supplyAsync(() -> {
                if (Math.random() > 0.5) {
                    throw new RuntimeException("Random failure!");
                }
                return "Success";
            })
            .exceptionally(throwable -> "Failed: " + throwable.getMessage())
            .thenApply(s -> "Result: " + s);
        
        System.out.printf("Exception handling result: %s%n", withExceptionHandling.join());
        
        System.out.println("\n🔸 Combining Futures:");
        
        // Combine two futures
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> "Hello");
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> "World");
        
        CompletableFuture<String> combinedFuture = future1
            .thenCombine(future2, (s1, s2) -> s1 + " " + s2);
        
        System.out.printf("Combined future: %s%n", combinedFuture.join());
        
        // All of - wait for all to complete
        List<CompletableFuture<Integer>> futures = Arrays.asList(
            CompletableFuture.supplyAsync(() -> 1),
            CompletableFuture.supplyAsync(() -> 2),
            CompletableFuture.supplyAsync(() -> 3)
        );
        
        CompletableFuture<List<Integer>> allFutures = CompletableFuture
            .allOf(futures.toArray(new CompletableFuture[0]))
            .thenApply(v -> futures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList()));
        
        System.out.printf("All futures result: %s%n", allFutures.join());
        
        // Any of - complete when any completes
        CompletableFuture<Object> anyFuture = CompletableFuture.anyOf(
            CompletableFuture.supplyAsync(() -> {
                try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                return "Fast";
            }),
            CompletableFuture.supplyAsync(() -> {
                try { Thread.sleep(200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                return "Slow";
            })
        );
        
        System.out.printf("Any future result: %s%n", anyFuture.join());
        
        System.out.println("\n💡 CompletableFuture Best Practices:");
        System.out.println("• Use async methods (*Async) for non-blocking operations");
        System.out.println("• Handle exceptions with exceptionally() or handle()");
        System.out.println("• Use thenCompose() for dependent async operations");
        System.out.println("• Use thenCombine() for independent operations that need both results");
        System.out.println("• Specify custom Executor for better thread pool control");
    }
    
    /**
     * ✨ Demonstrates Modern Java Syntax - Recent language features
     */
    public static void demonstrateModernJavaSyntax() {
        System.out.println("\n✨ MODERN JAVA SYNTAX");
        System.out.println("-".repeat(23));
        
        System.out.println("🔸 Var Keyword (Java 10+):");
        
        // Type inference with var
        var message = "Hello var!"; // inferred as String
        var numbers = List.of(1, 2, 3, 4, 5); // inferred as List<Integer>
        var map = Map.of("key1", "value1", "key2", "value2"); // inferred as Map<String, String>
        
        System.out.printf("Var message: %s%n", message);
        System.out.printf("Var numbers: %s%n", numbers);
        System.out.printf("Var map: %s%n", map);
        
        // Var in loops
        for (var number : numbers) {
            if (number > 3) {
                System.out.printf("  Number > 3: %d%n", number);
            }
        }
        
        System.out.println("\n🔸 Switch Expressions (Java 14+):");
        
        // Traditional switch
        String dayType = "MONDAY";
        String traditionalmessage;
        switch (dayType) {
            case "MONDAY":
            case "TUESDAY":
            case "WEDNESDAY":
            case "THURSDAY":
            case "FRIDAY":
                traditionalmessage = "Weekday";
                break;
            case "SATURDAY":
            case "SUNDAY":
                traditionalmessage = "Weekend";
                break;
            default:
                traditionalmessage = "Unknown";
                break;
        }
        System.out.printf("Traditional switch: %s%n", traditionalmessage);
        
        // Modern switch expression
        var modernMessage = switch (dayType) {
            case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "Weekday";
            case "SATURDAY", "SUNDAY" -> "Weekend";
            default -> "Unknown";
        };
        System.out.printf("Modern switch: %s%n", modernMessage);
        
        // Switch with blocks
        var result = switch (numbers.size()) {
            case 0 -> "Empty";
            case 1 -> "Single";
            default -> {
                var size = numbers.size();
                yield "Multiple (" + size + ")"; // yield keyword for returning from block
            }
        };
        System.out.printf("Switch with block: %s%n", result);
        
        System.out.println("\n🔸 Text Blocks (Java 15+):");
        
        // Traditional string
        String traditionalJson = "{\n" +
            "  \"name\": \"John\",\n" +
            "  \"age\": 30,\n" +
            "  \"city\": \"New York\"\n" +
            "}";
        
        // Text block
        var textBlockJson = """
            {
              "name": "John",
              "age": 30,
              "city": "New York"
            }
            """;
        
        System.out.println("Traditional JSON:");
        System.out.println(traditionalJson);
        System.out.println("Text block JSON:");
        System.out.println(textBlockJson);
        
        // Text block with processing
        var sqlQuery = """
            SELECT p.name, p.age, pr.name as profession
            FROM person p
            JOIN profession pr ON p.profession_id = pr.id
            WHERE p.age >= %d
            ORDER BY p.name
            """.formatted(25); // String formatting
        
        System.out.println("Formatted SQL query:");
        System.out.println(sqlQuery);
        
        System.out.println("\n🔸 Pattern Matching (Java 17+):");
        
        // instanceof with pattern matching
        Object obj = "Hello Pattern Matching";
        
        // Traditional instanceof
        if (obj instanceof String) {
            String str = (String) obj;
            System.out.printf("Traditional instanceof: %s (length: %d)%n", str, str.length());
        }
        
        // Modern instanceof with pattern variable
        if (obj instanceof String str) {
            System.out.printf("Pattern matching instanceof: %s (length: %d)%n", str, str.length());
        }
        
        // More complex pattern matching
        var objects = List.of("Hello", 42, 3.14, List.of(1, 2, 3));
        
        for (var item : objects) {
            var description = switch (item) {
                case String s -> "String: " + s + " (length: " + s.length() + ")";
                case Integer i -> "Integer: " + i + " (even: " + (i % 2 == 0) + ")";
                case Double d -> "Double: " + d + " (> 3: " + (d > 3) + ")";
                case List<?> list -> "List with " + list.size() + " elements";
                default -> "Unknown type: " + item.getClass().getSimpleName();
            };
            System.out.printf("  %s%n", description);
        }
        
        System.out.println("\n🔸 Records (Java 14+):");
        
        // Using the Person record (defined at bottom of class)
        var person = new PersonRecord("Alice", 30, "alice@example.com");
        System.out.printf("Person record: %s%n", person);
        System.out.printf("Name: %s, Age: %d, Email: %s%n", 
            person.name(), person.age(), person.email());
        
        // Records in collections
        var people = List.of(
            new PersonRecord("Alice", 30, "alice@example.com"),
            new PersonRecord("Bob", 25, "bob@example.com"),
            new PersonRecord("Charlie", 35, "charlie@example.com")
        );
        
        var adults = people.stream()
            .filter(p -> p.age() >= 30)
            .map(PersonRecord::name)
            .collect(Collectors.toList());
        
        System.out.printf("Adults: %s%n", adults);
        
        System.out.println("\n🔸 Sealed Classes (Java 17+):");
        
        // Using sealed classes (defined at bottom)
        var shapes = List.of(
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Square(3.0)
        );
        
        for (var shape : shapes) {
            var area = calculateArea(shape);
            System.out.printf("Shape: %s, Area: %.2f%n", shape.getClass().getSimpleName(), area);
        }
        
        System.out.println("\n💡 Modern Java Benefits:");
        System.out.println("• Reduced boilerplate code");
        System.out.println("• Improved type safety");
        System.out.println("• Better readability and maintainability");
        System.out.println("• More expressive and concise syntax");
        System.out.println("• Enhanced pattern matching capabilities");
    }
    
    // Method for sealed class demonstration
    private static double calculateArea(Shape shape) {
        return switch (shape) {
            case Circle(var radius) -> Math.PI * radius * radius;
            case Rectangle(var width, var height) -> width * height;
            case Square(var side) -> side * side;
        };
    }
    
    // ========================================
    // HELPER CLASSES AND RECORDS
    // ========================================
    
    /**
     * Simple Person class for demonstrations
     */
    static class Person {
        final String name;
        final int age;
        final String profession;
        
        Person(String name, int age, String profession) {
            this.name = name;
            this.age = age;
            this.profession = profession;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        public String getProfession() { return profession; }
        
        @Override
        public String toString() {
            return String.format("Person{name='%s', age=%d, profession='%s'}", name, age, profession);
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Person person = (Person) obj;
            return age == person.age && 
                   Objects.equals(name, person.name) && 
                   Objects.equals(profession, person.profession);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(name, age, profession);
        }
    }
    
    /**
     * Record example (Java 14+)
     */
    record PersonRecord(String name, int age, String email) {
        // Compact constructor for validation
        public PersonRecord {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be null or empty");
            }
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative");
            }
            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Invalid email");
            }
        }
        
        // Additional methods can be added
        public boolean isAdult() {
            return age >= 18;
        }
    }
    
    /**
     * Sealed class example (Java 17+)
     */
    sealed interface Shape permits Circle, Rectangle, Square {
    }
    
    record Circle(double radius) implements Shape {
        public Circle {
            if (radius <= 0) {
                throw new IllegalArgumentException("Radius must be positive");
            }
        }
    }
    
    record Rectangle(double width, double height) implements Shape {
        public Rectangle {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Width and height must be positive");
            }
        }
    }
    
    record Square(double side) implements Shape {
        public Square {
            if (side <= 0) {
                throw new IllegalArgumentException("Side must be positive");
            }
        }
    }
}