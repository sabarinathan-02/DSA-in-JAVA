package OOPS.ColleactionFrameWork;
import java.util.*;
public class Main {
    public static void main(String[] args) {

        List<Integer> list1=new ArrayList<>();

        list1.add(10);
        list1.add(20);


        List<Integer> list2=new Vector<>();

        list2.add(30);
        list2.add(40);
        
        System.out.println(list1);
        System.out.println(list2);
    }
}
