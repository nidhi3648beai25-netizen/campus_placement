package placement;
public class PlacementOfficer extends Person {

    private String employeeCode;

    public PlacementOfficer(int id, String name, String email,
                            String phone, String employeeCode) {

        super(id, name, email, phone);

        this.employeeCode = employeeCode;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    @Override
    public void displayDetails() {

        System.out.println("Placement Officer Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Employee Code: " + employeeCode);
        System.out.println("Email: " + email);
    }
}
