package placement;
public class Company {

    private int companyId;
    private String companyName;
    private String location;
    private String website;

    public Company(int companyId, String companyName,
                   String location, String website) {

        this.companyId = companyId;
        this.companyName = companyName;
        this.location = location;
        this.website = website;
    }

    public int getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLocation() {
        return location;
    }

    public String getWebsite() {
        return website;
    }

    public void displayDetails() {

        System.out.println("Company ID: " + companyId);
        System.out.println("Company Name: " + companyName);
        System.out.println("Location: " + location);
        System.out.println("Website: " + website);

        System.out.println("-------------------------");
    }
}