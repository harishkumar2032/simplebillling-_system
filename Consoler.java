package console;

import java.util.Scanner;

public class Consoler {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CartDAO cartDAO = new CartDAO();
        ShoppingService service = new ShoppingService();

        boolean run = true;

        while (run) {
            System.out.println("\n--- Simple Billing System ---");
            System.out.println("1 --> Add Item");
            System.out.println("2 --> View Items");
            System.out.println("3 --> Remove Item");
            System.out.println("4 --> Apply Discount");
            System.out.println("5 --> Generate Bill");
            System.out.println("6 --> Clear Bill");
            System.out.println("7 --> Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    cartDAO.addItem(name, price);
                    break;

                case 2:
                    cartDAO.viewItems();
                    break;

                case 3:
                    System.out.print("Enter item name to remove: ");
                    String removeName = sc.nextLine();
                    cartDAO.removeItem(removeName);
                    break;

                case 4:
                    System.out.print("Enter discount percentage: ");
                    double discount = sc.nextDouble();
                    sc.nextLine(); 
                    service.applyDiscount(discount);
                    break;


                case 5:
                    service.generateBill(cartDAO.getCart());
                    break;

                case 6:
                    cartDAO.clearBill();
                    break;

                case 7:
                    run = false;
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
