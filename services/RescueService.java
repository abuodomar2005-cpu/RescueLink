package services;

import model.AidRequest;
import model.Beneficiary;
import model.ReliefCenter;
import model.Volunteer;
import structures.*;

public class RescueService {

    private BinarySearchTree<Beneficiary> beneficiaries = new BinarySearchTree<>();   // المستفيدون
    private Stack<String> history = new Stack<>(100);                                 // سجل العمليات
    private SimpleQueue<AidRequest> normalQueue = new SimpleQueue<>(100);             // طلبات عادية
    private PriorityQueue<AidRequest> urgentQueue = new PriorityQueue<>(100);         // طلبات عاجلة
    private SinglyLinkedList<AidRequest> archive = new SinglyLinkedList<>();          // الأرشيف
    private ArrayBag<String> categories = new ArrayBag<>(10);                         // فئات المساعدات
    private SinglyCircularLinkedList<Volunteer> volunteers = new SinglyCircularLinkedList<>();
    private Deque<String> loadingPackages = new Deque<>();                            // حزم التحميل
    private CircularQueue<ReliefCenter> centerTurns;                                  // أدوار المراكز
    private InventoryManager inventory;                                               // المصفوفات

    private int requestCounter = 500;

    public RescueService(String[] categoryNames, ReliefCenter[] centers) {
        String[] centerNames = new String[centers.length];
        centerTurns = new CircularQueue<>(Math.max(centers.length, 1));
        for (int i = 0; i < centers.length; i++) {
            centerNames[i] = centers[i].getName();
            centerTurns.enqueue(centers[i]);
        }
        inventory = new InventoryManager(centerNames);
        for (String c : categoryNames) {
            categories.addItems(c);
        }
    }

    // =============== سجل العمليات (Stack) ===============
// O(1)
    private void log(String operation) {history.push(operation);}

    public void showHistory() {
        history.display();
    }

    // =============== المستفيدون (BST) ===============

    public boolean registerBeneficiary(Beneficiary b) {          // O(log n) متوسط
        if (b == null) {
            return false;
        }
        boolean added = beneficiaries.insert(b.getId(), b);
        if (added) {
            log("Registered beneficiary " + b.getId() + " (" + b.getName() + ")");
        }
        return added;
    }

    public Beneficiary findBeneficiary(int id) {                 // O(log n) متوسط
        return beneficiaries.search(id);
    }

    public void displayBeneficiaries() {                         // O(n)
        if (beneficiaries.isEmpty()) {
            System.out.println("No beneficiaries registered yet.");
            return;
        }
        beneficiaries.inorder();
    }

    // =============== فئات المساعدات (Bag) ===============
    public boolean addCategory(String category) {
        if (category == null || category.isBlank()) {
            return false;
        }
        if (categories.contains(category)) {
            System.out.println("Category already exists.");
            return false;
        }
        if (categories.isFull()) {
            System.out.println("Categories bag is full.");
            return false;
        }
        categories.addItems(category);
        log("Added category " + category);
        return true;
    }

    public boolean removeCategory(String category) {
        if (!categories.contains(category)) {
            System.out.println("Category not found: " + category);
            return false;
        }
        categories.remove(category);
        log("Removed category " + category);
        return true;
    }

    public boolean hasCategory(String category) {
        return categories.contains(category);
    }

    public String getCategory(int number) {
        return categories.get(number - 1);   //لأنّ المصفوفة تبدأ من صفر والقائمة من 1
    }
    public boolean hasItem(String itemName) {
        return inventory.findItem(itemName) != -1;
    }


    public void displayCategories() {
        categories.display();
    }


    // =============== الطلبات (Queue + Priority Queue) ===============

    public AidRequest createRequest(int beneficiaryId, String aidType, int priority) {
        if (findBeneficiary(beneficiaryId) == null) {
            System.out.println("Beneficiary " + beneficiaryId + " is not registered.");
            return null;
        }
        if (!categories.contains(aidType)) {
            System.out.println("Unknown aid category: " + aidType);
            return null;
        }
        if (priority < 1 || priority > 3) {
            System.out.println("Invalid priority. Use 1 (Critical), 2 (High), or 3 (Normal).");
            return null;
        }

        AidRequest request = new AidRequest("R" + (++requestCounter),
                beneficiaryId, aidType, priority, "Pending");

        if (priority == 3) {
            if (normalQueue.isFull()) {
                System.out.println("The normal requests queue is full.");
                requestCounter--;
                return null;
            }
            normalQueue.enqueue(request);                         // O(1)
        } else {
            if (urgentQueue.isFull()) {
                System.out.println("The urgent requests queue is full.");
                requestCounter--;
                return null;
            }
            urgentQueue.enqueue(request, priority);               // O(n)
        }
        log("Created request " + request.getRequestId() + " (" + aidType + ", priority " + priority + ")");
        return request;
    }

    // معالجة الطلب التالي: العاجل أولاً ثم العادي، ثم الأرشفة
    public AidRequest processNextRequest() {
        AidRequest request;
        if (!urgentQueue.isEmpty()) {
            request = urgentQueue.dequeue();
        } else if (!normalQueue.isEmpty()) {
            request = normalQueue.dequeue();
        } else {
            System.out.println("There are no pending requests.");
            return null;
        }
        request.setStatus("Processed");
        archive.insertAtEnd(request);                              // الأرشيف
        log("Processed request " + request.getRequestId());
        return request;
    }

    // =============== الأرشيف (Singly Linked List) ===============

    public AidRequest findArchivedRequest(String requestId){
        return archive.search(r -> r.getRequestId().equals(requestId));
    }

    public boolean deleteArchivedRequest(String requestId) {       // O(n)
        AidRequest removed = archive.delete(r -> r.getRequestId().equals(requestId));
        if (removed != null) {
            log("Deleted archived request " + requestId);
            return true;
        }
        return false;
    }

    // =============== المخزون (المصفوفات) ===============

    public boolean addSupply(String itemName, String category, int qty) {
        if (qty <= 0) {
            System.out.println("Quantity must be positive.");
            return false;
        }
        int item = inventory.findItem(itemName);
        if (item == -1) {                                // مادة جديدة: أضفها
            if (!categories.contains(category)) {
                System.out.println("Unknown aid category: " + category);
                return false;
            }
            item = inventory.addItem(itemName, category);
            if (item == -1) {
                return false;                            // المخزون ممتلئ
            }
        }
        if (!inventory.addStock(item, qty)) {
            return false;
        }
        log("Added " + qty + " " + itemName + " to the warehouse");
        return true;
    }
    public void displayInventory() {
        inventory.displayWarehouse();
        inventory.displayCenters();
        inventory.displayTotals();
    }

    // =============== المتطوعون (Circular Linked List) ===============

    public boolean registerVolunteer(Volunteer v) {
        if (v == null) {
            return false;
        }
        if (!volunteers.isEmpty()
                && volunteers.search(x -> x.getVolunteerId() == v.getVolunteerId()) != null) {
            System.out.println("Volunteer ID " + v.getVolunteerId() + " already exists.");
            return false;
        }
        volunteers.add(v);
        log("Registered volunteer " + v.getVolunteerId() + " (" + v.getName() + ")");
        return true;
    }

    public boolean removeVolunteer(int volunteerId) {
        Volunteer removed = volunteers.remove(x -> x.getVolunteerId() == volunteerId);
        if (removed == null) {
            return false;
        }
        log("Removed volunteer " + volunteerId);
        return true;
    }

    // يعيد المتطوع صاحب الدور ثم يحرّك الدور للتالي (O(1))
    public Volunteer assignNextVolunteer() {
        if (volunteers.isEmpty()) {
            System.out.println("There are no volunteers registered.");
            return null;
        }
        Volunteer assigned = volunteers.getCurrent();
        volunteers.moveToNext();
        return assigned;
    }

    public void displayVolunteers() {
        volunteers.display();
    }

    // =============== التوزيع (Circular Queue + المخزون + المتطوعون) ===============

    // يوزّع دفعة على المركز صاحب الدور. يعيد ملخصاً عند النجاح أو null عند الفشل
    // (لا يغيّر شيئاً إذا فشل أي شرط)
    public String distributeBatch(String itemName, int qty) {
        int item = inventory.findItem(itemName);
        if (item == -1) {
            System.out.println("Invalid item: " + itemName);
            return null;
        }
        if (centerTurns.isEmpty()) {
            System.out.println("There are no relief centers waiting for a turn.");
            return null;
        }
        if (volunteers.isEmpty()) {
            System.out.println("There are no volunteers to assign.");
            return null;
        }

        ReliefCenter center = centerTurns.peek();
        int centerIndex = inventory.findCenter(center.getName());
        if (!inventory.distribute(centerIndex, item, qty)) {
            return null;                                           // السبب طُبع من InventoryManager
        }

        centerTurns.dequeue();                                     // يعود المركز لآخر الدور
        centerTurns.enqueue(center);

        Volunteer volunteer = assignNextVolunteer();
        String summary = qty + " " + itemName + " -> " + center.getName()
                + " (volunteer: " + volunteer.getName() + ")";
        log("Distributed " + summary);
        return summary;
    }

    // سير العمل كاملاً: معالجة الطلب ثم المركز ثم المتطوع ثم التوزيع ثم التسجيل
    public String fulfillNextRequest(String itemName, int qty) {
        if (urgentQueue.isEmpty() && normalQueue.isEmpty()) {
            System.out.println("There are no pending requests.");
            return null;
        }
        String summary = distributeBatch(itemName, qty);           // يفشل دون أي أثر جانبي
        if (summary == null) {
            return null;
        }
        AidRequest request = processNextRequest();
        return "Request " + request.getRequestId() + " processed: " + summary;
    }

    //التوزيع باستعمال اسم المركز
    public String distributeByName(String centerName, String itemName, int qty) {
        int item = inventory.findItem(itemName);
        if (item == -1) {
            System.out.println("Invalid item: " + itemName);
            return null;
        }
        int centerIndex = inventory.findCenter(centerName);
        if (centerIndex == -1) {
            System.out.println("Invalid center: " + centerName);
            return null;
        }
        if (volunteers.isEmpty()) {
            System.out.println("There are no volunteers to assign.");
            return null;
        }
        if (!inventory.distribute(centerIndex, item, qty)) {
            return null;
        }

        Volunteer volunteer = assignNextVolunteer();
        String summary = qty + " " + itemName + " -> " + centerName
                + " (volunteer: " + volunteer.getName() + ")";
        log("Distributed " + summary);
        return summary;
    }
      //عرض المراكز
    public void displayCenterTurns() {
        centerTurns.display();
    }

    // =============== حزم التحميل (Deque) ===============

    public void loadPackage(String packageName, boolean atFront) {
        if (atFront) {
            loadingPackages.addFirst(packageName);
        } else {
            loadingPackages.addLast(packageName);
        }
        log("Loaded package " + packageName + (atFront ? " (front)" : " (rear)"));
    }

    public String unloadPackage(boolean fromFront) {
        String removed = fromFront ? loadingPackages.removeFirst() : loadingPackages.removeLast();
        if (removed != null) {
            log("Unloaded package " + removed);
        }
        return removed;
    }

    public void displayPackages() {
        loadingPackages.display();
    }

    // =============== التقارير ===============

    public void showPendingRequests() {
        System.out.println("--- Urgent requests (Priority Queue) ---");
        urgentQueue.display();
        System.out.println("--- Normal requests (FIFO Queue) ---");
        normalQueue.display();
    }

    public void showProcessedRequests() {
        System.out.println("--- Processed requests (Archive) ---");
        archive.display();
    }

    public void showSummary() {
        System.out.println("--- System Summary ---");
        System.out.println("Beneficiaries registered   : " + beneficiaries.getCountNodes());
        System.out.println("Urgent requests pending    : " + urgentQueue.getSize());
        System.out.println("Normal requests pending    : " + normalQueue.size());
        System.out.println("Processed (archived)       : " + archive.size());
        System.out.println("Volunteers                 : " + volunteers.size());
        System.out.println("Relief centers in rotation : " + centerTurns.size());
    }
}