public class Product {
    private String name;
    private double price;
    private int quantity;
    private double originalPrice;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.originalPrice = price;
        this.quantity = quantity;
    }

    public void applyDiscount(double percent) throws nvalidDiscountException {
        if (percent < 0 || percent > 50) {
            throw new nvalidDiscountException();
        }
        price = price * (1 - percent / 100);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }
}