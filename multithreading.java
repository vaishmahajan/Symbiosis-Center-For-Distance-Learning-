// 1. Implement the Runnable interface
class Task implements Runnable {
    private String taskName;

    public Task(String name) {
        this.taskName = name;
    }

    // 2. Override the run() method with the code the thread should execute
    @Override
    public void run() {
        System.out.println(taskName + " starting...");
        try {
            // Simulate work being done
            Thread.sleep(100); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(taskName + " interrupted.");
        }
        System.out.println(taskName + " finished.");
    }
}

public class MultithreadingProgram {
    public static void main(String[] args) {
        
        // 3. Create a Thread object, passing the Runnable instance to its constructor
        Thread thread1 = new Thread(new Task("Thread-A"));
        Thread thread2 = new Thread(new Task("Thread-B"));

        // 4. Start the threads
        // The start() method calls the run() method internally, moving execution to a new thread.
        thread1.start();
        thread2.start();

        System.out.println("Main thread continues execution...");
    }
}