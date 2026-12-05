package day02;

public class Basics {
    public static void main(String[] args){
        int age = 20;
        String name = "Ram";
        double cgpa = 9.9;
        char grade = 'A';
        boolean isStudent = true;

        System.out.println(name + " " + age + " " + cgpa + " " + grade + " " + isStudent);

        int a = 10;
        double b = a; // 10.0

        double price = 99.99;
        int rounded = (int) price; // 99

        int x = 7/2;  // 3
        double y = 7/2;  // 3.0
        double z = 7.0/2;  // 3.5

        System.out.println(b + " " + rounded + " " + x + " " + y + " " + z);

        int m = 5;
        System.out.println(m++); // first print 5 and then increment to 6 ( m = 6)
        System.out.println(++m); // first increment 6 to 7 and print it, and then assign 7 to 'm'

        String status = age >= 18 ? "Adult" : "Minor";
        System.out.println(status);
    }
}