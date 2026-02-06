/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package motorph.abstraction;

/**
 *
 * @author Group 26
 */
import java.time.LocalDate;
import java.time.LocalDateTime;

public interface ReportTemplate {

    /**
     * Generates a report within a date range.
     * 
     * @param start start date
     * @param end end date
     */
    void generateReport(LocalDate start, LocalDate end);
}
