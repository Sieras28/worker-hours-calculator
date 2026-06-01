import java.time.LocalDate;

public class WorkEntry {

    private int id;
    private Worker worker;
    private Project project;
    private double hours;
    private LocalDate workDate;

    public WorkEntry(int id, Worker worker, Project project, double hours, LocalDate workDate) {
        this.id = id;
        this.worker = worker;
        this.project = project;
        this.hours = hours;
        this.workDate = workDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Worker getWorker() {
        return worker;
    }

    public void setWorker(Worker worker) {
        this.worker = worker;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    @Override
    public String toString() {
        return "WorkEntry{" +
                "id=" + id +
                ", worker=" + worker +
                ", project=" + project +
                ", hours=" + hours +
                ", workDate=" + workDate +
                '}';
    }
}
