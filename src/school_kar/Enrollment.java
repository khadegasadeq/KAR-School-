package school_kar;

public class Enrollment implements java.io.Serializable {

    private Student student; // aggregation 
    
    private char sex;
    private String academicYear;

    public Enrollment(Student student, char sex, String academicYear) {
        this.student = student;
        this.sex = sex;
        this.academicYear = academicYear;
    }

    // Getters and Setters

    public Student getStudent() {
        return student;
    }

    public char getSex() {
        return sex;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    @Override
    public String toString() {
        return "Enrollment{" + "student=" + student + ", sex=" + sex + ", academicYear=" + academicYear + '}';
    }
    
    
    
}
