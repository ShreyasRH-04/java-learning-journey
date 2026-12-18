package day06;

public class MathMethods {

    static boolean isPrime(int n){

        if (n <= 1){
           return false;
        }
        for (int i = 2; i <= n/i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static long factorial(long n){
        long fact = 1;

        if (n < 0) {
            return -1;
        } else if (n==0 || n==1) {
            return 1;
        }
        for (long i = 1; i <= n; i++) {
             fact = fact * i;
        }
        return fact;
    }

    static void printFibonacci(int count){
        int a = 0, b = 1, sum = 0;

        if(count <= 0){
            return;
        }
        System.out.print(" " + a);

        if(count == 1){
            return;
        }

        System.out.print(" " + b);

        for (int i = 2; i <= count-1; i++) {

            sum = a + b;

            System.out.print(" " + sum);
            a = b;
            b = sum;
        }
    }
    public static void main(String[] args){

        System.out.println(isPrime(11));
        System.out.println(factorial(5));
        printFibonacci(10);
    }
}