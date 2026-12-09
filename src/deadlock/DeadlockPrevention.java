package deadlock;

public class DeadlockPrevention {
    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    static void performTask(String threadName) {

        // First acquire Lock 1
        synchronized (lock1) {

            System.out.println(
                    threadName + " acquired Lock 1"
            );

            // Then acquire Lock 2
            synchronized (lock2) {

                System.out.println(
                        threadName + " acquired Lock 2"
                );

                System.out.println(
                        threadName + " completed task"
                );

            }
        }
    }

    public static void main(String[] args) {

        Thread t1 = new Thread(() ->
                performTask("Thread 1")
        );

        Thread t2 = new Thread(() ->
                performTask("Thread 2")
        );

        t1.start();
        t2.start();
    }
}
