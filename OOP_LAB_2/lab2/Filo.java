package lab2;

public class Filo {
    private final Vehicle[] vehicles;
    private int vehicleCount;
    private int serialCount;
    protected Filo(int capacity) {
        this.vehicles = new Vehicle[capacity];
        this.vehicleCount = 0;
        this.serialCount = 998;
    }
    public void addVehicle(Vehicle vehicle) {
        if(vehicle == null) {
            return;
        }
        else if(vehicleCount == vehicles.length){
            System.out.println("UYARI: Filo kapasitesi dolu! Araç eklenemedi: " + vehicle.getUniqueID());
            return;
        }
        else {
            this.vehicles[this.vehicleCount++] = vehicle;
        }

    }
    public Car createCar(String brand, String model, int year, int doors, double trunkLiters){
        serialCount++;
        return new Car(brand, model, year, doors, trunkLiters,serialCount);
    }
    public Motorcycle createMotorcycle(String brand, String model, int year, int engineCC, boolean hasSideCar){
        serialCount++;
        return new Motorcycle(brand, model, year, engineCC, hasSideCar,serialCount);
    }
    void printAllVehicles(){
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(vehicles[i]);
        }
    }
    void printAvailable(){
        for (int i = 0; i < vehicleCount; i++) {
            if(vehicles[i].isAvailable()){
            System.out.println(vehicles[i]);
        }
    }
    }
    void printAvailableByType(String typeName){
        for (int i = 0; i < vehicleCount; i++) {
            if(vehicles[i].isAvailable() && vehicles[i].getTypeName().equals(typeName)){
                System.out.println(vehicles[i]);
            }
        }
    }
    public Vehicle findById(String id){
        for (int i = 0; i < vehicleCount; i++) {
            if(vehicles[i].getUniqueID().equals(id)){
                return vehicles[i];
            }
        }
        return null;
    }
    public boolean rentById(String id){
        Vehicle vehicle = findById(id);
        if(vehicle == null) {
            System.out.println("UYARI: Böyle bir araç yok!");
            return false;
        }
        else{
            vehicle.rent();
            return true;
        }
    }
    public boolean returnById(String id){
        Vehicle vehicle = findById(id);
        if(vehicle == null) {
            System.out.println("UYARI: Böyle bir araç yok!");
            return false;
        }
        else{
            vehicle.giveBack();
            return true;
        }
    }

}
