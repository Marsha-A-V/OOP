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

public class AttendanceLog extends Record {

    private LocalDateTime timeIn;
    private LocalDateTime timeOut;

    /**
     * Constructor with employeeId.
     * @param employeeId employee ID associated with this log
     */
    public AttendanceLog(String employeeId) {
        super(employeeId);
    }

    // ===== GETTERS & SETTERS =====
    public LocalDateTime getTimeIn() { return timeIn; }
    public void setTimeIn(LocalDateTime timeIn) { this.timeIn = timeIn; }

    public LocalDateTime getTimeOut() { return timeOut; }
    public void setTimeOut(LocalDateTime timeOut) { this.timeOut = timeOut; }

    /**
     * Converts attendance log to CSV string.
     * @return CSV representation
     */
    @Override
    public String toCSV() {
        return getEmployeeId() + "," +
               (timeIn != null ? timeIn.toString() : "") + "," +
               (timeOut != null ? timeOut.toString() : "");
    }
}