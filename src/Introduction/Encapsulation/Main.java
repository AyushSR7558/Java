package Introduction.Encapsulation;

/**
 * Encapsulation : Bundling data and code that operates on the data inside of the class, while controlling direct
 * access to the data.
 * Keep the internal data protected by providing controlled way to access or modify
 * It is achieved by makeing the data variables private
 */

public class Main {
    private String name;

    Main(String name) {
        this.name  = name;
    }

    public String getName() {
        return this.name;
    }

    static void main(String[] args) {
        Main obj = new Main("Ayush");
        System.out.println(obj.getName());
    }
}
