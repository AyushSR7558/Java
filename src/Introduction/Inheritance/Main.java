package Introduction.Inheritance;

public class Main {
    private String name;
    Main() {
        System.out.println("This is Parent Class");
    }
}

class myClass extends Main{
    public
    String name;
    void method() {
        System.out.println(name);
    }
    String val;

    myClass(String name) {
        this.name = name;
        System.out.println("This is Child Class");
    }

    public static void main(String[] args) {
        myClass obj = new myClass("Ayush");
        obj.method();
        System.out.println(obj.name);
    }

}
