/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 *
 * @author Group 26
 */
public class PayrollProcessor implements PayCalculator {

    private final DeductionRule deductionRule;

    /**
     * Constructor with DeductionRule.
     * @param deductionRule deduction strategy
     */
    public PayrollProcessor(DeductionRule deductionRule) {
        this.deductionRule = deductionRule;
    }

    @Override
    public double calculateGrossPay(Employee employee, double hoursWorked) {
        return employee.getHourlyRate() * hoursWorked + employee.getAllowance();
    }

    @Override
    public double calculateOT(double rate, double otHours) {
        if (rate <= 0 || otHours < 0) throw new IllegalArgumentException("Invalid OT parameters");
        return rate * otHours * 1.25;
    }

    @Override
    public double calculateLate(double minutesLate) {
        if (minutesLate < 0) throw new IllegalArgumentException("Minutes late cannot be negative");
        return minutesLate * 0.5; // example: 0.5 per minute
    }

    /**
     * Calculates net payroll for employee.
     * 
     * @param employee employee object
     * @param hoursWorked hours worked
     * @return payroll record
     */
    public PayrollRecord calculatePayroll(Employee employee, double hoursWorked) {
        double gross = calculateGrossPay(employee, hoursWorked);
        double deductions = deductionRule.computeDeduction(employee);
        return new PayrollRecord(employee.getId(), gross, deductions);
    }
}
