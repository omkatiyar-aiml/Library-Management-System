import java.util.ArrayList;
import java.util.Scanner;

class Book {

    int id;
    String title;
    String author;

    Book(int id, String title, String author) {

        this.id = id;
        this.title = title;
        this.author = author;
    }
}

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Book
    public static void addBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));

        System.out.println("Book Added Successfully!");
    }

    // View Books
    public static void viewBooks() {

        if (books.isEmpty()) {

            System.out.println("No Books Available.");
            return;
        }

        System.out.println("\n===== Book List =====");

        for (Book book : books) {

            System.out.println("Book ID: " + book.id);
            System.out.println("Book Title: " + book.title);
            System.out.println("Author Name: " + book.author);

            System.out.println("----------------------");
        }
    }

    // Search Book
    public static void searchBook() {

        System.out.print("Enter Book ID to Search: ");

        int id = sc.nextInt();

        for (Book book : books) {

            if (book.id == id) {

                System.out.println("Book Found!");

                System.out.println("Book Title: " + book.title);
                System.out.println("Author Name: " + book.author);

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    // Delete Book
    public static void deleteBook() {

        System.out.print("Enter Book ID to Delete: ");

        int id = sc.nextInt();

        for (Book book : books) {

            if (book.id == id) {

                books.remove(book);

                System.out.println("Book Deleted Successfully!");

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== Library Management System =====");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    deleteBook();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);
    }
}