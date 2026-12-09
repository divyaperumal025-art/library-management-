import java.util.ArrayList;

// Book Class - Encapsulation
class Book {

    private int bookId;
    private String bookName;
    private boolean available = true;

    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

// User Class - Abstraction
abstract class User {

    private String userName;

    User(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    abstract void borrowBook(Library library, int bookId);

    abstract void returnBook(Library library, int bookId);
}

// Student Class - Inheritance
class Student extends User {

    Student(String userName) {
        super(userName);
    }

    @Override
    void borrowBook(Library library, int bookId) {
        library.borrowBook(bookId);
    }

    @Override
    void returnBook(Library library, int bookId) {
        library.returnBook(bookId);
    }
}

// Library Class
class Library {

    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    void borrowBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId && book.isAvailable()) {

                book.setAvailable(false);
                System.out.println("Book borrowed successfully.");
                return;
            }
        }

        System.out.println("Book not available.");
    }

    void returnBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId && !book.isAvailable()) {

                book.setAvailable(true);
                System.out.println("Book returned successfully.");
                return;
            }
        }

        System.out.println("Invalid book ID or book already returned.");
    }

    void displayBooks() {

        for (Book book : books) {

            System.out.println(
                book.getBookId() + " - " +
                book.getBookName() + " - " +
                (book.isAvailable() ? "Available" : "Borrowed")
            );
        }
    }
}

// Main Class
public class LibraryManagementSystem {

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(101, "Java Programming");
        Book b2 = new Book(102, "Python Programming");

        library.addBook(b1);
        library.addBook(b2);

        Student student = new Student("Dhanam");

        System.out.println("\nAvailable Books:");
        library.displayBooks();

        System.out.println("\nBorrowing Book:");
        student.borrowBook(library, 101);

        System.out.println("\nBooks After Borrowing:");
        library.displayBooks();

        System.out.println("\nReturning Book:");
        student.returnBook(library, 101);

        System.out.println("\nFinal Book List:");
        library.displayBooks();
    }
          }
