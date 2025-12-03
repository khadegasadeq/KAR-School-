package school_kar;

public class Supervisor extends Employee {

    private String areaOfSupervision;

    public Supervisor(int id, String name, int dateOfBirth, double salary, String areaOfSupervision) {
        super(id, name, dateOfBirth, salary);
        this.areaOfSupervision = areaOfSupervision;
    }

    public Supervisor() {
        super();
    }
     // Getters and Setters

    public String getAreaOfSupervision() {
        return areaOfSupervision;
    }
    

    public void setAreaOfSupervision(String areaOfSupervision) {
        this.areaOfSupervision = areaOfSupervision;
    }

    

    @Override
    public double calculateSalary() {
        return getSalary(); 
    }

    @Override
    public String toString() {
        return  super.toString() +"Supervisor{" + "areaOfSupervision=" + areaOfSupervision + '}';
    }
    
    
}
