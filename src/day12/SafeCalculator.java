package day12;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SafeCalculator {
    static double divide(double a, double b) {
        if(b ==0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice = 'y';
        boolean valid = false;

        while(choice == 'y') {
            valid = false;
            while(!valid) {
                try {
                    System.out.print("Enter first number: ");
                    double a = sc.nextDouble();

                    System.out.print("Enter operator (+ - * /): ");
                    char oper = sc.next().charAt(0);

                    System.out.print("Enter second number: ");
                    double b = sc.nextDouble();

                    switch (oper) {
                        case '+':
                            System.out.println("Add: " + (a + b));
                            valid = true;
                            break;
                        case '-':
                            System.out.println("Sub: " + (a - b));
                            valid = true;
                            break;
                        case '*':
                            System.out.println("Mul: " + (a * b));
                            valid = true;
                            break;
                        case '/':
                            System.out.println("Div: " + divide(a, b));
                            valid = true;
                            break;
                        default:
                            System.out.println("Invalid operator");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Please enter numbers only.");
                    sc.nextLine();                    // clear the bad input
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }
            }
            System.out.print("Continue (y/n)? ");
            choice = sc.next().charAt(0);
        }
        sc.close();
    }
}