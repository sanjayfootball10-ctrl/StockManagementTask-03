
	

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseManager {

    private static final String URL =
        "jdbc:mysql://localhost:3306/stock_management";

    private static final String USER = "root";

    private static final String PASSWORD = "USER PASSWORD";

    
    public static Connection getConnection()
            throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
            URL, USER, PASSWORD);
    }

    
    public static void saveMovement(StockMovement movement) {

    	String sql = "INSERT INTO stock_movements " +
    		    "(movement_id, sku, direction, quantity, warehouse_id) " +
    		    "VALUES (?, ?, ?, ?, ?) " +
    		    "ON DUPLICATE KEY UPDATE " +
    		    "sku = VALUES(sku), " +
    		    "direction = VALUES(direction), " +
    		    "quantity = VALUES(quantity), " +
    		    "warehouse_id = VALUES(warehouse_id)";

        try (Connection con = getConnection()) {

            
            String itemSQL =
                "INSERT IGNORE INTO items (sku, item_name) VALUES (?, ?)";

            try (PreparedStatement itemPS =
                    con.prepareStatement(itemSQL)) {

                itemPS.setString(1, movement.getItem().getSku());
                itemPS.setString(2, movement.getItem().getItemName());
                itemPS.executeUpdate();
            }

            
            String warehouseSQL =
                "INSERT IGNORE INTO warehouses " +
                "(warehouse_id, warehouse_name) VALUES (?, ?)";

            try (PreparedStatement warehousePS =
                    con.prepareStatement(warehouseSQL)) {

                warehousePS.setString(1, movement.getWarehouse());
                warehousePS.setString(2, movement.getWarehouse());
                warehousePS.executeUpdate();
            }

            // Save movement
            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                ps.setString(1, movement.getMovementId());
                ps.setString(2, movement.getItem().getSku());
                ps.setString(3, movement.getDirection());
                ps.setInt(4, movement.getQuantity());
                ps.setString(5, movement.getWarehouse());

                ps.executeUpdate();

                System.out.println(
                    "Movement saved successfully in MySQL!");
            }

        } catch (Exception e) {

            System.out.println(
                "Database save failed: " + e.getMessage());
        }
    }

    
    public static void main(String[] args) {

        try (Connection con = getConnection()) {

            System.out.println(
                "MySQL Database Connected Successfully!");

        } catch (Exception e) {

            System.out.println(
                "Database Connection Failed: " + e.getMessage());
        }
    }
}
