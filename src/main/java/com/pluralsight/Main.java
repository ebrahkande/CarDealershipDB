package com.pluralsight;

import config.DatabaseConfig;
import dao.VehicleDao;
import dao.SalesContractDao;
import models.Vehicle;
import models.SalesContract;

import javax.sql.DataSource;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static VehicleDao vehicleDao;
    private static SalesContractDao salesContractDao;

    // Main method - program starts here
    public static void main(String[] args) {
        // Get database connection DataSource from configuration
        DataSource dataSource = DatabaseConfig.getDataSource();

        // Initialize DAO objects with the DataSource so they can access the database
        vehicleDao = new VehicleDao(dataSource);
        salesContractDao = new SalesContractDao(dataSource);

        // Display welcome message
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  Welcome to Car Dealership Management     ║");
        System.out.println("║              System v1.0                   ║");
        System.out.println("╚════════════════════════════════════════════╝");

        // Flag to control main program loop - true keeps program running
        boolean running = true;

        while (running) {
            // Display menu options to user
            displayMenu();

            // Get user's menu choice
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character left by nextInt()

            // Execute action based on user's choice using switch statement
            switch (choice) {
                case 1:
                    searchByPrice();
                    break;
                case 2:
                    searchByMakeModel();
                    break;
                case 3:
                    searchByYear();
                    break;
                case 4:
                    searchByColor();
                    break;
                case 5:
                    searchByMileage();
                    break;
                case 6:
                    searchByType();
                    break;
                case 7:
                    displayAllVehicles();
                    break;
                case 8:
                    addVehicle();
                    break;
                case 9:
                    removeVehicle();
                    break;
                case 10:
                    createSalesContract();
                    break;
                case 0:
                    // Exit the program
                    System.out.println("\n╔════════════════════════════════════════════╗");
                    System.out.println("║  Thank you for using Car Dealership        ║");
                    System.out.println("║          Management System!                ║");
                    System.out.println("║              Goodbye!                      ║");
                    System.out.println("╚════════════════════════════════════════════╝");
                    running = false; // Set flag to false to exit loop
                    break;
                default:
                    // Handle invalid menu choices
                    System.out.println("\n❌ Invalid choice. Please enter a number between 0-10.");
            }

            if (running && choice != 0) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        // Clean up resources before exiting the program
        DatabaseConfig.closeDataSource(); // Close all database connections
        scanner.close(); // Close the scanner to prevent resource leak
    }

    // Displays the main menu to the user with all available options
    private static void displayMenu() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   Car Dealership Management System         ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║          SEARCH VEHICLES                   ║");
        System.out.println("║  1. Search by Price Range                  ║");
        System.out.println("║  2. Search by Make/Model                   ║");
        System.out.println("║  3. Search by Year Range                   ║");
        System.out.println("║  4. Search by Color                        ║");
        System.out.println("║  5. Search by Mileage Range                ║");
        System.out.println("║  6. Search by Vehicle Type                 ║");
        System.out.println("║  7. Display All Vehicles                   ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║       INVENTORY MANAGEMENT                 ║");
        System.out.println("║  8. Add New Vehicle                        ║");
        System.out.println("║  9. Remove Vehicle                         ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║          SALES                             ║");
        System.out.println("║  10. Create Sales Contract                 ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║  0. Exit                                   ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.print("\n➤ Enter your choice: ");
    }

    // Searches for vehicles within a specified price range
    private static void searchByPrice() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        SEARCH BY PRICE RANGE");
        System.out.println("═══════════════════════════════════════════");

        // Get minimum price from user
        System.out.print("Enter minimum price: $");
        double minPrice = scanner.nextDouble();

        // Get maximum price from user
        System.out.print("Enter maximum price: $");
        double maxPrice = scanner.nextDouble();
        scanner.nextLine(); // Consume the newline character

        // Validate input - minimum should not be greater than maximum
        if (minPrice > maxPrice) {
            System.out.println("\n❌ Error: Minimum price cannot be greater than maximum price!");
            return;
        }

        List<Vehicle> vehicles = vehicleDao.findByPriceRange(minPrice, maxPrice);

        displayVehicles(vehicles);
    }

    // Searches for vehicles by make and model
    private static void searchByMakeModel() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        SEARCH BY MAKE/MODEL");
        System.out.println("═══════════════════════════════════════════");

        System.out.print("Enter make (e.g., Toyota): ");
        String make = scanner.nextLine();

        System.out.print("Enter model (e.g., Camry): ");
        String model = scanner.nextLine();

        if (make.trim().isEmpty() || model.trim().isEmpty()) {
            System.out.println("\n❌ Error: Make and model cannot be empty!");
            return;
        }

        List<Vehicle> vehicles = vehicleDao.findByMakeModel(make, model);

        displayVehicles(vehicles);
    }

    // Searches for vehicles by year range
    private static void searchByYear() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        SEARCH BY YEAR RANGE");
        System.out.println("═══════════════════════════════════════════");

        System.out.print("Enter minimum year: ");
        int minYear = scanner.nextInt();

        System.out.print("Enter maximum year: ");
        int maxYear = scanner.nextInt();
        scanner.nextLine();

        if (minYear > maxYear) {
            System.out.println("\n❌ Error: Minimum year cannot be greater than maximum year!");
            return;
        }

        List<Vehicle> vehicles = vehicleDao.findByYearRange(minYear, maxYear);

        displayVehicles(vehicles);
    }

    // Searches for vehicles by color
    private static void searchByColor() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        SEARCH BY COLOR");
        System.out.println("═══════════════════════════════════════════");

        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        if (color.trim().isEmpty()) {
            System.out.println("\n❌ Error: Color cannot be empty!");
            return;
        }

        List<Vehicle> vehicles = vehicleDao.findByColor(color);

        displayVehicles(vehicles);
    }

    // Searches for vehicles by mileage range
    private static void searchByMileage() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        SEARCH BY MILEAGE RANGE");
        System.out.println("═══════════════════════════════════════════");

        System.out.print("Enter minimum mileage: ");
        int minMileage = scanner.nextInt();

        System.out.print("Enter maximum mileage: ");
        int maxMileage = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        if (minMileage > maxMileage) {
            System.out.println("\n❌ Error: Minimum mileage cannot be greater than maximum mileage!");
            return;
        }

        List<Vehicle> vehicles = vehicleDao.findByMileageRange(minMileage, maxMileage);

        displayVehicles(vehicles);
    }

    // Searches for vehicles by type (Sedan, SUV, Truck, etc.)
    private static void searchByType() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        SEARCH BY VEHICLE TYPE");
        System.out.println("═══════════════════════════════════════════");
        System.out.println("Common types: Sedan, SUV, Truck, Van, Coupe");

        System.out.print("Enter vehicle type: ");
        String type = scanner.nextLine();

        if (type.trim().isEmpty()) {
            System.out.println("\n❌ Error: Vehicle type cannot be empty!");
            return;
        }

        List<Vehicle> vehicles = vehicleDao.findByType(type);

        displayVehicles(vehicles);
    }

    // Displays all vehicles in the dealership inventory
    private static void displayAllVehicles() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        ALL VEHICLES IN INVENTORY");
        System.out.println("═══════════════════════════════════════════");

        List<Vehicle> vehicles = vehicleDao.getAllVehicles();

        displayVehicles(vehicles);
    }

    // Helper method to display a list of vehicles in a formatted table
    private static void displayVehicles(List<Vehicle> vehicles) {

        if (vehicles.isEmpty()) {
            System.out.println("\n❌ No vehicles found matching your criteria.");
            return;
        }

        // Display header with count of vehicles found
        System.out.println("\n┌─────────────────────────────────────────────────────────────────────────────────────────────────────┐");
        System.out.println("│                              VEHICLES FOUND: " + vehicles.size() + "                                           │");
        System.out.println("├──────────────┬──────┬─────────────┬──────────────┬──────────┬──────────┬──────────┬──────────────┤");
        System.out.println("│     VIN      │ Year │    Make     │    Model     │   Type   │  Color   │ Mileage  │    Price     │");
        System.out.println("├──────────────┼──────┼─────────────┼──────────────┼──────────┼──────────┼──────────┼──────────────┤");

        for (Vehicle vehicle : vehicles) {
            System.out.printf("│ %-12s │ %4d │ %-11s │ %-12s │ %-8s │ %-8s │ %,8d │ $%,11.2f │%n",
                    vehicle.getVin(),
                    vehicle.getYear(),
                    truncate(vehicle.getMake(), 11),
                    truncate(vehicle.getModel(), 12),
                    truncate(vehicle.getVehicleType(), 8),
                    truncate(vehicle.getColor(), 8),
                    vehicle.getOdometer(),
                    vehicle.getPrice()
            );
        }

        // Display footer
        System.out.println("└──────────────┴──────┴─────────────┴──────────────┴──────────┴──────────┴──────────┴──────────────┘");
    }

    // Helper method to truncate strings that are too long for table columns
    private static String truncate(String str, int maxLength) {
        if (str == null) return "";
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }

    // Adds a new vehicle to the dealership inventory
    private static void addVehicle() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        ADD NEW VEHICLE TO INVENTORY");
        System.out.println("═══════════════════════════════════════════");

        try {
            System.out.print("Enter VIN (17 characters): ");
            String vin = scanner.nextLine().trim();

            if (vin.length() != 17) {
                System.out.println("\n❌ Error: VIN must be exactly 17 characters!");
                return;
            }

            System.out.print("Enter year (e.g., 2020): ");
            int year = scanner.nextInt();
            scanner.nextLine();

            if (year < 1900 || year > 2025) {
                System.out.println("\n❌ Error: Please enter a valid year between 1900 and 2025!");
                return;
            }

            System.out.print("Enter make (e.g., Toyota): ");
            String make = scanner.nextLine().trim();

            System.out.print("Enter model (e.g., Camry): ");
            String model = scanner.nextLine().trim();

            System.out.print("Enter vehicle type (e.g., Sedan, SUV, Truck): ");
            String type = scanner.nextLine().trim();

            System.out.print("Enter color: ");
            String color = scanner.nextLine().trim();

            System.out.print("Enter odometer reading (miles): ");
            int odometer = scanner.nextInt();

            // Validate odometer (cannot be negative)
            if (odometer < 0) {
                System.out.println("\n❌ Error: Odometer reading cannot be negative!");
                scanner.nextLine();
                return;
            }

            System.out.print("Enter price: $");
            double price = scanner.nextDouble();
            scanner.nextLine();

            // Validate price (must be positive)
            if (price <= 0) {
                System.out.println("\n❌ Error: Price must be greater than zero!");
                return;
            }

            // Create Vehicle object with the entered data
            Vehicle vehicle = new Vehicle(vin, year, make, model, type, color, odometer, price);

            if (vehicleDao.addVehicle(vehicle)) {
                System.out.println("\n✅ SUCCESS! Vehicle added to inventory.");
                System.out.println("   VIN: " + vin);
                System.out.println("   Vehicle: " + year + " " + make + " " + model);
            } else {
                System.out.println("\n❌ Failed to add vehicle. Please check if VIN already exists.");
            }

        } catch (Exception e) {
            System.out.println("\n❌ Error: Invalid input. Please enter the correct data type.");
            scanner.nextLine(); // Clear the scanner buffer
        }
    }

    // Removes a vehicle from the dealership inventory
    private static void removeVehicle() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        REMOVE VEHICLE FROM INVENTORY");
        System.out.println("═══════════════════════════════════════════");

        // Get VIN of vehicle to remove
        System.out.print("Enter VIN of vehicle to remove: ");
        String vin = scanner.nextLine().trim();

        if (vin.isEmpty()) {
            System.out.println("\n❌ Error: VIN cannot be empty!");
            return;
        }

        // Ask for confirmation before deleting
        System.out.print("\n⚠️  Are you sure you want to remove this vehicle? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (!confirmation.equals("yes")) {
            System.out.println("\n❌ Vehicle removal cancelled.");
            return;
        }

        if (vehicleDao.removeVehicle(vin)) {
            System.out.println("\n✅ SUCCESS! Vehicle removed from inventory.");
            System.out.println("   VIN: " + vin);
        } else {
            System.out.println("\n❌ Vehicle not found or failed to remove.");
            System.out.println("   Please verify the VIN and try again.");
        }
    }

    // Creates a new sales contract for a vehicle purchase
    private static void createSalesContract() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("        CREATE SALES CONTRACT");
        System.out.println("═══════════════════════════════════════════");

        try {
            System.out.print("Enter contract date (YYYY-MM-DD): ");
            String date = scanner.nextLine().trim();

            if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                System.out.println("\n❌ Error: Date must be in YYYY-MM-DD format!");
                return;
            }

            System.out.print("Enter customer name: ");
            String customerName = scanner.nextLine().trim();

            if (customerName.isEmpty()) {
                System.out.println("\n❌ Error: Customer name cannot be empty!");
                return;
            }

            System.out.print("Enter customer email: ");
            String customerEmail = scanner.nextLine().trim();

            if (!customerEmail.contains("@") || !customerEmail.contains(".")) {
                System.out.println("\n❌ Error: Please enter a valid email address!");
                return;
            }

            System.out.print("Enter vehicle VIN: ");
            String vin = scanner.nextLine().trim();

            if (vin.length() != 17) {
                System.out.println("\n❌ Error: VIN must be exactly 17 characters!");
                return;
            }

            System.out.print("Enter total price: $");
            double totalPrice = scanner.nextDouble();

            System.out.print("Enter monthly payment: $");
            double monthlyPayment = scanner.nextDouble();

            System.out.print("Enter sales tax: $");
            double salesTax = scanner.nextDouble();

            System.out.print("Enter recording fee: $");
            double recordingFee = scanner.nextDouble();

            System.out.print("Enter processing fee: $");
            double processingFee = scanner.nextDouble();
            scanner.nextLine();

            if (totalPrice < 0 || monthlyPayment < 0 || salesTax < 0 ||
                    recordingFee < 0 || processingFee < 0) {
                System.out.println("\n❌ Error: Monetary values cannot be negative!");
                return;
            }

            System.out.print("Is financed? (true/false): ");
            boolean isFinanced = scanner.nextBoolean();
            scanner.nextLine(); // Consume newline

            SalesContract contract = new SalesContract(
                    date, customerName, customerEmail, vin,
                    totalPrice, monthlyPayment, salesTax,
                    recordingFee, processingFee, isFinanced
            );

            // Try to save contract to database using DAO
            if (salesContractDao.saveSalesContract(contract)) {
                System.out.println("\n✅ SUCCESS! Sales contract created.");
                System.out.println("   Customer: " + customerName);
                System.out.println("   Vehicle VIN: " + vin);
                System.out.println("   Total Price: $" + String.format("%,.2f", totalPrice));
                System.out.println("   Payment Type: " + (isFinanced ? "Financed" : "Cash"));
            } else {
                System.out.println("\n❌ Failed to create sales contract.");
                System.out.println("   Please verify vehicle exists and try again.");
            }

        } catch (Exception e) {
            // Catch any input errors
            System.out.println("\n❌ Error: Invalid input. Please enter the correct data type.");
            scanner.nextLine(); // Clear the scanner buffer
        }
    }
}
