import java.util.ArrayList;

public class Customer {
    private String id;
    private String name;
    private ArrayList<Sellable> cart;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
        this.cart = new ArrayList<>();
    }
    public void addToCart(Sellable item) throws ItemAlreadyInCartException{
        if(cart.contains(item)){
            throw new ItemAlreadyInCartException("This item is already in your chart: " + item.getName());
        }
            System.out.println("Added to cart: " + item.getName());
            cart.add(item);
    }
    public void removeFromCart(String itemId){
        if(!cart.isEmpty() && itemId != null){
            Sellable item = null;
            for(int i = 0; i < cart.size(); i++){
                if(itemId.equals(cart.get(i).getId())){
                    item = cart.get(i);
                }
            }
            cart.remove(item);
            System.out.println("Removed from cart: " + item.getName());
        }
        else{
            System.out.println("Cart is empty");
        }
    }
    public void showCartDetails(){
        if(cart.isEmpty()){
            System.out.println("Cart is empty");
        }
        for(Sellable item : cart){
            System.out.println(item.getName() + " : " + item.getPrice()+"$");
        }
    }
    public void payment(){
        double total = 0;
        for(Sellable item : cart){
            total += item.getPrice();
        }
        System.out.println("Total payment : " + total+"$");
        cart.clear();
    }
}
