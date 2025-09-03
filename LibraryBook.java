class Book {
    int bookId;
    String title;
    String author;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

class Library {
    String libraryName;
    static int totalBooks;

    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    public void addBook(Book b) {
        totalBooks++;
        System.out.println("Book Added: " + b.getTitle() + " by " + b.getAuthor());
    }

    public void displayTotalBooks() {
        System.out.println("Total Books in " + libraryName + ": " + totalBooks);
    }
}

public class LibraryBook {
    public static void main(String[] args) {
        Library lib = new Library("City Library");

        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Effective Java", "Joshua Bloch");

        lib.addBook(b1);
        lib.addBook(b2);

        lib.displayTotalBooks();
    }
}
