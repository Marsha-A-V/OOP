/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Inheritance;

/**
 *
 * @author Group 26
 * AttendanceLog class inherits from Record (Week 3 abstraction).
 * Tracks employee attendance with timeIn and timeOut.
 * Fully aligned with CRC Cards, Architecture Diagram, and Method Dictionary.
 * 
 */
import motorph.abstraction.Record;
import java.time.LocalDateTime;

public class AttendanceLog extends Record {

    private LocalDateTime timeIn;
    private LocalDateTime timeOut;

    /**
     * Constructor to create an AttendanceLog for an employee.
     *
     * @param employeeId Employee ID to associate with this attendance record
     */
    public AttendanceLog(String employeeId) {
        super(employeeId);
    }

    /**
     * Get the employee's check-in time.
     *
     * @return LocalDateTime of time in
     */
    public LocalDateTime getTimeIn() {
        return timeIn;
    }

    /**
     * Set the employee's check-in time.
     *
     * @param timeIn LocalDateTime when employee checked in
     */
    public void setTimeIn(LocalDateTime timeIn) {
        this.timeIn = timeIn;
    }

    /**
     * Get the employee's check-out time.
     *
     * @return LocalDateTime of time out
     */
    public LocalDateTime getTimeOut() {
        return timeOut;
    }

    /**
     * Set the employee's check-out time.
     *
     * @param timeOut LocalDateTime when employee checked out
     */
    public void setTimeOut(LocalDateTime timeOut) {
        this.timeOut = timeOut;
    }

    /**
     * Convert the AttendanceLog into a CSV string for storage.
     * Format: employeeId,timeIn,timeOut
     *
     * @return String in CSV format
     */
    @Override
    public String toCSV() {
        return getEmployeeId() + "," +
               (timeIn != null ? timeIn : "") + "," +
               (timeOut != null ? timeOut : "");
    }
}

