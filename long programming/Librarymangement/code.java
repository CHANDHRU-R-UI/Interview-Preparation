import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }
}

public class code {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList<>();

    public static void main(String[] args) {

        // Sample books
        books.add(new Book(1, "Java", "James"));
        books.add(new Book(2, "Python", "Rossum"));
        books.add(new Book(3, "C++", "Bjarne"));

        int choice;

        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showBooks();
                    break;

                case 2:
                    addBook();
                    break;

                case 3:
                    issueBook();
                    break;

                case 4:
                    returnBook();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void showBooks() {
        System.out.println("\n--- Book List ---");
        for (Book b : books) {
            System.out.println(b.id + " | " + b.title + " | " + b.author +
                    " | " + (b.issued ? "Issued" : "Available"));
        }
    }

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Title: ");
        String title = sc.next();
        System.out.print("Enter Author: ");
        String author = sc.next();

        books.add(new Book(id, title, author));
        System.out.println("Book Added!");
    }

    static void issueBook() {
        System.out.print("Enter Book ID to Issue: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id && !b.issued) {
                b.issued = true;
                System.out.println("Book Issued!");
                return;
            }
        }
        System.out.println("Book not available!");
    }

    static void returnBook() {
        System.out.print("Enter Book ID to Return: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id && b.issued) {
                b.issued = false;
                System.out.println("Book Returned!");
                return;
            }
        }
        System.out.println("Invalid return!");
    }
}