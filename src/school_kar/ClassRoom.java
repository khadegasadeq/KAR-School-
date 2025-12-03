package school_kar;

public class ClassRoom  implements java.io.Serializable {

    private String roomNumber;
    private int capacity;
    private String gradeLevel;
    
    
    public ClassRoom(String roomNumber, int capacity, String gradeLevel) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.gradeLevel = gradeLevel;
       
    }
    
     // Getters and Setters
 
    public String getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

   

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setGradeLevel(String gradeLevel) {
        this.gradeLevel = gradeLevel;
    }


    @Override
    public String toString() {
        return "ClassRoom{" + "roomNumber=" + roomNumber + ", capacity=" + capacity + ", gradeLevel=" + gradeLevel + '}';
    }
    
           
}

