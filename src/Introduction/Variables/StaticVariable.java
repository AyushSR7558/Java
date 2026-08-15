package Introduction.Variables;

public class StaticVariable {
    static Integer a;
    int b() {
        a = 10;
        return a;
    }
    public static void main(String[] args) {
        a = 20;
        long b = 10;
        byte c = (byte)b;
        System.out.println(myClass.p1.a);
        String s = "Hello";
        s.concat(" World");
        System.out.println(s);
    }
}

class myClass {
    class p1 {
        static int a;
    }
}
