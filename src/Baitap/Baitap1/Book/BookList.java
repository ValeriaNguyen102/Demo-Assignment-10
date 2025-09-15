package Baitap.Baitap1.Book;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class BookList {

    private ArrayList<Book> bookList;

    public BookList() {
        bookList = new ArrayList<>();
    }

    public ArrayList<Book> getBookList() {
        return bookList;
    }

    public void setBookList(ArrayList<Book> bookList) {
        this.bookList = bookList;
    }

    public void addBook(Book book) {
        bookList.add(book);
    }

    public Book findBookById(String id) {
        for (Book b : bookList) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public boolean updateBookById(String id, Scanner sc) {
        Book b = findBookById(id);
        if (b == null) {
            return false;
        }

        System.out.print("Enter new Title (leave blank to keep): ");
        String title = sc.nextLine().trim();
        if (!title.isEmpty()) {
            b.setTitle(title);
        }

        System.out.print("Enter new Base Price (leave blank to keep): ");
        String priceStr = sc.nextLine().trim();
        if (!priceStr.isEmpty()) {
            try {
                double price = Double.parseDouble(priceStr);
                b.setBasePrice(price);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, keeping old price.");
            }
        }

        if (b instanceof TextBook tb) {
            System.out.print("Enter new Subject (leave blank to keep): ");
            String subject = sc.nextLine().trim();
            if (!subject.isEmpty()) {
                tb.setSubject(subject);
            }
        } else if (b instanceof ReferenceBook rb) {
            System.out.print("Enter new Publisher (leave blank to keep): ");
            String pub = sc.nextLine().trim();
            if (!pub.isEmpty()) {
                rb.setPublisher(pub);
            }
        }

        return true;
    }

    public boolean deleteBookById(String id) {
        Iterator<Book> it = bookList.iterator();
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getId().equals(id)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public void displayAllBooks() {
        if (bookList.isEmpty()) {
            System.out.println("(No books)");
            return;
        }
        for (Book b : bookList) {
            b.displayDetails();
        }
    }

    public Book findMostExpensiveBook() {
        if (bookList.isEmpty()) {
            return null;
        }
        Book max = bookList.get(0);
        for (Book b : bookList) {
            if (b.calculatePrice() > max.calculatePrice()) {
                max = b;
            }
        }
        return max;
    }

    public void countBooks() {
        int textCount = 0, refCount = 0;
        for (Book b : bookList) {
            if (b instanceof TextBook) {
                textCount++;
            } else if (b instanceof ReferenceBook) {
                refCount++;
            }
        }
        System.out.println("TextBooks: " + textCount + ", ReferenceBooks: " + refCount);
    }
}

