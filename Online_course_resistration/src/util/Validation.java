package util;

public class Validation {

    public static boolean isNotEmpty(String val) {
        return val != null && !val.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }

    public static boolean isValidPassword(String pass) {
        return pass != null && pass.length() >= 6;
    }
}