package RegexProcessor;

public class RegexProcessor {

    public static boolean matchesPhoneNumber(String phoneNumber) {
        String pattern = "070[0-9]{8}$";
        return phoneNumber.matches(pattern);
    }

    public static boolean matchesEmail(String email) {
        String pattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+\\.[A-Za-z0-9-]+$";

        return email.matches(pattern);
    }

}
