package dev.leadevpro;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordHasher {

    private static final int ITERATIONS = 600_000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private PasswordHasher() {
    }

    public static String generateSalt() {
        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(salt);

        return Base64.getEncoder()
                .encodeToString(salt);
    }

    public static String hash(
            String password,
            String salt
    ) {

        try {
            byte[] saltBytes =
                    Base64.getDecoder()
                            .decode(salt);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    saltBytes,
                    ITERATIONS,
                    KEY_LENGTH
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            byte[] hash =
                    factory.generateSecret(spec)
                            .getEncoded();

            spec.clearPassword();

            return Base64.getEncoder()
                    .encodeToString(hash);

        } catch (
                NoSuchAlgorithmException
                | InvalidKeySpecException e
        ) {
            throw new IllegalStateException(
                    "Unable to hash password",
                    e
            );
        }
    }

    public static boolean verify(
            String password,
            String salt,
            String expectedHash
    ) {

        String calculatedHash =
                hash(password, salt);

        byte[] calculatedBytes =
                Base64.getDecoder()
                        .decode(calculatedHash);

        byte[] expectedBytes =
                Base64.getDecoder()
                        .decode(expectedHash);

        return MessageDigest.isEqual(
                calculatedBytes,
                expectedBytes
        );
    }
}
