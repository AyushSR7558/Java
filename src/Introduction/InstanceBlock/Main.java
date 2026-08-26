package Introduction.InstanceBlock;

/**
 * Instance Block: It is nameless block that is defined inside the class is executed before constructor is executed
 * It does not take any argument
 * It is maninly use for the initialization purpose
 */

public class Main {
    {
        System.out.println("Instance Block 1");
    }
    Main() {
        System.out.println("Constructor 1");
    }
    {
        System.out.println("Instance BLock 2");
    }
    public static void main(String[] args) {
        Main obj = new Main();

    }
}
