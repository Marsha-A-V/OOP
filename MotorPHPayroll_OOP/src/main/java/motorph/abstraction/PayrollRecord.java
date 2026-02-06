/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 *
* @author Group 26
 */
public class PayrollRecord extends Record {

    private final double grossPay;
    private final double deductions;
    private final double netPay;

    /**
     * Constructor.
     * 
     * @param employeeId employee ID
     * @param grossPay gross pay
     * @param deductions total deductions
     */
    public PayrollRecord(String employeeId, double grossPay, double deductions) {
        super(employeeId);
        this.grossPay = grossPay;
        this.deductions = deductions;
        this.netPay = grossPay - deductions;
    }

    // ===== GETTERS =====
    public double getGrossPay() { return grossPay; }
    public double getDeductions() { return deductions; }
    public double getNetPay() { return netPay; }

    /**
     * Converts payroll record to CSV string.
     * 
     * @return CSV representation
     */
    @Override
    public String toCSV() {
        return getEmployeeId() + "," + grossPay + "," + deductions + "," + netPay;
    }
}
