package studentcourseregistrationsystem;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class PasswordUtils {
    public static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            // Standardizing on SHA-256 for a basic improvement. Using static salt due to lack of extra db columns.
            String salted = password + "SCRS_SECRET_SALT_2026";
            byte[] hash = digest.digest(salted.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not found!", e);
        }
    }
}
