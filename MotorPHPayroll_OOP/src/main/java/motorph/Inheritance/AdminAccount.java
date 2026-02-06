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

public class AdminAccount extends UserAccount {

    public AdminAccount(String username, String password) {
        super(username, password);
    }

    public void viewAllPayslips() {
        System.out.println("Viewing all payslips");
    }

    public void printAllReports() {
        System.out.println("Printing all reports");
    }
}