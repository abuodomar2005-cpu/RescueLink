package model;

public class Volunteer {

    private int volunteerId;
    private String name;
    private String centerId;

    public Volunteer(int volunteerId, String name, String centerId) {
        this.volunteerId = volunteerId;
        this.name = name;
        this.centerId = centerId;
    }

    public int getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(int volunteerId) {
        this.volunteerId = volunteerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCenterId() {
        return centerId;
    }

    public void setCenterId(String centerId) {
        this.centerId = centerId;
    }

    @Override
    public String toString() {
        return "model.Volunteer[ID=" + volunteerId +
                ", Name=" + name +
                ", Center=" + centerId + "]";
    }
}
