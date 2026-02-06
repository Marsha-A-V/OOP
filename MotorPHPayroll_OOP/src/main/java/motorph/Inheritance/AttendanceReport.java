/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.Inheritance;

/**
 *
 * @author HP
 */
import motorph.abstraction.ReportTemplate;
import java.time.LocalDate;

public class AttendanceReport implements ReportTemplate {

    public AttendanceReport() {
        super();
    }

    @Override
    public void generateReport(LocalDate start, LocalDate end) {
        System.out.println("Generating attendance report from " + start + " to " + end);
        // Logic to fetch AttendanceLog data and format for output
    }
}
