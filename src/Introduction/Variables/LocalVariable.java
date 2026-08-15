package Introduction.Variables;

/**
 * A Variable decleared inside a function or block or constructor
 * The local variable is created at the start of the block and destroued after exiting from the block
 * The scope of the variable exists only within the block in which variables are decleared.
 * Initialization of local variable is mandatory before using it in defined scope.
 */

public class LocalVariable {
    public static void main(String[] args) {
        int a = 10;
        Integer b; // If not initialized it will gave error
        System.out.println(a);
    }

}
