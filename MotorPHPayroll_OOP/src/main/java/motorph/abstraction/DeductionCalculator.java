/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 * DeductionCalculator computes all mandatory employee deductions:
 * - SSS
 * - PhilHealth
 * - PAG-IBIG
 * - BIR (Income Tax)
 * 
 * Encapsulates all computation logic while exposing only a single
 * polymorphic method: computeDeduction(Employee employee)
 * 
 * @author Group 26
 */

import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Map;

public class DeductionCalculator implements DeductionRule {

    // Private constants for flat rates (caps handled in methods)
    private static final float PHILHEALTH_RATE = 0.03f;
    private static final float PAGIBIG_RATE_LOW = 0.01f;
    private static final float PAGIBIG_RATE_HIGH = 0.02f;

    @Override
    public double computeDeduction(Employee employee) {
        double grossIncome = employee.getBasicSalary() + employee.getAllowance();

        double sss = calculateSSS((float) employee.getBasicSalary());
        double philHealth = calculatePhilHealth((float) grossIncome);
        double pagIbig = calculatePagibig((float) grossIncome);
        double taxableIncome = (float) grossIncome - (sss + philHealth + pagIbig);
        double bir = calculateBIR((float) taxableIncome);

        return sss + philHealth + pagIbig + bir;
    }

    // ======================= SSS Computation =======================
    private float calculateSSS(float basicSalary) {
        NavigableMap<Float, Float> sssTable = new TreeMap<>();
        // Table mapping salary to monthly contribution
        sssTable.put(3250f, 135f);
        sssTable.put(3750f, 157.5f);
        sssTable.put(4250f, 180f);
        sssTable.put(4750f, 202.5f);
        sssTable.put(5250f, 225f);
        sssTable.put(5750f, 247.5f);
        sssTable.put(6250f, 270f);
        sssTable.put(6750f, 292.5f);
        sssTable.put(7250f, 315f);
        sssTable.put(7750f, 337.5f);
        sssTable.put(8250f, 360f);
        sssTable.put(8750f, 382.5f);
        sssTable.put(9250f, 405f);
        sssTable.put(9750f, 427.5f);
        sssTable.put(10250f, 450f);
        sssTable.put(10750f, 472.5f);
        sssTable.put(11250f, 495f);
        sssTable.put(11750f, 517.5f);
        sssTable.put(12250f, 540f);
        sssTable.put(12750f, 562.5f);
        sssTable.put(13250f, 585f);
        sssTable.put(13750f, 607.5f);
        sssTable.put(14250f, 630f);
        sssTable.put(14750f, 652.5f);
        sssTable.put(15250f, 675f);
        sssTable.put(15750f, 697.5f);
        sssTable.put(16250f, 720f);
        sssTable.put(16750f, 742.5f);
        sssTable.put(17250f, 765f);
        sssTable.put(17750f, 787.5f);
        sssTable.put(18250f, 810f);
        sssTable.put(18750f, 832.5f);
        sssTable.put(19250f, 855f);
        sssTable.put(19750f, 877.5f);
        sssTable.put(20250f, 900f);
        sssTable.put(24750f, 1125f); // Maximum cap tier

        Map.Entry<Float, Float> entry = sssTable.floorEntry(basicSalary);
        return (entry != null) ? entry.getValue() : sssTable.lastEntry().getValue();
    }

    // ======================= PhilHealth =======================
    private float calculatePhilHealth(float grossIncome) {
        return (grossIncome <= 10000) ? 300f : Math.min(1800f, PHILHEALTH_RATE * grossIncome);
    }

    // ======================= Pag-IBIG =======================
    private float calculatePagibig(float grossIncome) {
        if (grossIncome <= 1500) {
            return Math.min(100f, PAGIBIG_RATE_LOW * grossIncome);
        } else {
            return Math.min(100f, PAGIBIG_RATE_HIGH * grossIncome);
        }
    }

    // ======================= BIR (Income Tax) =======================
    private float calculateBIR(float taxableIncome) {
        if (taxableIncome <= 20832) {
            return 0f;
        } else if (taxableIncome <= 33332) {
            return 0.20f * (taxableIncome - 20833);
        } else if (taxableIncome <= 66666) {
            return 2500f + 0.25f * (taxableIncome - 33333);
        } else if (taxableIncome <= 166666) {
            return 10833f + 0.30f * (taxableIncome - 66667);
        } else if (taxableIncome <= 666666) {
            return 40833.33f + 0.32f * (taxableIncome - 166667);
        } else {
            return 200833.33f + 0.35f * (taxableIncome - 666667);
        }
    }
}
