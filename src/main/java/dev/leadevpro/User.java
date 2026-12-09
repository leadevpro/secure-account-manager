package dev.leadevpro;

public class User {

    private final String username;
    private final Role role;

    private final String passwordHash;
    private final String salt;

    private int failedLoginAttempts;
    private boolean locked;

    public User(
            String username,
            String passwordHash,
            String salt,
            Role role
    ) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.salt = salt;
        this.role = role;

        this.failedLoginAttempts = 0;
        this.locked = false;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getSalt() {
        return salt;
    }

    public Role getRole() {
        return role;
    }

    public int getFailedLoginAttempts() {
        return failedLoginAttempts;
    }

    public boolean isLocked() {
        return locked;
    }

    public void registerFailedLogin() {
        failedLoginAttempts++;

        if (failedLoginAttempts >= 3) {
            locked = true;
        }
    }

    public void resetFailedLogins() {
        failedLoginAttempts = 0;
    }

    public void unlock() {
        locked = false;
        failedLoginAttempts = 0;
    }
}
