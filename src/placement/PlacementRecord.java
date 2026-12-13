
package placement;

public class PlacementRecord {

    private int placementId;
    private int studentId;
    private String studentName;
    private String companyName;
    private String jobRole;
    private double packageAmount;

    public PlacementRecord(int placementId, int studentId,
                           String studentName, String companyName,
                           String jobRole, double packageAmount) {

        this.placementId = placementId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.packageAmount = packageAmount;
    }

    public int getPlacementId() {
        return placementId;
    }

    public int getStudentId() {
        return studentId;
    }

    public double getPackageAmount() {
        return packageAmount;
    }

    public void displayDetails() {

        System.out.println("Placement ID: " + placementId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Company: " + companyName);
        System.out.println("Job Role: " + jobRole);
        System.out.println("Package: " + packageAmount + " LPA");
        System.out.println("-------------------------");
    }
}
