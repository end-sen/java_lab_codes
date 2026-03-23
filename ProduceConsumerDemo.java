import java.util.function.Consumer;

class SharedBuffer{
    int data;
    boolean available = false;
    synchronized void produce(int value) throws InterruptedException{
        while(available){
            wait();
            data = value;

            System.out.println("Produced:"+ value);
            available = true;
            notify();
        }
    }
    synchronized void consume() throws InterruptedException{
        while(!available){
            wait();
        }
        System.out.println("Consumed:"+ data);
        available = false;
        notify();
    }
}

class Produce extends Thread{
    SharedBuffer buffer;
    Produce(SharedBuffer buffer){
        this.buffer = buffer;
    }
    public void run(){
        try{
            for(int i =0 ; i<5 ; i++){
                buffer.produce(i);
            }
        }catch(InterruptedException e){}
    }
}

class Consumer extends Thread{
    SharedBuffer buffer;
    Consumer(SharedBuffer buffer){
        this.buffer = buffer;
    }
    public void run(){
        try{
            for(int i =0 ; i<5 ; i++){
                buffer.consume();
            }
        }catch(InterruptedException e){}
    }
}

public class ProduceConsumerDemo{
    public static void main(String[] args){
        SharedBuffer buffer = new SharedBuffer();
        Produce p = new Produce(buffer);
        Consumer c = new Consumer(buffer);
        c.start();
        p.start();
    }
}