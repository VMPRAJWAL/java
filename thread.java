class Mythread implements Runnable{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Thread is running: "+i+Thread.currentThread().getName());
            try{
                Thread.sleep(500);
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
public class thread {
    public static void main(String[] args) {
        Mythread mythread = new Mythread();
        Thread t1 = new Thread(mythread);
        Thread t2 = new Thread(mythread);
        t1.start();
        t2.start();
    }
}
