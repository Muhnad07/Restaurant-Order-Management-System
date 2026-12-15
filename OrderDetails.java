import java.util.ArrayList;

public class OrderDetails {
    private ArrayList<MenuItem> items = new ArrayList<>();
    private String status;

    public OrderDetails() {
        status = "جارِِ تجهيز الطلب";
    }

    public void addItem(MenuItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public ArrayList<MenuItem> getItems() {
        return new ArrayList<>(items);
    }

    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (MenuItem item : items)
            totalPrice += item.getPrice();
        return totalPrice;
    }

    public void updateStatus() {
        status = "تم تجهيز الطلب";
    }

    public String getStatus() {
        return status;
    }

    public void printDetails(Order order) {
        System.out.println("========== RESTAURANT SYSTEM ==========\n");
        System.out.println("order number :" + order.getIdOrder());
        System.out.println("Customer: " + order.getCustomer().getName() + "\nChef: " + order.getCustomer().getChef().getName());
        for (MenuItem item : items) {
            System.out.println("- " + item.getItemName() + " : " + item.getPrice());
        }
        System.out.println("Total Price : " + calculateTotalPrice());
        System.out.println("Order Status : " + getStatus());
    }
}
