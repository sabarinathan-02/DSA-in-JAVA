package OOPS.Interfaces;

public interface Brake {
    default void honk(){
        System.out.println("Beep");
    }
    void brake();
}
