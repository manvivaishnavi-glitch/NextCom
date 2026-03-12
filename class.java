import java.util.*;

// Product Class
class Product {

    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println(id + " | " + name + " | ₹" + price);
    }
}

// Main Project
public class NextComDSAProject {

    // ArrayList for Products
    static ArrayList<Product> products = new ArrayList<>();

    // HashMap for Cart
    static HashMap<Integer, Product> cart = new HashMap<>();

    // Queue for Orders
    static Queue<Product> orders = new LinkedList<>();


    // Add Product
    static void addProduct(int id, String name, double price) {
        products.add(new Product(id, name, price));
    }


    // Display Products
    static void showProducts() {

        System.out.println("\nAvailable Products:");

        for (Product p : products) {
            p.display();
        }
    }


    // Binary Search Product
    static Product searchProduct(int id) {

        Collections.sort(products, Comparator.comparingInt(p -> p.id));

        int left = 0;
        int right = products.size() - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (products.get(mid).id == id)
                return products.get(mid);

            if (products.get(mid).id < id)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return null;
    }


    // Sort Products by Price
    static void sortByPrice() {

        Collections.sort(products, (p1, p2) -> Double.compare(p1.price, p2.price));

        System.out.println("\nProducts Sorted By Price:");

        showProducts();
    }


    // Add to Cart
    static void addToCart(Product p) {

        if (p != null) {
            cart.put(p.id, p);
            System.out.println(p.name + " added to cart.");
        } else {
            System.out.println("Product not found.");
        }
    }


    // Show Cart
    static void showCart() {

        System.out.println("\nCart Items:");

        for (Product p : cart.values()) {
            p.display();
        }
    }


    // Place Order
    static void placeOrder(int id) {

        Product p = cart.get(id);

        if (p != null) {
            orders.add(p);
            System.out.println("Order placed for " + p.name);
        } else {
            System.out.println("Item not in cart.");
        }
    }


    // Process Order
    static void processOrder() {

        if (!orders.isEmpty()) {

            Product p = orders.poll();

            System.out.println("Processing order: " + p.name);
        } else {
            System.out.println("No orders to process.");
        }
    }


    // Main Function
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Adding Sample Products
        addProduct(1, "Laptop", 50000);
        addProduct(2, "Phone", 20000);
        addProduct(3, "Headphones", 3000);
        addProduct(4, "Smart Watch", 7000);

        int choice;

        do {

            System.out.println("\n===== NEXTCOM SHOPPING SYSTEM =====");

            System.out.println("1. Show Products");
            System.out.println("2. Search Product");
            System.out.println("3. Sort Products by Price");
            System.out.println("4. Add to Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Place Order");
            System.out.println("7. Process Order");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showProducts();
                    break;

                case 2:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    Product p = searchProduct(id);

                    if (p != null)
                        p.display();
                    else
                        System.out.println("Product not found");

                    break;

                case 3:
                    sortByPrice();
                    break;

                case 4:

                    System.out.print("Enter Product ID to add to cart: ");
                    int cartId = sc.nextInt();

                    addToCart(searchProduct(cartId));
                    break;

                case 5:
                    showCart();
                    break;

                case 6:

                    System.out.print("Enter Product ID to order: ");
                    int orderId = sc.nextInt();

                    placeOrder(orderId);
                    break;

                case 7:
                    processOrder();
                    break;

            }

        } while (choice != 0);

        sc.close();
    }
}