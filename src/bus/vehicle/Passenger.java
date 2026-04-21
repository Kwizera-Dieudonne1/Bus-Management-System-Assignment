package bus.vehicle;

public class Passenger {

    private String passengerId;
    private String name;
    private String phoneNumber;
    private String email;

    public Passenger() {
        passengerId = "P000";
        name = "Unknown";
        phoneNumber = "N/A";
        email = "N/A";
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        if (passengerId.equals("")) {
            System.out.println("Invalid passenger ID");
        } else {
            this.passengerId = passengerId;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.equals("")) {
            System.out.println("Name cannot be empty");
        } else {
            this.name = name;
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() >= 7 && phoneNumber.length() <= 15) {
            this.phoneNumber = phoneNumber;
        } else {
            System.out.println("Phone number size is wrong");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.contains("@") && email.contains(".")) {
            this.email = email;
        } else {
            System.out.println("Invalid email provided");
        }
    }
}
