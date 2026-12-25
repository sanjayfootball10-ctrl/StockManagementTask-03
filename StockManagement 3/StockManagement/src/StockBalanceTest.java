

import java.util.List;

public class StockBalanceTest {

    public static void main(String[] args) {

        CsvStockLoader loader = new CsvStockLoader();
        StockBalance stock = new StockBalance();

        int sufficient = 0;
        int insufficient = 0;

        System.out.println("STOCK BALANCE VALIDATION");
        System.out.println("======================================");

        try {

            List<StockMovement> movements =
                    loader.load("data/mock-input.csv");

            for (StockMovement movement : movements) {

                String sku = movement.getItem().getSku();
                String warehouse = movement.getWarehouse();

                System.out.println("\nMovement ID: "
                        + movement.getMovementId());

                System.out.println("SKU: " + sku);
                System.out.println("Direction: "
                        + movement.getDirection());

                System.out.println("Quantity: "
                        + movement.getQuantity());

                System.out.println("Warehouse: " + warehouse);

                try {

                    stock.applyMovement(movement);

                    sufficient++;

                    System.out.println("Result: SUFFICIENT");
                    System.out.println("Available Balance: "
                            + stock.getBalance(sku, warehouse));

                } catch (IllegalArgumentException e) {

                    insufficient++;

                    System.out.println("Result: INSUFFICIENT");
                    System.out.println("Reason: " + e.getMessage());

                    System.out.println("Available Balance: "
                            + stock.getBalance(sku, warehouse));
                }

                System.out.println("--------------------------------------");
            }

            System.out.println("\nFINAL SUMMARY");
            System.out.println("Total Records: " + movements.size());
            System.out.println("Sufficient: " + sufficient);
            System.out.println("Insufficient: " + insufficient);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
