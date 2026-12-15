public class Chef {
    private String name;
    private int employeeId;

    public Chef(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void prepareOrder(Order order) {
        System.out.println("الشيف " + name + " يحضّر للزبون " + order.getCustomer().getName() + " الأصناف الآتيه: ");
        for (MenuItem item : order.getDetails().getItems()) System.out.println(item.getItemName());
        order.getDetails().updateStatus();
    }
}
