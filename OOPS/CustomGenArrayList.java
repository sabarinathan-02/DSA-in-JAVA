package OOPS;

import java.util.*;

public class CustomGenArrayList<T> {

    private static final int DEFAULT_SIZE = 10;

    private Object[] data;
    private int size = 0;

    CustomGenArrayList() {
        data=new Object[DEFAULT_SIZE];
    }

    private boolean isFull() {
        return size==data.length;
    }

    private void resize() {
        Object[] temp=new Object[data.length*2];
        for(int i=0;i<data.length;i++){
            temp[i]=data[i];
        }
        data=temp;
    }

    void add(T num) {
        if(isFull()){
            resize();
        }
        data[size++]=num;
    }

    @SuppressWarnings("unchecked")
    T remove() {
        if (size == 0) {
            throw new IllegalStateException("Cannot remove from an empty list");
        }
        T removed = (T) data[--size];
        data[size] = null;
        return removed;
    }

    void set(int index, T value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        data[index]=value;
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(data, size));
    }

    public static void main(String[] args) {
        CustomGenArrayList<Integer> list=new CustomGenArrayList<>();

        list.add(12);
        list.add(22);
        list.set(0,323);
        System.out.println(list.remove());
        System.out.println(list);
    }
}
