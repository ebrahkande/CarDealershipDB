package dao;

import models.Vehicle;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDao {

    private DataSource dataSource;
    // Constructor accepts a DataSource to enable database connectivity
    public VehicleDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Vehicle> findByPriceRange(double minPrice, double maxPrice) {
        List<Vehicle> vehicles = new ArrayList<>();

        // SQL query with placeholders (?) for parameters - prevents SQL injection
        String query = "SELECT * FROM vehicles WHERE price BETWEEN ? AND ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setDouble(1, minPrice);
            statement.setDouble(2, maxPrice);

            // Execute the query and get results
            ResultSet resultSet = statement.executeQuery();

            // Loop through each row returned from the database
            while (resultSet.next()) {
                Vehicle vehicle = createVehicleFromResultSet(resultSet);
                vehicles.add(vehicle);
            }

        } catch (SQLException e) {
            // Print error details if database operation fails
            System.err.println("Error finding vehicles by price range: " + e.getMessage());
            e.printStackTrace();
        }

        return vehicles;
    }

    public List<Vehicle> findByMakeModel(String make, String model) {
        List<Vehicle> vehicles = new ArrayList<>();
        // SQL query to find exact matches for make and model
        String query = "SELECT * FROM vehicles WHERE make = ? AND model = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, make);
            statement.setString(2, model);

            ResultSet resultSet = statement.executeQuery();

            // Build the list of matching vehicles
            while (resultSet.next()) {
                vehicles.add(createVehicleFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error finding vehicles by make/model: " + e.getMessage());
            e.printStackTrace();
        }

        return vehicles;
    }

    public List<Vehicle> findByYearRange(int minYear, int maxYear) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE year BETWEEN ? AND ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            // Set year range parameters
            statement.setInt(1, minYear);
            statement.setInt(2, maxYear);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                vehicles.add(createVehicleFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error finding vehicles by year range: " + e.getMessage());
            e.printStackTrace();
        }

        return vehicles;
    }

    public List<Vehicle> findByColor(String color) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE color = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, color);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                vehicles.add(createVehicleFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error finding vehicles by color: " + e.getMessage());
            e.printStackTrace();
        }

        return vehicles;
    }

    public List<Vehicle> findByMileageRange(int minMileage, int maxMileage) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE odometer BETWEEN ? AND ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            // Set mileage range parameters
            statement.setInt(1, minMileage);
            statement.setInt(2, maxMileage);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                vehicles.add(createVehicleFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error finding vehicles by mileage range: " + e.getMessage());
            e.printStackTrace();
        }

        return vehicles;
    }

    public List<Vehicle> findByType(String vehicleType) {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicles WHERE vehicle_type = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            // Set the vehicle type parameter
            statement.setString(1, vehicleType);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                vehicles.add(createVehicleFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error finding vehicles by type: " + e.getMessage());
            e.printStackTrace();
        }

        return vehicles;
    }

    public boolean addVehicle(Vehicle vehicle) {
        // SQL INSERT statement with placeholders for all vehicle properties
        String query = "INSERT INTO vehicles (vin, year, make, model, vehicle_type, color, odometer, price) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            // Set all parameters from the vehicle object
            statement.setString(1, vehicle.getVin());
            statement.setInt(2, vehicle.getYear());
            statement.setString(3, vehicle.getMake());
            statement.setString(4, vehicle.getModel());
            statement.setString(5, vehicle.getVehicleType());
            statement.setString(6, vehicle.getColor());
            statement.setInt(7, vehicle.getOdometer());
            statement.setDouble(8, vehicle.getPrice());

            // Execute the INSERT statement
            int rowsAffected = statement.executeUpdate();

            // Return true if at least one row was inserted
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error adding vehicle: " + e.getMessage());
            e.printStackTrace();
            // Return false to indicate failure
            return false;
        }
    }

    public boolean removeVehicle(String vin) {
        // SQL DELETE statement
        String query = "DELETE FROM vehicles WHERE vin = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            // Set the VIN parameter
            statement.setString(1, vin);

            // Execute the DELETE statement
            int rowsAffected = statement.executeUpdate();

            // Return true if at least one row was deleted
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error removing vehicle: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private Vehicle createVehicleFromResultSet(ResultSet resultSet) throws SQLException {
        // Extract each column value from the current row
        String vin = resultSet.getString("vin");
        int year = resultSet.getInt("year");
        String make = resultSet.getString("make");
        String model = resultSet.getString("model");
        String vehicleType = resultSet.getString("vehicle_type");
        String color = resultSet.getString("color");
        int odometer = resultSet.getInt("odometer");
        double price = resultSet.getDouble("price");

        return new Vehicle(vin, year, make, model, vehicleType, color, odometer, price);
    }

    // Retrieves all vehicles from the database
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        // Simple SELECT query with no conditions
        String query = "SELECT * FROM vehicles";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            // Add each vehicle to the list
            while (resultSet.next()) {
                vehicles.add(createVehicleFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error getting all vehicles: " + e.getMessage());
            e.printStackTrace();
        }

        return vehicles;
    }
}
