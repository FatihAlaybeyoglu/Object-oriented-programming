package DepoSistemi;

public class Product {
    private int id;
    private String name;
    private int stock;
    public Product(int id, String name, int stock) {
        this.id = id;
        this.name = name;
        this.stock = stock;
    }
    public int getId() {
        return id;
    }
    public void setStock(int stock) {
        this.stock = this.stock + stock;
    }
    public int getStock() {
        return stock;
    }
    public String getName() {
        return name;
    }
    public String toString() {
        return "Ürün: "+name+" | Stok: "+stock;
    }
}
