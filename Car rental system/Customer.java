public class Customer {

    private String customerID;
    private String name;
    private String address;
    private String phoneNumber;
    private String drivingLicenseNumber;

    public Customer(String customerID, String name, String address, String phoneNumber, String drivingLicenseNumber) {
        this.customerID = customerID;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.drivingLicenseNumber = drivingLicenseNumber;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String toFileString() {
        return customerID + "," + name + "," + address + "," + phoneNumber + "," + drivingLicenseNumber;
    }

    public static Customer fromFileString(String line) {
        String[] data = line.split(",");
        return new Customer(data[0], data[1], data[2], data[3], data[4]);
    }

    public void display() {
        System.out.println(customerID + " | " + name + " | " + phoneNumber);
    }
}