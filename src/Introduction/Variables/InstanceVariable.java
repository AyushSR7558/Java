package Introduction.Variables;

/**
 * Variable that are declared inside of class but outside of any method and are non-static.
 * Created when the object is created and destroyed when the object is destroyed.
 * We can use access modifiers
 * Initialization is not mandatory default value depend on the datatype string is NULL, for float it is 0.0f for int is 0
 * Scope is defined by the Access Modifiers
 */

public class InstanceVariable {
    Integer a;
    int b;
    public static void main(String[] args) {
        InstanceVariable obj = new InstanceVariable();
        System.out.println(obj.a + obj.b);
    }
}
