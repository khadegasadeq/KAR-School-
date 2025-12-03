package school_kar;

import java.util.ArrayList;

public class Subject implements java.io.Serializable {

    private String name;
    private String code;

    private int creditHours;
    private ArrayList<Grade> grades;

    public Subject(String name, String code, int creditHours) {
        this.name = name;
        this.code = code;
        this.creditHours = creditHours;
        this.grades = new ArrayList<>();
    }

    public void addGrade(Student student, double score, String term) {
        Grade grade = new Grade(student, this, score, term);
        grades.add(grade);
      
        student.addGrade(this, score, term);
    }

    public ArrayList<Grade> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<Grade> grades) {
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

   

    public int getCreditHours() {
        return creditHours;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    

    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    @Override
    public String toString() {
        return "Subject{"
                + "name=" + name
                + ", code=" + code
                + ", creditHours=" + creditHours
                + '}';
    }
}
