// Build a Mansion - Construction Materials Information & Order Transaction System
import java.util.*;

// =========================================================================
// SECTION 1: EXCEPTION
// =========================================================================
class StoreInputException extends Exception {
    public StoreInputException(String message) {
        super(message);
    }
}

// =========================================================================
// SECTION 2: INTERFACE
// =========================================================================
interface Orderable {
    double calculateLineTotal(int quantity);
    String getItemSummary();
}

// =========================================================================
// SECTION 3: USER CLASSES (Inheritance & Polymorphism)
// =========================================================================
abstract class User {
    private String email;
    private String password;
    private String contact;
    private String role;

    public User(String email, String password, String contact, String role) {
        this.email = email;
        this.password = password;
        this.contact = contact;
        this.role = role;
    }

    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public String getContact()  { return contact; }
    public String getRole()     { return role; }

    public abstract void displayDashboardBanner();

    public double applyRoleDiscount(double total) {
        return total;
    }
}

class Customer extends User {
    private String loyaltyTier;
    private double creditLimit;

    public Customer(String email, String password, String contact, String loyaltyTier, double creditLimit) {
        super(email, password, contact, "CUSTOMER");
        this.loyaltyTier = loyaltyTier;
        this.creditLimit = creditLimit;
    }

    @Override
    public void displayDashboardBanner() {
        System.out.printf("CUSTOMER PORTAL | User: %s | Tier: %s | BuildCredit Limit: ₱%,.2f%n",
                getEmail(), loyaltyTier, creditLimit);
    }

    // 3% discount on orders of ₱5,000 or more
    @Override
    public double applyRoleDiscount(double total) {
        return total >= 5000.0 ? total * 0.97 : total;
    }
}

class AdminStaff extends User {
    private String staffId;
    private String department;

    public AdminStaff(String email, String password, String contact, String staffId, String department) {
        super(email, password, contact, "ADMIN");
        this.staffId = staffId;
        this.department = department;
    }

    @Override
    public void displayDashboardBanner() {
        System.out.printf("ADMIN / STAFF PORTAL | Staff: %s (%s) | Dept: %s%n",
                getEmail(), staffId, department);
    }
}

// =========================================================================
// SECTION 4: PRODUCT, CART ITEM, ORDER
// =========================================================================
class Product implements Orderable {
    private String id;
    private String name;
    private String category;
    private double price;
    private int stock;
    private int maxOrderLimit;
    private String badge;

    public Product(String id, String name, String category, double price, int stock, int maxOrderLimit, String badge) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.maxOrderLimit = maxOrderLimit;
        this.badge = badge;
    }

    public String getId()          { return id; }
    public String getName()        { return name; }
    public String getCategory()    { return category; }
    public double getPrice()       { return price; }
    public int getStock()          { return stock; }
    public int getMaxOrderLimit()  { return maxOrderLimit; }

    public void setStock(int stock) {
        this.stock = Math.max(0, stock);
    }

    // The most a customer can order at once
    public int getMaxAllowed() {
        return Math.min(stock, maxOrderLimit);
    }

    @Override
    public double calculateLineTotal(int quantity) {
        return price * quantity;
    }

    @Override
    public String getItemSummary() {
        return String.format("[%s] %-36s | Cat: %-11s | ₱%,.2f | Stock: %d | Max/Order: %d %s",
                id, name, category, price, stock, maxOrderLimit,
                badge.isEmpty() ? "" : "(" + badge + ")");
    }
}

class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct()  { return product; }
    public int getQuantity()     { return quantity; }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return product.calculateLineTotal(quantity);
    }
}

class OrderTransaction {
    private String orderId;
    private String customerEmail;
    private String paymentMethod;
    private double totalAmount;
    private String status;

    public OrderTransaction(String orderId, String customerEmail, String paymentMethod, double totalAmount, String status) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getOrderId() { return orderId; }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("%s | Customer: %s | Method: %s | Total: ₱%,.2f | Status: %s",
                orderId, customerEmail, paymentMethod, totalAmount, status);
    }
}

// =========================================================================
// SECTION 5: MAIN SYSTEM CLASS
// =========================================================================
public class BuildAMansionSystem {

    // ---------------------------------------------------------------------
    // 5.1 Data Storage (List, Set, Queue, Stack)
    // ---------------------------------------------------------------------
    private static final Scanner scanner = new Scanner(System.in);

    private static final List<Product> catalog = new ArrayList<>();
    private static final List<CartItem> cart = new ArrayList<>();
    private static final List<User> users = new ArrayList<>();

    private static final Set<String> categories = new LinkedHashSet<>();
    private static final Set<String> registeredEmails = new HashSet<>();

    private static final Queue<OrderTransaction> orderQueue = new LinkedList<>();   // FIFO
    private static final Stack<String> recentActivity = new Stack<>();              // LIFO

    private static User activeUser = null;
    private static int orderCounter = 1001;

    // ---------------------------------------------------------------------
    // 5.2 Program Start
    // ---------------------------------------------------------------------
    public static void main(String[] args) {
        loadSampleData();
        runMainMenu();
    }

    private static void loadSampleData() {
        categories.addAll(Arrays.asList("All", "Adhesive", "Aggregate", "Board", "Cement",
                "Chemicals", "Concrete", "Doors", "Electrical", "Power Tools"));

        catalog.add(new Product("P01", "Union Type 1P Extra Strength (ES)", "Cement", 218.00, 2500, 1000, "HOT | SOLD 9,999+"));
        catalog.add(new Product("P02", "Gyproc Reg 9x1220x2440mm RE", "Board", 387.00, 850, 500, "Best Seller"));
        catalog.add(new Product("P03", "Butane Gas", "Chemicals", 95.00, 1200, 200, "Best Seller"));
        catalog.add(new Product("P04", "Union Galvasteel 600mm(L)x200mm(W)x150", "Concrete", 213.00, 1500, 1000, "Best Seller"));
        catalog.add(new Product("P05", "PH Angle Grinder AG650", "Power Tools", 1998.00, 140, 50, "Best Seller"));
        catalog.add(new Product("P06", "Republic Type 1T", "Cement", 218.00, 9400, 1000, "9400 items in stock | You can order up to 1000 items"));

        users.add(new Customer("customer@buildamansion.com", "cust123", "+63 9171234567", "Gold Builder", 100000.00));
        users.add(new AdminStaff("admin@buildamansion.com", "admin123", "+63 9466776312", "ADM-001", "Inventory & Dispatch"));

        for (User u : users) {
            registeredEmails.add(u.getEmail().toLowerCase());
        }
    }

    // ---------------------------------------------------------------------
    // 5.3 Main Menu
    // ---------------------------------------------------------------------
    private static void runMainMenu() {
        while (true) {
            printHeader();
            System.out.println("\n[MAIN MENU]");
            System.out.println("1. Home");
            System.out.println("2. Shop (Explore Best Sellers & Categories)");
            System.out.println("3. Search Products");
            System.out.println("4. View Item Detail (Order / Quantity)");
            System.out.println("5. View Cart & Checkout");
            System.out.println("6. Login / Switch Account");
            System.out.println("7. Sign Up (New Customer)");
            System.out.println("8. About Us");
            System.out.println("9. FAQs");
            System.out.println("10. Contact Us");
            if (isAdminLoggedIn()) {
                System.out.println("11. [ADMIN/STAFF] Manage Stock & Order Queue");
            }
            System.out.println("12. View Recent Activity (Stack)");
            System.out.println("Type \"exit\" to quit the system.");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) {
                printFooter();
                System.out.println("System exited cleanly. Thank you for choosing Build a Mansion!");
                return;
            }

            try {
                int choice = parseIndex(input, 12) + 1;
                switch (choice) {
                    case 1 -> showHome();
                    case 2 -> showShop();
                    case 3 -> searchProducts();
                    case 4 -> selectItemDetail();
                    case 5 -> showCartAndCheckout();
                    case 6 -> loginUser();
                    case 7 -> signUpCustomer();
                    case 8 -> showAboutUs();
                    case 9 -> showFaqs();
                    case 10 -> showContactUs();
                    case 11 -> {
                        if (!isAdminLoggedIn()) {
                            throw new StoreInputException("Option 11 is restricted to Admin/Staff accounts.");
                        }
                        adminOperationsMenu();
                    }
                    case 12 -> showRecentActivity();
                }
            } catch (StoreInputException e) {
                System.out.println("[Input Error] " + e.getMessage());
            }
        }
    }

    // ---------------------------------------------------------------------
    // 5.4 Shop: Home, Categories, Search, Item Selection
    // ---------------------------------------------------------------------
    private static void showHome() {
        recentActivity.push("Visited Home");
        System.out.println("\n--- HOME ---");
        System.out.println("BUILDING THE FUTURE");
        System.out.println("BUILD YOUR FUTURE WITH US");
        System.out.println("[ORDER NOW] -> Navigating to Best Sellers...");
        showShop();
        printFooter();
    }

    private static void showShop() {
        recentActivity.push("Browsed Shop / Best Sellers");
        List<String> categoryList = new ArrayList<>(categories);

        while (true) {
            System.out.println("\n--- EXPLORE OUR BEST SELLERS TODAY ---");
            for (int i = 0; i < categoryList.size(); i++) {
                System.out.printf("  %d. %s%n", i + 1, categoryList.get(i));
            }
            System.out.print("Enter category number (1-" + categoryList.size() + ") or 0 to go back: ");
            String input = scanner.nextLine().trim();
            if (input.equals("0")) return;

            try {
                String category = categoryList.get(parseIndex(input, categoryList.size()));
                System.out.println("\nShowing best sellers in: " + category);

                List<Product> matches = new ArrayList<>();
                for (Product p : catalog) {
                    if (category.equals("All") || p.getCategory().equalsIgnoreCase(category)) {
                        matches.add(p);
                    }
                }

                if (matches.isEmpty()) {
                    System.out.println("No best sellers currently listed under " + category + ".");
                } else if (pickProductFromList(matches)) {
                    return;
                }
            } catch (StoreInputException e) {
                System.out.println("[Input Error] " + e.getMessage());
            }
        }
    }

    private static void searchProducts() {
        recentActivity.push("Searched Products");

        while (true) {
            System.out.print("\nSearch products (or \"back\"): ");
            String query = scanner.nextLine().trim().toLowerCase();
            if (query.equals("back")) return;
            if (query.isEmpty()) {
                System.out.println("[Input Error] Search keyword cannot be empty.");
                continue;
            }

            List<Product> results = new ArrayList<>();
            for (Product p : catalog) {
                if (p.getName().toLowerCase().contains(query)
                        || p.getCategory().toLowerCase().contains(query)
                        || p.getId().toLowerCase().contains(query)) {
                    results.add(p);
                }
            }

            if (results.isEmpty()) {
                System.out.println("No products found matching \"" + query + "\".");
                return;
            }

            System.out.println("\nSearch Results:");
            try {
                pickProductFromList(results);
            } catch (StoreInputException e) {
                System.out.println("[Input Error] " + e.getMessage());
            }
            return;
        }
    }

    private static void selectItemDetail() {
        System.out.println("\n--- SELECT AN ITEM ---");
        for (int i = 0; i < catalog.size(); i++) {
            Product p = catalog.get(i);
            System.out.printf("%d. %s (₱%,.2f)%n", i + 1, p.getName(), p.getPrice());
        }
        System.out.print("Choose item number (or 0 to go back): ");
        String input = scanner.nextLine().trim();
        if (input.equals("0")) return;

        try {
            openItemDetailView(catalog.get(parseIndex(input, catalog.size())));
        } catch (StoreInputException e) {
            System.out.println("[Input Error] " + e.getMessage());
        }
    }

    // Prints a product list and lets the user open one. Returns true if one was opened.
    private static boolean pickProductFromList(List<Product> list) throws StoreInputException {
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + list.get(i).getItemSummary());
        }
        System.out.print("Enter item # to view details (or press Enter to go back): ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) return false;

        openItemDetailView(list.get(parseIndex(input, list.size())));
        return true;
    }

    // ---------------------------------------------------------------------
    // 5.5 Item Detail & Cart
    // ---------------------------------------------------------------------
    private static void openItemDetailView(Product product) {
        recentActivity.push("Viewed Item: " + product.getName());
        int qty = 0;

        while (true) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("ITEM / " + product.getName());
            System.out.println("--------------------------------------------------");
            System.out.printf("Price:    ₱%,.2f%n", product.getPrice());
            System.out.printf("Stock:    %d items in stock | You can order up to %d items%n",
                    product.getStock(), product.getMaxOrderLimit());
            System.out.printf("Quantity (Pieces): %d%n", qty);
            if (qty == 0) {
                System.out.println("Notice: You cannot order with 0 quantity.");
            }
            System.out.println("Options: [1] 100 | [2] 300 | [3] 600 | [-] -1 | [+] +1 | [Q] Custom | [A] ADD TO CART | [X] Close");
            System.out.print("Select option: ");

            String cmd = scanner.nextLine().trim().toUpperCase();
            switch (cmd) {
                case "1" -> qty = limitQuantity(100, product);
                case "2" -> qty = limitQuantity(300, product);
                case "3" -> qty = limitQuantity(600, product);
                case "-" -> qty = Math.max(0, qty - 1);
                case "+" -> qty = limitQuantity(qty + 1, product);
                case "Q" -> {
                    System.out.print("Enter exact piece quantity: ");
                    try {
                        qty = limitQuantity(parseNumber(scanner.nextLine()), product);
                    } catch (StoreInputException e) {
                        System.out.println("[Input Error] " + e.getMessage());
                    }
                }
                case "A" -> {
                    if (qty <= 0) {
                        System.out.println("[Error] You cannot order with 0 quantity.");
                    } else {
                        addItemToCart(product, qty);
                        recentActivity.push("Added " + qty + "x " + product.getName() + " to Cart");
                        System.out.printf("Added %d piece(s) of %s to cart!%n", qty, product.getName());
                        return;
                    }
                }
                case "X" -> { return; }
                default -> System.out.println("[Input Error] Invalid option for item view.");
            }
        }
    }

    // Keeps a quantity between 0 and the most the product allows
    private static int limitQuantity(int target, Product product) {
        int max = product.getMaxAllowed();
        if (target < 0) {
            System.out.println("[Input Error] Quantity cannot be negative.");
            return 0;
        }
        if (target > max) {
            System.out.println("[Notice] Capped at the maximum allowed: " + max + " items.");
            return max;
        }
        return target;
    }

    private static void addItemToCart(Product product, int qty) {
        for (CartItem item : cart) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(Math.min(item.getQuantity() + qty, product.getMaxAllowed()));
                return;
            }
        }
        cart.add(new CartItem(product, qty));
    }

    private static int getTotalCartQuantity() {
        int total = 0;
        for (CartItem item : cart) {
            total += item.getQuantity();
        }
        return total;
    }

    // ---------------------------------------------------------------------
    // 5.6 Cart & Checkout
    // ---------------------------------------------------------------------
    private static void showCartAndCheckout() {
        System.out.println("\n--- CART & CHECKOUT ---");
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        double rawTotal = 0.0;
        for (int i = 0; i < cart.size(); i++) {
            CartItem item = cart.get(i);
            System.out.printf("%d. %s | Qty: %d | Unit: ₱%,.2f | Subtotal: ₱%,.2f%n",
                    i + 1, item.getProduct().getName(), item.getQuantity(),
                    item.getProduct().getPrice(), item.getSubtotal());
            rawTotal += item.getSubtotal();
        }

        double finalTotal = (activeUser != null) ? activeUser.applyRoleDiscount(rawTotal) : rawTotal;
        System.out.printf("Raw Total: ₱%,.2f | Final Payable Total: ₱%,.2f%n", rawTotal, finalTotal);
        System.out.print("Proceed to checkout via [1] BUILDCREDIT or [2] BPI, or [0] Back: ");
        String choice = scanner.nextLine().trim();

        if (choice.equals("0")) return;
        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("[Input Error] Invalid payment selection.");
            return;
        }

        String method = choice.equals("1") ? "BUILDCREDIT" : "BPI";
        for (CartItem item : cart) {
            Product p = item.getProduct();
            p.setStock(p.getStock() - item.getQuantity());
        }

        String email = (activeUser != null) ? activeUser.getEmail() : "guest@buildamansion.com";
        OrderTransaction order = new OrderTransaction("ORD-" + orderCounter++, email, method, finalTotal, "Queued for Fulfillment");
        orderQueue.offer(order);
        recentActivity.push("Placed Order " + order.getOrderId() + " (" + method + ")");
        cart.clear();

        System.out.println("Order placed successfully! " + order);
    }

    // ---------------------------------------------------------------------
    // 5.7 Accounts: Login & Sign Up
    // ---------------------------------------------------------------------
    private static void loginUser() {
        while (true) {
            System.out.println("\n--- WELCOME! Log in to start building your dream. ---");
            System.out.print("Username or gmail (or \"back\"): ");
            String email = scanner.nextLine().trim();
            if (email.equalsIgnoreCase("back")) return;
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            for (User u : users) {
                if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
                    activeUser = u;
                    recentActivity.push("Logged in as " + u.getEmail() + " [" + u.getRole() + "]");
                    System.out.println("Log in successful! Role: " + u.getRole());
                    return;
                }
            }
            System.out.println("[Login Failed] Invalid username/email or password. Try again or type \"back\".");
        }
    }

    private static void signUpCustomer() {
        System.out.println("\n--- Your dreams starts here. (SIGN UP) ---");
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Number: ");
        String number = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Confirm Password: ");
        String confirm = scanner.nextLine().trim();

        if (!email.contains("@")) {
            System.out.println("[Input Error] Please enter a valid email address.");
            return;
        }
        if (registeredEmails.contains(email.toLowerCase())) {
            System.out.println("[Input Error] That email is already registered.");
            return;
        }
        if (password.isEmpty() || !password.equals(confirm)) {
            System.out.println("[Input Error] Passwords must be non-empty and match.");
            return;
        }

        Customer created = new Customer(email, password, number.isEmpty() ? "N/A" : number, "New Builder", 25000.00);
        users.add(created);
        registeredEmails.add(email.toLowerCase());
        activeUser = created;
        recentActivity.push("Signed up & logged in: " + email);
        System.out.println("Signup successful! Welcome, " + email + ".");
    }

    // ---------------------------------------------------------------------
    // 5.8 Admin / Staff Operations
    // ---------------------------------------------------------------------
    private static void adminOperationsMenu() {
        while (true) {
            System.out.println("\n--- ADMIN / STAFF OPERATIONS ---");
            System.out.println("1. Restock Product");
            System.out.println("2. Process Next Order in Queue (" + orderQueue.size() + " pending)");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) return;
            if (choice.equals("1")) {
                restockProduct();
            } else if (choice.equals("2")) {
                processNextOrder();
            } else {
                System.out.println("[Input Error] Invalid admin choice.");
            }
        }
    }

    private static void restockProduct() {
        for (int i = 0; i < catalog.size(); i++) {
            System.out.printf("%d. %s (Stock: %d)%n", i + 1, catalog.get(i).getName(), catalog.get(i).getStock());
        }
        System.out.print("Select product #: ");
        try {
            Product target = catalog.get(parseIndex(scanner.nextLine().trim(), catalog.size()));
            System.out.print("Add stock quantity: ");
            int addQty = parseNumber(scanner.nextLine());
            if (addQty <= 0) {
                throw new StoreInputException("Stock addition must be positive.");
            }
            target.setStock(target.getStock() + addQty);
            System.out.println("Updated stock for " + target.getName() + " -> " + target.getStock());
        } catch (StoreInputException e) {
            System.out.println("[Input Error] " + e.getMessage());
        }
    }

    private static void processNextOrder() {
        OrderTransaction next = orderQueue.poll();
        if (next == null) {
            System.out.println("Order queue is currently empty.");
        } else {
            next.setStatus("Dispatched");
            System.out.println("Processed & dispatched: " + next);
        }
    }

    // ---------------------------------------------------------------------
    // 5.9 Info Pages: About, FAQs, Contact, Recent Activity
    // ---------------------------------------------------------------------
    private static void showRecentActivity() {
        System.out.println("\n--- RECENT ACTIVITY (STACK - LATEST FIRST) ---");
        if (recentActivity.isEmpty()) {
            System.out.println("No recorded activity yet.");
            return;
        }
        int number = 1;
        for (int i = recentActivity.size() - 1; i >= 0; i--) {
            System.out.println(number++ + ". " + recentActivity.get(i));
        }
    }

    private static void showAboutUs() {
        recentActivity.push("Viewed About Us");
        System.out.println("\n--- ABOUT US ---");
        System.out.println("We are a trusted supplier of quality construction materials and tools for every building project.");
        System.out.println("From steel bars and cement to grinders, tiles, and other essential supplies, we have everything");
        System.out.println("you need in one place. Our goal is to provide reliable products at affordable prices. We are");
        System.out.println("committed to helping homeowners, builders, and contractors bring their projects to life.");
        System.out.println("Building better homes starts with the right materials.");
        System.out.println("[GO BACK?] -> Press Enter to return.");
        scanner.nextLine();
    }

    private static void showFaqs() {
        recentActivity.push("Viewed FAQs");
        System.out.println("\n--- FREQUENTLY ASKED QUESTIONS ---");
        System.out.println("1. What types of construction materials and tools are available on your website?");
        System.out.println("   We offer a variety of construction materials, including steel bars, cement, tiles, grinders, tools, and other building supplies.");
        System.out.println("2. How can I place an order for the construction materials I need?");
        System.out.println("   You can contact us through our website, phone number, or email to inquire and place your order.");
        System.out.println("3. Do you provide delivery services for purchased construction materials?");
        System.out.println("   Please contact us to check delivery availability and arrangements for your location.");
        System.out.println("4. How can I know if a specific product is currently available in your store?");
        System.out.println("   You can reach out to our team to confirm if your desired products are currently available.");
        System.out.println("5. Are your construction materials and tools offered at affordable and reasonable prices?");
        System.out.println("   Yes! We aim to provide quality construction materials at competitive and reasonable prices.");
        System.out.println("6. What are the different ways I can contact your store for inquiries and assistance?");
        System.out.println("   You can reach us through our provided contact number, email address, or by visiting our store.");
        System.out.println("[GO BACK?] -> Press Enter to return.");
        scanner.nextLine();
    }

    private static void showContactUs() {
        recentActivity.push("Viewed Contact Us");
        System.out.println("\n--- CONTACT US ---");
        System.out.println("Have questions or need assistance? Contact us today, and we'll be happy to help you find the right materials and tools for your construction needs.");
        System.out.println("- VISIT US: Pleasant Village, San Jose Del Monte");
        System.out.println("- CALL US: +63 9466776312");
        System.out.println("- EMAIL: buildamansion@gmail.com");
    }

    // ---------------------------------------------------------------------
    // 5.10 Helpers: Header, Footer, Input Parsing
    // ---------------------------------------------------------------------
    private static boolean isAdminLoggedIn() {
        return activeUser != null && activeUser.getRole().equals("ADMIN");
    }

    private static void printHeader() {
        System.out.println("\n==========================================================================");
        System.out.println("  BUILD A MANSION  |  BUILDCREDIT & BPI  |  CART ITEMS: " + getTotalCartQuantity());
        if (activeUser != null) {
            activeUser.displayDashboardBanner();
        } else {
            System.out.println("  Status: Guest Session (Default Customer pricing applies)");
        }
        System.out.println("==========================================================================");
    }

    private static void printFooter() {
        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("Build a Mansion | Google Play & App Store | ABOUT US: Home");
        System.out.println("CUSTOMER CARE: FAQs, Contact Us | FOLLOW US: Facebook, TikTok, Instagram");
        System.out.println("Copyright © 2026 Build a Mansion | Design by Build a Mansion, Inc.");
        System.out.println("--------------------------------------------------------------------------");
    }

    // Turns text into a whole number or throws a friendly error
    private static int parseNumber(String text) throws StoreInputException {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new StoreInputException("\"" + text.trim() + "\" is not a valid number.");
        }
    }

    // Turns a 1-based menu number into a 0-based list index, checking the range
    private static int parseIndex(String text, int size) throws StoreInputException {
        int number = parseNumber(text);
        if (number < 1 || number > size) {
            throw new StoreInputException("Please enter a number between 1 and " + size + ".");
        }
        return number - 1;
    }
}