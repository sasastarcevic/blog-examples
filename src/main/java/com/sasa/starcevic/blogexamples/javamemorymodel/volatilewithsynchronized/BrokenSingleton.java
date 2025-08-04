package com.sasa.starcevic.blogexamples.javamemorymodel.volatilewithsynchronized;

import java.util.concurrent.ThreadLocalRandom;

public class BrokenSingleton {

  // ❌ Not volatile – unsafe in multithreaded environments
  public static BrokenSingleton INSTANCE;

  public int counter;

  // ✅ Constructor is private to enforce Singleton
  public BrokenSingleton() {
    try {
      int delay = ThreadLocalRandom.current().nextInt(5, 50); // simulate delay
      Thread.sleep(delay);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

  public static BrokenSingleton getInstance() {
    // ❌ No synchronization – two threads can create two instances
    if (INSTANCE == null) {
      INSTANCE = new BrokenSingleton();
    }
    return INSTANCE;
  }

  public void incrementCounter() {
    try {
      int delay = ThreadLocalRandom.current().nextInt(1, 5);
      Thread.sleep(delay);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
    // ❌ Not thread-safe – counter++ is not atomic
    counter++;
  }

  public int getCounter() {
    return counter;
  }
}
