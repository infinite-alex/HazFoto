package com.example.hazfoto.security;

import java.security.MessageDigest;
import android.util.Base64;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
public class PasswordHasher {

    private static final int iteratii = 120000;
    private static final int lungime = 256;

    public static byte[] newSalt(){
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return salt;
    }
    public static String hash(String parola, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(parola.toCharArray(), salt, iteratii, lungime);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            byte[] rezultat = factory.generateSecret(spec).getEncoded();
            return toText(rezultat);
        } catch (Exception e) {
            throw new RuntimeException("We couldn't make the hash", e);
        }
    }

    public static String toText(byte[] bytes) {
        return Base64.encodeToString(bytes, Base64.NO_WRAP);
    }
    public static boolean matches(String parola, String saltText, String hashSalvat) {
        byte[] salt = Base64.decode(saltText, Base64.NO_WRAP);
        String hashNou = hash(parola, salt);
        return MessageDigest.isEqual(hashNou.getBytes(), hashSalvat.getBytes());
    }
}
