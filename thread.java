//class Mythread extends thread{
    //public void run(){
       // System.out.println("This is a thread");
    //}
    //public void start(){
       // run();
       // System.out.println("This is the start thread");
  //  }


//}

abstract class Mythread implements Runnable{
    public void display(){
        System.out.println("This is a thread2");
    }
    
}

public class thread {
    public static void main(String[] args){
        //Mythread mythread = new Mythread();
        //mythread.start();
        //System.out.println("This is the main thread");
        Mythread mythread = new Mythread() {
        @Override
        public void display(){
            System.out.println("This is display method");
            return;
        }

        @Override
        public void run() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'run'");
        }
        
        };

        mythread.display();
    }
}
