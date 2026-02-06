/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Polymorphism;

/**
 *
* @author Group 26
 * PayrollProcessor uses polymorphism to compute payroll.
 * Can accept any DeductionRule implementation at runtime.
 */

import motorph.abstraction.Employee;
import motorph.abstraction.PayCalculator;
import motorph.abstraction.DeductionRule;
import motorph.abstraction.PayrollRecord;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PayrollProcessor implements PayCalculator {

    private final List<DeductionRule> deductionRules;

    /**
     * Constructor initializes deduction rules list.
     */
    public PayrollProcessor() {
        deductionRules = new ArrayList<>();
    }

    /**
     * Add a deduction rule (SSS, PhilHealth, PAG-IBIG, Tax).
     *
     * @param rule DeductionRule implementation
     */
    public void addDeductionRule(DeductionRule rule) {
        deductionRules.add(rule);
    }

    /**
     * Calculate payroll for a single employee within a date range.
     * Applies all deduction rules polymorphically.
     *
     * @param employee Employee object
     * @param start    Payroll start date (currently placeholder)
     * @param end      Payroll end date (currently placeholder)
     * @return PayrollRecord containing gross pay, total deductions, net pay
     */
    public PayrollRecord calculatePayroll(Employee employee, LocalDate start, LocalDate end) {
        double gross = calculateGrossPay(employee, 160); // assume 160 hours/month
        double totalDeductions = 0.0;

        // Polymorphic deduction computation
        for (DeductionRule rule : deductionRules) {
            totalDeductions += rule.computeDeduction(employee);
        }

        return new PayrollRecord(employee.getEmployeeId(), gross, totalDeductions);
    }

    @Override
    public double calculateGrossPay(Employee employee, double hoursWorked) {
        // Example gross pay computation
        return employee.getBasicSalary() + (employee.getHourlyRate() * hoursWorked) + employee.getAllowance();
    }

    @Override
    public double calculateOT(double rate, double otHours) {
        return rate * otHours;
    }

    @Override
    public double calculateLate(double minutesLate) {
        return minutesLate * 0.5; // simple deduction per minute late
    }
}
