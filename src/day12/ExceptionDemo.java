package day12;

public class ExceptionDemo {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;                        // exception happens here
            System.out.println("Result: " + result);    // skipped
        } catch(ArithmeticException e){
            System.out.println("Cannot divid by zero.");
            System.out.println("Details: " +e.getMessage());
        }

        System.out.println("Program continues...");
    }
}
