package DepoSistemi;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public class Warehouse {
    private String name;
    private ConcurrentHashMap<Integer,Product> inventory;
    private int maxCapacity;
    public Warehouse(String name, int maxCapacity) {
        this.name = name;
        this.maxCapacity = maxCapacity;
        this.inventory = new ConcurrentHashMap<>();
    }
    public void addProduct(Product product) {
        inventory.put(product.getId(), product);
    }
    public boolean isFull(int amount){
        int sum = 0;
        for(Integer i : inventory.keySet()) {
            sum += inventory.get(i).getStock();
        }
        sum += amount;
        return sum >= maxCapacity;
    }
    public ConcurrentHashMap<Integer,Product> getInventory() {
        return inventory;
    }
    public synchronized void updateAndLog(Product product, int amount, FileHelper helper) {
        try {
            helper.logAction("log.txt","Şu anda işlem yapan thread: " + Thread.currentThread().getName());
            System.out.println("Şu anda işlem yapan thread: " + Thread.currentThread().getName());
            if(isFull(amount)) {
                helper.logAction("log.txt","Hata: Depo Kapasitesi aşıldı! İşlem yapılamıyor: " + product.getName());
                System.out.println("Hata: Depo Kapasitesi aşıldı! İşlem yapılamıyor: " + product.getName());
            }
            else if(amount * -1 > product.getStock() && amount < 0) {
                helper.logAction("log.txt","Hata: Depoda yeterli stok yok! Ürün:  " + product.getName());
                System.out.println("Hata: Depoda yeterli stok yok! Ürün:  " + product.getName());
            }
            else{
                product.setStock(amount);
                if(amount > 0){
                    helper.logAction("log.txt","TEDARIK (+) Ürün: " + product.getName()+ " Miktar: " + amount + " Güncel Stok: "+ product.getStock());
                    System.out.println("TEDARIK (+) Ürün: " + product.getName()+ " Miktar: " + amount + " Güncel Stok: "+ product.getStock());
                }
                else{
                    helper.logAction("log.txt","SATIS (-) Ürün: " + product.getName()+ " Miktar: " + amount * -1 + " Güncel Stok: "+ product.getStock());
                    System.out.println("SATIS (-) Ürün: " + product.getName()+ " Miktar: " + amount * -1 + " Güncel Stok: "+ product.getStock());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public String toString() {
        String s = "";
        for(Product p : inventory.values()) {
            s += p.toString() + "\n";
        }
        return s;
    }
}
