/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Inheritance;

/**
 *
 * @author HP
 */

import motorph.abstraction.Account;

public class UserAccount extends Account {

    private String role;

    public UserAccount(String username, String password, String role) {
        super(username, password);
        this.role = role;
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
