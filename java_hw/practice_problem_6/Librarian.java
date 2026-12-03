public class Librarian {
    
    public int Id;
    public String Name;

    public void SearchBook(String name){
        System.out.println("searching for book: " + name);
    }

    public boolean VerifyMember(int id){
        System.out.println("verifying member ID: " + id);

        return true;
    }

    public void OrderBooks(){
        System.out.println("ordering books");
    }

    public void SellBooks(){
        System.out.println("selling books");
    }
}
