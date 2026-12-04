package day01;

public class Main {
    public static void main(String[] args){
       String name = "Ram";
       int age = 20;
       double cgpa = 8.5;

       System.out.println("Name :" + name);
       System.out.println("Age :" + age);
       System.out.println();

       System.out.printf("%-10s %-5s %-5s %n", "Name", "Age", "CGPA");

       System.out.printf("%-10s %-5d %-5.1f %n", name, age, cgpa);
    }
}