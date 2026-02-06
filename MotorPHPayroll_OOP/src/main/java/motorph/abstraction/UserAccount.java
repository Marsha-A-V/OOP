/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
* Week 3 Abstraction UserAccount
 * Inherits from Account but preserves encapsulation from Week 2
 *@author Group 26
 */
public class UserAccount extends Account {

    /**
     * Constructor.
     * 
     * @param username username
     * @param password password
     */
    public UserAccount(String username, String password) {
        super(username, password);
    }

    // Additional role-specific logic can be added later
}
