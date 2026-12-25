
public class StockMovement {

    private final String movementId;
    private final Item item;
    private final String direction;
    private final int quantity;
    private final String warehouse;

    public StockMovement(String movementId, Item item,
                         String direction, int quantity,
                         String warehouse) {

        if (movementId == null || movementId.trim().isEmpty()) {
            throw new IllegalArgumentException("Movement ID required");
        }

        if (item == null) {
            throw new IllegalArgumentException("Item required");
        }

        if (!"in".equalsIgnoreCase(direction)
                && !"out".equalsIgnoreCase(direction)) {
            throw new IllegalArgumentException("Invalid direction");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (warehouse == null || warehouse.trim().isEmpty()) {
            throw new IllegalArgumentException("Warehouse required");
        }

        this.movementId = movementId.trim();
        this.item = item;
        this.direction = direction.trim().toLowerCase();
        this.quantity = quantity;
        this.warehouse = warehouse.trim();
    }

    public String getMovementId() {
        return movementId;
    }

    public Item getItem() {
        return item;
    }

    public String getDirection() {
        return direction;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getWarehouse() {
        return warehouse;
    }
}
