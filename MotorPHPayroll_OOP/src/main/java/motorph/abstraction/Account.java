/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 *
 * @author Group 26
 */
public abstract class Account {

    /** Username for login */
    private final String username;

    /** Password for authentication */
    private final String password;

    /** Account lock status */
    public boolean locked;

    /** Counter for failed login attempts */
    private int failedAttempts;

    /**
     * Constructs an account with username and password.
     * @param username account username
     * @param password account password
     */
    public Account(String username, String password) {
        this.username = username;
        this.password = password;
        this.locked = false;
        this.failedAttempts = 0;
    }

    /**
     * Authenticates input password against stored password.
     * Automatically increments failed attempts and locks account if >=3.
     * @param inputPassword password attempt
     * @return true if authentication successful, false otherwise
     */
    public boolean authenticate(String inputPassword) {
        if (locked) {
            throw new IllegalStateException("Account is locked.");
        }
        if (password.equals(inputPassword)) {
            resetFailedAttempts();
            return true;
        } else {
            incrementFailedAttempts();
            return false;
        }
    }

    /** Increments failed attempts and locks account if >=3 */
    protected void incrementFailedAttempts() {
        failedAttempts++;
        if (failedAttempts >= 3) {
            lockAccount();
        }
    }

    /** Resets failed attempts counter */
    protected void resetFailedAttempts() {
        failedAttempts = 0;
    }

    /** Locks the account */
    public void lockAccount() {
        locked = true;
    }

    /** Unlocks the account and resets failed attempts */
    public void unlockAccount() {
        locked = false;
        resetFailedAttempts();
    }

    // ===== GETTERS =====
    public String getUsername() { return username; }
    public boolean isLocked() { return locked; }
    public int getFailedAttempts() { return failedAttempts; }
}
