package util;

public class Validator {
    public static boolean isNonBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        if (!isNonBlank(email)) {
            return false;
        }
        return email.trim().matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static boolean isValidPrice(double price) {
        return !Double.isNaN(price)
                && !Double.isInfinite(price)
                && price >= 0;
    }

    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0;
    }
}
