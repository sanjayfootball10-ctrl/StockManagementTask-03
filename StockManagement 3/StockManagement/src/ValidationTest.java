import java.util.List;

public class ValidationTest {

    public static void main(String[] args) {

        CsvStockLoader loader = new CsvStockLoader();

        int passed = 0;
        int failed = 0;

        
        try {

            List<StockMovement> movements =
                    loader.load("data/mock-input.csv");

            if (movements.size() == 24) {
                System.out.println("T01 Normal Input: PASS");
                passed++;
            } else {
                System.out.println("T01 Normal Input: FAIL");
                failed++;
            }

        } catch (Exception e) {

            System.out.println("T01 Normal Input: FAIL");
            failed++;
        }

       
        try {

            loader.load("data/empty-input.csv");

            System.out.println("T02 Empty Input: FAIL");
            failed++;

        } catch (Exception e) {

            System.out.println("T02 Empty Input: PASS");
            passed++;
        }

       
        try {

            Item item = new Item("SKU001", "Laptop");
            StockBalance stock = new StockBalance();

            stock.applyMovement(
                new StockMovement("MOV001", item, "in", 24, "WH-A")
            );

            stock.applyMovement(
                new StockMovement("MOV002", item, "out", 25, "WH-A")
            );

            System.out.println("T03 Insufficient Stock: FAIL");
            failed++;

        } catch (IllegalArgumentException e) {

            System.out.println("T03 Insufficient Stock: PASS");
            passed++;
        }

       
        try {

            Item item = new Item("SKU002", "Mouse");
            StockBalance stock = new StockBalance();

            stock.applyMovement(
                new StockMovement("MOV003", item, "in", 24, "WH-A")
            );

            stock.applyMovement(
                new StockMovement("MOV004", item, "out", 10, "WH-A")
            );

            if (stock.getBalance("SKU002", "WH-A") == 14) {
                System.out.println("T04 Sufficient Stock: PASS");
                passed++;
            } else {
                System.out.println("T04 Sufficient Stock: FAIL");
                failed++;
            }

        } catch (Exception e) {

            System.out.println("T04 Sufficient Stock: FAIL");
            failed++;
        }

        
        try {

            Item item = new Item("SKU003", "Keyboard");
            StockBalance stock = new StockBalance();

            stock.applyMovement(
                new StockMovement("MOV005", item, "in", 24, "WH-A")
            );

            if (stock.getBalance("SKU003", "WH-A") == 24) {
                System.out.println("T05 Stock IN: PASS");
                passed++;
            } else {
                System.out.println("T05 Stock IN: FAIL");
                failed++;
            }

        } catch (Exception e) {

            System.out.println("T05 Stock IN: FAIL");
            failed++;
        }

        System.out.println("\n------------------------------");
        System.out.println("Total Tests: " + (passed + failed));
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
