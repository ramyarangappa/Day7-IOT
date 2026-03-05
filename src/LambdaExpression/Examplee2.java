package LambdaExpression;

interface Calculator1{
    int add(int a,int b);
}
public class Examplee2{
    static void main() {
        Calculator c = new Calculator(){
            @Override
            public int add(int a,int b){
                return a+b;
            }
        };
        int result=c.add(10,20);
        System.out.println("Result:" +result);
    }
}
