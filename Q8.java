//  ⁠Implement ⁠ wait() ⁠, ⁠ notify() ⁠, ⁠ notifyAll() ⁠ methods. Demonstrate producer-consumer problem.

class Buffer {
    int data;
    boolean available = false;

    synchronized void produce(int value) throws InterruptedException {
        while (available) wait();
        data = value;
        System.out.println("Produced: " + value);
        available = true;
        notify();
    }

    synchronized int consume() throws InterruptedException {
        while (!available) wait();
        System.out.println("Consumed: " + data);
        available = false;
        notify();
        return data;
    }
}

class Producer extends Thread {
    Buffer b;
    Producer(Buffer b) { this.b = b; }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            try { b.produce(i); } catch (Exception e) {}
        }
    }
}

class Consumer extends Thread {
    Buffer b;
    Consumer(Buffer b) { this.b = b; }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            try { b.consume(); } catch (Exception e) {}
        }
    }
}

public class Q8 {
    public static void main(String[] args) {
        Buffer b = new Buffer();
        new Producer(b).start();
        new Consumer(b).start();
    }
}