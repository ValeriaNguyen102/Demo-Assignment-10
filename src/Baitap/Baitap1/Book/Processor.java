package Baitap.Baitap1.Book;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookList bookList = new BookList();

        int choice;
        do {
            System.out.println("\n--- Book Management Menu ---");
            System.out.println("1. Add new TextBook");
            System.out.println("2. Add new ReferenceBook");
            System.out.println("3. Update book by ID");
            System.out.println("4. Delete book by ID");
            System.out.println("5. Find book by ID");
            System.out.println("6. Display all books");
            System.out.println("7. Find the most expensive book");
            System.out.println("8. Count TextBooks and ReferenceBooks");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: "); String id = sc.nextLine().trim();
                    System.out.print("Enter Title: "); String title = sc.nextLine().trim();
                    System.out.print("Enter Base Price: "); double price = readDouble(sc);
                    System.out.print("Enter Subject: "); String subject = sc.nextLine().trim();
                    bookList.addBook(new TextBook(id, title, price, subject));
                    System.out.println("TextBook added.");
                }
                case 2 -> {
                    System.out.print("Enter ID: "); String id = sc.nextLine().trim();
                    System.out.print("Enter Title: "); String title = sc.nextLine().trim();
                    System.out.print("Enter Base Price: "); double price = readDouble(sc);
                    System.out.print("Enter Publisher: "); String publisher = sc.nextLine().trim();
                    BookList.addBook(new ReferenceBook(id, title, price, publisher));
                    System.out.println("ReferenceBook added.");
                }
                case 3 -> {
                    System.out.print("Enter ID to update: "); String id = sc.nextLine().trim();
                    if (bookList.updateBookById(id, sc)) System.out.println("Book updated.");
                    else System.out.println("Book not found.");
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: "); String id = sc.nextLine().trim();
                    if (bookList.deleteBookById(id)) System.out.println("Book deleted.");
                    else System.out.println("Book not found.");
                }
                case 5 -> {
                    System.out.print("Enter ID to find: "); String id = sc.nextLine().trim();
                    Book b = bookList.findBookById(id);
                    if (b != null) b.displayDetails();
                    else System.out.println("Book not found.");
                }
                case 6 -> bookList.displayAllBooks();
                case 7 -> {
                    Book b = bookList.findMostExpensiveBook();
                    if (b != null) b.displayDetails();
                    else System.out.println("No books in the list.");
                }
                case 8 -> bookList.countBooks();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, enter again: ");
            }
        }
    }
}


