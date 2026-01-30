package threads;

class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("Hello, " + super.getName());
        try{
            Thread.sleep(500);
        }catch (Exception e){
            throw new RuntimeException();
        }
    }
}

class YourClass extends Thread{
    @Override
    public void run() {
    }
}
public class App2 {
    public static void main() throws InterruptedException {
        MyThread myThread = new MyThread();
        myThread.setName("Thread1");
        YourClass yourClass = new YourClass();
        yourClass.setName("Thread2");

        myThread.start();
        myThread.join();
        yourClass.start();
    }
}
