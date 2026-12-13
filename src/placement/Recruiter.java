package placement;
public class Recruiter extends Person {

    private String designation;
    private int companyId;

    public Recruiter(int id, String name, String email,
                     String phone, String designation, int companyId) {

        super(id, name, email, phone);

        this.designation = designation;
        this.companyId = companyId;
    }

    public String getDesignation() {
        return designation;
    }

    public int getCompanyId() {
        return companyId;
    }

    @Override
    public void displayDetails() {

        System.out.println("Recruiter Details");
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Company ID: " + companyId);
        System.out.println("Email: " + email);
    }
}
