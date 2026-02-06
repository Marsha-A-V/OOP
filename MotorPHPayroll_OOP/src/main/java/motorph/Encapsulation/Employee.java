/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Encapsulation;

/**
 *
 * @author HP
 */
public class Employee {

    // Private payroll data (encapsulation)
    private final String employeeId;
    private final String payrollPeriod;
    private double grossPay;
    private double totalDeductions;
    private double netPay;
    private boolean finalized;

    /**
     * Constructor
     *
     * @param employeeId unique employee identifier
     * @param payrollPeriod payroll period (e.g., "Jan 2026")
     */
    public Employee(String employeeId, String payrollPeriod) {
        this.employeeId = employeeId;
        this.payrollPeriod = payrollPeriod;
        this.finalized = false;
        this.grossPay = 0.0;
        this.totalDeductions = 0.0;
        this.netPay = 0.0;
    }

    // ================== Getters (Read-only) ==================
    public String getEmployeeId() {
        return employeeId;
    }

    public String getPayrollPeriod() {
        return payrollPeriod;
    }

    public double getGrossPay() {
        return grossPay;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public double getNetPay() {
        return netPay;
    }

    public boolean isFinalized() {
        return finalized;
    }

    // ================== Setters with Validation ==================

    /**
     * Sets the gross pay for the employee.
     *
     * @param grossPay non-negative gross pay
     * @throws IllegalStateException if payroll is finalized
     * @throws IllegalArgumentException if grossPay is negative
     */
    public void setGrossPay(double grossPay) {
        ensureNotFinalized();
        if (grossPay < 0) {
            throw new IllegalArgumentException("Gross pay cannot be negative.");
        }
        this.grossPay = grossPay;
        recalculateNetPay();
    }

    /**
     * Sets total deductions for the employee.
     *
     * @param totalDeductions non-negative, cannot exceed gross pay
     * @throws IllegalStateException if payroll is finalized
     * @throws IllegalArgumentException if totalDeductions is invalid
     */
    public void setTotalDeductions(double totalDeductions) {
        ensureNotFinalized();
        if (totalDeductions < 0) {
            throw new IllegalArgumentException("Deductions cannot be negative.");
        }
        if (totalDeductions > grossPay) {
            throw new IllegalArgumentException("Deductions cannot exceed gross pay.");
        }
        this.totalDeductions = totalDeductions;
        recalculateNetPay();
    }

    // ================== Payroll Finalization ==================

    /**
     * Locks the employee payroll record. Once finalized, it cannot be modified.
     */
    public void finalizePayroll() {
        this.finalized = true;
    }

    // ================== Private Helpers ==================

    /**
     * Checks if the payroll record is finalized before allowing changes.
     *
     * @throws IllegalStateException if finalized
     */
    private void ensureNotFinalized() {
        if (finalized) {
            throw new IllegalStateException(
                "Payroll record is finalized and cannot be modified."
            );
        }
    }

    /**
     * Recalculates net pay automatically whenever gross pay or deductions change.
     */
    private void recalculateNetPay() {
        this.netPay = this.grossPay - this.totalDeductions;
    }
}
