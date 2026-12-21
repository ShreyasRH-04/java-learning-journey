package day12;

public class FinallyDemo {
     static int test(){
         try {
             return 1;
         }
         finally {
             System.out.println("finally runs even after return");
         }
    }

    public static void main(String[] args) {

         try {
             System.out.println("try");
             int x = 5 / 0;
         } catch (ArithmeticException e) {
             System.out.println("catch");
         } finally {
             System.out.println("finally");     // always printed
         }

         System.out.println(test());
    }
}
