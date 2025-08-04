package com.sasa.starcevic.blogexamples.javamemorymodel;

public class SynchronizedCounterExample {

  public static void main(String[] args) throws InterruptedException {
    Counter counter = new Counter();
    Thread t1 = new Thread(new CounterWorker(counter));
    Thread t2 = new Thread(new CounterWorker(counter));

    t1.start();
    t2.start();

    t1.join();
    t2.join();

    System.out.println("Final counter value: " + counter.getValue()); // Should be 20000
  }

  static class Counter {
    private int value = 0;

    public synchronized void increment() {
      value++; // ❗ Not thread-safe without synchronization
    }

    public synchronized int getValue() {
      return value;
    }
  }

  static class CounterWorker implements Runnable {
    private final Counter counter;

    public CounterWorker(Counter counter) {
      this.counter = counter;
    }

    @Override
    public void run() {
      for (int i = 0; i < 10_000; i++) {
        counter.increment();
      }
    }
  }
}