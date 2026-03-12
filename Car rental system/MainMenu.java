import java.util.*;
import java.io.*;

public class MainMenu {

    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== CAR HIRE SYSTEM =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Register Customer");
            System.out.println("4. View Customers");
            System.out.println("5. Create Booking");
            System.out.println("6. View Bookings");
            System.out.println("7. Vehicle Status Report");
            System.out.println("8. Save Data");
            System.out.println("9. Load Data");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addVehicle();
                    break;

                case 2:
                    viewVehicles();
                    break;

                case 3:
                    addCustomer();
                    break;

                case 4:
                    viewCustomers();
                    break;

                case 5:
                    createBooking();
                    break;

                case 6:
                    viewBookings();
                    break;

                case 7:
                    ReportManager.vehicleStatusReport(vehicles);
                    break;

                case 8:
                    saveData();
                    break;

                case 9:
                    loadData();
                    break;
            }

        } while (choice != 0);
    }

    static void addVehicle() {

        System.out.print("Registration: ");
        String reg = sc.nextLine();

        System.out.print("Make: ");
        String make = sc.nextLine();

        System.out.print("Model: ");
        String model = sc.nextLine();

        System.out.print("Category: ");
        String category = sc.nextLine();

        vehicles.add(new Vehicle(reg, make, model, category));
    }

    static void viewVehicles() {

        for (Vehicle v : vehicles) {
            v.display();
        }
    }

    static void addCustomer() {

        System.out.print("Customer ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("License: ");
        String license = sc.nextLine();

        customers.add(new Customer(id, name, address, phone, license));
    }

    static void viewCustomers() {

        for (Customer c : customers) {
            c.display();
        }
    }

    static void createBooking() {

        System.out.print("Booking ID: ");
        String id = sc.nextLine();

        System.out.print("Vehicle Reg: ");
        String reg = sc.nextLine();

        System.out.print("Customer ID: ");
        String cust = sc.nextLine();

        System.out.print("Start Date: ");
        String start = sc.nextLine();

        System.out.print("Return Date: ");
        String end = sc.nextLine();

        bookings.add(new Booking(id, reg, cust, start, end));

        for (Vehicle v : vehicles) {
            if (v.getRegistrationNumber().equals(reg)) {
                v.setStatus("Booked");
            }
        }
    }

    static void viewBookings() {

        for (Booking b : bookings) {
            b.display();
        }
    }

    static void saveData() {

        try {

            PrintWriter vw = new PrintWriter("vehicles.txt");

            for (Vehicle v : vehicles) {
                vw.println(v.toFileString());
            }

            vw.close();

            PrintWriter cw = new PrintWriter("customers.txt");

            for (Customer c : customers) {
                cw.println(c.toFileString());
            }

            cw.close();

            PrintWriter bw = new PrintWriter("bookings.txt");

            for (Booking b : bookings) {
                bw.println(b.toFileString());
            }

            bw.close();

            System.out.println("Data Saved");

        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    static void loadData() {

        try {

            BufferedReader vr = new BufferedReader(new FileReader("vehicles.txt"));
            String line;

            while ((line = vr.readLine()) != null) {
                vehicles.add(Vehicle.fromFileString(line));
            }

            vr.close();

            BufferedReader cr = new BufferedReader(new FileReader("customers.txt"));

            while ((line = cr.readLine()) != null) {
                customers.add(Customer.fromFileString(line));
            }

            cr.close();

            BufferedReader br = new BufferedReader(new FileReader("bookings.txt"));

            while ((line = br.readLine()) != null) {
                bookings.add(Booking.fromFileString(line));
            }

            br.close();

            System.out.println("Data Loaded");

        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}