package banotique;

import java.util.*;
import javax.persistence.*;

public class DB {

    private static final String DB_PATH = "banotique.odb";

    // ---------- Create ----------

    public static void addCustomer(Customer c) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void addProduct(Product p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    // الأوردر بياخد id العميل و ids المنتجات (مش objects) عشان نشتغل على كائنات managed
    public static void addOrder(int customerId, List<Integer> productIds, String status) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Customer c = em.find(Customer.class, customerId);
            if (c == null) {
                System.out.println("ERROR: There's no customer with id: " + customerId);
                em.getTransaction().rollback();
                return;
            }

            CustomerOrder o = new CustomerOrder(c, new Date(), status);
            for (int pid : productIds) {
                Product p = em.find(Product.class, pid);
                if (p != null) {
                    o.getProducts().add(p);
                }
            }

            em.persist(o);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    // ---------- Retrieve ----------

    public static Customer getCustomerById(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        Customer c = em.find(Customer.class, id);
        em.close();
        emf.close();
        return c;
    }

    public static Product getProductById(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        Product p = em.find(Product.class, id);
        em.close();
        emf.close();
        return p;
    }

    public static List<Customer> getAllCustomers() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Customer> query = em.createQuery("SELECT c FROM Customer c", Customer.class);
        List<Customer> result = query.getResultList();
        em.close();
        emf.close();
        return result;
    }

    public static List<Product> getAllProducts() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Product> query = em.createQuery("SELECT p FROM Product p", Product.class);
        List<Product> result = query.getResultList();
        em.close();
        emf.close();
        return result;
    }

    public static List<CustomerOrder> getAllOrders() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<CustomerOrder> query = em.createQuery("SELECT o FROM CustomerOrder o", CustomerOrder.class);
        List<CustomerOrder> result = query.getResultList();
        em.close();
        emf.close();
        return result;
    }
    public static void printAllOrders() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<CustomerOrder> query = em.createQuery("SELECT o FROM CustomerOrder o", CustomerOrder.class);
        for (CustomerOrder o : query.getResultList()) {
            System.out.println("Order " + o.getId() + " | " + o.getCustomer().getName()
                    + " | " + o.getStatus() + " | " + o.getOrderDate());
            for (Product p : o.getProducts()) {
                System.out.println("    - " + p.getName() + " (" + p.getPrice() + ")");
            }
        }
        em.close();
        emf.close();
    }
    // ---------- Update ----------

    public static void updateCustomer(int id, String newName, String newEmail, String newPhone) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Customer c = em.find(Customer.class, id);
            if (c != null) {
                if (newName != null) c.setName(newName);
                if (newEmail != null) c.setEmail(newEmail);
                if (newPhone != null) c.setPhone(newPhone);
                em.getTransaction().commit();
            } else {
                System.out.println("ERROR: There's no customer with id: " + id);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void updateProduct(int id, String newName, Double newPrice, Integer newStock) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Product p = em.find(Product.class, id);
            if (p != null) {
                if (newName != null) p.setName(newName);
                if (newPrice != null) p.setPrice(newPrice);
                if (newStock != null) p.setStock(newStock);
                em.getTransaction().commit();
            } else {
                System.out.println("ERROR: There's no product with id: " + id);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void updateOrderStatus(int id, String newStatus) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            CustomerOrder o = em.find(CustomerOrder.class, id);
            if (o != null) {
                o.setStatus(newStatus);
                em.getTransaction().commit();
            } else {
                System.out.println("ERROR: There's no order with id: " + id);
                em.getTransaction().rollback();
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    // ---------- Delete ----------

    public static void deleteCustomer(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Customer c = em.find(Customer.class, id);
            if (c != null) {
                em.remove(c); // الأوردرات بتتحذف معاه بسبب cascade
                em.getTransaction().commit();
                System.out.println("SUCCESS: Customer with id: " + id + " deleted successfully.");
            } else {
                em.getTransaction().rollback();
                System.out.println("ERROR: There's no customer with id: " + id);
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void deleteOrder(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            CustomerOrder o = em.find(CustomerOrder.class, id);
            if (o != null) {
                if (o.getCustomer() != null && o.getCustomer().getOrders() != null) {
                    o.getCustomer().getOrders().remove(o);
                }
                em.remove(o);
                em.getTransaction().commit();
                System.out.println("SUCCESS: Order with id: " + id + " deleted successfully.");
            } else {
                em.getTransaction().rollback();
                System.out.println("ERROR: There's no order with id: " + id);
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void deleteProduct(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Product p = em.find(Product.class, id);
            if (p != null) {
                // نشيل المنتج من أي أوردر هو فيه الأول، عشان منسيبش مراجع لمنتج اتحذف
                TypedQuery<CustomerOrder> query = em.createQuery(
                        "SELECT o FROM CustomerOrder o WHERE :p MEMBER OF o.products", CustomerOrder.class);
                query.setParameter("p", p);
                for (CustomerOrder o : query.getResultList()) {
                    o.getProducts().remove(p);
                }
                em.remove(p);
                em.getTransaction().commit();
                System.out.println("SUCCESS: Product with id: " + id + " deleted successfully.");
            } else {
                em.getTransaction().rollback();
                System.out.println("ERROR: There's no product with id: " + id);
            }
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    // ---------- Queries ----------

    // 1) Query عادي (untyped): بنرجّع Object[] ولازم نتعامل معاه يدوي
    public static void printProductNamesAndPrices() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        Query query = em.createQuery("SELECT p.name, p.price FROM Product p");
        List results = query.getResultList();
        for (Object row : results) {
            Object[] cols = (Object[]) row;
            System.out.println(cols[0] + " -> " + cols[1]);
        }
        em.close();
        emf.close();
    }

    // 2) Named Query + named parameter (:maxPrice)
    public static List<Product> getProductsByMaxPrice(double maxPrice) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Product> query = em.createNamedQuery("Product.findByMaxPrice", Product.class);
        query.setParameter("maxPrice", maxPrice);
        List<Product> result = query.getResultList();
        em.close();
        emf.close();
        return result;
    }

    // 3) TypedQuery + ordinal parameter (?1)
    public static List<Customer> searchCustomersByName(String text) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Customer> query = em.createQuery(
                "SELECT c FROM Customer c WHERE c.name LIKE ?1", Customer.class);
        query.setParameter(1, "%" + text + "%");
        List<Customer> result = query.getResultList();
        em.close();
        emf.close();
        return result;
    }

    // 4) Aggregate queries
    public static void printProductStats() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();

        Long count = em.createQuery("SELECT COUNT(p) FROM Product p", Long.class).getSingleResult();
        Double avg = em.createQuery("SELECT AVG(p.price) FROM Product p", Double.class).getSingleResult();
        Double max = em.createQuery("SELECT MAX(p.price) FROM Product p", Double.class).getSingleResult();
        Double min = em.createQuery("SELECT MIN(p.price) FROM Product p", Double.class).getSingleResult();
        Long totalStock = em.createQuery("SELECT SUM(p.stock) FROM Product p", Long.class).getSingleResult();

        System.out.println("Number of products: " + count);
        System.out.println("Average price: " + avg);
        System.out.println("Max price: " + max);
        System.out.println("Min price: " + min);
        System.out.println("Total stock: " + totalStock);

        em.close();
        emf.close();
    }
}