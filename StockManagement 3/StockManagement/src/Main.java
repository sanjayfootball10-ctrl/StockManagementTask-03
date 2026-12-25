

import java.util.List;

public class Main {

    public static void main(String[] args) {

        CsvStockLoader loader = new CsvStockLoader();
        StockBalance stock = new StockBalance();

        try {

            List<StockMovement> movements =
                    loader.load("data/mock-input.csv");

            System.out.println("STOCK MANAGEMENT SYSTEM");
            System.out.println("-----------------------");

            for (StockMovement movement : movements) {

                System.out.println(
                        "Movement ID: " + movement.getMovementId());

                System.out.println(
                        "SKU: " + movement.getItem().getSku());

                System.out.println(
                        "Direction: " + movement.getDirection());

                System.out.println(
                        "Quantity: " + movement.getQuantity());

                System.out.println(
                        "Warehouse: " + movement.getWarehouse());

                try {
                    stock.applyMovement(movement);

                    DatabaseManager.saveMovement(movement);

                    System.out.println("Status: ACCEPTED");
                    System.out.println("Current Balance: " +
                            stock.getBalance(
                                    movement.getItem().getSku(),
                                    movement.getWarehouse()));

                } catch (IllegalArgumentException e) {

                    System.out.println("Status: REJECTED");
                    System.out.println("Reason: " + e.getMessage());
                }

                System.out.println("-----------------------");
            }

            System.out.println("Total Movements: " + movements.size());

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
