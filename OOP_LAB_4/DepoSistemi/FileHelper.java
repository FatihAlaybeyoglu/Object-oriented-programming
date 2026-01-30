package DepoSistemi;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

public class FileHelper {
    public void logAction(String fileName, String message) throws IOException {
        BufferedWriter w = new BufferedWriter(new FileWriter(fileName));
        w.newLine();
        w.append(message);
        w.close();
    }
    public void saveInventory(String fileName, ConcurrentHashMap<Integer, Product> inventory) throws IOException {
        BufferedWriter w = new BufferedWriter(new FileWriter(fileName));
        for (Product product : inventory.values()) {
            w.write("Ürün: "+product.getName() + " | Stok: " + product.getStock() + "\n");
        }
        w.close();
    }
}
