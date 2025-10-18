package com.example.threadpool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.*;

public class ThreadPoolDemo {

    private static final Logger logger = LoggerFactory.getLogger(ThreadPoolDemo.class);

    public static void main(String[] args) {
        demonstrateFixedThreadPool();
        demonstrateCachedThreadPool();
        demonstrateCustomThreadPool();
    }

    private static void demonstrateFixedThreadPool() {
        logger.info("Demonstrating Fixed Thread Pool");
        ExecutorService fixedThreadPool = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            fixedThreadPool.submit(() -> {
                logger.info("Task {} running on thread {}", taskId, Thread.currentThread().getName());
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                logger.info("Task {} completed on thread {}", taskId, Thread.currentThread().getName());
            });
        }

        shutdownExecutor(fixedThreadPool);
    }

    private static void demonstrateCachedThreadPool() {
        logger.info("Demonstrating Cached Thread Pool");
        ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            cachedThreadPool.submit(() -> {
                logger.info("Task {} running on thread {}", taskId, Thread.currentThread().getName());
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        shutdownExecutor(cachedThreadPool);
    }

    private static void demonstrateCustomThreadPool() {
        logger.info("Demonstrating Custom Thread Pool");
        ThreadPoolExecutor customThreadPool = new ThreadPoolExecutor(
                2, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<>(2),
                r -> {
                    Thread t = new Thread(r);
                    t.setName("Custom-" + t.getId());
                    return t;
                },
                new ThreadPoolExecutor.CallerRunsPolicy()
        );

        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            try {
                customThreadPool.submit(() -> {
                    logger.info("Task {} running on thread {}", taskId, Thread.currentThread().getName());
                    try {
                        Thread.sleep(150);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            } catch (RejectedExecutionException e) {
                logger.error("Task {} rejected: {}", taskId, e.getMessage());
            }
        }

        shutdownExecutor(customThreadPool);
    }

    private static void shutdownExecutor(ExecutorService executor) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(1, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}