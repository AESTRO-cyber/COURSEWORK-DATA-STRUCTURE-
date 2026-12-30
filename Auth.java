import java.security.*;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Password hashing and login sessions. */
final class Auth {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final Map<String, Integer> SESSIONS = new HashMap<>();

    static String token() {
        byte[] b = new byte[18];
        RANDOM.nextBytes(b);
        return Base64.getUrlEncoder().encodeToString(b);
    }

    static String hash(String password, String salt) throws GeneralSecurityException {
        var spec = new PBEKeySpec(password.toCharArray(), salt.getBytes(), 120_000, 256);
        var key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec);
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }

    static boolean matches(Models.User u, String password) throws GeneralSecurityException {
        return u != null && MessageDigest.isEqual(u.hash().getBytes(), hash(password, u.salt()).getBytes());
    }

    static String start(int userId) {
        String t = token();
        SESSIONS.put(t, userId);
        return t;
    }

    static Integer userId(String token) { return SESSIONS.get(token); }

    static void end(String token) { SESSIONS.remove(token); }
}
