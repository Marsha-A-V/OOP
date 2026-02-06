/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package motorph.abstraction;

/**
 *
 * @author Group 26
 */

public interface PayCalculator {

    /**
     * Calculates the gross pay for an employee.
     * @param employee the employee object
     * @param hoursWorked total hours worked
     * @return gross pay as double
     */
    double calculateGrossPay(Employee employee, double hoursWorked);

    /**
     * Calculates overtime pay.
     * @param rate hourly rate
     * @param otHours overtime hours worked
     * @return overtime pay
     */
    double calculateOT(double rate, double otHours);

    /**
     * Calculates late deductions.
     * @param minutesLate number of minutes late
     * @return deduction amount
     */
    double calculateLate(double minutesLate);
}
