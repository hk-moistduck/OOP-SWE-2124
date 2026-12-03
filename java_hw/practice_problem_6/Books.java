public class Books {
    
    public int BookId;
    public String BookName;
    public String BookAuthor;
    public String YearOfPub;
    public float Price;
    public String Status;

    public void AddNewBooks(){
        System.out.println("new book added");
    }

    public void DeleteBooks(){
        System.out.println("book deleted");
    }

    public void DisplayBookDetails(){
        System.out.println("Book ID: " + BookId);
        System.out.println("Book Name: " + BookName);
        System.out.println("Author: " + BookAuthor);
        System.out.println("Year: " + YearOfPub);
        System.out.println("Price: " + Price);
        System.out.println("Status: " + Status);
    }

    public void InquiryBook(){
        System.out.println("inquiring about book: " + BookName);
    }
}