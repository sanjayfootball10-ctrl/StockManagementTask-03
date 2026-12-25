

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvStockLoader {

    public List<StockMovement> load(String filePath) throws Exception {

        List<StockMovement> movements = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(filePath))) {

            String header = reader.readLine();

            String expectedHeader =
                "movement_id,sku,direction,quantity,warehouse";

            if (header == null || header.trim().isEmpty()) {
                throw new IllegalArgumentException("Empty input file");
            }

            if (!header.trim().equalsIgnoreCase(expectedHeader)) {
                throw new IllegalArgumentException("Invalid CSV header");
            }

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] values = line.split(",", -1);

                if (values.length != 5) {
                    throw new IllegalArgumentException("Invalid CSV row");
                }

                String movementId = values[0].trim();
                String sku = values[1].trim();
                String direction = values[2].trim();
                String warehouse = values[4].trim();

                int quantity;

                try {
                    quantity = Integer.parseInt(values[3].trim());
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid quantity");
                }

                Item item = new Item(sku);

                StockMovement movement = new StockMovement(
                    movementId, item, direction, quantity, warehouse
                );

                movements.add(movement);
            }
        }

        if (movements.isEmpty()) {
            throw new IllegalArgumentException("No stock movements found");
        }

        return movements;
    }
}
