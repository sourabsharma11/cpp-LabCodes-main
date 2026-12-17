import java.util.HashMap;

class Product {
    private int productId;
    private String name;
    private double price;
    private int availableQuantity;

    public Product(int productId, String name, double price, int availableQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    @Override
    public String toString() {
        return "ID: " + productId + " | Name: " + name + " | Price: " + price + " | Qty: " + availableQuantity;
    }
}

public class ProductCatalogueDemo {
    private HashMap<Integer, Product> catalogue = new HashMap<>();

    public void addProduct(Product product) {
        if (catalogue.containsKey(product.getProductId())) {
            System.out.println("Product ID " + product.getProductId() + " already exists.");
            return;
        }
        catalogue.put(product.getProductId(), product);
    }

    public Product searchProduct(int id) {
        return catalogue.get(id);
    }

    public void updatePrice(int id, double newPrice) {
        Product p = catalogue.get(id);
        if (p != null) {
            p.setPrice(newPrice);
        } else {
            System.out.println("Product not found.");
        }
    }

    public void removeProduct(int id) {
        if (catalogue.remove(id) == null) {
            System.out.println("Product not found.");
        }
    }

    public void displayAllProducts() {
        for (Product p : catalogue.values()) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        ProductCatalogueDemo store = new ProductCatalogueDemo();
        store.addProduct(new Product(1, "Laptop", 65000.0, 10));
        store.addProduct(new Product(2, "Mouse", 700.0, 50));
        store.addProduct(new Product(1, "Duplicate Laptop", 65000.0, 10));

        System.out.println("Searched: " + store.searchProduct(2));
        store.updatePrice(2, 750.0);
        store.removeProduct(1);
        store.displayAllProducts();
    }
}
