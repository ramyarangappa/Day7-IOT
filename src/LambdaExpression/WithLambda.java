package LambdaExpression;

     interface Greeting{
         void sayHello();
     }
     class Demo{
          public static void main() {
             Greeting g=() -> {
                 System.out.println("Hello World");
             };
             g.sayHello();
         }
     }


