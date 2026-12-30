package OOPS;
class A{
    private int num;            // Data Members
    protected String name;
    int[] arr;

    public static  class B{
        String name;
        B(){
            this.name="kunal";
        }
    } 

    public int getNum(){
        return num;
    }

    public void setNum(int num){
        this.num=num;
    }

    A(int num,String name){
        this.num=num;
        this.name=name;
        this.arr=new int[num];
    }
}
public class Access {
    public static void main(String[] args) {
        A obj=new A(10,"Sabari");

        A.B obj1=new A.B();
        System.out.println(obj.name);
        System.out.println(obj1.name);
    }
}
