public class Order {
    private static int counter = 0;
    private Customer customer;
    private OrderDetails details;
    private int idOrder;

    public Order(Customer customer, MenuItem firstItem) {
        this.customer = customer;
        details = new OrderDetails();
        details.addItem(firstItem);
        this.idOrder = ++counter;
    }

    public void addItem(MenuItem item) {
        details.addItem(item);
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getIdOrder() {
        return idOrder;
    }

    public OrderDetails getDetails() {
        return details;
    }

    public void showOrderSummary() {
        details.printDetails(this);
    }
}
