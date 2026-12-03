class Book{

    String title;
    String author;

    public Book(String title){
        this.title = title;
        this.author = "N/A";
    }

    public Book(String title, String author){
        this.title = title;
        this.author = author;
    }

    public void displayInfo(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        
        Book book1 = new Book("java programming");
        Book book2 = new Book("computer organization and design", "hennesey");

        book1.displayInfo();
        System.out.println();
        book2.displayInfo();
    }
}
