package lab2;

public class Motorcycle extends Vehicle{
    private int engineCC;
    private boolean hasSideCar;
    public Motorcycle(String brand, String model, int year, int engineCC, boolean hasSideCar, int serial) {
        super(brand, model, year);
        this.engineCC = engineCC;
        this.hasSideCar = hasSideCar;
        this.uniqueID = generateUniqueID(serial);
    }

    @Override
    protected String generateUniqueID(int serial) {
        serial++;
        return  getTypeName().toUpperCase().substring(0,4) +"-"+ this.brand.toUpperCase().substring(0,2) + "-"+ this.year + "-" + serial;
    }

    @Override
    public String getTypeName() {
        return "Motorcycle";
    }
}
