package lab2;

public class Car extends  Vehicle{
    private int doors;
    private double trunkLiters;
    public Car(String brand, String model, int year, int doors, double trunkLiters, int serial) {
        super(brand, model, year);
        this.doors = doors;
        this.trunkLiters = trunkLiters;
        this.uniqueID = generateUniqueID(serial);
    }

    @Override
    protected String generateUniqueID(int serial) {
        serial++;
        return getTypeName().toUpperCase() +"-"+ this.brand.toUpperCase().substring(0,3)  + "-"+ this.year + "-" + serial;
    }

    @Override
    public String getTypeName() {
        return "Car";
    }
}
