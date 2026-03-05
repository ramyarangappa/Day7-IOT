package Deadlock;

public class DeadlockEX{
    static void main() {
        Object lock1=new Object();
        Object lock2=new Object();

        Thread t1=new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread1 locked lock2");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {}
                synchronized (lock2) {
                    System.out.println("Thread1 is waiting for lock 2");
                }
            }
        });
        Thread t2=new Thread(() ->{
            synchronized (lock2) {
                System.out.println("Thread2 locked lock 1");
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {}
                synchronized (lock1) {
                    System.out.println("Thread2 is waiting for lock 1");
                }
            }
        });
        t1.start();
        t2.start();
    }

}
