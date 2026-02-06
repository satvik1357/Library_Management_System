package Library_Management;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        Admin admin = new Admin(1, "Admin");
        User user = new User(101, "User");

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Admin Panel");
            System.out.println("2. User Panel");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Admin Panel ---");
                    System.out.println("1. Add Book");
                    System.out.println("2. Remove Book");
                    System.out.println("3. View Books");
                    int adminChoice = sc.nextInt();

                    if (adminChoice == 1) {
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        admin.addBook(library, new Book(id, name, author));
                    } 
                    else if (adminChoice == 2) {
                        System.out.print("Enter Book ID to remove: ");
                        admin.removeBook(library, sc.nextInt());
                    } 
                    else if (adminChoice == 3) {
                        library.showBooks();
                    }
                    break;

                case 2:
                    System.out.println("\n--- User Panel ---");
                    System.out.println("1. View Books");
                    System.out.println("2. Issue Book");
                    System.out.println("3. Return Book");
                    int userChoice = sc.nextInt();

                    if (userChoice == 1) {
                        user.viewBooks(library);
                    } 
                    else if (userChoice == 2) {
                        System.out.print("Enter Book ID to issue: ");
                        user.issueBook(library, sc.nextInt());
                    } 
                    else if (userChoice == 3) {
                        System.out.print("Enter Book ID to return: ");
                        user.returnBook(library, sc.nextInt());
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
