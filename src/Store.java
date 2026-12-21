import java.util.*;

public class Store {
    private final List<Product> products = new ArrayList<>();
    private final Map<Integer, Product> productMap = new HashMap<>();
    private final Set<String> categories = new HashSet<>();
    private final Map<Integer, Order> permanentOrderRecord = new HashMap<>();
    private final Queue<Order> shippingList = new LinkedList<>();
    private final Map<Integer, Order> deliveredOrders = new LinkedHashMap<>();
    private final List<Review> reviews = new ArrayList<>();

    private void deleteProductEverywhere(int productId) {
        products.removeIf(p -> p.getId() == productId);
        productMap.remove(productId);
    }

    public boolean addProduct(int id, String name, double price, String category, int stock) {
        if (productMap.containsKey(id)) {
            return false;
        }
        Product p = new Product(id, name, category, price , stock);
        products.add(p);
        productMap.put(id, p);
        categories.add(category);
        return true;
    }

    public boolean removeProduct(int id) {
        if (!productMap.containsKey(id)) {
            return false;
        }
        deleteProductEverywhere(id);
        return true;
    }

    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        products.forEach(System.out::println);
    }

    public Product searchProductById(int id) {
        return productMap.get(id);
    }

    public void showAllCategories() {
        if (categories.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }
        System.out.println("Categories: " + categories);
    }

    public void displayProductsOrderedByPrice() {
        List<Product> sortedList = new ArrayList<>(products);
        sortedList.sort(Comparator.comparingDouble(Product::getPrice));
        sortedList.forEach(System.out::println);
    }

    public boolean createOrder(int orderId, String customerName) {
        if (permanentOrderRecord.containsKey(orderId)) {
            return false;
        }
        Order order = new Order(orderId, customerName);
        permanentOrderRecord.put(orderId, order);
        return true;
    }

    public boolean addItemToOrder(int orderId, int productId, int quantity) {
        Order order = permanentOrderRecord.get(orderId);
        Product product = productMap.get(productId);

        if (order == null || product == null) return false;
        if (order.getStatus() != orderStatus.PENDING) return false;

        order.addItem(product, quantity);
        return true;
    }

    public boolean removeItemFromOrder(int orderId, int productId) {
        Order order = permanentOrderRecord.get(orderId);
        if (order == null || order.getStatus() != orderStatus.PENDING) return false;

        return order.removeItem(productId);
    }

    public void displayOrder(int orderId) {
        Order order = permanentOrderRecord.get(orderId);
        if (order != null) {
            order.displayOrder();
        } else {
            System.out.println("Order not found.");
        }
    }

    public boolean addOrderToShippingList(int orderId) {
        Order order = permanentOrderRecord.get(orderId);
        if (order == null || order.getStatus() != orderStatus.PENDING) return false;
        if (order.getItems().isEmpty()) return false;
        if (shippingList.contains(order)) return false;

        order.setStatus(orderStatus.SHIPPED);
        shippingList.add(order);
        return true;
    }

    public void shipNextOrder() {
        if (shippingList.isEmpty()) {
            System.out.println("Shipping list is empty.");
            return;
        }

        Order nextOrder = shippingList.peek();
        if (nextOrder.getItems().isEmpty()) {
            System.out.println("This order has no items and cannot be shipped.");
            return;
        }

        shippingList.poll();
        nextOrder.setStatus(orderStatus.DELIVERED);
        deliveredOrders.put(nextOrder.getOrderId(), nextOrder);
        System.out.println("Successfully shipped and delivered order ID: " + nextOrder.getOrderId());
    }

    public boolean cancelOrder(int orderId) {
        Order order = permanentOrderRecord.get(orderId);
        if (order == null) return false;

        if (order.getStatus() == orderStatus.DELIVERED || order.getStatus() == orderStatus.CANCELLED) {
            return false;
        }

        if (order.getStatus() == orderStatus.SHIPPED) {
            shippingList.remove(order);
        }

        order.setStatus(orderStatus.CANCELLED);
        return true;
    }

    public Order searchOrderById(int orderId) {
        return permanentOrderRecord.get(orderId);
    }

    public boolean addReview(int productId, String customerName, String comment) {
        if (!productMap.containsKey(productId)) return false;
        reviews.add(new Review( comment ,customerName,productId));
        return true;
    }

    public void showReviewsForProduct(int productId) {
        boolean found = false;
        for (Review r : reviews) {
            if (r.getProductId() == productId) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) System.out.println("No reviews for product ID " + productId);
    }

    public void removeOutOfStockProducts() {
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.getStockQuantity() == 0) {
                iterator.remove();
                productMap.remove(p.getId());
                System.out.println("Removed out-of-stock product ID: " + p.getId());
            }
        }
    }

    public void displayOrdersOrderedByTotal() {
        List<Order> sortedOrders = new ArrayList<>(permanentOrderRecord.values());
        sortedOrders.sort(Comparator.comparingDouble(Order::getTotal));

        for (Order o : sortedOrders) {
            o.displayOrder();
        }
    }
}
