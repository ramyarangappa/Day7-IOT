package LambdaExpression;

interface Calculator{
    int add(int a,int b);
}
public class Ex3 {
    static void main() {
        Calculator c = (a, b) -> a + b;
        System.out.println(c.add(10,20));
    }
}



