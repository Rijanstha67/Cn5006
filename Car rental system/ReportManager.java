import java.util.ArrayList;

public class ReportManager {

    public static void vehicleStatusReport(ArrayList<Vehicle> vehicles) {

        System.out.println("\nVehicle Status Report");

        for (Vehicle v : vehicles) {
            v.display();
        }
    }

    public static void bookingReport(ArrayList<Booking> bookings) {

        System.out.println("\nBooking Report");

        for (Booking b : bookings) {
            b.display();
        }
    }
}