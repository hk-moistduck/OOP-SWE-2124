public class Student {
    
    private long ID;
    private String Name;
    private String Program;

    public Student(long ID, String Name, String Program){
        this.ID = ID;
        this.Name = Name;
        this.Program = Program;
    }

    public long getID() {
        return ID;
    }

    public String getName() {
        return Name;
    }

    public String getProgram() {
        return Program;
    }
}
