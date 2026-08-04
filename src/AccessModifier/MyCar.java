package AccessModifier;

public class MyCar {
    String brand;
    private String number;
    protected String owner;

    MyCar(String brand, String number, String owner) {
        this.brand = brand;
        this.owner = owner;
        this.number = number;
    }

}
