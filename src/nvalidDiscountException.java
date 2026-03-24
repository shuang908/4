public class nvalidDiscountException extends Exception {
    public nvalidDiscountException() {
        super("Discount must be between 0 and 50 percent");
    }
}