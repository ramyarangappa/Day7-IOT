package Synchronization.withoutSync;

    class Counter{
        int count=0;
       synchronized void increment(){
            count++;
        }
    }
    public class Withsyn {
        static void main() {
            Synchronization.withoutSync.Counter c=new Synchronization.withoutSync.Counter();
            Thread t1=new Thread(() ->{
                for(int i=0;i<1000;i++){
                    c.increment();
                }
            });
            Thread t2=new Thread(() ->{
                for(int i=0;i<1000;i++){
                    c.increment();
                }
            });
            t1.start();
            t2.start();
            try{
                t1.join();
                t2.join();
            }catch (Exception e){}
            System.out.println("Count:" +c.count);
        }
    }


