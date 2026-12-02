public abstract class MenuItem {

    private final String itemID;
    private String name;
    private double price;
    private boolean isAvailable;

    protected MenuItem(String itemID, String name, double price) {
        this.itemID = itemID;
        this.name = name;
        this.price = price;
        this.isAvailable = true;
    }

    public String getItemID() {
        return itemID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return itemID + " | " + name + " | Price: " + price + " SAR | Available: " +
                isAvailable;
    }
}
