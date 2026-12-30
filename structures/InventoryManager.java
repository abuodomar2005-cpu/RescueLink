package structures;

public class InventoryManager {

    private static final int MAX_ITEMS = 100;
    private String[] itemNames = new String[MAX_ITEMS];
    private String[] itemCategories = new String[MAX_ITEMS];
    private int itemCount = 0;
    private String[] centerNames;
    private int[] warehouse;
    private int[][] centerStock;

    public InventoryManager(String[] centerNames) {
        this.centerNames = centerNames;
        this.warehouse = new int[MAX_ITEMS];
        this.centerStock = new int[centerNames.length][MAX_ITEMS];
    }

    //دالة تحقّق من المدخلات
    private boolean verifyInputsItems(int item){
        if (item < 0 || item >= itemCount) {
            System.out.println("Invalid item.");
            return false;
        }
        return true;
    }
    private boolean verifyInputsCenter(int item){
        if (item < 0 || item >= centerNames.length) {
            System.out.println("Invalid relief center.");
            return false;
        }
        return true;
    }

    // ---------- البحث عن الفهارس: O(n) ----------
    public int findItem(String name) {
        for (int i = 0; i < itemCount; i++) {
            if (itemNames[i].equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

  public int findCenter(String centerName){
      for (int i = 0; i < centerNames.length ; i++) {
          if(centerNames[i].equalsIgnoreCase(centerName))return i;
      }return -1;
  }
    // ---------- إضافة مخزون: O(1) ----------

    public boolean addStock(int item, int qty) {
       if(!verifyInputsItems(item))return false;
        if (qty <= 0) {
            System.out.println("Quantity must be positive.");
            return false;
        }
        warehouse[item] += qty;
        return true;
    }

    // ---------- توزيع على مركز: O(1) ----------

    public boolean distribute(int center, int item, int qty) {
        if(!verifyInputsCenter(center))return false;
        if(!verifyInputsItems(item))return false;
        if (qty <= 0) {
            System.out.println("Quantity must be positive.");
            return false;
        }
        if (qty > warehouse[item]) {
            System.out.println("Not enough stock: only " + warehouse[item]
                    + " " + itemNames[item] + " available.");
            return false;
        }
        warehouse[item] -= qty;
        centerStock[center][item] += qty;
        return true;
    }

    // ---------- الإجماليات ----------

    public int totalOf(int item) {
        if(!verifyInputsItems(item))return -1;
        int total = warehouse[item];
        for (int i = 0; i < centerNames.length; i++) {
            total += centerStock[i][item];
        }
        return total;
    }
    // O(1)
    public int remainingInWarehouse(int item) {
        if(!verifyInputsItems(item))return -1;
        return warehouse[item];
    }

    // ---------- العرض: O(c × i) ----------

    public void displayWarehouse() {
        System.out.println("--- Central Warehouse ---");
        for (int i = 0; i < itemNames.length; i++) {
            System.out.printf("%-12s %d%n", itemNames[i], warehouse[i]);
        }
    }

    public void displayCenters() {
        System.out.println("--- Stock per Relief Center ---");
        System.out.printf("%-16s", "");
        for (String item : itemNames) {
            System.out.printf("%-10s", item);
        }
        System.out.println();
        for (int c = 0; c < centerNames.length; c++) {
            System.out.printf("%-16s", centerNames[c]);
            for (int i = 0; i < itemCount; i++) {
                System.out.printf("%-10d", centerStock[c][i]);
            }
            System.out.println();
        }
    }
    // إضافة مادة جديدة، وتعيد فهرسها أو -1 إذا امتلأ المخزون: O(1)
    public int addItem(String name, String category) {
        if (itemCount == MAX_ITEMS) {
            System.out.println("Inventory is full.");
            return -1;
        }
        itemNames[itemCount] = name;
        itemCategories[itemCount] = category;
        return itemCount++;
    }

    public void displayTotals() {
        System.out.println("--- Totals (warehouse + centers) ---");
        for (int i = 0; i < itemCount; i++) {
            System.out.printf("%-12s total=%d, in warehouse=%d%n",
                    itemNames[i], totalOf(i), warehouse[i]);
        }
    }


}