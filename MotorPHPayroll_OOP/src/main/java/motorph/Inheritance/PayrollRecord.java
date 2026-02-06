/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Inheritance;

/**
 *
 * @author HP
 */
import motorph.abstraction.Record;

public class PayrollRecord extends Record {

    private final double grossPay;
    private final double deductions;
    private final double netPay;

    public PayrollRecord(String employeeId, double grossPay, double deductions) {
        super(employeeId);
        this.grossPay = grossPay;
        this.deductions = deductions;
        this.netPay = grossPay - deductions;
    }

    public double getGrossPay() { return grossPay; }
    public double getDeductions() { return deductions; }
    public double getNetPay() { return netPay; }

    @Override
    public String toCSV() {
        return getEmployeeId() + "," + grossPay + "," + deductions + "," + netPay;
    }
}
