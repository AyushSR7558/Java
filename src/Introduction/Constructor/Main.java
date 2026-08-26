package Introduction.Constructor;

public class Main {
    // Default constructor
    Main() {

    }
    // Parametrize Constructor
    Main(int a) {
        System.out.println("Parameter is Integer");
    }

    Main(short a) {
        System.out.println("The Parameter is Short");
    }


    static void main(String[] args) {
        byte a = 10;
        String s = "Hello World";
        s = null; // String "Hello World" is now applicable for garbadge collection
        System.gc(); // Request send to Garbadge collector
        new Main(a);
    }

}
