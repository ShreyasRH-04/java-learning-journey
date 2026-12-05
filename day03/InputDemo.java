package day03;
import java.util.Scanner;

public class InputDemo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        sc.nextLine();  // Solution -> use extra nextLine(); right after nextInt();

        System.out.println("Enter your name: ");
        String name = sc.nextLine();    // this gets skipped ( cause it reads enter key of nextInt();)

        System.out.println(name + " is " + age);

        sc.close();
    }
}

// Run it and see the name get skipped. Then add sc.nextLine(); right after sc.nextInt(); to fix it.
