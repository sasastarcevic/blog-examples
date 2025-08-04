package com.sasa.starcevic.blogexamples.javamemorymodel;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounterExample {

  public static void main(String[] args) throws InterruptedException {
    AtomicInteger counter = new AtomicInteger(0);
    ExecutorService executor = Executors.newFixedThreadPool(2);

    executor.submit(new CounterWorker(counter));
    executor.submit(new CounterWorker(counter));

    executor.shutdown();
    executor.awaitTermination(5, TimeUnit.SECONDS);

    System.out.println("Final counter value: " + counter.get()); // Should be 20000
  }

  static class CounterWorker implements Runnable {
    private final AtomicInteger counter;

    public CounterWorker(AtomicInteger counter) {
      this.counter = counter;
    }

    @Override
    public void run() {
      for (int i = 0; i < 10_000; i++) {
        counter.incrementAndGet(); // ✅ Thread-safe and atomic
      }
    }
  }
}