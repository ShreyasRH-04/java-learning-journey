package day16;

public class Book {
    static int totalBooks = 0;

    String title;
    String author;
    double price;
    boolean isIssued;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isIssued = false;
        totalBooks++;
    }

    void display() {
        System.out.println(title + " | " + author + " | " + price + " | " + isIssued);
    }

    void issue() {
        if (isIssued) {
            System.out.println("Already issued");
        } else {
            isIssued = true;
            System.out.println("Book issued successfully");
        }
    }

    void returnBook() {
        isIssued = false;
        System.out.println("Book returned successfully");
    }

    static int getTotalBooks() {
        return totalBooks;
    }
}
