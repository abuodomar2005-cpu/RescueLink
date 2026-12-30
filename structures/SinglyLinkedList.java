package structures;

public class SinglyLinkedList<T> {

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private int count;

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return count;
    }

    // الإضافة في البداية: O(1)
    public void insertAtBeginning(T data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        count++;
    }

    // الإضافة في النهاية: O(n)
    public void insertAtEnd(T data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        count++;
    }
//الحذف حسب الشّرط
    public T delete(Matcher<T> matcher) {
        if (isEmpty()) {
            System.out.println("The list is empty. No request to delete.");
            return null;
        }

        Node current = head;
        Node previous = null;

        while (current != null) {
            if (matcher.matches(current.data)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                count--;
                return current.data;
            }
            previous = current;
            current = current.next;
        }

        System.out.println("No matching request found.");
        return null;
    }

    // البحث حسب شرط
    public T search(Matcher<T> matcher) {
        if (isEmpty()) {
            System.out.println("There is no request on the list");
            return null;
        }

        Node current = head;
        while (current != null) {
            if (matcher.matches(current.data)) {
                return current.data;
            }
            current = current.next;
        }

        System.out.println("The request does not exist");
        return null;
    }

  // عرض جميع العناصر
    public void display() {
        if (isEmpty()) {
            System.out.println("There is no request on the list");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}