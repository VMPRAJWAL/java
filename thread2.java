class MyThread2 extends Thread {

    // Constructor
    MyThread2() {
        super("Child Thread"); // calling base class constructor
        start();               // start the thread
    }

    // run method
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " running : " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Child thread interrupted");
        }
    }
}

public class thread2 {
    public static void main(String[] args) {

        new MyThread2(); // create child thread

        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Main Thread running : " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
    }
}

