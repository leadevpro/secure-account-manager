package dev.leadevpro;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordHasherTest {

    @Test
    void samePasswordAndSaltShouldProduceSameHash() {

        String password = "Password123!";
        String salt = PasswordHasher.generateSalt();

        String hash1 = PasswordHasher.hash(
                password,
                salt
        );

        String hash2 = PasswordHasher.hash(
                password,
                salt
        );

        assertEquals(hash1, hash2);
    }

    @Test
    void differentSaltsShouldProduceDifferentHashes() {

        String password = "Password123!";

        String salt1 = PasswordHasher.generateSalt();
        String salt2 = PasswordHasher.generateSalt();

        String hash1 = PasswordHasher.hash(
                password,
                salt1
        );

        String hash2 = PasswordHasher.hash(
                password,
                salt2
        );

        assertNotEquals(hash1, hash2);
    }

    @Test
    void verifyShouldAcceptCorrectPassword() {

        String password = "Password123!";
        String salt = PasswordHasher.generateSalt();

        String hash = PasswordHasher.hash(
                password,
                salt
        );

        boolean result = PasswordHasher.verify(
                password,
                salt,
                hash
        );

        assertTrue(result);
    }

    @Test
    void verifyShouldRejectWrongPassword() {

        String password = "Password123!";
        String wrongPassword = "WrongPassword!";
        String salt = PasswordHasher.generateSalt();

        String hash = PasswordHasher.hash(
                password,
                salt
        );

        boolean result = PasswordHasher.verify(
                wrongPassword,
                salt,
                hash
        );

        assertFalse(result);
    }
}
