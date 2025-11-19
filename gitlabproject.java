import java.util.*;
import java.util.ArrayList;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> cart = new ArrayList<>();
        boolean shopping = true;
   System.out.println("Welcome to the Online Store!");
 do {
            System.out.println("\nMenu:");
            System.out.println("1. Add item to cart");
            System.out.println("2. View cart");
            System.out.println("3. Checkout");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            
            int choice = sc.nextInt();
            sc.nextLine(); 
    switch (choice) {
                case 1:
                    System.out.print("Enter item name to add: ");
                    String item = sc.nextLine();
                    cart.add(item);
                    System.out.println(item + " added to cart.");
                    break;

                case 2:
                    if (cart.isEmpty()) {
                        System.out.println("Your cart is empty.");
                    } else {
                        System.out.println("Items in your cart:");
                        for (int i = 0; i < cart.size(); i++) {
                            System.out.println((i + 1) + ". " + cart.get(i));
                        }
                    }
                    break;

                case 3:
                    if (cart.isEmpty()) {
                        System.out.println("Your cart is empty. Add items before checkout.");
                    } else {
                        System.out.println("Checking out...");
                        int i = 0;
                        while (i < cart.size()) {
                            System.out.println("Processing item: " + cart.get(i));
                            i++;
                        }
                        System.out.println("Thank you for shopping!");
                        cart.clear();
                    }
                    break;

                case 4:
                    shopping = false;
                    System.out.println("Exiting the store. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (shopping);

        sc.close();
    }
}

