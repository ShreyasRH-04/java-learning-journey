package day13;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileDemo {
    public static void main(String[] args) {
        File file = new File("notes.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))){
            bw.write("hello file");
            bw.newLine();
            bw.write("Second line");
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Write failed: " + e.getMessage());
        }

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            bw.write("Third line (appended)");
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Append failed: " + e.getMessage());
        }

        // READ: line by line until null
        try(BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {    // specific first
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {             // general LAST
            System.out.println("Read failed: " + e.getMessage());
        }
    }
}