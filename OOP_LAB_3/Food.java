public class Food implements Sellable{
    private String id;
    private String name;
    private double price;
    private String restaurant;

    public Food(String id, String name, double price, String restaurant) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.restaurant = restaurant;
    }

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
        return "Food  [id="+this.id + ", name=" + this.name + ", price=" + this.price + ", restaurant=" + this.restaurant+"]";
    }
}
