package model;

public class ReliefCenter {

    private String centerId;
    private String name;
    private String location;
    private int capacity;

    public ReliefCenter(String centerId, String name, String location, int capacity) {
        this.centerId = centerId;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
    }

    public String getCenterId() {
        return centerId;
    }

    public void setCenterId(String centerId) {
        this.centerId = centerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Center[ID=" + centerId +
                ", Name=" + name +
                ", Location=" + location +
                ", Capacity=" + capacity + "]";
    }
}
