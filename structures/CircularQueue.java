package structures;

public class CircularQueue<T>{

    private T[] arr;
    private int front;
    private int rear;
    private int size;
    private int capacity;


    @SuppressWarnings("unchecked")
    public CircularQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
        this.arr = (T[]) new Object[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public boolean isFull() {
        return size == capacity;
    }


    public void enqueue(T item) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        rear = (rear + 1) % capacity;
        arr[rear] = item;
        size++;
    }


    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }

        T item = arr[front];
        front = (front + 1) % capacity;
        size--;

        return item;
    }


    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        int index = front;

        for (int i = 0; i < size; i++) {
            System.out.print(arr[index] + " ");
            index = (index + 1) % capacity;
        }

        System.out.println();
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return arr[front];
    }



    public int size(){ return size; }
}

