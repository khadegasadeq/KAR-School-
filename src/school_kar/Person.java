package school_kar;

public abstract class Person implements java.io.Serializable {

    private int id;
    private String name;
    private int dateOfBirth;

    public Person(int id, String name, int dateOfBirth) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
    }

    public Person() {

    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(int dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public String toString() {
        return "Person{" + "id=" + id + ", name=" + name + ", dateOfBirth=" + dateOfBirth + '}';
    }

}
