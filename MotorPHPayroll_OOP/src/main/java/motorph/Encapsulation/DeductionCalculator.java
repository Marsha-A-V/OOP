/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.model;

/**
 *
 * @author HP
 */
public class DeductionCalculator {
     
     // Private deduction rates (Encapsulation)
    private final double taxRate = 0.10;
    private final double sssRate = 0.05;
    private final double philHealthRate = 0.03;
    private final double pagIbigRate = 0.02;

    // Single safe public method
    public double calculateTotalDeductions(double grossPay) {

        if (grossPay <= 0) {
            throw new IllegalArgumentException("Gross pay must be greater than zero.");
        }

        double tax = grossPay * taxRate;
        double sss = grossPay * sssRate;
        double philHealth = grossPay * philHealthRate;
        double pagIbig = grossPay * pagIbigRate;

        return tax + sss + philHealth + pagIbig;
    }
}

