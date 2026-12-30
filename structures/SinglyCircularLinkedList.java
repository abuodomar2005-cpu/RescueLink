package structures;

public class SinglyCircularLinkedList<T> {

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private Node currentVolunteer;   // صاحب الدور الحالي
    private int count;

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return count;
    }

    // إضافة في النهاية: O(1)
    public void add(T data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            newNode.next = newNode;
            currentVolunteer = newNode;
        } else {
            tail.next = newNode;
            newNode.next = head;
            tail = newNode;
        }
        count++;
    }

    // الحذف حسب شرط: O(n)، يعيد العنصر المحذوف أو null
    public T remove(Matcher<T> matcher) {
        if (isEmpty()) {
            System.out.println("The list is empty. No volunteer to remove.");
            return null;
        }

        Node previous = tail;
        Node current = head;

        do {
            if (matcher.matches(current.data)) {
                if (count == 1) {
                    head = null;
                    tail = null;
                    currentVolunteer = null;
                } else {
                    previous.next = current.next;
                    if (current == head) head = current.next;
                    if (current == tail) tail = previous;
                    if (current == currentVolunteer) {
                        currentVolunteer = current.next;
                    }
                }
                count--;
                current.next = null;
                return current.data;
            }
            previous = current;
            current = current.next;
        } while (current != head);

        System.out.println("No matching volunteer found.");
        return null;
    }

    // البحث: O(n)
    public T search(Matcher<T> matcher) {
        if (isEmpty()) {
            System.out.println("The list is empty. No volunteer to search.");
            return null;
        }

        Node current = head;
        do {
            if (matcher.matches(current.data)) {
                return current.data;
            }
            current = current.next;
        } while (current != head);

        return null;
    }

    // المتطوّع الحالي
    public T getCurrent() {
        return isEmpty() ? null : currentVolunteer.data;
    }

    // الانتقال للتالي وإرجاعه: O(1)
    public T moveToNext() {
        if (isEmpty()) {
            System.out.println("The list is empty. No volunteers to rotate.");
            return null;
        }
        currentVolunteer = currentVolunteer.next;
        return currentVolunteer.data;
    }

    // عرض الجميع
    public void display() {
        if (isEmpty()) {
            System.out.println("The list is empty. No volunteers to display.");
            return;
        }

        Node current = head;
        do {
            String mark = (current == currentVolunteer) ? "  <-- current" : "";
            System.out.println(current.data + mark);
            current = current.next;
        } while (current != head);
    }

    public void clear() {
        head = null;
        tail = null;
        currentVolunteer = null;
        count = 0;
    }
}
