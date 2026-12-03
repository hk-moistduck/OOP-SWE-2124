public class Courses {
    
    private long ID;
    private String Syllabus;
    private String Title;
    private String Credits;
    private String Prerequisites;

    public Courses(long ID, String Syllabus, String Title, String Credits, String Prerequisites){
        this.ID = ID;
        this.Syllabus = Syllabus;
        this.Title = Title;
        this.Credits = Credits;
        this.Prerequisites = Prerequisites;
    }

    public long getID() {
        return ID;
    }

    public String getSyllabus() {
        return Syllabus;
    }

    public String getTitle() {
        return Title;
    }

    public String getCredits() {
        return Credits;
    }

    public String getPrerequisites() {
        return Prerequisites;
    }
}
