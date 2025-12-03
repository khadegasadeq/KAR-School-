package school_kar;

public class Grade implements java.io.Serializable  {

    private Student student;
    private Subject subject;
    private double score;
    private String term;

    public Grade(Student student, Subject subject, double score, String term) {
        this.student = student;
        this.subject = subject;
        this.score = score;
        this.term = term;
    }

    public Grade() {
    }

    // Getters and Setters

    public Student getStudent() {
        return student;
    }

    public Subject getSubject() {
        return subject;
    }

    public double getScore() {
        return score;
    }

    public String getTerm() {
        return term;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    @Override
    public String toString() {
        return "Grade{" +
               "student=" + student.getName() +
               ", subject=" + subject.getName() +
               ", score=" + score +
               ", term=" + term +
               '}';
    }
}
