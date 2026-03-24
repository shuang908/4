import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        int errorCount = 0;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (Scanner sc = new Scanner(new File("products.txt"));
             PrintWriter logWriter = new PrintWriter(new FileWriter("errors.log", true))) {

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(";");
                String name = parts[0];
                double price = Double.parseDouble(parts[1]);
                int qty = Integer.parseInt(parts[2]);
                Product p = new Product(name, price, qty);

                try {
                    p.applyDiscount(30);
                } catch (nvalidDiscountException e) {
                    errorCount++;
                    String time = LocalDateTime.now().format(dtf);
                    logWriter.println(time + " | " + name + " | " + e.getMessage());
                }
                products.add(p);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Products after discount:");
        for (Product p : products) {
            System.out.printf("%s: $%.2f -> $%.2f%n",
                    p.getName(), p.getOriginalPrice(), p.getPrice());
        }

        System.out.printf("%nProcessed: %d products, Errors: %d%n",
                products.size(), errorCount);
    }
}