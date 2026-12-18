package day04;

public class FizzBuzz {
    public static void main(String[] args){
        for(int i=1; i<=30; i++){

            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
//  FizzBuzz.java =>
/*
    Print the numbers 1 to 30, but:
    multiples of 3 print Fizz
    multiples of 5 print Buzz
    multiples of both 3 and 5 print FizzBuzz
*/
