package dev.leadevpro;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountManager {

    private final Map<String, User> users = new HashMap<>();

    private final List<SecurityEvent> securityEvents =
            new ArrayList<>();

    public boolean registerUser(
            String username,
            String password,
            Role role
    ) {

        if (users.containsKey(username)) {
            return false;
        }

        String salt =
                PasswordHasher.generateSalt();

        String passwordHash =
                PasswordHasher.hash(
                        password,
                        salt
                );

        User user = new User(
                username,
                passwordHash,
                salt,
                role
        );

        users.put(username, user);

        securityEvents.add(
                new SecurityEvent(
                        username,
                        "USER_CREATED"
                )
        );

        return true;
    }

    public boolean login(
            String username,
            String password
    ) {

        User user = users.get(username);

        if (user == null) {
            return false;
        }

        if (user.isLocked()) {

            securityEvents.add(
                    new SecurityEvent(
                            username,
                            "LOGIN_BLOCKED"
                    )
            );

            return false;
        }

        boolean passwordMatches =
                PasswordHasher.verify(
                        password,
                        user.getSalt(),
                        user.getPasswordHash()
                );

        if (passwordMatches) {

            user.resetFailedLogins();

            securityEvents.add(
                    new SecurityEvent(
                            username,
                            "LOGIN_SUCCESS"
                    )
            );

            return true;
        }

        user.registerFailedLogin();

        securityEvents.add(
                new SecurityEvent(
                        username,
                        "LOGIN_FAILED"
                )
        );

        if (user.isLocked()) {

            securityEvents.add(
                    new SecurityEvent(
                            username,
                            "ACCOUNT_LOCKED"
                    )
            );
        }

        return false;
    }

    public boolean unlockUser(
            String adminUsername,
            String targetUsername
    ) {

        User admin =
                users.get(adminUsername);

        User target =
                users.get(targetUsername);

        if (admin == null || target == null) {
            return false;
        }

        if (admin.getRole() != Role.ADMIN) {
            return false;
        }

        if (!target.isLocked()) {
            return false;
        }

        target.unlock();

        securityEvents.add(
                new SecurityEvent(
                        targetUsername,
                        "ACCOUNT_UNLOCKED_BY_ADMIN"
                )
        );

        return true;
    }

    public User getUser(String username) {
        return users.get(username);
    }

    public List<SecurityEvent> getSecurityEvents() {
        return securityEvents;
    }
}
