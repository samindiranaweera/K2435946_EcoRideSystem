//K2435946_EcoRideSystem

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class K2435946_EcoRideSystem {

    private List<K2435946_Vehicle> vehicles = new ArrayList<>();
    private List<K2435946_Customer> customers = new ArrayList<>();
    private List<K2435946_Booking> bookings = new ArrayList<>();

    private int bookingCounter = 1000;
    private int customerCounter = 0;

    private final static double REQUIRED_DEPOSIT = 5000.0;
    private Scanner scanner = new Scanner(System.in);
    private DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        K2435946_EcoRideSystem app = new K2435946_EcoRideSystem();
        app.seedDemoData();
        app.updateAvailabilityForToday();
        app.runConsole();
    }

    public String generateCustomerId() {
        return String.format("CUS%04d", customerCounter++);
    }

    public String generateBookingId() {
        bookingCounter++;
        return String.format("BKG%04d", bookingCounter);
    }

    public void seedDemoData() {
        vehicles.add(new K2435946_Vehicle("V001", "Toyota Prius", VehicleCategory.HYBRID, 12000.0, AvailabilityStatus.AVAILABLE));
        vehicles.add(new K2435946_Vehicle("V002", "Nissan Leaf", VehicleCategory.ELECTRIC, 10000.0, AvailabilityStatus.AVAILABLE));
        vehicles.add(new K2435946_Vehicle("V003", "Honda Fit", VehicleCategory.COMPACT_PETROL, 8000.0, AvailabilityStatus.AVAILABLE));
        vehicles.add(new K2435946_Vehicle("V004", "Range Rover", VehicleCategory.LUXURY_SUV, 25000.0, AvailabilityStatus.AVAILABLE));

        String id = generateCustomerId();
        customers.add(new K2435946_Customer(id, "941234567V", "Sample User", "0771234567", "sample@gmail.com"));
    }

    public void runConsole() {
        while (true) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": registerCustomerConsole(); break;
                case "2": updateCustomerConsole(); break;
                case "3": addVehicleConsole(); break;
                case "4": updateVehicleConsole(); break;
                case "5": removeVehicleConsole(); break;
                case "6": changeAvailabilityConsole(); break;
                case "7": listVehicles(); break;
                case "8": makeBookingConsole(); break;
                case "9": updateBookingConsole(); break;
                case "10": cancelBookingConsole(); break;
                case "11": searchBookingConsole(); break;
                case "12": viewBookingsByDateConsole(); break;
                case "13": generateInvoiceConsole(); break;
                case "14": System.out.println("Exiting..."); return;

                case "15": checkVehicleAvailabilityByDate(); break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n ----- Welcome To EcoRide Car Rental System ----");
        System.out.println("1. Register Customer");
        System.out.println("2. Update Customer");
        System.out.println("3. Add Vehicle");
        System.out.println("4. Update Vehicle");
        System.out.println("5. Remove Vehicle");
        System.out.println("6. Change Vehicle Availability");
        System.out.println("7. List Vehicles");
        System.out.println("8. Make Booking");
        System.out.println("9. Update Booking");
        System.out.println("10. Cancel Booking");
        System.out.println("11. Search Bookings");
        System.out.println("12. View Bookings by Date");
        System.out.println("13. Generate Invoice");
        System.out.println("14. Exit");
        System.out.println("15. Check Vehicle Availability by Date");
        System.out.print("Choose option: ");
    }

    // Customer


    public void registerCustomerConsole() {
        System.out.println("\n--- Register Customer ---");
        String id = generateCustomerId();

        System.out.print("NIC/Passport: ");
        String nic = scanner.nextLine().trim();
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Contact: ");
        String contact = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        customers.add(new K2435946_Customer(id, nic, name, contact, email));
        System.out.println("Customer registered. ID: " + id);
    }

    public K2435946_Customer findCustomerById(String id) {
        for (K2435946_Customer c : customers)
            if (c.getId().equalsIgnoreCase(id))
                return c;
        return null;
    }

    public void updateCustomerConsole() {
        System.out.println("\n--- Update Customer ---");
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
        K2435946_Customer c = findCustomerById(id);

        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Leave blank to keep existing.");

        System.out.print("New name: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) c.setName(name);

        System.out.print("New contact: ");
        String contact = scanner.nextLine().trim();
        if (!contact.isEmpty()) c.setContactNumber(contact);

        System.out.print("New email: ");
        String email = scanner.nextLine().trim();
        if (!email.isEmpty()) c.setEmail(email);

        System.out.println("Customer updated.");
    }


    // Vehicle

    public void addVehicleConsole() {
        System.out.println("\n--- Add Vehicle ---");

        System.out.print("Vehicle ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Model: ");
        String model = scanner.nextLine().trim();

        System.out.println("Category: 1) COMPACT_PETROL 2) HYBRID 3) ELECTRIC 4) LUXURY_SUV");
        VehicleCategory cat = mapCategory(scanner.nextLine().trim());

        System.out.print("Daily Rate: ");
        double rate = Double.parseDouble(scanner.nextLine().trim());

        vehicles.add(new K2435946_Vehicle(id, model, cat, rate, AvailabilityStatus.AVAILABLE));
        System.out.println("Vehicle added.");
    }

    public K2435946_Vehicle findVehicleById(String id) {
        for (K2435946_Vehicle v : vehicles)
            if (v.getId().equalsIgnoreCase(id))
                return v;
        return null;
    }

    public void updateVehicleConsole() {
        System.out.println("\n--- Update Vehicle ---");

        System.out.print("Enter vehicle ID: ");
        String id = scanner.nextLine().trim();
        K2435946_Vehicle v = findVehicleById(id);

        if (v == null) {
            System.out.println("Not found.");
            return;
        }

        System.out.print("New model: ");
        String model = scanner.nextLine().trim();
        if (!model.isEmpty()) v.setModel(model);

        System.out.print("New daily rate: ");
        String rate = scanner.nextLine().trim();
        if (!rate.isEmpty()) v.setDailyRate(Double.parseDouble(rate));

        System.out.println("Vehicle updated.");
    }

    public void removeVehicleConsole() {
        System.out.println("\n--- Remove Vehicle ---");

        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
        K2435946_Vehicle v = findVehicleById(id);

        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        vehicles.remove(v);
        System.out.println("Vehicle removed.");
    }

    public void changeAvailabilityConsole() {
        System.out.println("\n--- Change Availability ---");

        System.out.print("Enter ID: ");
        K2435946_Vehicle v = findVehicleById(scanner.nextLine().trim());

        if (v == null) {
            System.out.println("Not found.");
            return;
        }

        System.out.println("1) AVAILABLE 2) RESERVED 3) UNDER_MAINTENANCE");
        String s = scanner.nextLine().trim();

        if (s.equals("1")) v.setAvailability(AvailabilityStatus.AVAILABLE);
        else if (s.equals("2")) v.setAvailability(AvailabilityStatus.RESERVED);
        else if (s.equals("3")) v.setAvailability(AvailabilityStatus.UNDER_MAINTENANCE);

        updateAvailabilityForToday();
        System.out.println("Updated.");
    }

    public void listVehicles() {
        System.out.println("\n--- Vehicle List ---");
        updateAvailabilityForToday();
        for (K2435946_Vehicle v : vehicles)
            System.out.println(v);
    }

    private VehicleCategory mapCategory(String s) {
        switch (s) {
            case "1": return VehicleCategory.COMPACT_PETROL;
            case "2": return VehicleCategory.HYBRID;
            case "3": return VehicleCategory.ELECTRIC;
            case "4": return VehicleCategory.LUXURY_SUV;
        }
        return VehicleCategory.COMPACT_PETROL;
    }


    // Availability


    private boolean isDateRangeOverlap(LocalDate aStart, LocalDate aEnd, LocalDate bStart, LocalDate bEnd) {
        return !(aEnd.isBefore(bStart) || bEnd.isBefore(aStart));
    }

    public void updateAvailabilityForToday() {
        LocalDate today = LocalDate.now();

        for (K2435946_Vehicle v : vehicles) {

            if (v.getAvailability() == AvailabilityStatus.UNDER_MAINTENANCE) continue;

            boolean reservedToday = false;

            for (K2435946_Booking b : bookings) {
                if (!b.getVehicle().getId().equals(v.getId())) continue;
                if (!b.getStartDate().isAfter(today) && !b.getEndDate().isBefore(today)) {
                    reservedToday = true;
                    break;
                }
            }
            v.setAvailability(reservedToday ? AvailabilityStatus.RESERVED : AvailabilityStatus.AVAILABLE);
        }
    }

    public List<K2435946_Vehicle> getAvailableVehiclesForPeriod(VehicleCategory cat, LocalDate reqStart, LocalDate reqEnd) {
        List<K2435946_Vehicle> result = new ArrayList<>();

        for (K2435946_Vehicle v : vehicles) {
            if (v.getAvailability() == AvailabilityStatus.UNDER_MAINTENANCE) continue;
            if (cat != null && v.getCategory() != cat) continue;

            boolean conflict = false;

            for (K2435946_Booking b : bookings) {
                if (!b.getVehicle().getId().equals(v.getId())) continue;
                if (isDateRangeOverlap(b.getStartDate(), b.getEndDate(), reqStart, reqEnd)) {
                    conflict = true;
                    break;
                }
            }

            if (!conflict) result.add(v);
        }
        return result;
    }



    public void checkVehicleAvailabilityByDate() {
        System.out.println("\n--- Check Vehicle Availability by Date ---");

        System.out.print("Enter category (1=COMPACT_PETROL, 2=HYBRID, 3=ELECTRIC, 4=LUXURY_SUV): ");
        VehicleCategory cat = mapCategory(scanner.nextLine().trim());

        LocalDate startDate, endDate;
        try {
            System.out.print("Start date (yyyy-MM-dd): ");
            startDate = LocalDate.parse(scanner.nextLine().trim(), df);

            System.out.print("End date (yyyy-MM-dd): ");
            endDate = LocalDate.parse(scanner.nextLine().trim(), df);

        } catch (Exception e) {
            System.out.println("Invalid date format!");
            return;
        }

        if (endDate.isBefore(startDate)) {
            System.out.println("End date cannot be before start date.");
            return;
        }

        List<K2435946_Vehicle> list = getAvailableVehiclesForPeriod(cat, startDate, endDate);

        if (list.isEmpty()) {
            System.out.println("No vehicles available for selected dates.");
            return;
        }

        System.out.println("\nAvailable Vehicles:");
        for (K2435946_Vehicle v : list) {
            System.out.println(v.getId() + " - " + v.getModel() + " (Rate: " + v.getDailyRate() + ")");
        }
    }


    // Booking


    public void makeBookingConsole() {
        System.out.println("\n--- Make Booking ---");

        System.out.print("Enter customer ID (or NEW): ");
        String cid = scanner.nextLine().trim();

        K2435946_Customer customer;
        if (cid.equalsIgnoreCase("NEW")) {
            registerCustomerConsole();
            customer = customers.get(customers.size() - 1);
        } else {
            customer = findCustomerById(cid);
            if (customer == null) {
                System.out.println("Customer not found.");
                return;
            }
        }

        System.out.println("Category: 1) COMPACT_PETROL 2) HYBRID 3) ELECTRIC 4) LUXURY_SUV");
        VehicleCategory cat = mapCategory(scanner.nextLine().trim());

        LocalDate start, end;
        try {
            System.out.print("Start date (yyyy-MM-dd): ");
            start = LocalDate.parse(scanner.nextLine().trim(), df);

            System.out.print("End date (yyyy-MM-dd): ");
            end = LocalDate.parse(scanner.nextLine().trim(), df);
        } catch (Exception e) {
            System.out.println("Invalid date!");
            return;
        }

        if (start.isBefore(LocalDate.now().plusDays(3))) {
            System.out.println("Must book at least 3 days in advance.");
            return;
        }

        if (end.isBefore(start)) {
            System.out.println("End date must be after start date.");
            return;
        }

        List<K2435946_Vehicle> avail = getAvailableVehiclesForPeriod(cat, start, end);
        if (avail.isEmpty()) {
            System.out.println("No vehicles available for selected dates.");
            return;
        }

        System.out.println("\nAvailable vehicles:");
        for (K2435946_Vehicle v : avail) {
            System.out.println(v.getId() + " - " + v.getModel());
        }

        System.out.print("Choose vehicle ID: ");
        String vid = scanner.nextLine().trim();
        K2435946_Vehicle vehicle = findVehicleById(vid);

        boolean ok = false;
        for (K2435946_Vehicle v : avail) if (v.getId().equalsIgnoreCase(vid)) ok = true;
        if (!ok) {
            System.out.println("Vehicle not available.");
            return;
        }

        System.out.print("Expected KM: ");
        int km = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Deposit amount (minimum 5000): ");
        double deposit = Double.parseDouble(scanner.nextLine().trim());
        if (deposit < REQUIRED_DEPOSIT) {
            System.out.println("Deposit insufficient.");
            return;
        }

        String bid = generateBookingId();
        bookings.add(new K2435946_Booking(bid, customer, vehicle, start, end, km, deposit, LocalDate.now()));

        updateAvailabilityForToday();

        System.out.println("Booking created. ID: " + bid);
    }

    public K2435946_Booking findBookingById(String id) {
        for (K2435946_Booking b : bookings)
            if (b.getBookingId().equalsIgnoreCase(id))
                return b;
        return null;
    }

    public void updateBookingConsole() {
        System.out.println("\n--- Update Booking ---");

        System.out.print("Enter booking ID: ");
        K2435946_Booking b = findBookingById(scanner.nextLine().trim());

        if (b == null) {
            System.out.println("Not found.");
            return;
        }

        if (LocalDate.now().isAfter(b.getBookingDate().plusDays(2))) {
            System.out.println("Cannot update after 2 days.");
            return;
        }

        System.out.print("New start date: ");
        String s1 = scanner.nextLine().trim();

        System.out.print("New end date: ");
        String s2 = scanner.nextLine().trim();

        LocalDate newStart = b.getStartDate();
        LocalDate newEnd = b.getEndDate();

        try {
            if (!s1.isEmpty()) newStart = LocalDate.parse(s1, df);
            if (!s2.isEmpty()) newEnd = LocalDate.parse(s2, df);
        } catch (Exception e) {
            System.out.println("Invalid date.");
            return;
        }

        if (newEnd.isBefore(newStart)) {
            System.out.println("End before start.");
            return;
        }

        // Check for overlap with other bookings of SAME vehicle
        for (K2435946_Booking other : bookings) {
            if (other == b) continue;
            if (!other.getVehicle().getId().equals(b.getVehicle().getId())) continue;

            if (isDateRangeOverlap(other.getStartDate(), other.getEndDate(), newStart, newEnd)) {
                System.out.println("Date conflict with another booking.");
                return;
            }
        }

        b.setStartDate(newStart);
        b.setEndDate(newEnd);

        updateAvailabilityForToday();

        System.out.println("Booking updated.");
    }

    public void cancelBookingConsole() {
        System.out.println("\n--- Cancel Booking ---");

        System.out.print("Enter booking ID: ");
        K2435946_Booking b = findBookingById(scanner.nextLine().trim());

        if (b == null) {
            System.out.println("Not found.");
            return;
        }

        if (LocalDate.now().isAfter(b.getBookingDate().plusDays(2))) {
            System.out.println("Cannot cancel after 2 days.");
            return;
        }

        bookings.remove(b);
        updateAvailabilityForToday();

        System.out.println("Booking cancelled.");
    }

    public void searchBookingConsole() {
        System.out.println("\n--- Search Bookings ---");

        System.out.print("Search type (1=Booking ID, 2=Customer Name): ");
        String type = scanner.nextLine().trim();

        if (type.equals("1")) {
            System.out.print("Enter booking ID: ");
            K2435946_Booking b = findBookingById(scanner.nextLine().trim());
            if (b != null) System.out.println(b);
            else System.out.println("Not found.");

        } else {
            System.out.print("Enter customer name: ");
            String name = scanner.nextLine().trim().toLowerCase();

            boolean found = false;
            for (K2435946_Booking b : bookings) {
                if (b.getCustomer().getName().toLowerCase().contains(name)) {
                    System.out.println(b);
                    found = true;
                }
            }
            if (!found) System.out.println("No results.");
        }
    }

    public void viewBookingsByDateConsole() {
        System.out.println("\n--- View Bookings by Date ---");

        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date;

        try {
            date = LocalDate.parse(scanner.nextLine().trim(), df);
        } catch (Exception e) {
            System.out.println("Invalid date.");
            return;
        }

        boolean found = false;

        for (K2435946_Booking b : bookings) {
            if (!b.getStartDate().isAfter(date) && !b.getEndDate().isBefore(date)) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) System.out.println("No bookings on that date.");
    }

    public void generateInvoiceConsole() {
        System.out.println("\n--- Generate Invoice ---");

        System.out.print("Enter booking ID: ");
        K2435946_Booking b = findBookingById(scanner.nextLine().trim());

        if (b == null) {
            System.out.println("Not found.");
            return;
        }

        K2435946_InvoiceResult r = b.calculateInvoice();

        System.out.println("\n=== Invoice ===");
        System.out.println("Booking ID: " + b.getBookingId());
        System.out.println("Customer: " + b.getCustomer().getName());
        System.out.println("Vehicle: " + b.getVehicle().getModel());
        System.out.println("Period: " + b.getStartDate() + " → " + b.getEndDate());
        System.out.println("Days: " + b.getDays());
        System.out.printf("Base Price: LKR %.2f%n", r.basePrice);
        System.out.printf("Extra KM Charge: LKR %.2f%n", r.extraKmCharge);
        System.out.printf("Discount: LKR %.2f%n", r.discount);
        System.out.printf("Tax: LKR %.2f%n", r.tax);
        System.out.printf("Deposit: LKR %.2f%n", r.deposit);
        System.out.printf("Final Payable: LKR %.2f%n", r.finalPayable);
    }
}
