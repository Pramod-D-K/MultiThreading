
class MyThread2 implements Runnable{
    @Override
    public void run() {
       for (int i=0;i<5;i++){
           try {
               Thread.sleep(2000);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
           System.out.println("MyThread RunnableInterface is running  "+i);
           Thread.yield();
           try {
               Thread.sleep(2000);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
    }
}
class MyThread extends Thread{

    public void run(){

        for (int i=0;i<5;i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("MyThread ThreadClass is running  "+i);
            Thread.yield();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread mythread2= new Thread(new MyThread2());
        mythread2.start();
        mythread2.join();
        Thread.yield();
        Thread thread= new Thread(new MyThread());
        thread.start();
        System.out.println(mythread2.isAlive());
        //thread.run();
        for (int i=0;i<5;i++){
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Main is running  "+i);
            Thread.yield();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
