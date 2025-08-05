package com.sasa.starcevic.blogexamples.javamemorymodel;

import com.sasa.starcevic.blogexamples.javamemorymodel.volatilewithsynchronized.BrokenSingleton;
import org.junit.jupiter.api.RepeatedTest;
import java.util.concurrent.CountDownLatch;
import static org.junit.jupiter.api.Assertions.*;

public class BrokenSingletonTest {


//  @RepeatedTest(10)
  void testCounterIncrement_isNotThreadSafe() throws InterruptedException {
    BrokenSingleton singleton = BrokenSingleton.getInstance();
    singleton.counter = 0;

    CountDownLatch latch = new CountDownLatch(1000);
    for (int i = 0; i < 1000; i++) {
      new Thread(() -> {
        singleton.incrementCounter();
        latch.countDown();
      }).start();
    }

    latch.await();
    Thread.sleep(200);

    // ❌ Expected: 1000 – Actual: often < 1000 due to race conditions
    assertEquals(1000, singleton.getCounter(), "Race condition: 'counter++' is not thread-safe.");
  }

//  @RepeatedTest(10)
  void testTwoThreadsCreateTwoInstances() throws Exception {
    BrokenSingleton.INSTANCE = null;

    final BrokenSingleton[] instance1 = new BrokenSingleton[1];
    final BrokenSingleton[] instance2 = new BrokenSingleton[1];

    CountDownLatch ready = new CountDownLatch(2);
    CountDownLatch start = new CountDownLatch(1);

    Thread t1 = new Thread(() -> {
      try {
        ready.countDown();
        start.await();
        instance1[0] = BrokenSingleton.getInstance();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    });

    Thread t2 = new Thread(() -> {
      try {
        ready.countDown();
        start.await();
        instance2[0] = BrokenSingleton.getInstance();
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    });

    t1.start();
    t2.start();

    ready.await();
    start.countDown();

    t1.join();
    t2.join();

    // ❌ Sometimes fails – two different instances created
    assertSame(instance1[0], instance2[0], "Singleton is broken – multiple instances created!");
  }
}
