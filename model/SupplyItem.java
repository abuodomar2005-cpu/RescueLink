package model;

public class SupplyItem {

    private int itemId;
    private String name;
    private int quantity;
    private String category;

    public SupplyItem(int itemId, String name, int quantity, String category) {
        this.itemId = itemId;
        this.name = name;
        this.quantity = quantity;
        this.category = category;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Item[ID=" + itemId +
                ", Name=" + name +
                ", Qty=" + quantity +
                ", Category=" + category + "]";
    }
}
