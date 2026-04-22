public class InputValidator {

    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public static boolean isPositiveNumber(double num) {
        return num > 0;
    }
}