package console;

import java.util.ArrayList;

public class ShoppingService {

    private double discountPercent = 0;

    public void applyDiscount(double percent) {
        discountPercent = percent;
        System.out.println("Discount applied: " + percent + "%");
    }

    public void generateBill(ArrayList<CartDAO.Item> cart) {

        if (cart.isEmpty()) {
            System.out.println("No items to generate bill.");
            return;
        }

        double subtotal = 0;

        System.out.println("\n==============================");
        System.out.println("          FINAL BILL          ");
        System.out.println("==============================");

        for (CartDAO.Item item : cart) {
            System.out.printf("%-15s ₹%.2f\n", item.name, item.price);
            subtotal += item.price;
        }

        double discountAmount = (subtotal * discountPercent) / 100;
        double finalTotal = subtotal - discountAmount;

        System.out.println("------------------------------");
        System.out.println("Subtotal : ₹" + subtotal);
        System.out.println("Discount : ₹" + discountAmount);
        System.out.println("Payable  : ₹" + finalTotal);
        System.out.println("==============================");
        System.out.println("Thank you for shopping!");
    }
}
