package banotique;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // ===================== CREATE =====================
        System.out.println("===== CREATE =====");
        Customer sara = new Customer("Sara Ahmed", "sara@mail.com", "01012345678");
        Customer mona = new Customer("Mona Ali", "mona@mail.com", "01198765432");
        DB.addCustomer(sara);
        DB.addCustomer(mona);

        Product lipstick = new Product("Lipstick", 150.0, 20);
        Product perfume = new Product("Perfume", 450.0, 10);
        Product mascara = new Product("Mascara", 120.0, 30);
        Product bodyMist = new Product("Body Mist", 200.0, 15);
        DB.addProduct(lipstick);
        DB.addProduct(perfume);
        DB.addProduct(mascara);
        DB.addProduct(bodyMist);

        DB.addOrder(sara.getId(), Arrays.asList(lipstick.getId(), perfume.getId()), "Pending");
        DB.addOrder(mona.getId(), Arrays.asList(mascara.getId(), bodyMist.getId()), "Pending");
        System.out.println("Data added.");

        // ===================== RETRIEVE =====================
        System.out.println("\n===== RETRIEVE =====");
        System.out.println("--- All customers ---");
        for (Customer c : DB.getAllCustomers()) {
            System.out.println(c.getId() + " | " + c.getName() + " | " + c.getEmail());
        }
        System.out.println("--- All products ---");
        for (Product p : DB.getAllProducts()) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getPrice() + " | stock: " + p.getStock());
        }
        System.out.println("--- Customer by id ---");
        System.out.println(DB.getCustomerById(sara.getId()).getName());
        System.out.println("--- All orders ---");
        DB.printAllOrders();

        // ===================== UPDATE =====================
        System.out.println("\n===== UPDATE =====");
        DB.updateProduct(lipstick.getId(), null, 175.0, 25);
        DB.updateCustomer(mona.getId(), null, "mona.ali@mail.com", null);
        List<CustomerOrder> orders = DB.getAllOrders();
        DB.updateOrderStatus(orders.get(0).getId(), "Shipped");
        DB.printAllOrders();

        // ===================== DELETE =====================
        System.out.println("\n===== DELETE =====");
        DB.deleteProduct(bodyMist.getId());
        DB.deleteOrder(orders.get(1).getId());
        DB.deleteOrder(9999); // مش موجود، لازم يطلع ERROR
        System.out.println("--- Orders after delete ---");
        DB.printAllOrders();

        // ===================== QUERIES =====================
        System.out.println("\n===== QUERIES =====");
        System.out.println("--- Names and prices (untyped Query) ---");
        DB.printProductNamesAndPrices();

        System.out.println("--- Products with price <= 200 (Named Query) ---");
        for (Product p : DB.getProductsByMaxPrice(200)) {
            System.out.println(p.getName() + " | " + p.getPrice());
        }

        System.out.println("--- Customers matching 'Sara' (ordinal parameter) ---");
        for (Customer c : DB.searchCustomersByName("Sara")) {
            System.out.println(c.getName() + " | " + c.getEmail());
        }

        System.out.println("--- Product stats (aggregate) ---");
        DB.printProductStats();
    }
}