package OOPS;

import java.util.*;

public class CustomArrayList {

    static int DEFAULT_SIZE=10;

    int[] data;
    static int size=0;

    CustomArrayList(){
        data=new int[DEFAULT_SIZE];
    }

    boolean isFull(){
        return size==data.length;
    }

    void resize(){
        int[] temp=new int[data.length*2];
        for(int i=0;i<data.length;i++){
            temp[i]=data[i];
        }
        data=temp;
    }

    void add(int num){
        if(isFull()){
            resize();
        }
        data[size++]=num;
    }

    int remove(){
        return data[--size];
    }

    void set(int index,int value){
        data[index]=value;
    }

    @Override
    public String toString(){
        return Arrays.toString(data);
    }

    public static void main(String[] args) {
        CustomArrayList list=new CustomArrayList();

        list.add(12);
        list.add(22);
        list.set(0,323);
        System.out.println(list.remove());
        System.out.println(list);
    }
}
