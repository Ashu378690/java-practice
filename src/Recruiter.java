public class Recruiter extends User {

    public Recruiter(String name, String email) {
        super(name, email);
    }

    @Override
    public String getRole() {
        return "RECRUITER";
    }
}
