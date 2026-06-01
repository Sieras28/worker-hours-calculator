import java.time.LocalDate;
import java.util.List;

public class WorkCalculator {

    public static double calculateHours(
            Worker worker,
            List<WorkEntry> workEntries) {

        double totalHours = 0;

        for (WorkEntry entry : workEntries) {
            if (entry.getWorker() == worker) {
                totalHours += entry.getHours();
            }
        }

        return totalHours;
    }

    public static double calculateSalary(
            Worker worker,
            List<WorkEntry> workEntries) {

        double totalHours = calculateHours(worker, workEntries);
        return totalHours * worker.getHourlyRate();
    }

    public static double calculateProjectHours(
            Project project,
            List<WorkEntry> workEntries) {

        double totalHours = 0;

        for (WorkEntry entry : workEntries) {
            if (entry.getProject() == project) {
                totalHours += entry.getHours();
            }
        }

        return totalHours;
    }

    public static double  calculateProjectInvoice(
            Project project,
            List<WorkEntry> workEntries) {

        double hours = calculateProjectHours(project, workEntries);
        return hours * project.getClientHourlyRate();

    }

    public static double calculateHoursForDate(
            Worker worker,
            LocalDate date,
            List<WorkEntry> workEntries) {

        double totalHours = 0;

        for (WorkEntry entry : workEntries) {
            if (entry.getWorker() == worker &&
                    entry.getWorkDate().equals(date)) {
                totalHours += entry.getHours();
            }
        }

        return totalHours;
    }

    public static double calculateSalaryForDate(
            Worker worker,
            LocalDate date,
            List<WorkEntry> workEntries) {

        double totalHours = calculateHoursForDate(worker, date, workEntries);

        return totalHours * worker.getHourlyRate();
    }
}
