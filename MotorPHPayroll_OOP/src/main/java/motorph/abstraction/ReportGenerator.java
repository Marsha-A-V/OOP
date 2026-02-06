/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.abstraction;

/**
 *
  *
 * @author Group 26
  * Uses report abstraction for output generation.
 */
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReportGenerator implements ReportTemplate {

    @Override
    public void generateReport(LocalDate start, LocalDate end) {
        // Would pull data from PayrollRecords or AttendanceLogs
        System.out.println("Report generated from " + start + " to " + end);
    }
}