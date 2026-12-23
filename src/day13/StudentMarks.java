package day13;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class StudentMarks {
    static final String FILE_NAME = "marks.txt";

    static void validateMarks(int marks) throws InvalidMarksException{
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks! Please enter marks between 0 and 100.");
        }
    }

    static void saveStudentRecord(String name, int marks) throws IOException{
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(name + "," + marks);
            writer.newLine();
        }
    }

    static void displayStudentReport(){
        int studentCount = 0;
        int totalMarks = 0;
        int highestMarks = Integer.MIN_VALUE;
        String topperName = "";

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] recordParts = line.split(",");

                if (recordParts.length != 2) {
                    continue;
                }
                try {
                    String name = recordParts[0];
                    int marks = Integer.parseInt(recordParts[1].trim());

                    System.out.println("Student: " + name + " | Marks: " + marks);
                    totalMarks += marks;
                    studentCount++;
                    if (marks > highestMarks) {
                        highestMarks = marks;
                        topperName = name;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid record: " + line);
                    continue;
                }
            }

            if (studentCount > 0) {
                System.out.println("Total students: " + studentCount);
                System.out.println("Average marks: " + (double) totalMarks / studentCount);
                System.out.println("Class topper: " + topperName + " (" + highestMarks + ")");            }

        } catch (FileNotFoundException e) {
            System.out.println("No student records found. Please add students first.");
            return;
        } catch (IOException e) {
            System.out.println("Error reading student records: " + e.getMessage());
            return;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char userChoice;
        String name;
        int marks;
        try {
            do {
                System.out.print("Enter student name: ");
                name = sc.next();

                boolean valid = true;
                do {
                    System.out.print("Enter marks (0-100): ");
                    marks = sc.nextInt();
                    try {
                        validateMarks(marks);
                        valid = false;
                    }  catch (InvalidMarksException e){
                        System.out.println(e.getMessage());
                    }
                } while (valid);
                saveStudentRecord(name, marks);
                System.out.print("Do you want to add another student? (y/n): ");
                userChoice = sc.next().toLowerCase().charAt(0);

            } while (userChoice == 'y');

        } catch (IOException e){
            System.out.println("Error saving student record: " + e.getMessage());
        }
        displayStudentReport();
        sc.close();
    }
}