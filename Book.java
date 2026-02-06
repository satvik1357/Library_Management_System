package Library_Management;

public class Book {
    private int bookId;
    private String bookName;
    private String author;
    private boolean isIssued;

    public Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.isIssued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issueBook() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }

    public void displayBook() {
        System.out.println(bookId + " | " + bookName + " | " + author + " | Issued: " + isIssued);
    }
}
