package Library_Management;

public class Admin extends User {

    public Admin(int userId, String userName) {
        super(userId, userName);
    }

    public void addBook(Library library, Book book) {
        library.addBook(book);
    }

    public void removeBook(Library library, int bookId) {
        library.removeBook(bookId);
    }
}
 
