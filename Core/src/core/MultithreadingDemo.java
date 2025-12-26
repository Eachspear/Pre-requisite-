package core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class SharedCounter {

    // volatile ensures visibility across threads
    volatile int count = 0;

    void increment() {
        // synchronized BLOCK
        synchronized (this) {
            count++;
            System.out.println(Thread.currentThread().getName()
                    + " count = " + count);
        }
    }
}

class CounterTask implements Runnable {

    SharedCounter counter;

    CounterTask(SharedCounter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {

        int localExecutionCount = 0;

        for (int i = 0; i < 3; i++) {
            counter.increment();
            localExecutionCount++;

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }

        System.out.println(Thread.currentThread().getName()
                + " local executions = " + localExecutionCount);
    }
}

public class MultithreadingDemo {

    public static void main(String[] args) {

        SharedCounter counter = new SharedCounter();

        // Thread Pool Executor
        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.execute(new CounterTask(counter));
        executor.execute(new CounterTask(counter));
        executor.execute(new CounterTask(counter));

        executor.shutdown(); 
    }
}
