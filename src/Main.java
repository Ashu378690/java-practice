import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        JobService service = new JobServiceImpl();
        service.addJob(new Job(1, "Java Developer", "TCS", 400000));
        service.addJob(new Job(2, "React Developer", "Infosys", 350000));

        try {
            Job j = service.getJobById(1);
            System.out.println("Mili: " + j.getTitle());

            service.getJobById(99);   // ye nahi milegi
        } catch (JobNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}