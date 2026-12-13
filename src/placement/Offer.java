
package placement;

public class Offer {

    private int offerId;
    private int applicationId;
    private String companyName;
    private String jobRole;
    private double packageAmount;
    private String status;

    public Offer(int offerId, int applicationId,
                 String companyName, String jobRole,
                 double packageAmount) {

        this.offerId = offerId;
        this.applicationId = applicationId;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.packageAmount = packageAmount;
        this.status = "Pending";
    }

    public int getOfferId() {
        return offerId;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayDetails() {

        System.out.println("Offer ID: " + offerId);
        System.out.println("Application ID: " + applicationId);
        System.out.println("Company: " + companyName);
        System.out.println("Job Role: " + jobRole);
        System.out.println("Package: " + packageAmount + " LPA");
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
    }
}
