public class Main {
    public static void main(String[] args) {
        Chef f1 = new Chef("ahmed", 949);
        Customer c1 = new Customer("muhnad", f1);
        Order o1 = new Order(c1, MenuItem.Pizza);
        o1.addItem(MenuItem.Burger);
        o1.showOrderSummary();
        f1.prepareOrder(o1);
        System.out.println(o1.getDetails().getStatus());
        Order o2 = new Order(c1, MenuItem.Chicken);
        o2.showOrderSummary();
        f1.prepareOrder(o2);
        System.out.println(o2.getDetails().getStatus());
    }
}