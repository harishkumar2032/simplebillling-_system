package console;

import java.util.ArrayList;

public class CartDAO {

   
    public static class Item {
        String name;
        double price;

        Item(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    private ArrayList<Item> cart = new ArrayList<>();

    public void addItem(String name, double price) {
        cart.add(new Item(name, price));
        System.out.println("***Item added successfully***.");
    }

    public void viewItems() {
        if (cart.isEmpty()) {
            System.out.println("***No items in cart***.");
            return;
        }

        double total = 0;
        System.out.println("\n--- Items in Cart ---");
        for (Item item : cart) {
            System.out.println(item.name + " - ₹" + item.price);
            total += item.price;
        }
        System.out.println("Current Total: ₹" + total);
    }

  
    public void removeItem(String name) {
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).name.equalsIgnoreCase(name)) {
                cart.remove(i);
                System.out.println("Item removed: " + name);
                return;
            }
        }
        System.out.println("Item not found.");
    }

    public void clearBill() {
        cart.clear();
        System.out.println("Bill cleared successfully.");
    }

    public ArrayList<Item> getCart() {
        return cart;
    }
}
