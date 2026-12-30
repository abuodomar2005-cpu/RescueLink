package structures;

public class SimpleQueue<T> {

    private int capacity;
    private T[] arr;
    private int front;
    private int rear;
    //لإزالة التّحذير الّذي يعرضه المترجم(إراحة للعين)
    @SuppressWarnings("unchecked")
    public SimpleQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
        arr = (T[]) new Object[capacity];
        front = 0;
        rear = -1;
    }

    public boolean isEmpty() {
        return front > rear;
    }

    public boolean isFull() {
        return rear == capacity - 1;
    }

    public int size() {
        return isEmpty() ? 0 : rear - front + 1;
    }

    // إضافة في النهاية: O(1)
    public void enqueue(T item) {
        if (isFull()) {
            System.out.println("Queue is full: no empty space to add.");
            return;
        }
        arr[++rear] = item;
    }

    // حذف من البداية: O(1)
    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty: no items to dequeue.");
            return null;
        }
        T data = arr[front];
        arr[front] = null;
        front++;

        if (front > rear) {      // أصبح فارغاً: نعيد التهيئة لإعادة استخدام المساحة
            front = 0;
            rear = -1;
        }
        return data;
    }

    // قراءة أول عنصر دون حذفه
    public T peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return arr[front];
    }

    // عرض العناصر من الأول إلى الأخير
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.println(arr[i]);
        }
    }
}