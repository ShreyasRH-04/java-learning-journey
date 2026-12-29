package day16;

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Ram",1,80.5 );    // Object 1
        Student s2 = new Student("Malhar",2,35.0 );   // Object 2
        Student s4 = new Student("Ishwar",4,87.78);
        Student s5 = new Student("Om",5,90.85);

        s2.marks = 85.70;                    // Change a field
        s2.display();
        System.out.println(s2.isPassed());  // true;

        Student s3 = s1;                  // NOT a copy (s1 & s3 hold the same reference)
        s3.name = "Changed";
        System.out.println(s1.name);      // "Changed"

        Student s = new Student("Bhakti",3);  // Calling 2 parameter cons.
        System.out.println("Default marks: "+s.marks);
        s.marks = 90.0;
        s.display();

        s1.display();
        System.out.println(s1.isPassed());
        s3.display();
        s4.display();
        System.out.println(s4.isPassed());
        s5.display();
        System.out.println(s5.isPassed());

        System.out.println("Total Students: "+Student.getTotalStudents());

        Student[] list = new Student[3];
        list[0] = new Student("Ram", 1,80.5);
        list[1] = new Student("Malhar", 2, 85.7);
        list[2] = new Student("Ishwar", 4, 87.78);
        System.out.println();
        for(int i=0; i<list.length; i++) {
            list[i].display();
        }

        System.out.println("School Average: " + Student.schoolAverage(list));

        Student topper = Student.findTopper(list);
        System.out.println("School Topper:");
        topper.display();
    }
}

/*
    Stack                    Heap
s1 ─────────────┬──────> [ name: "Changed", rollNo: 1, marks: 85.5 ]
s3 ─────────────┘

s2 ────────────────────> [ name: "Riya", rollNo: 2, marks: 60.0 ]

s1 and s3 hold the same reference, so changing one changes the other.
new creates the object, and the variable only holds its address.
 */