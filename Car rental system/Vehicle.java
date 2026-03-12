public class Vehicle {

    private String registrationNumber;
    private String make;
    private String model;
    private String category;
    private String status;

    public Vehicle(String registrationNumber, String make, String model, String category) {
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.category = category;
        this.status = "Available";
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toFileString() {
        return registrationNumber + "," + make + "," + model + "," + category + "," + status;
    }

    public static Vehicle fromFileString(String line) {
        String[] data = line.split(",");
        Vehicle v = new Vehicle(data[0], data[1], data[2], data[3]);
        v.setStatus(data[4]);
        return v;
    }

    public void display() {
        System.out.println(registrationNumber + " | " + make + " | " + model + " | " + category + " | " + status);
    }
}