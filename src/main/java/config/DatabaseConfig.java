package config;


import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;

public class DatabaseConfig {

    private static BasicDataSource dataSource;

    // Static method to get or create the DataSource
    public static DataSource getDataSource() {
        // If dataSource hasn't been created yet, create it
        if (dataSource == null) {
            // BasicDataSource manages a pool of database connections
            dataSource = new BasicDataSource();

            dataSource.setUrl("jdbc:mysql://localhost:3306/car_dealership");

            dataSource.setUsername("root");

            dataSource.setPassword("year");

            dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");

            dataSource.setMinIdle(5);

            dataSource.setMaxIdle(10);

            dataSource.setMaxTotal(20);
        }

        return dataSource;
    }

    // Method to close the DataSource when application shuts down
    public static void closeDataSource() {
        try {
            if (dataSource != null) {
                // Close all connections in the pool
                dataSource.close();
            }
        } catch (Exception e) {
            System.err.println("Error closing data source: " + e.getMessage());
        }
    }
}
