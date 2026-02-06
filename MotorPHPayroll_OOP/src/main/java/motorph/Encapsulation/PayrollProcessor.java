/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Encapsulation;

/**
 *
 * @author HP
 */
public class PayrollProcessor {

    public void generatePayroll(
            Employee employee,
            double basePay,
            double deductions
    ) {

        if (employee.isFinalized()) {
            throw new IllegalStateException(
                "Payroll already generated for this period."
            );
        }

        if (basePay < 0) {
            throw new IllegalArgumentException("Base pay must be valid.");
        }

        employee.setGrossPay(basePay);
        employee.setTotalDeductions(deductions);
        employee.finalizePayroll();
    }
}
