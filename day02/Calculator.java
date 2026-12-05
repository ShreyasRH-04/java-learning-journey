package day02;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char c = 'y';

        System.out.println("---- Calculator Program ----");

        while (c == 'y') {

            System.out.print("Enter any 2 value: ");
            double a = sc.nextDouble();
            double b = sc.nextDouble();

            System.out.print("Enter value:\n1:Add 2:Sub 3:Mul 4:Div 5:Mod\n");
            int val = sc.nextInt();

            switch (val) {
                case 1:
                    System.out.println("result: " + (a + b));
                    break;
                case 2:
                    System.out.println("result: " + (a - b));
                    break;
                case 3:
                    System.out.println("result: " + (a * b));
                    break;
                case 4:
                    System.out.println("result: " + (a / b));
                    break;
                case 5:
                    System.out.println("result: " + (a % b));
                    break;
                default:
                    System.out.println("Invalid input");
                    break;
            }

            System.out.println("Continue : (yes/no)");
            c = Character.toLowerCase(sc.next().charAt(0));
        }

        sc.close();
    }
}
