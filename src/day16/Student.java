package day16;

public class Student {
    static int totalStudent = 0;

    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.marks = marks;
        this.rollNo = rollNo;
        totalStudent++;
    }

    Student(String name, int rollNo) {
        this(name, rollNo, 0.0);       // calls the 3-parameter constructor
    }

    void display() {
        System.out.println(rollNo + " | " + name + " | " + marks);
    }

    boolean isPassed() {
        return marks >= 40;
    }

    static int getTotalStudents() {
        return totalStudent;
    }
}
