public class MyThread extends Thread {

    public void run() {
        try {
            for (int i = 0; i < 6; i++) {
                System.out.println(getName() + " is printing number: " + i + " from the list");
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.setName("Thread 1");
        MyThread t2 = new MyThread();
        t2.setName("Thread 2");
        MyThread t3 = new MyThread();
        t3.setName("Thread 3");
        MyThread t4 = new MyThread();
        t4.setName("Thread 4");
        MyThread t5 = new MyThread();
        t5.setName("Thread 5");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();


    }
}
