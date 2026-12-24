package day14;

public class RecursionDemo {

    static long factorial(int n) {
        if(n==0) {
            return 1;
        }
        return n * factorial(n-1);
    }

    static void countsDown(int n) {
        if(n==0){
            return;
        }
        System.out.print(n + " ");
        countsDown(n-1);
    }

    static void countsUp(int n) {
        if(n==0) {
            return;
        }
        countsUp(n-1);
        System.out.print(n + " ");
    }

    public static void main(String[] args){
        System.out.println(factorial(5));   // 120
        countsDown(5);                      // 5 4 3 2 1
        System.out.println();
        countsUp(5);                        // 1 2 3 4 5
    }
}