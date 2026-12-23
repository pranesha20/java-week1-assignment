import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Add book
    public void addBook(int id, String title, String author) {

        if (id <= 0 || title.trim().isEmpty()
                || author.trim().isEmpty()) {
            System.out.println("Invalid book details!");
            return;
        }

        if (searchBookById(id) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        Book book = new Book(id, title, author);
        books.add(book);

        System.out.println("Book added successfully!");
    }

    // View all books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        System.out.println("\n===== ALL BOOKS =====");

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Search by ID
    public Book searchBookById(int id) {

        for (Book book : books) {
            if (book.getBookId() == id) {
                return book;
            }
        }

        return null;
    }

    // Search by title
    public void searchBookByTitle(String title) {

        boolean found = false;

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title.trim())) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // Issue book
    public void issueBook(int id) {

        Book book = searchBookById(id);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
        }
        else {
            book.setAvailable(false);
            System.out.println("Book issued successfully!");
        }
    }

    // Return book
    public void returnBook(int id) {

        Book book = searchBookById(id);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (book.isAvailable()) {
            System.out.println("Book is not issued!");
        }
        else {
            book.setAvailable(true);
            System.out.println("Book returned successfully!");
        }
    }

    // Remove book
    public void removeBook(int id) {

        Book book = searchBookById(id);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (!book.isAvailable()) {
            System.out.println("Return the book before removing it!");
        }
        else {
            books.remove(book);
            System.out.println("Book removed successfully!");
        }
    }
}