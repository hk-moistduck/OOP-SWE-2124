public class Instructor {
    
    private long ID;
    private String Name;
    private String Department;
    private String Title;

    public Instructor(long ID, String Name, String Department, String Title){
        this.ID = ID;
        this.Name = Name;
        this.Department = Department;
        this.Title = Title;
    }

    public long getID() {
        return ID;
    }

    public String getName() {
        return Name;
    }

    public String getDepartment() {
        return Department;
    }

    public String getTitle() {
        return Title;
    }
}
