class counter {
    private int count=0;

    public void increment(){
        count++;
    }

    public int getCount(){
        return count;
    }
}

class ThreadDemo extends Thread{
    counter counter;

    ThreadDemo(counter counter){
        this.counter=counter;
    }

    public void run(){
        for(int i=0;i<1000;i++){
            counter.increment();
        }
    }
}

public class synchronization {
    public static void main(String[] args){

        counter counter = new counter();
        ThreadDemo t1 = new ThreadDemo(counter);
        ThreadDemo t2 = new ThreadDemo(counter);
        
            t1.start();
            t2.start();
        try{
            t1.join();
            t2.join();
        }catch(Exception e){    
            System.out.println(e);
        }
        

        System.out.println("Final count: "+counter.getCount());
    }
    
}
