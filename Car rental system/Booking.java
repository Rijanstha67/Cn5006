public class Booking {

    private String bookingID;
    private String vehicleReg;
    private String customerID;
    private String startDate;
    private String returnDate;

    public Booking(String bookingID, String vehicleReg, String customerID, String startDate, String returnDate) {
        this.bookingID = bookingID;
        this.vehicleReg = vehicleReg;
        this.customerID = customerID;
        this.startDate = startDate;
        this.returnDate = returnDate;
    }

    public String getVehicleReg() {
        return vehicleReg;
    }

    public String toFileString() {
        return bookingID + "," + vehicleReg + "," + customerID + "," + startDate + "," + returnDate;
    }

    public static Booking fromFileString(String line) {
        String[] data = line.split(",");
        return new Booking(data[0], data[1], data[2], data[3], data[4]);
    }

    public void display() {
        System.out.println(bookingID + " | " + vehicleReg + " | " + customerID + " | " + startDate + " | " + returnDate);
    }
}