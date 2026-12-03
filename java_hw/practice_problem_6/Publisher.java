public class Publisher {
    
    public int Id;
    public String Name;
    public String Address;
    public int PhoneNo;

    public void AddPub(){
        System.out.println("publisher added");
    }

    public void ModifyPub(){
        System.out.println("publisher information modified");
    }

    public void DeletePub(){
        System.out.println("publisher deleted");
    }

    public void OrderStatus(){
        System.out.println("checking order status");
    }
}
