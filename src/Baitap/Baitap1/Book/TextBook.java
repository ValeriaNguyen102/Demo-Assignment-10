package Baitap.Baitap1.Book;


public class TextBook extends Book {

    private String subject;

    public TextBook() {
    }

    public TextBook(String id, String title, double basePrice) {
        super(id, title, basePrice);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public void addBook(Book book) {
    System.out.println("Use BookList to add books.");
    } 
    
    @Override
    public boolean updateBookById(String id) {
        return this.getId().equals(id);
        }
    

    @Override 
    public void displayDetails() {
        System.out.println("ID: " + getId() + ", Title: " + getTitle() + ", BasePrice: " + getBasePrice() + ", Subject: " + subject);
    }

    @Override
    public double calculatePrice() {
        return getBasePrice()*1.1;
    }
}

