package dev.leadevpro;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void shouldRegisterUser() {
        AccountManager manager = new AccountManager();

        boolean result = manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        assertTrue(result);
    }

    @Test
    void shouldRejectDuplicateUser() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        boolean result = manager.registerUser(
                "alice",
                "AnotherPassword!",
                Role.USER
        );

        assertFalse(result);
    }

    @Test
    void shouldLoginWithCorrectPassword() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        boolean result = manager.login(
                "alice",
                "Password123!"
        );

        assertTrue(result);
    }

    @Test
    void shouldRejectWrongPassword() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        boolean result = manager.login(
                "alice",
                "wrong-password"
        );

        assertFalse(result);
    }

    @Test
    void shouldLockAccountAfterThreeFailedAttempts() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        manager.login("alice", "wrong1");
        manager.login("alice", "wrong2");
        manager.login("alice", "wrong3");

        User user = manager.getUser("alice");

        assertTrue(user.isLocked());
        assertEquals(
                3,
                user.getFailedLoginAttempts()
        );
    }

    @Test
    void shouldBlockLoginAfterAccountIsLocked() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        manager.login("alice", "wrong1");
        manager.login("alice", "wrong2");
        manager.login("alice", "wrong3");

        boolean result = manager.login(
                "alice",
                "Password123!"
        );

        assertFalse(result);
    }

    @Test
    void shouldCreateSecurityEvents() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        manager.login(
                "alice",
                "Password123!"
        );

        assertEquals(
                2,
                manager.getSecurityEvents().size()
        );
    }

    @Test
    void adminShouldUnlockLockedAccount() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "admin",
                "AdminPassword123!",
                Role.ADMIN
        );

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        manager.login("alice", "wrong1");
        manager.login("alice", "wrong2");
        manager.login("alice", "wrong3");

        boolean result = manager.unlockUser(
                "admin",
                "alice"
        );

        assertTrue(result);
        assertFalse(
                manager.getUser("alice").isLocked()
        );
    }

    @Test
    void normalUserShouldNotUnlockAccount() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "bob",
                "Password123!",
                Role.USER
        );

        manager.registerUser(
                "alice",
                "Password456!",
                Role.USER
        );

        manager.login("alice", "wrong1");
        manager.login("alice", "wrong2");
        manager.login("alice", "wrong3");

        boolean result = manager.unlockUser(
                "bob",
                "alice"
        );

        assertFalse(result);
        assertTrue(
                manager.getUser("alice").isLocked()
        );
    }

    @Test
    void userShouldLoginAfterAdminUnlocksAccount() {
        AccountManager manager = new AccountManager();

        manager.registerUser(
                "admin",
                "AdminPassword123!",
                Role.ADMIN
        );

        manager.registerUser(
                "alice",
                "Password123!",
                Role.USER
        );

        manager.login("alice", "wrong1");
        manager.login("alice", "wrong2");
        manager.login("alice", "wrong3");

        manager.unlockUser(
                "admin",
                "alice"
        );

        boolean result = manager.login(
                "alice",
                "Password123!"
        );

        assertTrue(result);
    }
}
