import java.util.List;

public interface JobService {
    void addJob(Job job);
    List<Job> getAllJobs();
    Job getJobById(int id);
}