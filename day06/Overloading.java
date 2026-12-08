package day06;

public class Overloading {

    static int add(int a, int b){
        return a + b;
    }

    static int add(int a, int b, int c){  // different number of parameters
        return a + b + c;
    }

    static double add(double a, double b){  // different types
        return a + b;
    }

    public static void main(String[] args){
        System.out.println(add(2, 3));         // calls the int version: 5
        System.out.println(add(2,3,4));     // calls the 3-parameter version: 9
        System.out.println(add(2.5, 3.5));     // calls the double version: 6.0
    }
}