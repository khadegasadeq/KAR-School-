package school_kar;

import java.util.ArrayList;

public class Student extends Person {

    private ArrayList<Grade> grades; 

    public Student(int id, String name, int dateOfBirth) {
        super(id, name, dateOfBirth);
        this.grades = new ArrayList<>();
    }

    public void addGrade(Subject subject, double score, String term) {
        Grade grade = new Grade(this, subject, score, term);
        grades.add(grade);
    }

    public ArrayList<Grade> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<Grade> grades) {
        this.grades = grades;
    }

    @Override
    public String toString() {
        return super.toString() + ", grades=" + grades;
    }

}
