package OOPS.Cloneable;

import java.util.*;

class Profile implements Cloneable{
    String name;
    int[] scores;
    Profile(String name,int[] scores){
        this.name=name;
        this.scores=scores;
    }

    @Override
    public Profile clone() throws CloneNotSupportedException {
        Profile copy=(Profile) super.clone();

        copy.scores=this.scores.clone();

        return copy;
    }
}

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException{
        Profile p1=new Profile("sabari",new int[]{99,100});
        Profile p2 = p1.clone();

        p2.scores[0]=23;

        System.out.println(Arrays.toString(p1.scores));
        System.out.println(Arrays.toString(p2.scores));
    }
}
