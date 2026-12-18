package day06;

public class MethodDemo {

    // 1. Method WITHOUT return, WITHOUT parameters
    static void greet(){
            System.out.println("Hello form a method!");
    }

    // 2. Method WITH parameters, WITHOUT return
    static void greetUser(String name){
        System.out.println("Hello " + name);
    }

    // 3. Method WITH parameters AND return value
    static int add(int a, int b){
        return a + b;
    }

    public static void main(String[] args){
        greet();
        greetUser("Ram");

        int result = add(5, 10);    // store the returned value
        System.out.println("Sum: " + result);

        System.out.println(add(10, 20));  // or use it directly
    }
}
