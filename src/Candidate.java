public class Candidate extends User {

    public Candidate(String name, String email) {
        super(name, email);
    }

    @Override
    public String getRole() {
        return "CANDIDATE";
    }
}
