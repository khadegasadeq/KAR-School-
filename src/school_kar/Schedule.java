
package school_kar;

public class Schedule  implements java.io.Serializable {
    // Aggregation
    private Subject subject;
    private ClassRoom classRoom;
    
    private String startTime;
    private String endTime;

    public Schedule(Subject subject, ClassRoom classRoom, String startTime, String endTime) {
        this.subject = subject;
        this.classRoom = classRoom;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // Getters and Setters

    public Subject getSubject() {
        return subject;
    }

    public ClassRoom getClassRoom() {
        return classRoom;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public void setClassRoom(ClassRoom classRoom) {
        this.classRoom = classRoom;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "Schedule{" + "subject=" + subject + ", classRoom=" + classRoom + ", startTime=" + startTime + ", endTime=" + endTime + '}';
    }
    
    
    
    
}