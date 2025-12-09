package dao;


import models.SalesContract;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalesContractDao {

    private DataSource dataSource;

    // Constructor receives DataSource dependency
    public SalesContractDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Saves a new sales contract to the database
    public boolean saveSalesContract(SalesContract contract) {
        // SQL INSERT statement for sales_contracts table
        String query = "INSERT INTO sales_contracts " +
                "(contract_date, customer_name, customer_email, vehicle_vin, " +
                "total_price, monthly_payment, sales_tax, recording_fee, " +
                "processing_fee, is_financed) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            // Set all parameters from the contract object
            statement.setString(1, contract.getContractDate());
            statement.setString(2, contract.getCustomerName());
            statement.setString(3, contract.getCustomerEmail());
            statement.setString(4, contract.getVehicleVin());
            statement.setDouble(5, contract.getTotalPrice());
            statement.setDouble(6, contract.getMonthlyPayment());
            statement.setDouble(7, contract.getSalesTax());
            statement.setDouble(8, contract.getRecordingFee());
            statement.setDouble(9, contract.getProcessingFee());
            // Convert boolean to integer (1 for true, 0 for false)
            statement.setBoolean(10, contract.isFinanced());

            // Execute the INSERT
            int rowsAffected = statement.executeUpdate();

            // Return true if successful
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error saving sales contract: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Retrieves all sales contracts from the database
    public List<SalesContract> getAllSalesContracts() {
        List<SalesContract> contracts = new ArrayList<>();
        String query = "SELECT * FROM sales_contracts";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            // Build list from result set
            while (resultSet.next()) {
                contracts.add(createSalesContractFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error getting sales contracts: " + e.getMessage());
            e.printStackTrace();
        }

        return contracts;
    }

    // Helper method to create SalesContract from database row
    private SalesContract createSalesContractFromResultSet(ResultSet resultSet) throws SQLException {
        // Create contract object from result set columns
        SalesContract contract = new SalesContract(
                resultSet.getString("contract_date"),
                resultSet.getString("customer_name"),
                resultSet.getString("customer_email"),
                resultSet.getString("vehicle_vin"),
                resultSet.getDouble("total_price"),
                resultSet.getDouble("monthly_payment"),
                resultSet.getDouble("sales_tax"),
                resultSet.getDouble("recording_fee"),
                resultSet.getDouble("processing_fee"),
                resultSet.getBoolean("is_financed")
        );

        // Set the contract ID from database
        contract.setContractId(resultSet.getInt("contract_id"));

        return contract;
    }
}
