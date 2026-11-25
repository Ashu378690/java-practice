import java.util.ArrayList;
import java.util.List;

public class JobServiceImpl implements JobService {

    private List<Job> jobs = new ArrayList<>();

    @Override
    public void addJob(Job job) {
        jobs.add(job);
        System.out.println("Job added: " + job.getTitle());
    }

    @Override
    public List<Job> getAllJobs() {
        return jobs;
    }
    @Override
    public Job getJobById(int id) {
        for (Job j : jobs) {
            if(j.getId() == id){
                return j;
            }
        }
        throw new JobNotFoundException("Job not found with id: " + id);
    }
}