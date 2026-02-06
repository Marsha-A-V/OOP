/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 *
 * @author Group 26
 * Abstract employee class using payroll abstraction.
 * Hides internal payroll details behind methods.
 */
public class Employee extends Person {

    private double hourlyRate;
    private double basicSalary;
    private double allowance;

    /**
     * Constructor.
     * @param id employee ID
     * @param fullName full name
     */
    public Employee(String id, String fullName) {
        super(id, fullName);
    }

    public String getEmployeeId() {
        return getId(); // Assuming Person.java has protected/private String id with getId()
    }

    public void setHourlyRate(double rate) {
        if (rate <= 0) throw new IllegalArgumentException("Hourly rate must be >0");
        this.hourlyRate = rate;
    }

    public double getHourlyRate() { return hourlyRate; }

    public void setBasicSalary(double salary) {
        if (salary < 0) throw new IllegalArgumentException("Salary must be >=0");
        this.basicSalary = salary;
    }

    public double getBasicSalary() { return basicSalary; }

    public void setAllowance(double allowance) {
        if (allowance < 0) throw new IllegalArgumentException("Allowance must be >=0");
        this.allowance = allowance;
    }

    public double getAllowance() { return allowance; }
}
