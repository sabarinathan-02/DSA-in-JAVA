package OOPS.Interfaces;

class A {
    interface InnerA {
        boolean isOdd(int num);        
    }
}

class B implements A.InnerA{
    @Override
    public boolean isOdd(int num){
        return (num&1)==1;
    }
}

public class Nested{
    public static void main(String[] args) {
        B obj=new B();

        System.out.println(obj.isOdd(1234));
    }
}

