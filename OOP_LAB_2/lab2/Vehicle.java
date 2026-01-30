package lab2;

public abstract class Vehicle {
    protected String model, brand, uniqueID;
    protected int year;
    protected boolean rented;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.rented = false;
    }
    protected abstract String generateUniqueID(int serial);
    public String getUniqueID()
    {
        return uniqueID;
    }
    public abstract String getTypeName();
    public boolean isRented() {
        return rented;
    }
    public boolean isAvailable() {
        return !rented;
    }
    public void rent(){
        if(isAvailable()){
            rented = true;
            System.out.println(getUniqueID() + " kiralandi .");
        }
        else{
            System.out.println("UYARI : Araba zaten kiralanmis");
        }
    }
    public void giveBack(){
        if(isRented()){
            this.rented = false;
            System.out.println(getUniqueID() + " iade edildi .");
        }
        else{
            System.out.println("UYARI : Araba zaten müsait");
        }
    }
    public String toString() {
        return getTypeName() + " >= " + this.brand + " "+ this.model +  " (" + this.year +") " + " | ID: " +  getUniqueID() + " | Durum: " + (this.rented ? "Kirada":"Müsait");
    }
}
