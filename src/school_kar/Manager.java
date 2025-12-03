package school_kar;
import java.util.ArrayList;

public class Manager extends Employee {
    private ArrayList<Teacher> teachers; // aggregation - manage one or mor teacher

    public Manager(int id, String name, int dateOfBirth, double salary) {
        super(id, name, dateOfBirth, salary);
        this.teachers = new ArrayList<>();
    }

    @Override
    public double calculateSalary() {
        
        return getSalary(); 
    }

    @Override
    public String toString() {
        return super.toString()+ "Manager{" + "teachers=" + teachers + '}';
    }

   
}
