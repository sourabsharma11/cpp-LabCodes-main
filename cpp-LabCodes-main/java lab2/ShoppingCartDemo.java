import java.util.LinkedHashMap;
import java.util.Map;

class CartProduct {
    private int productId;
    private String name;
    private double price;

    public CartProduct(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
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
}

class CartItem {
    private CartProduct product;
    private int quantity;

    public CartItem(CartProduct product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public CartProduct getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getItemTotal() {
        return product.getPrice() * quantity;
    }
}

class ShoppingCart {
    private Map<Integer, CartItem> items = new LinkedHashMap<>();

    public void addProduct(CartProduct product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }
        if (items.containsKey(product.getProductId())) {
            CartItem existing = items.get(product.getProductId());
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            items.put(product.getProductId(), new CartItem(product, quantity));
        }
    }

    public void updateQuantity(int productId, int newQuantity) {
        if (newQuantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }
        CartItem item = items.get(productId);
        if (item != null) {
            item.setQuantity(newQuantity);
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    public void removeProduct(int productId) {
        items.remove(productId);
    }

    public double calculateSubtotal() {
        double subtotal = 0.0;
        for (CartItem item : items.values()) {
            subtotal += item.getItemTotal();
        }
        return subtotal;
    }

    public void displayCart() {
        System.out.printf("%-15s %-10s %-10s%n", "Product", "Quantity", "Amount");
        for (CartItem item : items.values()) {
            System.out.printf("%-15s %-10d %.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getItemTotal());
        }
        System.out.println("----------------------------------");

        double subtotal = calculateSubtotal();
        double discountRate = 0.0;
        if (subtotal >= 5000) {
            discountRate = 0.10;
        } else if (subtotal >= 1000) {
            discountRate = 0.05;
        }

        double discountAmount = subtotal * discountRate;
        double finalAmount = subtotal - discountAmount;

        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Discount (%d%%): %.2f%n", (int) (discountRate * 100), discountAmount);
        System.out.printf("Final Amount: %.2f%n", finalAmount);
    }
}

public class ShoppingCartDemo {
    public static void main(String[] args) {
        CartProduct keyboard = new CartProduct(1, "Keyboard", 800.0);
        CartProduct mouse = new CartProduct(2, "Mouse", 700.0);

        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(keyboard, 1);
        cart.addProduct(keyboard, 1);
        cart.addProduct(mouse, 1);

        cart.displayCart();
    }
}

