package com.sasa.starcevic.blogexamples.javamemorymodel;

public class VolatileExample {

  public static void main(String[] args) throws InterruptedException {
    VolatileWorker worker = new VolatileWorker("Worker-1");

    Thread t = new Thread(worker);
    t.start();

    Thread.sleep(2000);
    worker.stop(); // Signal the worker to stop

    t.join();
    System.out.println("Main thread finished.");
  }

  static class VolatileWorker implements Runnable {
    // 🔥 Remove 'volatile' to see the problem!
    private volatile boolean running = true; // ❗ Needed for visibility
    private final String name;

    public VolatileWorker(String name) {
      this.name = name;
    }

    public void stop() {
      System.out.println("Requesting stop...");
      running = false;
    }

    @Override
    public void run() {
      System.out.println(name + " started.");
      long i = 0;
      while (running) {
        i++; // Simulated work
      }
      System.out.println(name + " stopped at count: " + i);
    }
  }
}