import java.time.LocalDate;
import java.util.List;

public class ReportPrinter {

    public static void printWorkersReport(
            List<Worker> workers,
            List<WorkEntry> workEntries) {

        System.out.println("========================");
        System.out.println("WORKERS REPORT");
        System.out.println("========================");

        for (Worker worker : workers) {
            double hours = WorkCalculator.calculateHours(worker, workEntries);
            double salary = WorkCalculator.calculateSalary(worker, workEntries);

            System.out.println(worker.getName() + " total hours: " + hours);
            System.out.println(worker.getName() + " salary: " + salary);
            System.out.println();
        }
    }

    public static void printProjectsReport(
            List<Project> projects,
            List<WorkEntry> workEntries) {

        System.out.println("========================");
        System.out.println("PROJECTS REPORT");
        System.out.println("========================");

        for (Project project : projects) {
            double hours = WorkCalculator.calculateProjectHours(project, workEntries);
            double invoice = WorkCalculator.calculateProjectInvoice(project, workEntries);

            System.out.println(project.getName() + " total hours: " + hours);
            System.out.println(project.getName() + " invoice: " + invoice);
            System.out.println();
        }
    }

    public static void printWorkersReportForDate(
            List<Worker> workers,
            List<WorkEntry> workEntries,
            LocalDate reportDate) {

        System.out.println("========================");
        System.out.println("WORKERS REPORT FOR DATE: " + reportDate);
        System.out.println("========================");

        for (Worker worker : workers) {
            double hours = WorkCalculator.calculateHoursForDate(
                    worker,
                    reportDate,
                    workEntries);

            double salary = WorkCalculator.calculateSalaryForDate(
                    worker,
                    reportDate,
                    workEntries);

            System.out.println(worker.getName() + " hours: " + hours);
            System.out.println(worker.getName() + " salary: " + salary);
            System.out.println();
        }
    }
}