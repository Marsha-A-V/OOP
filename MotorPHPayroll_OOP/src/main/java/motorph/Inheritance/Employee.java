/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Inheritance;

/**
 *
 * @author Group 26
 */
import motorph.abstraction.Person;

public class Employee extends Person {

    private double hourlyRate;
    private double basicSalary;
    private double allowance;

    public Employee(String id, String name) {
        super(id, name);
    }

    // ===== Getters & Setters =====
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0) throw new IllegalArgumentException("Hourly rate cannot be negative.");
        this.hourlyRate = hourlyRate;
    }

    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) {
        if (basicSalary < 0) throw new IllegalArgumentException("Basic salary cannot be negative.");
        this.basicSalary = basicSalary;
    }

    public double getAllowance() { return allowance; }
    public void setAllowance(double allowance) {
        if (allowance < 0) throw new IllegalArgumentException("Allowance cannot be negative.");
        this.allowance = allowance;
    }
}
