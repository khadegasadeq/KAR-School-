package school_kar;

import java.util.ArrayList;

public class Teacher extends Employee {

    private int dateOfAppointment;
    private String phoneNumber;

    private ArrayList<Subject> subjects; 

    public Teacher(int id, String name, int dateOfBirth, double salary, int dateOfAppointment, String phoneNumber) {
        super(id, name, dateOfBirth, salary);
        this.dateOfAppointment = dateOfAppointment;
        this.phoneNumber = phoneNumber;
        this.subjects = new ArrayList<>();
    }
    
    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    // Getters and Setters
    public int getDateOfAppointment() {
        return dateOfAppointment;
    }

    public void setDateOfAppointment(int dateOfAppointment) {
        this.dateOfAppointment = dateOfAppointment;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public double calculateSalary() {
        return getSalary();
    }

   
    public void addGrade(Student student, double grade) {    
        System.out.println("Added grade " + grade + " to student: " + student.getName());
    }

    @Override
    public String toString() {
        return  super.toString() + "Teacher{" + "dateOfAppointment=" + dateOfAppointment + ", phoneNumber=" + phoneNumber + ", subjects=" + subjects + '}';
    }
    
    

}
