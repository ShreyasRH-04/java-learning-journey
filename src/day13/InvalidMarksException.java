package day13;

public class InvalidMarksException extends Exception {      // checked exception

    public InvalidMarksException(String message) {
        super(message);         // stores the message for getMessage()
    }
}