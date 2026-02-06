/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Encapsulation;

/**
 *
 * @author HP
 */
public class UserAccount {

    private final String username;
    private final String password;
    private int failedAttempts;
    private boolean locked;

    public UserAccount(String username, String password) {
        this.username = username;
        this.password = password;
        this.failedAttempts = 0;
        this.locked = false;
    }

    // ===== AUTHENTICATION =====
    public boolean authenticate(String inputPassword) {

        if (locked) {
            throw new IllegalStateException("Account is locked.");
        }

        if (password.equals(inputPassword)) {
            resetFailedAttempts();
            return true;
        }

        incrementFailedAttempts();
        return false;
    }

    // ===== SECURITY CONTROL METHODS =====
    public void incrementFailedAttempts() {
        failedAttempts++;
        if (failedAttempts >= 3) {
            lockAccount();
        }
    }

    public void resetFailedAttempts() {
        failedAttempts = 0;
    }

    public void lockAccount() {
        locked = true;
    }

    public void unlockAccount() {
        locked = false;
        resetFailedAttempts();
    }

    // ===== GETTERS=====
    public String getUsername() {
        return username;
    }

    public boolean isLocked() {
        return locked;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }
}
