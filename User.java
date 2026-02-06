package Library_Management;

public class User {
    protected int userId;
    protected String userName;

    public User(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    public void viewBooks(Library library) {
        library.showBooks();
    }

    public void issueBook(Library library, int bookId) {
        library.issueBook(bookId);
    }

    public void returnBook(Library library, int bookId) {
        library.returnBook(bookId);
    }
}

