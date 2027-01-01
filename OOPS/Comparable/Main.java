package OOPS.Comparable;
import java.util.*;
class Student implements Comparable<Student>{

    int rollNo;
    float marks;

    Student(int rollNo,float marks){
        this.rollNo=rollNo;
        this.marks=marks;
    }

    @Override
    public int compareTo(Student other){
        return Float.compare(this.marks,other.marks);
    }

    @Override
    public String toString(){
        return rollNo+":"+marks;
    }
}
public class Main {
    public static void main(String[] args) {
        Student[] list={
            new Student(12, 89.5f),
            new Student(5, 99.2f),
            new Student(8, 76.0f)
        };

        Arrays.sort(list);

        System.out.println(Arrays.toString(list));
    }
}
