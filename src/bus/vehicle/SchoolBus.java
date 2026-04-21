package bus.vehicle;

public class SchoolBus extends BusManager {

    private String schoolName;

    public SchoolBus() {
        super();
        schoolName = "Unknown School";
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        if (schoolName.equals("")) {
            System.out.println("School name cannot be empty");
        } else {
            this.schoolName = schoolName;
        }
    }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[School Bus] " + getBusNumber() + " picking up students for " + schoolName);
    }

    @Override
    public double calculateFare() {
        return 2.00;
    }
}
