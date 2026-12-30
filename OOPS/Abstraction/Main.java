package OOPS.Abstraction;

public class Main {
    public static void main(String[] args) {
        Son son=new Son();
        son.career();

        Daughter daughter=new Daughter();

        daughter.career();

        son.partner();
        daughter.partner();

        Parent.greeting();

    }
}
