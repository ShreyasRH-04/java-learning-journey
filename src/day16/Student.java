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

    static double schoolAverage(Student[] list) {
        double total = 0;

        for(int i=0; i<list.length; i++) {
            total += list[i].marks;
        }

        return (total/list.length);
    }

    static Student findTopper(Student[] list) {
        Student topper = list[0];
        for(int i=1; i<list.length; i++) {
            if(list[i].marks > topper.marks) {
                topper = list[i];
            }
        }
        return topper;
    }
}
