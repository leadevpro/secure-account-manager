package dev.leadevpro;

public class App {

    public static void main(String[] args) {

        AccountManager manager = new AccountManager();

        // 1. Création d'un utilisateur normal
        boolean userRegistered = manager.registerUser(
                "alice",
                "SecurePassword123!",
                Role.USER
        );

        System.out.println(
                "User registered: "
                        + userRegistered
        );

        // 2. Création d'un administrateur
        boolean adminRegistered = manager.registerUser(
                "admin",
                "AdminPassword123!",
                Role.ADMIN
        );

        System.out.println(
                "Admin registered: "
                        + adminRegistered
        );

        // 3. Test d'une connexion correcte
        boolean correctLogin = manager.login(
                "alice",
                "SecurePassword123!"
        );

        System.out.println(
                "Correct login: "
                        + correctLogin
        );

        // 4. Trois mauvais mots de passe
        manager.login("alice", "wrong1");
        manager.login("alice", "wrong2");
        manager.login("alice", "wrong3");

        User alice = manager.getUser("alice");

        System.out.println(
                "Failed attempts: "
                        + alice.getFailedLoginAttempts()
        );

        System.out.println(
                "Account locked: "
                        + alice.isLocked()
        );

        // 5. On essaye le bon mot de passe,
        // mais le compte est déjà verrouillé
        boolean loginAfterLock = manager.login(
                "alice",
                "SecurePassword123!"
        );

        System.out.println(
                "Login after lock: "
                        + loginAfterLock
        );

        // 6. L'ADMIN déverrouille le compte d'Alice
        boolean unlocked = manager.unlockUser(
                "admin",
                "alice"
        );

        System.out.println(
                "Account unlocked by admin: "
                        + unlocked
        );

        // 7. Alice essaye à nouveau de se connecter
        boolean loginAfterUnlock = manager.login(
                "alice",
                "SecurePassword123!"
        );

        System.out.println(
                "Login after unlock: "
                        + loginAfterUnlock
        );

        // 8. Affichage du journal des événements
        System.out.println();
        System.out.println("=== Security Events ===");

        for (SecurityEvent event : manager.getSecurityEvents()) {
            System.out.println(event);
        }
    }
}
