package Main;
class Singleton{

    private static volatile Singleton instance;

    private Singleton() {
    }

    public static Singleton getInstance() {

        if (instance == null) {

            synchronized (Singleton.class) {

                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }

        return instance;
    }
}

public class SingletonThreadDemo{

    public static void main(String[] args)
            throws InterruptedException {

        Runnable task = () -> {

            Singleton obj = Singleton.getInstance();

            System.out.println(
                Thread.currentThread().getName()
                + " : "
                + System.identityHashCode(obj)
            );
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
    }
}
