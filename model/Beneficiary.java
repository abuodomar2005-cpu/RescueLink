package model;

public class Beneficiary {
    private int id;
    private String name;
    private String phone;
    private String area;
    private int familySize;

    public Beneficiary(int id, String name, String phone, String area, int familySize) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.area = area;
        this.familySize = familySize;
    }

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public int getFamilySize() {
        return familySize;
    }

    public void setFamilySize(int familySize) {
        this.familySize = familySize;
    }


    @Override
    public String toString() {
        return "model.Beneficiary[ID=" + id +
                ", Name=" + name +
                ", Area=" + area +
                ", Phone=" + phone +
                ", Family=" + familySize + "]";
    }
}
