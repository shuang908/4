import java.util.Scanner;
import java.util.regex.Pattern;

public class EX {

    public static String normalizePhone(String input) {
        String cleaned = input.replaceAll("[^0-9+]", "");


        String regex = "^(\\+7|8|7)(\\d{10})$";
        if (!Pattern.matches(regex, cleaned)) {
            throw new IllegalArgumentException("Invalid phone number format");
        }

        String digits = cleaned.replaceAll("\\D", "");
        String tenDigits = digits.substring(digits.length() - 10);

        return String.format("+7 %s %s-%s-%s",
                tenDigits.substring(0, 3),
                tenDigits.substring(3, 6),
                tenDigits.substring(6, 8),
                tenDigits.substring(8, 10));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter phone number: ");
        String input = scanner.nextLine();

        try {
            String result = normalizePhone(input);
            System.out.println(result);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        scanner.close();
    }
}