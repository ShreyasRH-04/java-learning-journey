package day16;

public class LibraryDemo {
    public static void main(String[] args) {
        Book b1 = new Book("Can't Hurt Me","David Goggins ",599.00);
        Book b2 = new Book("Ikigai","Francesc Miralles",149.00);
        Book b3 = new Book("Atomic Habits","James Clear",250.00);

        b1.issue();
        b1.issue();
        b1.returnBook();
        b1.display();

        System.out.println();

        b3.issue();
        b3.returnBook();
        b3.display();

        System.out.println("\nTotal Books: " + Book.getTotalBooks());
    }
}