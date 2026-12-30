package structures;

import java.util.Objects;

public class ArrayBag<T>{
    private int capacity;
    private int size;
    private T[] items;
    @SuppressWarnings("unchecked")
    public ArrayBag(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
        size=0;
        this.items=(T[])new Object[capacity];
    }

    //التّحقّق من الامتلاء
    public boolean isFull(){
        return size==capacity;
    }
    //التّحقّق من الفراغ
    public boolean isEmpty(){
        return size==0;
    }
    //إضافة عنصر
    public void addItems(T item){
        if(isFull()){
            System.out.println("The Bag is full");
            return;
        }
        this.items[size]=item;
        size++;

    }
    //عرض عدد العناصر
    public int Size(){
        return size;
    }
    //الفحص عن وجود عنصر
    public boolean contains(T item){
        if(!isEmpty()){

            for (int i=0;i<size;i++){
                if(Objects.equals(items[i],item)){
                    return true;
                }
            }
        }
        return false;
    }
    //البحث عن مكان العنصر
    public int indexOF(T item){
        int index=-1;
        for (int i=0;i<size;i++){
            if (Objects.equals(items[i], item)){
                return index=i;
            }
        }
        if(index==-1){
            System.out.println("The item is not found");
        }
        return index;
    }
    //حذف عنصر
    public void remove(T item){
        if(isEmpty()){
            System.out.println("The bag is Empty");
            return;
        }
        int index=indexOF(item);
        if(index<0){
            System.out.println("invalid value");
            return;
        }
        for (int i=index;i<size-1;i++){
            items[i]=items[i+1];
        }
        size--;
        return;
    }
    //معرفة تكرار العنصر
    public int frequencyOf(T item) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (Objects.equals(items[i], item)) {
                count++;
            }
        }
        return count;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        return items[index];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("The bag is empty.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }


        }

