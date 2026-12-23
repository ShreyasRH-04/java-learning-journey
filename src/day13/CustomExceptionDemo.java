package day13;

public class CustomExceptionDemo {

    static void validateMarks(int marks) throws InvalidMarksException{
        if(marks<0 || marks>100) {
            throw new InvalidMarksException("Marks must be 0-100, got " + marks);
        }
        System.out.println("Valid marks: " + marks);
    }
    public static void main(String[] args) {
        try {
            validateMarks(78);
            validateMarks(125);     // throw
            validateMarks(87);      // skipped
        }
        catch(InvalidMarksException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}