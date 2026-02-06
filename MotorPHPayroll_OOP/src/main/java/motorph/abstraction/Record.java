/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 *
 * @author Group 26
 */
import java.time.LocalDateTime;

public abstract class Record {

    private final String employeeId;
    private final LocalDateTime createdAt;

    public Record(String employeeId) {
        this.employeeId = employeeId;
        this.createdAt = LocalDateTime.now();
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Convert record to CSV string.
     * @return a String representing the record in CSV format
     */
    public abstract String toCSV();
}
