

import java.util.HashMap;
import java.util.Map;

public class StockBalance {

    private final Map<String, Map<String, Integer>> balances =
            new HashMap<>();

    public void applyMovement(StockMovement movement) {

        if (movement == null) {
            throw new IllegalArgumentException("Movement required");
        }

        String sku = movement.getItem().getSku();
        String warehouse = movement.getWarehouse();

        Map<String, Integer> warehouseBalances =
                balances.computeIfAbsent(sku, k -> new HashMap<>());

        int current = warehouseBalances.getOrDefault(warehouse, 0);

        if (movement.getDirection().equals("in")) {

            int updated = Math.addExact(
                    current, movement.getQuantity());

            warehouseBalances.put(warehouse, updated);

            System.out.println("Stock Status: SUFFICIENT");
            System.out.println("Stock Added Successfully");

        } else {

            if (current >= movement.getQuantity()) {

                int updated = current - movement.getQuantity();

                warehouseBalances.put(warehouse, updated);

                System.out.println("Stock Status: SUFFICIENT");
                System.out.println("Stock Removed Successfully");

            } else {

                System.out.println("Stock Status: INSUFFICIENT");
                System.out.println("Stock Removal Rejected");

                throw new IllegalArgumentException(
                        "Not enough stock available");
            }
        }
    }

    public int getBalance(String sku, String warehouse) {

        Map<String, Integer> warehouseBalances = balances.get(sku);

        if (warehouseBalances == null) {
            return 0;
        }

        return warehouseBalances.getOrDefault(warehouse, 0);
    }
}
