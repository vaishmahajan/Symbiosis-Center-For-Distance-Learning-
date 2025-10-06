class Worker implements Runnable {
    private String name;

    public Worker(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " starting...");
        try {
            // Simulate a long task
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(name + " finished.");
    }
}

public class ThreadJoinExample {
    public static void main(String[] args) {
        
        Thread threadA = new Thread(new Worker("Thread-A"));
        
        threadA.start();

        System.out.println("Main thread wants to wait for Thread-A to finish...");

        try {
            // Call join() on threadA: Main thread pauses execution here.
            threadA.join(); 

            // This line will NOT execute until Thread-A prints "Thread-A finished."
            System.out.println("Main thread resumes execution after Thread-A is complete.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted while waiting.");
        }
    }
}