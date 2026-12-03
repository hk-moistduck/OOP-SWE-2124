import java.time.LocalDate;

public class User {
    
    public int UserID;
    public String UserName;
    public String UserAddress;
    public int PhoneNo;

    public void ReturnBooks(){
        System.out.println(UserName + " returned a book");
    }

    public int PayFine(LocalDate Dt){
        System.out.println("fine paid on: " + Dt);

        return 0;
    }

    public void AddNewUser(){
        System.out.println("new user added");
    }

    public void DeleteUser(){
        System.out.println("user deleted");
    }

    public void UpdateDetails(){
        System.out.println("user details updated");
    }

    public void BookPurchase(){
        System.out.println("book purchased");
    }
}
