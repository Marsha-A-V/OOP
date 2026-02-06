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

public class ReportGenerator implements ReportTemplate {

    private final String title;
    private final LocalDate startDate;
    private final LocalDate endDate;

    public ReportGenerator(String title, LocalDate startDate, LocalDate endDate) {
        super();
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public void generateReport(LocalDate start, LocalDate end) {
        System.out.println("Generating generic report from " + start + " to " + end);
        // Additional formatting logic can be added here
    }

    // Getters for title and date range
    public String getTitle() {
        return title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
