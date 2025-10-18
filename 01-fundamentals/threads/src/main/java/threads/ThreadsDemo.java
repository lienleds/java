package threads;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.io.File;

/**
 * 🧵 Java Threading and Concurrency Comprehensive Demo
 * =======================================================
 * 
 * This comprehensive demonstration covers all essential aspects of Java threading:
 * 
 * 📚 Core Threading Concepts:
 * • Thread creation (Thread class vs Runnable interface)
 * • Thread lifecycle and states
 * • Thread priorities and daemon threads
 * • Thread interruption and graceful shutdown
 * 
 * 🔒 Synchronization Mechanisms:
 * • Synchronized methods and blocks
 * • Object locks and monitors
 * • Wait/notify/notifyAll communication
 * • Deadlock prevention and detection
 * 
 * 🚀 Modern Concurrency (java.util.concurrent):
 * • Executor framework and thread pools
 * • Callable and Future for results
 * • CountDownLatch and CyclicBarrier
 * • Semaphore for resource control
 * • Atomic variables for thread-safe operations
 * • Concurrent collections (ConcurrentHashMap, etc.)
 * • ReadWriteLock for reader-writer scenarios
 * 
 * 🎯 Practical Threading Patterns:
 * • Producer-Consumer with BlockingQueue
 * • Thread pool management strategies
 * • Task scheduling and execution
 * • Thread-safe singleton patterns
 * • Parallel processing techniques
 * 
 * 🛡️ Best Practices and Anti-patterns:
 * • Thread safety guidelines
 * • Performance considerations
 * • Common pitfalls and solutions
 * • Testing concurrent code
 * 
 * @author Java Learning Series
 * @version 1.0.0
 * @since Java 21
 */
public class ThreadsDemo {

    private static final Logger logger = LoggerFactory.getLogger(ThreadsDemo.class);
    private static final String SEPARATOR = "=".repeat(60);
    private static final String SUB_SEPARATOR = "-".repeat(40);
    
    // Shared resources for demonstrations
    private static volatile boolean running = true;
    private static final Object lockObject = new Object();
    private static final AtomicInteger atomicCounter = new AtomicInteger(0);
    private static final Lock reentrantLock = new ReentrantLock();
    private static final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    
    public static void main(String[] args) {
        // Create demo environment
        File demoDir = new File("threading-demo");
        if (!demoDir.exists()) {
            demoDir.mkdirs();
        }
        logger.info("Demo environment created: {}", demoDir.getName());
        
        System.out.println("🧵 Java Threading and Concurrency Comprehensive Demo");
        System.out.println(SEPARATOR);
        
        try {
            // Core threading demonstrations
            demonstrateThreadCreation();
            printSeparator("THREAD LIFECYCLE AND STATES");
            
            demonstrateThreadLifecycle();
            printSeparator("THREAD SYNCHRONIZATION");
            
            demonstrateSynchronization();
            printSeparator("WAIT-NOTIFY COMMUNICATION");
            
            demonstrateWaitNotify();
            printSeparator("EXECUTOR FRAMEWORK");
            
            demonstrateExecutorFramework();
            printSeparator("CALLABLE AND FUTURE");
            
            demonstrateCallableAndFuture();
            printSeparator("CONCURRENT COLLECTIONS");
            
            demonstrateConcurrentCollections();
            printSeparator("ATOMIC VARIABLES");
            
            demonstrateAtomicVariables();
            printSeparator("LOCKS AND CONDITIONS");
            
            demonstrateLocksAndConditions();
            printSeparator("PRODUCER-CONSUMER PATTERN");
            
            demonstrateProducerConsumer();
            printSeparator("THREAD POOL STRATEGIES");
            
            demonstrateThreadPoolStrategies();
            printSeparator("CONCURRENT UTILITIES");
            
            demonstrateConcurrentUtilities();
            printSeparator("PARALLEL PROCESSING");
            
            demonstrateParallelProcessing();
            printSeparator("BEST PRACTICES AND ANTI-PATTERNS");
            
            demonstrateBestPractices();
            
        } catch (Exception e) {
            logger.error("Demo execution failed", e);
        } finally {
            // Cleanup
            running = false;
            if (demoDir.exists() && demoDir.isDirectory()) {
                String[] entries = demoDir.list();
                if (entries != null) {
                    for (String entry : entries) {
                        new File(demoDir.getPath(), entry).delete();
                    }
                }
                demoDir.delete();
            }
            logger.info("Demo environment cleaned up");
        }
        
        System.out.println();
        System.out.println("🎉 Threading and Concurrency Demo completed successfully!");
        System.out.println("📚 Next: Apply threading concepts in advanced applications");
    }

    /**
     * 1️⃣ THREAD CREATION METHODS
     */
    private static void demonstrateThreadCreation() {
        System.out.println("1️⃣ THREAD CREATION METHODS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🏗️ Different Ways to Create Threads:");
        System.out.println();
        
        // Method 1: Extending Thread class
        System.out.println("📝 Method 1: Extending Thread Class");
        Thread thread1 = new CustomThread("Thread-1");
        thread1.start();
        waitForThread(thread1);
        
        // Method 2: Implementing Runnable interface
        System.out.println("\n📝 Method 2: Implementing Runnable Interface");
        Thread thread2 = new Thread(new CustomRunnable("Runnable-1"));
        thread2.start();
        waitForThread(thread2);
        
        // Method 3: Lambda expression (Java 8+)
        System.out.println("\n📝 Method 3: Lambda Expression (Modern Approach)");
        Thread thread3 = new Thread(() -> {
            String threadName = Thread.currentThread().getName();
            System.out.printf("   🚀 Lambda thread '%s' executing%n", threadName);
            logger.debug("Lambda thread {} started", threadName);
            
            for (int i = 1; i <= 3; i++) {
                System.out.printf("   ⚡ Lambda %s: Step %d%n", threadName, i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            
            System.out.printf("   ✅ Lambda thread '%s' completed%n", threadName);
        }, "Lambda-Thread");
        
        thread3.start();
        waitForThread(thread3);
        
        // Method 4: Anonymous Runnable
        System.out.println("\n📝 Method 4: Anonymous Runnable");
        Thread thread4 = new Thread(new Runnable() {
            @Override
            public void run() {
                String threadName = Thread.currentThread().getName();
                System.out.printf("   🎭 Anonymous thread '%s' executing%n", threadName);
                
                for (int i = 1; i <= 2; i++) {
                    System.out.printf("   ⚡ Anonymous %s: Operation %d%n", threadName, i);
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
                
                System.out.printf("   ✅ Anonymous thread '%s' finished%n", threadName);
            }
        }, "Anonymous-Thread");
        
        thread4.start();
        waitForThread(thread4);
        
        System.out.println("\n💡 Thread Creation Best Practices:");
        System.out.println("   • Prefer Runnable interface over extending Thread");
        System.out.println("   • Use lambda expressions for simple tasks");
        System.out.println("   • Consider thread pools for multiple threads");
        System.out.println("   • Always handle InterruptedException properly");
    }

    /**
     * 2️⃣ THREAD LIFECYCLE AND STATES
     */
    private static void demonstrateThreadLifecycle() {
        System.out.println("2️⃣ THREAD LIFECYCLE AND STATES");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🔄 Thread State Transitions:");
        System.out.println();
        
        // Create a thread to monitor
        Thread monitoredThread = new Thread(() -> {
            String name = Thread.currentThread().getName();
            logger.info("Thread {} entering RUNNABLE state", name);
            
            try {
                // Simulate some work
                System.out.printf("   🏃 %s: Doing work (RUNNABLE state)%n", name);
                Thread.sleep(200);
                
                // Demonstrate TIMED_WAITING
                System.out.printf("   ⏰ %s: Entering TIMED_WAITING state%n", name);
                Thread.sleep(300);
                
                // More work
                System.out.printf("   🏃 %s: Back to work (RUNNABLE state)%n", name);
                Thread.sleep(100);
                
            } catch (InterruptedException e) {
                System.out.printf("   ❌ %s: Interrupted!%n", name);
                Thread.currentThread().interrupt();
            }
            
            System.out.printf("   ✅ %s: Task completed%n", name);
        }, "Lifecycle-Demo");
        
        // Monitor thread states
        System.out.printf("📊 Thread State: %s (NEW)%n", monitoredThread.getState());
        
        monitoredThread.start();
        System.out.printf("📊 Thread State: %s (RUNNABLE)%n", monitoredThread.getState());
        
        // Monitor state changes
        Thread stateMonitor = new Thread(() -> {
            Thread.State lastState = null;
            while (monitoredThread.isAlive()) {
                Thread.State currentState = monitoredThread.getState();
                if (currentState != lastState) {
                    System.out.printf("📊 State changed to: %s%n", currentState);
                    lastState = currentState;
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }, "State-Monitor");
        
        stateMonitor.start();
        waitForThread(monitoredThread);
        stateMonitor.interrupt();
        
        System.out.printf("📊 Final State: %s (TERMINATED)%n", monitoredThread.getState());
        
        // Demonstrate thread priorities
        System.out.println("\n⚖️ Thread Priorities:");
        demonstrateThreadPriorities();
        
        // Demonstrate daemon threads
        System.out.println("\n👻 Daemon Threads:");
        demonstrateDaemonThreads();
    }

    /**
     * 3️⃣ SYNCHRONIZATION MECHANISMS
     */
    private static void demonstrateSynchronization() {
        System.out.println("3️⃣ SYNCHRONIZATION MECHANISMS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🔒 Thread Synchronization Examples:");
        System.out.println();
        
        // Demonstrate race condition without synchronization
        System.out.println("⚠️ Race Condition Example (Without Synchronization):");
        UnsafeCounter unsafeCounter = new UnsafeCounter();
        runCounterTest(unsafeCounter, "Unsafe");
        
        System.out.println("\n🛡️ Synchronized Solution:");
        SafeCounter safeCounter = new SafeCounter();
        runCounterTest(safeCounter, "Safe");
        
        // Demonstrate different synchronization levels
        System.out.println("\n🔐 Synchronization Levels:");
        demonstrateSynchronizationLevels();
    }

    /**
     * 4️⃣ WAIT-NOTIFY COMMUNICATION
     */
    private static void demonstrateWaitNotify() {
        System.out.println("4️⃣ WAIT-NOTIFY COMMUNICATION");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("📞 Inter-thread Communication:");
        System.out.println();
        
        SharedResource sharedResource = new SharedResource();
        
        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 3; i++) {
                    String data = sharedResource.consume();
                    System.out.printf("   📥 Consumer received: %s%n", data);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer");
        
        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                String[] items = {"Item-1", "Item-2", "Item-3"};
                for (String item : items) {
                    sharedResource.produce(item);
                    System.out.printf("   📤 Producer sent: %s%n", item);
                    Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");
        
        consumer.start();
        try {
            Thread.sleep(100); // Let consumer start first
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        producer.start();
        
        waitForThread(consumer);
        waitForThread(producer);
        
        System.out.println("\n💡 Wait-Notify Best Practices:");
        System.out.println("   • Always call wait/notify within synchronized blocks");
        System.out.println("   • Use while loops for wait conditions (not if)");
        System.out.println("   • Prefer notifyAll() over notify() in most cases");
    }

    /**
     * 5️⃣ EXECUTOR FRAMEWORK
     */
    private static void demonstrateExecutorFramework() {
        System.out.println("5️⃣ EXECUTOR FRAMEWORK");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🎯 Modern Thread Management:");
        System.out.println();
        
        // Fixed thread pool
        System.out.println("🔢 Fixed Thread Pool:");
        ExecutorService fixedPool = Executors.newFixedThreadPool(3);
        
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            fixedPool.submit(() -> {
                String threadName = Thread.currentThread().getName();
                System.out.printf("   🔧 Task %d running on %s%n", taskId, threadName);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.printf("   ✅ Task %d completed on %s%n", taskId, threadName);
            });
        }
        
        shutdownExecutor(fixedPool, "Fixed Pool");
        
        // Cached thread pool
        System.out.println("\n♻️ Cached Thread Pool:");
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        
        for (int i = 1; i <= 3; i++) {
            final int taskId = i;
            cachedPool.submit(() -> {
                String threadName = Thread.currentThread().getName();
                System.out.printf("   ⚡ Cached task %d on %s%n", taskId, threadName);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        shutdownExecutor(cachedPool, "Cached Pool");
        
        // Single thread executor
        System.out.println("\n1️⃣ Single Thread Executor:");
        ExecutorService singlePool = Executors.newSingleThreadExecutor();
        
        for (int i = 1; i <= 3; i++) {
            final int taskId = i;
            singlePool.submit(() -> {
                System.out.printf("   📝 Sequential task %d%n", taskId);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        shutdownExecutor(singlePool, "Single Thread");
    }

    /**
     * 6️⃣ CALLABLE AND FUTURE
     */
    private static void demonstrateCallableAndFuture() {
        System.out.println("6️⃣ CALLABLE AND FUTURE");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🔮 Asynchronous Results with Future:");
        System.out.println();
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<String>> futures = new ArrayList<>();
        
        // Submit callable tasks
        for (int i = 1; i <= 4; i++) {
            final int taskId = i;
            Callable<String> task = () -> {
                Thread.sleep(100 + taskId * 50); // Variable delay
                return String.format("Result from Task %d", taskId);
            };
            
            Future<String> future = executor.submit(task);
            futures.add(future);
            System.out.printf("   📤 Submitted Task %d%n", taskId);
        }
        
        // Collect results
        System.out.println("\n📥 Collecting Results:");
        for (int i = 0; i < futures.size(); i++) {
            try {
                Future<String> future = futures.get(i);
                String result = future.get(500, TimeUnit.MILLISECONDS);
                System.out.printf("   ✅ %s%n", result);
            } catch (TimeoutException e) {
                System.out.printf("   ⏰ Task %d timed out%n", i + 1);
            } catch (Exception e) {
                System.out.printf("   ❌ Task %d failed: %s%n", i + 1, e.getMessage());
            }
        }
        
        // Demonstrate CompletableFuture (Java 8+)
        System.out.println("\n🚀 CompletableFuture (Modern Approach):");
        
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "First";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Second";
        });
        
        CompletableFuture<String> combined = future1.thenCombine(future2, 
            (first, second) -> first + " + " + second);
        
        try {
            String result = combined.get(500, TimeUnit.MILLISECONDS);
            System.out.printf("   🔗 Combined result: %s%n", result);
        } catch (Exception e) {
            System.out.printf("   ❌ Combined future failed: %s%n", e.getMessage());
        }
        
        shutdownExecutor(executor, "Callable Demo");
    }

    /**
     * 7️⃣ CONCURRENT COLLECTIONS
     */
    private static void demonstrateConcurrentCollections() {
        System.out.println("7️⃣ CONCURRENT COLLECTIONS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🗃️ Thread-Safe Collections:");
        System.out.println();
        
        // ConcurrentHashMap
        System.out.println("🗺️ ConcurrentHashMap:");
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Multiple threads updating the same map
        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            executor.submit(() -> {
                String key = "key" + (threadId % 3);
                concurrentMap.compute(key, (k, v) -> (v == null) ? 1 : v + 1);
                System.out.printf("   📝 Thread %d updated %s%n", threadId, key);
            });
        }
        
        shutdownExecutor(executor, "ConcurrentMap Demo");
        
        System.out.println("   📊 Final map contents:");
        concurrentMap.forEach((key, value) -> 
            System.out.printf("     %s: %d%n", key, value));
        
        // BlockingQueue
        System.out.println("\n📦 BlockingQueue (Producer-Consumer):");
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(3);
        
        // Quick producer-consumer demo
        Thread quickProducer = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    String item = "Item-" + i;
                    queue.put(item);
                    System.out.printf("   📤 Produced: %s%n", item);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        Thread quickConsumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    String item = queue.take();
                    System.out.printf("   📥 Consumed: %s%n", item);
                    Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        quickProducer.start();
        quickConsumer.start();
        waitForThread(quickProducer);
        waitForThread(quickConsumer);
        
        System.out.println("\n💡 Concurrent Collections Benefits:");
        System.out.println("   • Thread-safe without external synchronization");
        System.out.println("   • Better performance than synchronized collections");
        System.out.println("   • Specialized for concurrent access patterns");
    }

    /**
     * 8️⃣ ATOMIC VARIABLES
     */
    private static void demonstrateAtomicVariables() {
        System.out.println("8️⃣ ATOMIC VARIABLES");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("⚛️ Lock-Free Thread-Safe Operations:");
        System.out.println();
        
        ExecutorService executor = Executors.newFixedThreadPool(4);
        
        // Reset atomic counter
        atomicCounter.set(0);
        
        // Multiple threads incrementing atomic counter
        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                int oldValue = atomicCounter.getAndIncrement();
                int newValue = atomicCounter.get();
                System.out.printf("   ⚛️ Thread %s: %d → %d%n", 
                    Thread.currentThread().getName().substring(15), oldValue, newValue);
            });
        }
        
        shutdownExecutor(executor, "Atomic Demo");
        
        System.out.printf("   📊 Final atomic counter value: %d%n", atomicCounter.get());
        
        // Demonstrate compare-and-swap
        System.out.println("\n🔄 Compare-And-Swap Operations:");
        AtomicInteger casDemo = new AtomicInteger(10);
        
        System.out.printf("   📍 Initial value: %d%n", casDemo.get());
        
        boolean success1 = casDemo.compareAndSet(10, 20);
        System.out.printf("   🔄 CAS(10→20): %s, new value: %d%n", success1, casDemo.get());
        
        boolean success2 = casDemo.compareAndSet(10, 30);
        System.out.printf("   🔄 CAS(10→30): %s, value remains: %d%n", success2, casDemo.get());
        
        System.out.println("\n💡 Atomic Variables Advantages:");
        System.out.println("   • Lock-free thread safety");
        System.out.println("   • Better performance than synchronized blocks");
        System.out.println("   • ABA problem prevention with versioning");
    }

    /**
     * 9️⃣ LOCKS AND CONDITIONS
     */
    private static void demonstrateLocksAndConditions() {
        System.out.println("9️⃣ LOCKS AND CONDITIONS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🔐 Advanced Locking Mechanisms:");
        System.out.println();
        
        // ReentrantLock demo
        System.out.println("🔄 ReentrantLock Example:");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        for (int i = 1; i <= 4; i++) {
            final int taskId = i;
            executor.submit(() -> {
                reentrantLock.lock();
                try {
                    System.out.printf("   🔒 Task %d acquired lock%n", taskId);
                    Thread.sleep(100);
                    System.out.printf("   🔓 Task %d releasing lock%n", taskId);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    reentrantLock.unlock();
                }
            });
        }
        
        shutdownExecutor(executor, "ReentrantLock Demo");
        
        // ReadWriteLock demo
        System.out.println("\n📚 ReadWriteLock Example:");
        SharedData sharedData = new SharedData();
        ExecutorService rwExecutor = Executors.newFixedThreadPool(4);
        
        // Multiple readers
        for (int i = 1; i <= 3; i++) {
            final int readerId = i;
            rwExecutor.submit(() -> {
                int value = sharedData.read();
                System.out.printf("   📖 Reader %d read: %d%n", readerId, value);
            });
        }
        
        // One writer
        rwExecutor.submit(() -> {
            sharedData.write(42);
            System.out.println("   ✍️ Writer updated data to 42");
        });
        
        shutdownExecutor(rwExecutor, "ReadWriteLock Demo");
    }

    /**
     * 🔟 PRODUCER-CONSUMER PATTERN
     */
    private static void demonstrateProducerConsumer() {
        System.out.println("🔟 PRODUCER-CONSUMER PATTERN");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🏭 Advanced Producer-Consumer Implementation:");
        System.out.println();
        
        BlockingQueue<Integer> buffer = new ArrayBlockingQueue<>(5);
        ExecutorService executor = Executors.newFixedThreadPool(4);
        
        // Producer tasks
        for (int i = 1; i <= 2; i++) {
            final int producerId = i;
            executor.submit(() -> {
                try {
                    for (int j = 1; j <= 3; j++) {
                        int item = producerId * 10 + j;
                        buffer.put(item);
                        System.out.printf("   🏭 Producer %d created: %d (buffer size: %d)%n", 
                            producerId, item, buffer.size());
                        Thread.sleep(100);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        // Consumer tasks
        for (int i = 1; i <= 2; i++) {
            final int consumerId = i;
            executor.submit(() -> {
                try {
                    for (int j = 1; j <= 3; j++) {
                        Integer item = buffer.take();
                        System.out.printf("   🛒 Consumer %d processed: %d (buffer size: %d)%n", 
                            consumerId, item, buffer.size());
                        Thread.sleep(150);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        shutdownExecutor(executor, "Producer-Consumer");
        
        System.out.println("\n💡 Producer-Consumer Benefits:");
        System.out.println("   • Decouples producers from consumers");
        System.out.println("   • Handles different production/consumption rates");
        System.out.println("   • Provides natural backpressure mechanism");
    }

    /**
     * 1️⃣1️⃣ THREAD POOL STRATEGIES
     */
    private static void demonstrateThreadPoolStrategies() {
        System.out.println("1️⃣1️⃣ THREAD POOL STRATEGIES");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🎯 Thread Pool Management Strategies:");
        System.out.println();
        
        // Custom ThreadPoolExecutor
        System.out.println("⚙️ Custom ThreadPoolExecutor:");
        ThreadPoolExecutor customPool = new ThreadPoolExecutor(
            2,                      // core pool size
            4,                      // maximum pool size
            60L,                    // keep alive time
            TimeUnit.SECONDS,       // time unit
            new LinkedBlockingQueue<>(2),  // work queue
            r -> {                  // thread factory
                Thread t = new Thread(r);
                t.setName("Custom-" + t.getId());
                return t;
            },
            new ThreadPoolExecutor.CallerRunsPolicy()  // rejection policy
        );
        
        // Submit tasks to demonstrate pool behavior
        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            try {
                customPool.submit(() -> {
                    System.out.printf("   ⚙️ Task %d on %s%n", taskId, Thread.currentThread().getName());
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
                System.out.printf("   📤 Submitted task %d (active: %d, queue: %d)%n", 
                    taskId, customPool.getActiveCount(), customPool.getQueue().size());
                Thread.sleep(50);
            } catch (Exception e) {
                System.out.printf("   ❌ Task %d rejected: %s%n", taskId, e.getMessage());
            }
        }
        
        shutdownExecutor(customPool, "Custom Pool");
        
        System.out.println("\n📊 Thread Pool Monitoring:");
        System.out.println("   • Monitor active threads and queue size");
        System.out.println("   • Configure rejection policies appropriately");
        System.out.println("   • Consider task characteristics when sizing pools");
    }

    /**
     * 1️⃣2️⃣ CONCURRENT UTILITIES
     */
    private static void demonstrateConcurrentUtilities() {
        System.out.println("1️⃣2️⃣ CONCURRENT UTILITIES");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("🛠️ Synchronization Utilities:");
        System.out.println();
        
        // CountDownLatch
        System.out.println("📊 CountDownLatch (Wait for Multiple Events):");
        int taskCount = 3;
        CountDownLatch latch = new CountDownLatch(taskCount);
        
        ExecutorService executor = Executors.newFixedThreadPool(taskCount);
        
        for (int i = 1; i <= taskCount; i++) {
            final int taskId = i;
            executor.submit(() -> {
                try {
                    System.out.printf("   🔄 Task %d starting%n", taskId);
                    Thread.sleep(100 + taskId * 50);
                    System.out.printf("   ✅ Task %d completed%n", taskId);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                    System.out.printf("   📉 Task %d counted down (remaining: %d)%n", 
                        taskId, latch.getCount());
                }
            });
        }
        
        try {
            System.out.println("   ⏳ Main thread waiting for all tasks...");
            boolean completed = latch.await(2, TimeUnit.SECONDS);
            if (completed) {
                System.out.println("   🎉 All tasks completed!");
            } else {
                System.out.println("   ⏰ Timeout waiting for tasks");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        shutdownExecutor(executor, "CountDownLatch Demo");
        
        // Semaphore
        System.out.println("\n🎫 Semaphore (Resource Pool Control):");
        Semaphore semaphore = new Semaphore(2); // Only 2 permits
        ExecutorService semExecutor = Executors.newFixedThreadPool(4);
        
        for (int i = 1; i <= 4; i++) {
            final int workerId = i;
            semExecutor.submit(() -> {
                try {
                    System.out.printf("   🔍 Worker %d requesting resource...%n", workerId);
                    semaphore.acquire();
                    System.out.printf("   🎫 Worker %d acquired resource (available: %d)%n", 
                        workerId, semaphore.availablePermits());
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    semaphore.release();
                    System.out.printf("   🔄 Worker %d released resource (available: %d)%n", 
                        workerId, semaphore.availablePermits());
                }
            });
        }
        
        shutdownExecutor(semExecutor, "Semaphore Demo");
    }

    /**
     * 1️⃣3️⃣ PARALLEL PROCESSING
     */
    private static void demonstrateParallelProcessing() {
        System.out.println("1️⃣3️⃣ PARALLEL PROCESSING");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("⚡ Parallel Stream Processing:");
        System.out.println();
        
        // Create a large dataset
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
            numbers.add(i);
        }
        
        // Sequential processing
        long startTime = System.currentTimeMillis();
        long sequentialSum = numbers.stream()
            .mapToLong(n -> n * n)
            .sum();
        long sequentialTime = System.currentTimeMillis() - startTime;
        
        System.out.printf("   📊 Sequential sum: %d (time: %d ms)%n", sequentialSum, sequentialTime);
        
        // Parallel processing
        startTime = System.currentTimeMillis();
        long parallelSum = numbers.parallelStream()
            .mapToLong(n -> n * n)
            .sum();
        long parallelTime = System.currentTimeMillis() - startTime;
        
        System.out.printf("   ⚡ Parallel sum: %d (time: %d ms)%n", parallelSum, parallelTime);
        
        double speedup = (double) sequentialTime / parallelTime;
        System.out.printf("   🚀 Speedup: %.2fx%n", speedup);
        
        // Fork/Join example
        System.out.println("\n🍴 Fork/Join Framework:");
        ForkJoinPool forkJoinPool = new ForkJoinPool();
        
        try {
            SumTask task = new SumTask(numbers.toArray(new Integer[0]), 0, numbers.size());
            Long result = forkJoinPool.invoke(task);
            System.out.printf("   🍴 Fork/Join sum: %d%n", result);
        } finally {
            forkJoinPool.shutdown();
        }
        
        System.out.println("\n💡 Parallel Processing Guidelines:");
        System.out.println("   • Use for CPU-intensive tasks with large datasets");
        System.out.println("   • Consider thread overhead vs. computation time");
        System.out.println("   • Ensure thread safety in parallel operations");
    }

    /**
     * 1️⃣4️⃣ BEST PRACTICES AND ANTI-PATTERNS
     */
    private static void demonstrateBestPractices() {
        System.out.println("1️⃣4️⃣ BEST PRACTICES AND ANTI-PATTERNS");
        System.out.println(SUB_SEPARATOR);
        
        System.out.println("✅ Threading Best Practices:");
        System.out.println("   • Use thread pools instead of creating threads manually");
        System.out.println("   • Prefer immutable objects for thread safety");
        System.out.println("   • Use concurrent collections over synchronized collections");
        System.out.println("   • Always handle InterruptedException properly");
        System.out.println("   • Use atomic variables for simple thread-safe operations");
        System.out.println("   • Design for graceful shutdown");
        System.out.println("   • Minimize lock contention and scope");
        System.out.println("   • Use higher-level abstractions (CompletableFuture, etc.)");
        
        System.out.println("\n❌ Common Anti-patterns:");
        System.out.println("   • Creating too many threads (thread explosion)");
        System.out.println("   • Using Thread.stop() or Thread.suspend() (deprecated)");
        System.out.println("   • Ignoring InterruptedException");
        System.out.println("   • Excessive synchronization (performance killer)");
        System.out.println("   • Using busy waiting instead of proper coordination");
        System.out.println("   • Forgetting to shutdown executors");
        System.out.println("   • Race conditions in lazy initialization");
        System.out.println("   • Deadlocks from inconsistent lock ordering");
        
        System.out.println("\n🛡️ Thread Safety Strategies:");
        System.out.println("   1️⃣ Immutability - Objects that cannot be modified");
        System.out.println("   2️⃣ Thread Confinement - Data accessed by single thread");
        System.out.println("   3️⃣ Synchronization - Coordinated access to shared data");
        System.out.println("   4️⃣ Atomic Variables - Lock-free thread-safe operations");
        System.out.println("   5️⃣ Concurrent Collections - Built-in thread safety");
        
        // Demonstrate thread-safe singleton pattern
        System.out.println("\n🔒 Thread-Safe Singleton Example:");
        ThreadSafeSingleton singleton1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton singleton2 = ThreadSafeSingleton.getInstance();
        System.out.printf("   🔗 Same instance: %s%n", singleton1 == singleton2);
    }

    // Helper classes and methods

    /**
     * Custom Thread class example
     */
    private static class CustomThread extends Thread {
        private final String taskName;
        
        public CustomThread(String taskName) {
            super(taskName);
            this.taskName = taskName;
        }
        
        @Override
        public void run() {
            System.out.printf("   🧵 Thread '%s' executing%n", taskName);
            logger.debug("Custom thread {} started", taskName);
            
            for (int i = 1; i <= 3; i++) {
                System.out.printf("   ⚡ %s: Step %d%n", taskName, i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            
            System.out.printf("   ✅ Thread '%s' completed%n", taskName);
        }
    }

    /**
     * Custom Runnable implementation
     */
    private static class CustomRunnable implements Runnable {
        private final String taskName;
        
        public CustomRunnable(String taskName) {
            this.taskName = taskName;
        }
        
        @Override
        public void run() {
            String threadName = Thread.currentThread().getName();
            System.out.printf("   🎯 Runnable '%s' on thread '%s'%n", taskName, threadName);
            logger.debug("Custom runnable {} started on thread {}", taskName, threadName);
            
            for (int i = 1; i <= 3; i++) {
                System.out.printf("   ⚡ %s: Operation %d%n", taskName, i);
                try {
                    Thread.sleep(80);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            
            System.out.printf("   ✅ Runnable '%s' finished%n", taskName);
        }
    }

    /**
     * Thread priority demonstration
     */
    private static void demonstrateThreadPriorities() {
        Thread highPriorityThread = new Thread(() -> {
            System.out.println("   ⬆️ High priority thread executing");
            for (int i = 0; i < 3; i++) {
                System.out.printf("   🔥 High: %d%n", i);
                Thread.yield(); // Hint to scheduler
            }
        }, "High-Priority");
        
        Thread lowPriorityThread = new Thread(() -> {
            System.out.println("   ⬇️ Low priority thread executing");
            for (int i = 0; i < 3; i++) {
                System.out.printf("   🐌 Low: %d%n", i);
                Thread.yield(); // Hint to scheduler
            }
        }, "Low-Priority");
        
        highPriorityThread.setPriority(Thread.MAX_PRIORITY);
        lowPriorityThread.setPriority(Thread.MIN_PRIORITY);
        
        System.out.printf("   📊 High priority: %d, Low priority: %d%n", 
            highPriorityThread.getPriority(), lowPriorityThread.getPriority());
        
        lowPriorityThread.start();
        highPriorityThread.start();
        
        waitForThread(highPriorityThread);
        waitForThread(lowPriorityThread);
    }

    /**
     * Daemon thread demonstration
     */
    private static void demonstrateDaemonThreads() {
        Thread daemonThread = new Thread(() -> {
            System.out.println("   👻 Daemon thread started");
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.printf("   👻 Daemon working: %d%n", i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                System.out.println("   👻 Daemon interrupted");
            }
            System.out.println("   👻 Daemon finished (this might not print)");
        }, "Daemon-Worker");
        
        daemonThread.setDaemon(true);
        System.out.printf("   👻 Is daemon: %s%n", daemonThread.isDaemon());
        
        daemonThread.start();
        
        // Main thread sleeps briefly, daemon might not complete
        try {
            Thread.sleep(250);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("   👻 Main thread ending (daemon may be terminated)");
    }

    /**
     * Counter interface for synchronization demo
     */
    private interface Counter {
        void increment();
        int getValue();
    }

    /**
     * Unsafe counter (race condition)
     */
    private static class UnsafeCounter implements Counter {
        private int count = 0;
        
        @Override
        public void increment() {
            count++; // Not atomic!
        }
        
        @Override
        public int getValue() {
            return count;
        }
    }

    /**
     * Thread-safe counter with synchronization
     */
    private static class SafeCounter implements Counter {
        private int count = 0;
        
        @Override
        public synchronized void increment() {
            count++; // Atomic within synchronized method
        }
        
        @Override
        public synchronized int getValue() {
            return count;
        }
    }

    /**
     * Test counter implementations
     */
    private static void runCounterTest(Counter counter, String type) {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        int iterations = 1000;
        
        for (int i = 0; i < 4; i++) {
            executor.submit(() -> {
                for (int j = 0; j < iterations; j++) {
                    counter.increment();
                }
            });
        }
        
        shutdownExecutor(executor, type + " Counter Test");
        
        int expectedValue = 4 * iterations;
        int actualValue = counter.getValue();
        System.out.printf("   📊 %s Counter - Expected: %d, Actual: %d, Correct: %s%n", 
            type, expectedValue, actualValue, expectedValue == actualValue);
    }

    /**
     * Synchronization levels demonstration
     */
    private static void demonstrateSynchronizationLevels() {
        SynchronizationDemo syncDemo = new SynchronizationDemo();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Test synchronized method
        for (int i = 1; i <= 3; i++) {
            final int taskId = i;
            executor.submit(() -> syncDemo.synchronizedMethod(taskId));
        }
        
        // Test synchronized block
        for (int i = 1; i <= 3; i++) {
            final int taskId = i;
            executor.submit(() -> syncDemo.synchronizedBlock(taskId));
        }
        
        shutdownExecutor(executor, "Synchronization Levels");
    }

    /**
     * Synchronization demonstration class
     */
    private static class SynchronizationDemo {
        private final Object blockLock = new Object();
        
        public synchronized void synchronizedMethod(int id) {
            System.out.printf("   🔒 Method %d acquired method lock%n", id);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.printf("   🔓 Method %d releasing method lock%n", id);
        }
        
        public void synchronizedBlock(int id) {
            System.out.printf("   🔍 Block %d before synchronized block%n", id);
            synchronized (blockLock) {
                System.out.printf("   🔒 Block %d acquired block lock%n", id);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.printf("   🔓 Block %d releasing block lock%n", id);
            }
            System.out.printf("   ✅ Block %d after synchronized block%n", id);
        }
    }

    /**
     * Shared resource for wait-notify demonstration
     */
    private static class SharedResource {
        private String data;
        private boolean dataReady = false;
        
        public synchronized String consume() throws InterruptedException {
            while (!dataReady) {
                System.out.println("   ⏳ Consumer waiting for data...");
                wait();
            }
            dataReady = false;
            notifyAll();
            return data;
        }
        
        public synchronized void produce(String newData) throws InterruptedException {
            while (dataReady) {
                System.out.println("   ⏳ Producer waiting to produce...");
                wait();
            }
            this.data = newData;
            dataReady = true;
            notifyAll();
        }
    }

    /**
     * Shared data with ReadWriteLock
     */
    private static class SharedData {
        private int data = 0;
        
        public int read() {
            readWriteLock.readLock().lock();
            try {
                System.out.printf("   📖 Reading data: %d%n", data);
                Thread.sleep(100);
                return data;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return data;
            } finally {
                readWriteLock.readLock().unlock();
            }
        }
        
        public void write(int newData) {
            readWriteLock.writeLock().lock();
            try {
                System.out.printf("   ✍️ Writing data: %d → %d%n", data, newData);
                Thread.sleep(150);
                this.data = newData;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                readWriteLock.writeLock().unlock();
            }
        }
    }

    /**
     * Fork/Join task for parallel processing
     */
    private static class SumTask extends RecursiveTask<Long> {
        private final Integer[] array;
        private final int start;
        private final int end;
        private static final int THRESHOLD = 100;
        
        public SumTask(Integer[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }
        
        @Override
        protected Long compute() {
            if (end - start <= THRESHOLD) {
                // Direct computation for small ranges
                long sum = 0;
                for (int i = start; i < end; i++) {
                    sum += array[i] * array[i];
                }
                return sum;
            } else {
                // Split into subtasks
                int mid = (start + end) / 2;
                SumTask leftTask = new SumTask(array, start, mid);
                SumTask rightTask = new SumTask(array, mid, end);
                
                leftTask.fork(); // Execute asynchronously
                Long rightResult = rightTask.compute(); // Execute in current thread
                Long leftResult = leftTask.join(); // Wait for result
                
                return leftResult + rightResult;
            }
        }
    }

    /**
     * Thread-safe singleton pattern
     */
    private static class ThreadSafeSingleton {
        private static volatile ThreadSafeSingleton instance;
        
        private ThreadSafeSingleton() {
            // Private constructor
        }
        
        public static ThreadSafeSingleton getInstance() {
            if (instance == null) {
                synchronized (ThreadSafeSingleton.class) {
                    if (instance == null) {
                        instance = new ThreadSafeSingleton();
                        System.out.println("   🔒 Singleton instance created safely");
                    }
                }
            }
            return instance;
        }
    }

    // Utility methods

    private static void waitForThread(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void shutdownExecutor(ExecutorService executor, String name) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                System.out.printf("   ⏰ %s: Forcing shutdown...%n", name);
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    private static void printSeparator(String title) {
        System.out.println();
        System.out.println(SEPARATOR);
        System.out.println(title);
        System.out.println(SEPARATOR);
    }
}