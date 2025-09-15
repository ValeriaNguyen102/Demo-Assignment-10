package Baitap.Baitap1.Book;

public class ReferenceBook extends Book{

    private String publisher;

    public ReferenceBook() {
    }

    public ReferenceBook(String id, String title, double basePrice) {
        super(id, title, basePrice);
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    @Override
    public double calculatePrice() {
        return getBasePrice()*1.2;
    }
    @Override 
    public void displayDetails() {
        System.out.println("ID: " + getId() + ", Title: " + getTitle() + ", BasePrice: " + getBasePrice() + ", Publisher: " + publisher + ", FinalPrice: " + calculatePrice());
    }
} 

