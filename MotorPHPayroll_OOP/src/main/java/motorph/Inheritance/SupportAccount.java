/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Inheritance;

/**
 *
 * @author HP
 */
import motorph.abstraction.UserAccount;

public class SupportAccount extends UserAccount {

    public SupportAccount(String username, String password) {
        super(username, password);
    }

    /**
     * Access the support chat interface.
     */
    public void accessChat() {
        System.out.println("Accessing support chat");
    }

    /**
     * Manage support tickets.
     */
    public void manageTickets() {
        System.out.println("Managing support tickets");
    }
}
