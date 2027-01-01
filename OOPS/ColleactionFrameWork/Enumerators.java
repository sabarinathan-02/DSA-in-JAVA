package OOPS.ColleactionFrameWork;

interface A {
    void hello();
}

public class Enumerators  {
    enum Week implements A{     // public static final implicit
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;

        Week(){
            System.out.println("Constructor for "+this);
        } 
        @Override
        public void hello(){
            System.out.println("Say hello to Enumerators");
        }
    }

    public static void main(String[] args) {
        Week week;
        week=Week.Monday;
        //week.hello(); 

        /* for(Week day:Week.values()){
            System.out.println(day);
        } */

       

    }
}
