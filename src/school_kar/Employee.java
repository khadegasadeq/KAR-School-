package school_kar;
public abstract class Employee extends Person {
    private double salary;

    
    public Employee(int id, String name, int dateOfBirth, double salary) {
        super(id, name, dateOfBirth);
        this.salary = salary;
    }
    public Employee(){
        super();
    }
    
 // Getters and Setters
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public abstract double calculateSalary();
}
