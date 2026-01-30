package DepoSistemi;

public class TransactionWorker implements Runnable {
    private Product product;
    private int amount;
    private FileHelper fileHelper;
    private Warehouse warehouse;
    public TransactionWorker(Warehouse warehouse, Product product, int amount, FileHelper helper) {
        this.warehouse = warehouse;
        this.product = product;
        this.amount = amount;
        this.fileHelper = helper;
    }

    public void run() {
        warehouse.updateAndLog(product,amount,fileHelper);
    }
}
