public class Drink implements Sellable{
    private String id;
    private String name;
    private double price;

    public Drink(String id, String name, double price, String size) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.size = size;
    }

    private String size;
    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public double getPrice() {
        return this.price;
    }
    public String toString() {
        return "Drink [id="+this.id + ", name=" + this.name + ", price=" + this.price + ", size=" + this.size +"]";
    }
}
