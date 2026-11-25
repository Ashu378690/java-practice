public class Job {
    private int id;
    private String title;
    private String company;
    private int salary;

    public Job(int id, String title, String company, int salary) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public int getSalary() {
        return salary;
    }
}