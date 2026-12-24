package com.example;

import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {
    public static String hash(String password) {
        // use a different salt for each password
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        Base64.Encoder b64 = Base64.getEncoder();
        return b64.encodeToString(salt) + ":" + b64.encodeToString(derive(password, salt));
    }

    public static boolean matches(String password, String stored) {
        // stored passwords contain the salt and the hash, separated by a colon
        String[] parts = stored.split(":");
        if (parts.length != 2) return false;
        Base64.Decoder b64 = Base64.getDecoder();
        // compare in a timing-safe way
        return MessageDigest.isEqual(b64.decode(parts[1]), derive(password, b64.decode(parts[0])));
    }

    private static byte[] derive(String password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 210_000, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA512")
                    .generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
