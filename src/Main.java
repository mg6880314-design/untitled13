import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Store store = new Store();
        Scanner scanner = new Scanner(System.in);

        store.addProduct(1, "Wireless Mouse", 250, "Electronics", 15);
        store.addProduct(2, "Notebook", 30, "Stationery", 0);
        store.addProduct(3, "Desk Lamp", 180, "Home", 8);
        store.addProduct(4, "USB Cable", 60, "Electronics", 20);

        while (true) {
            System.out.println("===== E-COMMERCE MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Display All Products");
            System.out.println("4. Search Product by ID");
            System.out.println("5. Show All Categories");
            System.out.println("6. Display Products Ordered by Price");
            System.out.println("7. Create Order");
            System.out.println("8. Add Item to Order");
            System.out.println("9. Remove Item from Order");
            System.out.println("10. Display Order");
            System.out.println("11. Add Order to Shipping List");
            System.out.println("12. Ship Next Order");
            System.out.println("13. Cancel Order");
            System.out.println("14. Search Order by ID");
            System.out.println("15. Add Review to Product");
            System.out.println("16. Show All Reviews for Product");
            System.out.println("17. Remove Out-of-Stock Products");
            System.out.println("18. Display Orders Ordered by Total");
            System.out.println("19. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter Category: ");
                    String cat = scanner.nextLine();

                    System.out.print("Enter Stock: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();

                    if (store.addProduct(id, name, price, cat, stock))
                        System.out.println("Product added successfully.");
                    else
                        System.out.println("Error: Duplicate Product ID.");
                    break;

                case 2:
                    System.out.print("Enter Product ID to remove: ");
                    int pId = scanner.nextInt();
                    scanner.nextLine();

                    if (store.removeProduct(pId)) System.out.println("Product removed.");
                    else System.out.println("Product not found.");
                    break;

                case 3:
                    store.displayAllProducts();
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int searchPId = scanner.nextInt();
                    scanner.nextLine();

                    Product p = store.searchProductById(searchPId);
                    System.out.println(p != null ? p : "Product not found.");
                    break;

                case 5:
                    store.showAllCategories();
                    break;

                case 6:
                    store.displayProductsOrderedByPrice();
                    break;

                case 7:
                    System.out.print("Enter Order ID: ");
                    int oId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String cName = scanner.nextLine();

                    if (store.createOrder(oId, cName)) System.out.println("Order created.");
                    else System.out.println("Error: Order ID already exists.");
                    break;

                case 8:
                    System.out.print("Enter Order ID: ");
                    int ordId = scanner.nextInt();

                    System.out.print("Enter Product ID: ");
                    int prId = scanner.nextInt();

                    System.out.print("Enter Quantity: ");
                    int qty = scanner.nextInt();
                    scanner.nextLine();

                    if (qty <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                        break;
                    }

                    if (store.addItemToOrder(ordId, prId, qty)) {
                        System.out.println("Item added to order successfully.");
                    } else {
                        System.out.println("Failed to add item. Reasons could be:");
                        System.out.println(" - Order ID or Product ID does not exist.");
                        System.out.println(" - Order is not in PENDING status.");
                        System.out.println(" - Requested quantity exceeds available stock.");
                    }
                    break;

                case 9:
                    System.out.print("Enter Order ID: ");
                    int rOrdId = scanner.nextInt();

                    System.out.print("Enter Product ID: ");
                    int rPrId = scanner.nextInt();
                    scanner.nextLine();

                    if (store.removeItemFromOrder(rOrdId, rPrId)) System.out.println("Item removed.");
                    else System.out.println("Failed to remove item.");
                    break;

                case 10:
                    System.out.print("Enter Order ID: ");
                    int dispOrdId = scanner.nextInt();
                    scanner.nextLine();

                    Order orderToDisplay = store.searchOrderById(dispOrdId);
                    if (orderToDisplay != null) {
                        orderToDisplay.displayOrder();
                    } else {
                        System.out.println("Error: Order with ID " + dispOrdId + " does not exist.");
                    }
                    break;

                case 11:
                    System.out.print("Enter Order ID: ");
                    int shipOrdId = scanner.nextInt();
                    scanner.nextLine();

                    if (store.addOrderToShippingList(shipOrdId))
                        System.out.println("Order added to shipping list.");
                    else
                        System.out.println("Failed to add to shipping list.");
                    break;

                case 12:
                    store.shipNextOrder();
                    break;

                case 13:
                    System.out.print("Enter Order ID to cancel: ");
                    int cancelOrdId = scanner.nextInt();
                    scanner.nextLine();

                    if (store.cancelOrder(cancelOrdId))
                        System.out.println("Order cancelled.");
                    else
                        System.out.println("Cannot cancel order.");
                    break;

                case 14:
                    System.out.print("Enter Order ID: ");
                    int searchOrdId = scanner.nextInt();
                    scanner.nextLine();

                    Order ord = store.searchOrderById(searchOrdId);
                    if (ord != null) ord.displayOrder();
                    else System.out.println("Order not found.");
                    break;

                case 15:
                    System.out.print("Enter Product ID: ");
                    int revPId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String revName = scanner.nextLine();

                    System.out.print("Enter Comment: ");
                    String comment = scanner.nextLine();

                    if (store.addReview(revPId, revName, comment)) System.out.println("Review added.");
                    else System.out.println("Product ID not found.");
                    break;

                case 16:
                    System.out.print("Enter Product ID: ");
                    int showRevPId = scanner.nextInt();
                    scanner.nextLine();

                    store.showReviewsForProduct(showRevPId);
                    break;

                case 17:
                    store.removeOutOfStockProducts();
                    break;

                case 18:
                    store.displayOrdersOrderedByTotal();
                    break;

                case 19:
                    System.out.println("Exiting application...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 19.");
            }
        }
    }
}