import java.time.LocalDateTime;

public class CourseOffering {
    
    private long StudentID;
    private long InstructorID;
    private long CourseID;
    private LocalDateTime Time;
    private long SectionNo;
    private long RoomId;
    private int Year;
    private String Semester;

    public CourseOffering(
        long StudentID, long InstructorID, long CourseID,
        LocalDateTime Time,
        long SectionNo, long RoomId,
        int Year, String Semester
    ){
        this.StudentID = StudentID;
        this.InstructorID = InstructorID;
        this.CourseID = CourseID;
        this.Time = Time;
        this.SectionNo = SectionNo;
        this.RoomId = RoomId;
        this.Year = Year;
        this.Semester = Semester;
    }

    public long getStudentID() {
        return StudentID;
    }

    public long getInstructorID() {
        return InstructorID;
    }

    public long getCourseID() {
        return CourseID;
    }

    public LocalDateTime getTime() {
        return Time;
    }

    public long getSectionNo() {
        return SectionNo;
    }

    public long getRoomId() {
        return RoomId;
    }

    public int getYear() {
        return Year;
    }

    public String getSemester() {
        return Semester;
    }
}
