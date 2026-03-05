package LambdaExpression;

interface Greeting1{
    void sayHello();
}
class Demo2{
    public static void main() {
        Greeting g=new Greeting(){
            @Override
            public void sayHello(){
                System.out.println("Hello World");
            }
        };
        g.sayHello();
    }
}
