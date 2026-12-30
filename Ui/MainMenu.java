package Ui;

import model.AidRequest;
import model.Beneficiary;
import model.Volunteer;
import services.RescueService;

import java.util.Scanner;

public class MainMenu {

    private RescueService service;
    private Scanner input = new Scanner(System.in);

    public MainMenu(RescueService service) {
        this.service = service;
    }

    // ================= إدخال آمن =================

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }
    // يقبل رقم الفئة أو اسمها، ويعيد null إذا لم توجد
    private String readCategory() {
        System.out.println("Available categories:");
        service.displayCategories();
        String text = readText("Category (number or name): ");
        String category;
        try {
            category = service.getCategory(Integer.parseInt(text));
        } catch (NumberFormatException e) {
            category = capitalize(text);
        }
        if (category == null || !service.hasCategory(category)) {
            System.out.println("Category not found: " + text);
            return null;
        }
        return category;
    }

    // "food" أو "FOOD" تصبح "Food" ليطابق الفئات المخزنة
    private String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    // ================= القائمة الرئيسية =================

    public void start() {
        int choice;
        do {
            System.out.println();
            System.out.println("========================================");
            System.out.println("            RESCUELINK SYSTEM");
            System.out.println("    Disaster Relief Management Platform");
            System.out.println("========================================");
            System.out.println("1. Beneficiary Management");
            System.out.println("2. Aid Request Management");
            System.out.println("3. Inventory Management");
            System.out.println("4. Distribution Management");
            System.out.println("5. Volunteer Management");
            System.out.println("6. Operation History");
            System.out.println("7. Reports");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> beneficiaryMenu();
                case 2 -> requestMenu();
                case 3 -> inventoryMenu();
                case 4 -> distributionMenu();
                case 5 -> volunteerMenu();
                case 6 -> service.showHistory();
                case 7 -> reportsMenu();
                case 0 -> System.out.println("Goodbye.");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    // ================= 1. المستفيدون =================

    private void beneficiaryMenu() {
        int choice;
        do {
            System.out.println("\n--- Beneficiary Management ---");
            System.out.println("1. Register beneficiary");
            System.out.println("2. Search beneficiary");
            System.out.println("3. Display all beneficiaries");
            System.out.println("0. Back");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1-> registerBeneficiary();
                case 2-> searchBeneficiary();
                case 3-> service.displayBeneficiaries();
                case 0-> {}
                default-> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void registerBeneficiary() {
        int id = readInt("ID: ");
        String name = readText("Name: ");
        String area = readText("Area: ");
        String phone = readText("Phone: ");
        int family = readInt("Family size: ");

        if (id <= 0 || family <= 0) {
            System.out.println("ID and family size must be positive numbers.");
            return;
        }
        Beneficiary b = new Beneficiary(id, name, area, phone, family);
        if (service.registerBeneficiary(b)) {
            System.out.println("Beneficiary registered successfully.");
        } else {
            System.out.println("Error: beneficiary ID " + id + " already exists.");
        }
    }

    private void searchBeneficiary() {
        int id = readInt("Beneficiary ID: ");
        Beneficiary b = service.findBeneficiary(id);
        System.out.println(b != null ? b : "Beneficiary not found.");
    }

    // ================= 2. الطلبات =================

    private void requestMenu() {
        int choice;
        do {
            System.out.println("\n--- Aid Request Management ---");
            System.out.println("1. Create aid request");
            System.out.println("2. Display pending requests");
            System.out.println("3. Process next request");
            System.out.println("4. Search archived request");
            System.out.println("5. Delete archived request");
            System.out.println("0. Back");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: createRequest(); break;
                case 2: service.showPendingRequests(); break;
                case 3: processNext(); break;
                case 4: searchArchived(); break;
                case 5: deleteArchived(); break;
                case 0: break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void createRequest() {
        int id = readInt("Beneficiary ID: ");
        String category = readCategory();
        if (category == null) {
            return;
        }
        int priority = readInt("Priority (1=Critical, 2=High, 3=Normal): ");

        AidRequest r = service.createRequest(id, category, priority);
        if (r != null) {
            System.out.println("Request created: " + r);
        }
    }

    private void processNext() {
        AidRequest r = service.processNextRequest();
        if (r != null) {
            System.out.println("Request processed and archived: " + r);
        }
    }

    private void searchArchived() {
        String id = readText("Request ID (e.g. R501): ").toUpperCase();
        AidRequest r = service.findArchivedRequest(id);
        if (r != null) {
            System.out.println(r);
        }
    }

    private void deleteArchived() {
        String id = readText("Request ID (e.g. R501): ").toUpperCase();
        if (service.deleteArchivedRequest(id)) {
            System.out.println("Request " + id + " deleted from the archive.");
        }
    }

    // ================= 3. المخزون =================

    private void inventoryMenu() {
        int choice;
        do {
            System.out.println("\n--- Inventory Management ---");
            System.out.println("1. Display inventory");
            System.out.println("2. Add supplies to warehouse");
            System.out.println("3. Display aid categories");
            System.out.println("4. Add aid category");
            System.out.println("5. Remove aid category");
            System.out.println("0. Back");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1-> service.displayInventory();
                case 2-> addSupply();
                case 3-> service.displayCategories();
                case 4-> addCategory();
                case 5-> removeCategory();
                case 0-> {}
                default-> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void addSupply() {
        String item = readText("Item name: ");
        String category = null;
        if (!service.hasItem(item)) {          // مادة جديدة: نسأل عن فئتها
            category = readCategory();
            if (category == null) {
                return;
            }
        }
        int qty = readInt("Quantity: ");
        if (service.addSupply(item, category, qty)) {
            System.out.println("Supplies added successfully.");
        }
    }

    private void addCategory() {
        String c = capitalize(readText("New category name: "));
        if (service.addCategory(c)) {
            System.out.println("Category added.");
        }
    }

    private void removeCategory() {
        String c = capitalize(readText("Category to remove: "));
        if (service.removeCategory(c)) {
            System.out.println("Category removed.");
        }
    }

    // ================= 4. التوزيع =================

    private void distributionMenu() {
        int choice;
        do {
            System.out.println("\n--- Distribution Management ---");
            System.out.println("1. Distribute a batch to the next relief center");
            System.out.println("2. Distribute a batch to a specific center");
            System.out.println("3. Fulfill next request (process + distribute)");
            System.out.println("4. Show relief center turns");
            System.out.println("5. Load a package");
            System.out.println("6. Unload a package");
            System.out.println("7. Display loaded packages");
            System.out.println("0. Back");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1-> distributeBatch();
                case 2-> distributeByName();
                case 3-> fulfillNext();
                case 4-> service.displayCenterTurns();
                case 5-> loadPackage();
                case 6-> unloadPackage();
                case 7-> service.displayPackages();
                case 0-> {}
                default-> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void distributeBatch() {
        String item = readText("Item name: ");
        int qty = readInt("Quantity: ");
        String summary = service.distributeBatch(item, qty);
        if (summary != null) {
            System.out.println("Distributed: " + summary);
        }
    }
    public void distributeByName(){
        String name=readText("Center name: ");
        String item=readText("Item name: ");
        int qty = readInt("Quantity: ");
        String summary = service.distributeByName(name,item,qty);
        if (summary != null) {
            System.out.println("Distributed: " + summary);
        }
    }

    private void fulfillNext() {
        String item = readText("Item name to distribute: ");
        int qty = readInt("Quantity: ");
        String summary = service.fulfillNextRequest(item, qty);
        if (summary != null) {
            System.out.println(summary);
        }
    }

    private void loadPackage() {
        String name = readText("Package name: ");
        int pos = readInt("Insert at (1=Front, 2=Rear): ");
        if (pos != 1 && pos != 2) {
            System.out.println("Invalid position.");
            return;
        }
        service.loadPackage(name, pos == 1);
        System.out.println("Package loaded.");
    }

    private void unloadPackage() {
        int pos = readInt("Remove from (1=Front, 2=Rear): ");
        if (pos != 1 && pos != 2) {
            System.out.println("Invalid position.");
            return;
        }
        String removed = service.unloadPackage(pos == 1);
        if (removed != null) {
            System.out.println("Package removed: " + removed);
        }
    }

    // ================= 5. المتطوعون =================

    private void volunteerMenu() {
        int choice;
        do {
            System.out.println("\n--- Volunteer Management ---");
            System.out.println("1. Register volunteer");
            System.out.println("2. Remove volunteer");
            System.out.println("3. Assign next volunteer (rotation)");
            System.out.println("4. Display volunteers");
            System.out.println("0. Back");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1-> registerVolunteer();
                case 2-> removeVolunteer();
                case 3-> assignVolunteer();
                case 4-> service.displayVolunteers(); 
                case 0-> {}
                default-> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void registerVolunteer() {
        int id = readInt("Volunteer ID: ");
        String name = readText("Name: ");
        String center = readText("Assigned center ID (e.g. C01): ");
        if (id <= 0) {
            System.out.println("ID must be a positive number.");
            return;
        }
        if (service.registerVolunteer(new Volunteer(id, name, center))) {
            System.out.println("Volunteer registered.");
        }
    }

    private void removeVolunteer() {
        int id = readInt("Volunteer ID: ");
        if (service.removeVolunteer(id)) {
            System.out.println("Volunteer removed.");
        }
    }

    private void assignVolunteer() {
        Volunteer v = service.assignNextVolunteer();
        if (v != null) {
            System.out.println("Assigned volunteer: " + v);
        }
    }

    // ================= 7. التقارير =================

    private void reportsMenu() {
        int choice;
        do {
            System.out.println("\n--- Reports ---");
            System.out.println("1. Inventory statistics");
            System.out.println("2. Pending requests");
            System.out.println("3. Processed requests");
            System.out.println("4. System summary");
            System.out.println("0. Back");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1->  service.displayInventory();
                case 2-> service.showPendingRequests();
                case 3-> service.showProcessedRequests();
                case 4-> service.showSummary();
                case 0-> { }
                default-> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }
}