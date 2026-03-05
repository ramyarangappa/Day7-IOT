package LambdaExpression;


public class NewWay {
    static void main() {
        Thread t1= new Thread(() -> System.out.println("MyTask1 is Running")); //after() we can use {} to write body
        Thread t2=new Thread(()->{
            for (int i=0;i<10;i++) {
                System.out.println("MyTask2 is Running" + i);
            }
            });
t1.start();
t2.start();
        }
    }

