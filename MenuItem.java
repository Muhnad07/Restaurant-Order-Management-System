public class MenuItem {
    private final String itemName;
    private final int price;
    private MenuItem(String itemName, int price) {
        this.itemName = itemName;
        this.price = price;
    }
    public static final MenuItem Chicken= new MenuItem("Chicken", 25);
    public static final MenuItem Pizza= new MenuItem("pizza", 20);
    public static final MenuItem Burger= new MenuItem("burger", 15);

    public String getItemName() {
        return itemName;
    }
    public int getPrice() {
        return price;
    }
}
