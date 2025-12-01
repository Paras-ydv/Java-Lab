// ⁠Create threads using ⁠ Thread ⁠ class and ⁠ Runnable ⁠ interface. Demonstrate thread priorities and ⁠ join() ⁠ method. Use synchronization for shared resources.

class Counter {
    int count = 0;
    synchronized void increment() {
        count++;
    }
}

class MyThread1 extends Thread {
    Counter c;
    MyThread1(Counter c) { this.c = c; }

    public void run() {
        for (int i = 0; i < 5; i++) c.increment();
    }
}

class MyRunnable implements Runnable {
    Counter c;
    MyRunnable(Counter c) { this.c = c; }

    public void run() {
        for (int i = 0; i < 5; i++) c.increment();
    }
}

public class Q7 {
    public static void main(String[] args) throws Exception {
        Counter c = new Counter();

        MyThread1 t1 = new MyThread1(c);
        Thread t2 = new Thread(new MyRunnable(c));

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + c.count);
    }
}
