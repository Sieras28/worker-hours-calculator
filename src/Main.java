import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Client client1 = new Client(1, "UAB Beton");
        Client client2 = new Client(2, "UAB LK Construct");
        Client client3 = new Client(3, "UAB Reljef");

        Project project1 = new Project(1, "Site A", client1, 40.0, 5);
        Project project2 = new Project(2, "Site B", client2, 54.0, 7);
        Project project3 = new Project(3, "Site C", client3, 60.0, 9);

        Worker worker1 = new Worker(1, "Ivan", 14.0);
        Worker worker2 = new Worker(2, "Petr", 16.0);
        Worker worker3 = new Worker(3, "Gleb", 12.0);

        WorkEntry workEntry1 =
                new WorkEntry(
                        1,
                        worker1,
                        project1,
                        8.0,
                        LocalDate.of(2026, 6, 1)
                );

        WorkEntry workEntry2 =
                new WorkEntry(
                        2,
                        worker2,
                        project2,
                        9.0,
                        LocalDate.of(2026, 6, 1)
                );

        WorkEntry workEntry3 =
                new WorkEntry(
                        3,
                        worker3,
                        project3,
                        10.0,
                        LocalDate.of(2026, 6, 2)
                );

        WorkEntry workEntry4 =
                new WorkEntry(
                        4,
                        worker1,
                        project1,
                        6.0,
                        LocalDate.of(2026, 6, 2)
                );

        List<Worker> workers = new ArrayList<>();
        workers.add(worker1);
        workers.add(worker2);
        workers.add(worker3);

        List<WorkEntry> workEntries = new ArrayList<>();
        workEntries.add(workEntry1);
        workEntries.add(workEntry2);
        workEntries.add(workEntry3);
        workEntries.add(workEntry4);

        List<Project> projects = new ArrayList<>();
        projects.add(project1);
        projects.add(project2);
        projects.add(project3);


        LocalDate reportDate = LocalDate.of(2026, 6, 1);

        ReportPrinter.printWorkersReport(workers, workEntries);

        ReportPrinter.printProjectsReport(projects, workEntries);

        ReportPrinter.printWorkersReportForDate(
                workers,
                workEntries,
                reportDate);
    }
}