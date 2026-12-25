

public class Item {

    private final String sku;
    private final String itemName;

    
    public Item(String sku) {
        this(sku, "Unknown Item");
    }

    public Item(String sku, String itemName) {

        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU is required");
        }

        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name is required");
        }

        this.sku = sku.trim();
        this.itemName = itemName.trim();
    }

    public String getSku() {
        return sku;
    }

    public String getItemName() {
        return itemName;
    }
}
