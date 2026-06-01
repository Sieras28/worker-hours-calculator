public class Project {

    private int id;
    private String name;
    private Client client;
    private double clientHourlyRate;
    private int requiredWorkerCount;

    public Project(int id, String name, Client client, double clientHourlyRate, int requiredWorkerCount) {
        this.id = id;
        this.requiredWorkerCount = requiredWorkerCount;
        this.clientHourlyRate = clientHourlyRate;
        this.client = client;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public double getClientHourlyRate() {
        return clientHourlyRate;
    }

    public void setClientHourlyRate(double clientHourlyRate) {
        this.clientHourlyRate = clientHourlyRate;
    }

    public int getRequiredWorkerCount() {
        return requiredWorkerCount;
    }

    public void setRequiredWorkerCount(int requiredWorkerCount) {
        this.requiredWorkerCount = requiredWorkerCount;
    }


    @Override
    public String toString() {
        return "Project{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", client=" + client +
                ", clientHourlyRate=" + clientHourlyRate +
                ", requiredWorkerCount=" + requiredWorkerCount +
                '}';
    }
}
