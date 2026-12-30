package structures;

public class Stack<T> {
    private int capacity;
    private T[] arr;
    private int top;

    @SuppressWarnings("unchecked")
    public Stack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
        arr = (T[]) new Object[capacity];
        this.top = -1;


    }

    //التحقق من فراغ القائمة
    public boolean isEmpty() {
        return top == -1;
    }

    //التحقق من امتلاء القائمة
    public boolean isFull() {
        return top == capacity - 1;
    }

    //إضافة عنصر جديد للقائمة
    public void push(T item) {
        if (isFull()) {
            System.out.println("structures.Stack Overflow: the history is full.");
            return;
        }

        top++;
        arr[top] = item;

    }

    //حذف عنصر من القائمة
    public T pop() {
        if (isEmpty()) {
            System.out.println("structures.Stack Underflow: there are no operations to remove.");
            return null;
        }
        T localO=arr[top];
        arr[top] = null;
        top--;
        return localO;
    }

    //إرجاع آخر عنصر دون حذفه
    public T peek() {
        if (isEmpty()) {
            System.out.println("There are no items");
            return null;
        }
        return arr[top];
    }

    // عرض العمليات من الأحدث إلى الأقدم
    public void display() {
        if (isEmpty()) {
            System.out.println("No recent operations.");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }

}
